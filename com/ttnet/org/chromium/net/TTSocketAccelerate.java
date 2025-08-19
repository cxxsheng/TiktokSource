package com.ttnet.org.chromium.net;

import android.os.Build;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import java.lang.reflect.Method;

/* loaded from: classes16.dex */
public class TTSocketAccelerate {
    public long nativeDelegate;

    public interface Natives {
        void OnCheckSystemAvailableResult(long j, TTSocketAccelerate tTSocketAccelerate, int i);

        void OnNotifyAccelerateResult(long j, TTSocketAccelerate tTSocketAccelerate, int i, int i2);
    }

    public static TTSocketAccelerate init() {
        return new TTSocketAccelerate();
    }

    public void checkSystemAvailable() {
        if (this.nativeDelegate == 0) {
            return;
        }
        if (!Build.MANUFACTURER.toLowerCase().contains("honor") && !Build.BRAND.toLowerCase().contains("honor")) {
            TTSocketAccelerateJni.get().OnCheckSystemAvailableResult(this.nativeDelegate, this, -1002);
        } else if (Build.VERSION.SDK_INT < 29) {
            TTSocketAccelerateJni.get().OnCheckSystemAvailableResult(this.nativeDelegate, this, -1003);
        } else {
            TTSocketAccelerateJni.get().OnCheckSystemAvailableResult(this.nativeDelegate, this, 0);
        }
    }

    public void setNativeDelegate(long j) {
        this.nativeDelegate = j;
    }

    public void notifyAccelerate(int i, int i2, int i3) {
        try {
            Method method = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.hihonor.android.emcom.EmcomManagerEx").getMethod("notifyAppInfo", Bundle.class);
            Bundle bundle = new Bundle();
            bundle.putInt("msgType", 49);
            bundle.putInt(Scene.SCENE_SERVICE, 16);
            bundle.putInt("subscene", i2);
            bundle.putInt("status", 1);
            bundle.putInt("accStatus", 3);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(i3);
            bundle.putString("KFD", StringBuilderCache.release(sb));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[]{bundle});
            TTSocketAccelerateJni.get().OnNotifyAccelerateResult(this.nativeDelegate, this, i, 0);
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            TTSocketAccelerateJni.get().OnNotifyAccelerateResult(this.nativeDelegate, this, i, -1000);
        }
    }
}
