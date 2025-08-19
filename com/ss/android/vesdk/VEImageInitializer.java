package com.ss.android.vesdk;

import android.app.Application;
import com.GlobalProxyLancet;
import com.bef.effectsdk.AssetResourceFinder;
import com.bef.effectsdk.ResourceFinder;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class VEImageInitializer {
    public static final VEImageInitializer INSTANCE = new VEImageInitializer();
    public static ResourceFinder resourceFinder;

    public final void init(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        resourceFinder = new AssetResourceFinder(application.getAssets(), "");
    }

    @JvmStatic
    public static final long createEffectResourceFinder(long j) {
        ResourceFinder resourceFinder2 = resourceFinder;
        if (resourceFinder2 == null) {
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.medialib.VideoSdkCore").getDeclaredMethod("getNativeFinder", Long.TYPE), null, new Object[]{Long.valueOf(j)});
            if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke != null) {
                return ((Long) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke).longValue();
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
        }
        return resourceFinder2.createNativeResourceFinder(j);
    }

    @JvmStatic
    public static final void destoryEffectResourceFinder(long j) {
        ResourceFinder resourceFinder2 = resourceFinder;
        if (resourceFinder2 == null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.medialib.VideoSdkCore").getDeclaredMethod("releaseNativeFinder", Long.TYPE), null, new Object[]{Long.valueOf(j)});
        } else {
            resourceFinder = null;
            resourceFinder2.release(j);
        }
    }
}
