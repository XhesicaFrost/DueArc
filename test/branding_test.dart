import 'package:duearc/main.dart';
import 'package:duearc/pages/home_page.dart';
import 'package:flutter/material.dart';
import 'package:flutter_test/flutter_test.dart';

void main() {
  testWidgets('the system title and the dashboard both display 刻限', (
    tester,
  ) async {
    late MaterialApp app;
    await tester.pumpWidget(
      Builder(
        builder: (context) {
          app = const MyApp().build(context) as MaterialApp;
          return const SizedBox.shrink();
        },
      ),
    );
    expect(app.title, '刻限');
    expect((app.home! as MyHomePage).title, '刻限');
  });
}
