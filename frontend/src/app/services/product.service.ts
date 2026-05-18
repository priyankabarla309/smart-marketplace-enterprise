import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';

@Injectable({ providedIn: 'root' })
export class ProductService {

  constructor(private http: HttpClient) {}

  getProducts() {
    return this.http.post('http://localhost:8080/graphql', {
      query: `{ products { id name price rating } }`
    });
  }

  filter(minPrice: number) {
    return this.http.post('http://localhost:8080/graphql', {
      query: `{ filter(minPrice:${minPrice}) { id name price rating } }`
    });
  }
}
