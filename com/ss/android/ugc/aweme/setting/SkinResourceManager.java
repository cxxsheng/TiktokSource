package com.ss.android.ugc.aweme.setting;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;

/* loaded from: classes23.dex */
public final class SkinResourceManager {
    public static final SkinResourceManager INSTANCE = new SkinResourceManager();

    public final int getBadgeTextColor(Context context, int i) {
        if (context != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.white);
        }
        return 0;
    }

    public final int getDotColor(Context context, int i) {
        if (context != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f061a9c);
        }
        return 0;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, kotlin.Unit] */
    public final Drawable getDotBackground(Context context, int i) {
        Drawable drawable;
        if (context == null || (drawable = ContextCompat.getDrawable(context, i)) == null) {
            return null;
        }
        drawable.mutate();
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            DrawableCompat.setTint(drawable, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f061a9c));
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        return drawable;
    }
}
