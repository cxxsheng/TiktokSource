package com.bytedance.retrofit2;

import X.C19878312jK;
import android.os.Build;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.CallAdapter;
import com.bytedance.retrofit2.Converter;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: classes35.dex */
public class Platform {
    public static final Platform PLATFORM = findPlatform();
    public static final boolean SQUARE_RETROFIT_EXISTS = findSquareRetrofit();

    public int defaultCallAdapterFactoriesSize() {
        return 1;
    }

    public Executor defaultCallbackExecutor() {
        return null;
    }

    public int defaultConverterFactoriesSize() {
        return 0;
    }

    public boolean isDefaultMethod(Method method) {
        return false;
    }

    public static Platform get() {
        return PLATFORM;
    }

    public static boolean squareRetrofitExists() {
        return SQUARE_RETROFIT_EXISTS;
    }

    public static class Android extends Platform {
        @Override // com.bytedance.retrofit2.Platform
        public int defaultCallAdapterFactoriesSize() {
            return 1;
        }

        @Override // com.bytedance.retrofit2.Platform
        public int defaultConverterFactoriesSize() {
            return 0;
        }

        @Override // com.bytedance.retrofit2.Platform
        public Executor defaultCallbackExecutor() {
            return new MainThreadExecutor();
        }

        @Override // com.bytedance.retrofit2.Platform
        public List<? extends Converter.Factory> defaultConverterFactories() {
            return Collections.emptyList();
        }

        /* loaded from: classes45.dex */
        public static class MainThreadExecutor implements Executor {
            public final Handler handler;

            public MainThreadExecutor() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "Platform$Android$MainThreadExecutor_<init>_handler");
                this.handler = transmitHandler;
            }

            @Override // java.util.concurrent.Executor
            public void execute(Runnable runnable) {
                this.handler.post(runnable);
            }
        }

        @Override // com.bytedance.retrofit2.Platform
        public boolean isDefaultMethod(Method method) {
            if (Build.VERSION.SDK_INT < 24) {
                return false;
            }
            return method.isDefault();
        }

        @Override // com.bytedance.retrofit2.Platform
        public List<? extends CallAdapter.Factory> defaultCallAdapterFactories(Executor executor) {
            if (executor != null) {
                return Collections.singletonList(new ExecutorCallAdapterFactory(executor));
            }
            throw new AssertionError();
        }
    }

    public List<? extends Converter.Factory> defaultConverterFactories() {
        return Collections.emptyList();
    }

    public static Platform findPlatform() {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.Build");
            return new Android();
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.ret.Platform", "findPlatform", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            return new Platform();
        }
    }

    public static boolean findSquareRetrofit() {
        try {
            new C19878312jK();
            return true;
        } catch (NoClassDefFoundError e) {
            CatcherTrace.reportThrowable(e, "c.b.ret.Platform", "findSquareRetrofit", "java/lang/NoClassDefFoundError", ProfileManager.VERSION);
            return false;
        }
    }

    public List<? extends CallAdapter.Factory> defaultCallAdapterFactories(Executor executor) {
        if (executor != null) {
            return Collections.singletonList(new ExecutorCallAdapterFactory(executor));
        }
        return Collections.singletonList(DefaultCallAdapterFactory.INSTANCE);
    }

    public Object invokeDefaultMethod(Method method, Class<?> cls, Object obj, Object... objArr) {
        throw new UnsupportedOperationException();
    }
}
