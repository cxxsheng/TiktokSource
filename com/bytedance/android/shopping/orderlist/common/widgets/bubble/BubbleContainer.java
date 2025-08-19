package com.bytedance.android.shopping.orderlist.common.widgets.bubble;

import X.C0XNL;
import X.C357840Dtj;
import X.C362720E3v;
import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog;
import com.bytedance.android.ui.base.widget.round.BackgroundDrawable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS16S0102000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class BubbleContainer extends FrameLayout {
    public final ViewGroup a;
    public final View b;
    public final View c;
    public final ViewGroup d;
    public final BubbleShadowLayout e;

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ord1.com.wid.bub.BubbleContainer", "com_bytedance_android_shopping_orderlist_common_widgets_bubble_BubbleContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BubbleContainer(Context context) throws Throwable {
        BackgroundDrawable backgroundDrawable;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d275d, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qrx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.crx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.cq9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.m6w);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.d = viewGroup;
        Drawable background = viewGroup.getBackground();
        if ((background instanceof BackgroundDrawable) && (backgroundDrawable = (BackgroundDrawable) background) != null) {
            backgroundDrawable.setBgColor(-1);
            backgroundDrawable.setCornerRadius(C357840Dtj.LIZIZ(8));
            backgroundDrawable.invalidate();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4mm_res_0x7f0ac6a5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.e = (BubbleShadowLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
    }

    public static void LIZ(View view, C362720E3v c362720E3v) {
        Point pointLIZIZ;
        float f;
        int i;
        float f2;
        View view2 = c362720E3v.LIZJ;
        if (c362720E3v.LJIIIIZZ == BubbleOrientation.BOTTOM) {
            pointLIZIZ = c362720E3v.LIZ();
        } else {
            pointLIZIZ = c362720E3v.LIZIZ();
        }
        int i2 = c362720E3v.LIZLLL;
        int i3 = i2 / 2;
        int screenWidth = UIUtils.getScreenWidth(view2.getContext());
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZ("BubbleContainer", new ALambdaS16S0102000_7(pointLIZIZ, i2, screenWidth, 4));
        int i4 = pointLIZIZ.x;
        if (i4 < i3) {
            f = i4 - (c362720E3v.LJFF / 2);
            i = c362720E3v.LJII;
        } else {
            if (screenWidth - i4 < i3) {
                f2 = ((i2 - r2) - (c362720E3v.LJFF / 2)) + c362720E3v.LJII;
                view.setTranslationX(f2);
            } else {
                f = i3;
                i = c362720E3v.LJFF / 2;
            }
        }
        f2 = f - i;
        view.setTranslationX(f2);
    }
}
