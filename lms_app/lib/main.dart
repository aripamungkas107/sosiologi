import 'package:flutter/material.dart';
import 'package:firebase_core/firebase_core.dart'; // 1. Tambahkan import ini
import 'screens/login_screen.dart'; 

void main() async { // 2. Tambahkan async di sini
  // 3. Tambahkan dua baris ini untuk memastikan Firebase siap sebelum aplikasi berjalan
  WidgetsFlutterBinding.ensureInitialized();
  await Firebase.initializeApp();

  runApp(const MyApp());
}

class MyApp extends StatelessWidget {
  const MyApp({super.key});

  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      debugShowCheckedModeBanner: false,
      title: 'Aplikasi LMS',
      theme: ThemeData(
        colorScheme: ColorScheme.fromSeed(seedColor: Colors.blue),
        useMaterial3: true,
      ),
      home: const LoginScreen(), 
    );
  }
}