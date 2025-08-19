package com.bytedance.minigame.bdp.unitycontainer.utils;

import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewGroupKt;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.unity3d.player.UnityPlayer;
import java.lang.reflect.Field;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class UnityReflectionUtils {
    public static final UnityReflectionUtils INSTANCE = new UnityReflectionUtils();

    private final SurfaceView findSubSurfaceView(ViewGroup viewGroup) {
        for (View view : ViewGroupKt.getChildren(viewGroup)) {
            if (view instanceof SurfaceView) {
                return (SurfaceView) view;
            }
            if (view instanceof ViewGroup) {
                return INSTANCE.findSubSurfaceView((ViewGroup) view);
            }
        }
        return null;
    }

    public final SurfaceView getUnitySurfaceView2(UnityPlayer unityPlayer) {
        Intrinsics.checkNotNullParameter(unityPlayer, "unityPlayer");
        try {
            return findSubSurfaceView((ViewGroup) unityPlayer);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.bd.uni8.ut.uni17", "guni1survie10", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getUnitySurfaceView2-->");
            sb.append(e.getMessage());
            BdpLogger.e("UnityReflectionUtils", StringBuilderCache.release(sb));
            return null;
        }
    }

    public final SurfaceView getUnitySurfaceView1(UnityPlayer unityPlayer) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(unityPlayer, "unityPlayer");
        try {
            Field declaredField = UnityPlayer.class.getDeclaredField("mGlView");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(unityPlayer);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.view.SurfaceView");
            return (SurfaceView) obj;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.bd.uni8.ut.uni17", "guni1survie9", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getUnitySurfaceView1-->");
            sb.append(e.getMessage());
            BdpLogger.e("UnityReflectionUtils", StringBuilderCache.release(sb));
            return null;
        }
    }
}
