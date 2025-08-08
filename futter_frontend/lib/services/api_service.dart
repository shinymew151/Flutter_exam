import 'dart:convert';
import 'package:http/http.dart' as http;
import '../models/place.dart';

class ApiService {
  // Update this baseUrl if you run on a real device.
  static const String baseUrl = 'http://10.0.2.2:8080';

  Future<List<Place>> getAllPlaces() async {
    final response = await http.get(Uri.parse('\$baseUrl/api/places'));
    if (response.statusCode == 200) {
      final List<dynamic> data = json.decode(response.body);
      return data.map((e) => Place.fromJson(e)).toList();
    } else {
      throw Exception('Failed to load places');
    }
  }
}
