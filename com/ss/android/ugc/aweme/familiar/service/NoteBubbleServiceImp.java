package com.ss.android.ugc.aweme.familiar.service;

import X.C1218930hiS;
import X.C1501905na;
import X.C1D2D;
import X.C1D2H;
import X.C1D2J;
import X.C1D2L;
import X.C1D2N;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes44.dex */
public final class NoteBubbleServiceImp implements INoteBubbleService {
    public static volatile NoteBubbleServiceImp LIZ;

    public static NoteBubbleServiceImp LJFF() {
        if (LIZ == null) {
            synchronized (NoteBubbleServiceImp.class) {
                if (LIZ == null) {
                    LIZ = new NoteBubbleServiceImp();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.INoteBubbleService
    public final C1D2L LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1D2L c1d2l = new C1D2L(null);
        c1d2l.LIZ = "请输入";
        c1d2l.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060187);
        c1d2l.LIZJ = 80;
        return c1d2l;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.INoteBubbleService
    public final C1D2J LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1D2J c1d2j = new C1D2J(0);
        c1d2j.LIZ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 13, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        c1d2j.LIZIZ = C1501905na.LIZIZ(18);
        c1d2j.LIZJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        c1d2j.LIZLLL = C1501905na.LIZIZ(14);
        c1d2j.LJ = UserPublishActiveness.INVALID_VALUE;
        c1d2j.LJI = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary));
        return c1d2j;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.INoteBubbleService
    public final C1D2H LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1D2H c1d2h = new C1D2H(0);
        c1d2h.LIZ = C1501905na.LIZIZ(12);
        c1d2h.LIZIZ = C1501905na.LIZIZ(8);
        c1d2h.LIZJ = C1501905na.LIZIZ(8);
        c1d2h.LIZLLL = C1501905na.LIZIZ(6);
        c1d2h.LJ = C1501905na.LIZIZ(6);
        c1d2h.LJFF = C1501905na.LIZIZ(78);
        c1d2h.LJII = C1501905na.LIZIZ(62);
        c1d2h.LJIIIIZZ = true;
        c1d2h.LJIIJ = C1501905na.LIZIZ(44);
        c1d2h.LJIIJJI = C1501905na.LIZIZ(76);
        c1d2h.LJIILL = C1501905na.LIZIZ(6);
        c1d2h.LJIIL = C1501905na.LIZIZ(26);
        c1d2h.LJIILIIL = C1501905na.LIZIZ(16);
        c1d2h.LJI = UserPublishActiveness.INVALID_VALUE;
        c1d2h.LJIIZILJ = false;
        c1d2h.LJIJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0607fb);
        return c1d2h;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.08Ky] */
    @Override // com.ss.android.ugc.aweme.familiar.service.INoteBubbleService
    public final C1D2D LJ(final C1D2H bubbleConfig, final C1D2J textConfig, final Context context) {
        Intrinsics.checkNotNullParameter(bubbleConfig, "bubbleConfig");
        Intrinsics.checkNotNullParameter(textConfig, "textConfig");
        Intrinsics.checkNotNullParameter(context, "context");
        return new FrameLayout(context, bubbleConfig, textConfig) { // from class: X.08Ky
            public final C1D2R a;

            public final C1D2R getController() {
                C1D2R c1d2r = this.a;
                if (c1d2r != null) {
                    return c1d2r;
                }
                throw new IllegalStateException("controller is null");
            }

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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.notebubble.NoteBubbleTextView", "com_ss_android_ugc_aweme_familiar_notebubble_NoteBubbleTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, null, 0);
                Intrinsics.checkNotNullParameter(context, "context");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d270d, this, true);
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, new int[]{R.attr.__res_0x7f0408e3, R.attr.__res_0x7f040924, R.attr.__res_0x7f040925, R.attr.__res_0x7f040c5b, R.attr.__res_0x7f040c5c});
                Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
                TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes((AttributeSet) null, new int[]{R.attr.__res_0x7f0402db, R.attr.__res_0x7f0402dc, R.attr.__res_0x7f0402dd, R.attr.__res_0x7f0402de, R.attr.__res_0x7f0402df, R.attr.__res_0x7f0402e0, R.attr.__res_0x7f0402e1, R.attr.__res_0x7f0402e2, R.attr.__res_0x7f0402e4, R.attr.__res_0x7f0402e5, R.attr.__res_0x7f0402e6, R.attr.__res_0x7f0402e7, R.attr.__res_0x7f0402e8, R.attr.__res_0x7f0402ed, R.attr.__res_0x7f040946});
                Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes2, "obtainStyledAttributes(...)");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.wav);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1ti_res_0x7f0ab4d3);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.mol);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                this.a = new C1D2R(context, this, bubbleConfig, textConfig, typedArrayObtainStyledAttributes2, typedArrayObtainStyledAttributes, (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
                typedArrayObtainStyledAttributes.recycle();
                typedArrayObtainStyledAttributes2.recycle();
            }
        }.getController();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.INoteBubbleService
    public final C1D2N LIZLLL(C1D2H bubbleConfig, C1D2J textConfig, C1D2L inputConfig, Context context) {
        Intrinsics.checkNotNullParameter(bubbleConfig, "bubbleConfig");
        Intrinsics.checkNotNullParameter(textConfig, "textConfig");
        Intrinsics.checkNotNullParameter(inputConfig, "inputConfig");
        Intrinsics.checkNotNullParameter(context, "context");
        return new C1218930hiS(context, bubbleConfig, textConfig, inputConfig).getController();
    }
}
