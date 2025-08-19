package com.bytedance.framwork.core.sdklib.apm6.safety;

import X.InterfaceC1284330jPw;
import com.bytedance.framwork.core.sdklib.apm6.SDKContext;

/* loaded from: classes21.dex */
public class Logger {
    public static InterfaceC1284330jPw sApmLogImp = new DefaultLogger();

    public static void setLoggerImpl(InterfaceC1284330jPw interfaceC1284330jPw) {
        sApmLogImp = interfaceC1284330jPw;
    }

    public static class DefaultLogger implements InterfaceC1284330jPw {
        @Override // X.InterfaceC1284330jPw
        public void d(String str, String str2) {
            SDKContext.isDebugMode();
        }

        @Override // X.InterfaceC1284330jPw
        public void e(String str, String str2) {
            SDKContext.isDebugMode();
        }

        @Override // X.InterfaceC1284330jPw
        public void i(String str, String str2) {
            SDKContext.isDebugMode();
        }

        @Override // X.InterfaceC1284330jPw
        public void v(String str, String str2) {
            SDKContext.isDebugMode();
        }

        @Override // X.InterfaceC1284330jPw
        public void w(String str, String str2) {
            SDKContext.isDebugMode();
        }

        public void wtf(String str, String str2) {
            SDKContext.isDebugMode();
        }

        @Override // X.InterfaceC1284330jPw
        public void e(String str, String str2, Throwable th) {
            SDKContext.isDebugMode();
        }

        @Override // X.InterfaceC1284330jPw
        public void w(String str, String str2, Throwable th) {
            SDKContext.isDebugMode();
        }

        public void wtf(String str, String str2, Throwable th) {
            SDKContext.isDebugMode();
        }
    }

    public static void d(String str, String str2) {
        InterfaceC1284330jPw interfaceC1284330jPw = sApmLogImp;
        if (interfaceC1284330jPw != null) {
            interfaceC1284330jPw.d(str, str2);
        }
    }

    public static void e(String str, String str2) {
        InterfaceC1284330jPw interfaceC1284330jPw = sApmLogImp;
        if (interfaceC1284330jPw != null) {
            interfaceC1284330jPw.e(str, str2);
        }
    }

    public static void i(String str, String str2) {
        InterfaceC1284330jPw interfaceC1284330jPw = sApmLogImp;
        if (interfaceC1284330jPw != null) {
            interfaceC1284330jPw.i(str, str2);
        }
    }

    public static void v(String str, String str2) {
        InterfaceC1284330jPw interfaceC1284330jPw = sApmLogImp;
        if (interfaceC1284330jPw != null) {
            interfaceC1284330jPw.v(str, str2);
        }
    }

    public static void w(String str, String str2) {
        InterfaceC1284330jPw interfaceC1284330jPw = sApmLogImp;
        if (interfaceC1284330jPw != null) {
            interfaceC1284330jPw.w(str, str2);
        }
    }

    public static void wtf(String str, String str2) {
        InterfaceC1284330jPw interfaceC1284330jPw = sApmLogImp;
        if (interfaceC1284330jPw != null) {
            interfaceC1284330jPw.e(str, str2);
        }
    }

    public static void e(String str, String str2, Throwable th) {
        InterfaceC1284330jPw interfaceC1284330jPw = sApmLogImp;
        if (interfaceC1284330jPw != null) {
            interfaceC1284330jPw.e(str, str2, th);
        }
    }

    public static void w(String str, String str2, Throwable th) {
        InterfaceC1284330jPw interfaceC1284330jPw = sApmLogImp;
        if (interfaceC1284330jPw != null) {
            interfaceC1284330jPw.w(str, str2, th);
        }
    }

    public static void wtf(String str, String str2, Throwable th) {
        InterfaceC1284330jPw interfaceC1284330jPw = sApmLogImp;
        if (interfaceC1284330jPw != null) {
            interfaceC1284330jPw.e(str, str2, th);
        }
    }
}
