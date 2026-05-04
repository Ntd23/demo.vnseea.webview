import type { CapacitorConfig } from '@capacitor/cli'

const config: CapacitorConfig = {
  appId: 'com.vnseea.webview',
  appName: 'vnseea.webview',
  webDir: 'www',
  server: {
    allowNavigation: ['vnseea.vn', '*.vnseea.vn'],
    errorPath: 'offline.html',
  },
  android: {
    backgroundColor: '#ffffff',
  },
  ios: {
    backgroundColor: '#ffffff',
  },
}

export default config