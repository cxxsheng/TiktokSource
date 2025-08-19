package com.tt.miniapp.titlemenu;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.event.EcoCoreEvent;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.WindowAdapterUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class MenuHelper {
    public static final MenuHelper INSTANCE = new MenuHelper();

    public final void mpMenuClickEvent(BdpAppContext bdpAppContext, String event) {
        Intrinsics.checkNotNullParameter(event, "event");
        EcoCoreEvent.Companion.builder(event, bdpAppContext, null, null).flush();
    }

    public final ValueAnimator createChangeHeightAnimator(final View view, int i, long j) {
        Intrinsics.checkNotNullParameter(view, "view");
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(view.getHeight(), i);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tt.miniapp.titlemenu.MenuHelper$createChangeHeightAnimator$1$1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                Intrinsics.checkNotNullParameter(it, "it");
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                Object animatedValue = it.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                layoutParams.height = ((Integer) animatedValue).intValue();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            }
        });
        valueAnimatorOfInt.setDuration(j);
        return valueAnimatorOfInt;
    }

    public final int getItemSpace(Context context, BdpAppContext appContext, int i) {
        int iPx2dip;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        if (i <= 3) {
            return 20;
        }
        if (i > 5 || (iPx2dip = ((UIUtils.px2dip(context, WindowAdapterUtil.getScreenAvailableWidth(appContext.getCurrentActivity())) - 16) - (i * 66)) / (i - 1)) < 7) {
            return 7;
        }
        if (iPx2dip > 20) {
            return 20;
        }
        return iPx2dip;
    }
}
