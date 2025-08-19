package com.bytedance.android.livesdk.utils;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.preinflate.LiveNitaViewInfo;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveInflateUtil {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(576));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(346));

    @JvmStatic
    public static final View LIZIZ(String logTag, LiveNitaViewInfo nitaViewInfo, Activity activity, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(logTag, "logTag");
        Intrinsics.checkNotNullParameter(nitaViewInfo, "nitaViewInfo");
        Intrinsics.checkNotNullParameter(activity, "activity");
        return LIZ(logTag, nitaViewInfo.getResId(), nitaViewInfo.getTag(), activity, viewGroup, null);
    }

    @JvmStatic
    public static final View LIZ(String logTag, int i, String nitaTag, Activity activity, ViewGroup viewGroup, LayoutInflater layoutInflater) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNullParameter(logTag, "logTag");
        Intrinsics.checkNotNullParameter(nitaTag, "nitaTag");
        Intrinsics.checkNotNullParameter(activity, "activity");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Lazy lazy = LIZIZ;
        if (lazy.getValue() != null && ((Boolean) LIZ.getValue()).booleanValue() && (Intrinsics.areEqual(activity.getClass().getCanonicalName(), "com.ss.android.ugc.aweme.live.LivePlayActivity") || Intrinsics.areEqual(activity.getClass().getCanonicalName(), "com.ss.android.ugc.aweme.live.LivePlayActivityV2") || Intrinsics.areEqual(activity.getClass().getCanonicalName(), "com.ss.android.ugc.aweme.live.multitask.LivePlayShadowActivity"))) {
            IHostBusiness iHostBusiness = (IHostBusiness) lazy.getValue();
            Intrinsics.checkNotNull(iHostBusiness);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = iHostBusiness.tryGetPreLoadLiveLayouts(i, nitaTag, activity, viewGroup, Boolean.FALSE, Boolean.TRUE, layoutInflater);
        } else {
            ALogger.w(logTag, "hostBusiness is null or nitaInflaterEnabled is closed or activity is not LivePlayActivity");
            if (layoutInflater == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, i, viewGroup, false)) == null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(activity), i, viewGroup, false);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NitaInflate: enabled: ");
        sb.append(((Boolean) LIZ.getValue()).booleanValue());
        sb.append(", duration: ");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb.append("ms");
        ALogger.i(logTag, StringBuilderCache.release(sb));
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
