package com.ss.android.ugc.aweme.mate.matelist.list.ui;

import X.AbstractC19374510kG;
import X.C0XNL;
import X.C19368510jI;
import X.C19369010jN;
import X.C19373010k1;
import X.C19375010kL;
import X.InterfaceC19372810jz;
import X.InterfaceC19373110k2;
import X.InterfaceC19374710kI;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes33.dex */
public final class MateListItemLeftArea extends FrameLayout {
    public InterfaceC19374710kI<InterfaceC19373110k2, C19373010k1, InterfaceC19372810jz> a;
    public final Lazy b;

    private final FrameLayout getFlAvatar() {
        return (FrameLayout) this.b.getValue();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mat1.mat32.lis.ui.MateListItemLeftArea", "com_ss_android_ugc_aweme_mate_matelist_list_ui_MateListItemLeftArea_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(C19375010kL config) {
        Intrinsics.checkNotNullParameter(config, "config");
        C19368510jI c19368510jI = config.LIZIZ;
        if (c19368510jI != null) {
            AbstractC19374510kG abstractC19374510kG = (AbstractC19374510kG) C19369010jN.LIZLLL(c19368510jI, AFLambdaS396S0000000_38.get$arr$(276));
            InterfaceC19372810jz interfaceC19372810jz = (InterfaceC19372810jz) abstractC19374510kG.view();
            AvatarImageWithVerify avatarImageWithVerify = interfaceC19372810jz.getAvatarImageWithVerify();
            if (avatarImageWithVerify != null) {
                float f = 56;
                ViewExtensionFunctionsKt.updateLayoutSize(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), avatarImageWithVerify);
            }
            DuxImageView activeImageView = interfaceC19372810jz.getActiveImageView();
            if (activeImageView != null) {
                float f2 = 20;
                ViewExtensionFunctionsKt.updateLayoutSize(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), activeImageView);
                float f3 = 3;
                activeImageView.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            FrameLayout flAvatar = getFlAvatar();
            if (flAvatar != null) {
                ViewGroup.LayoutParams layoutParams = flAvatar.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = -2;
                    layoutParams.height = -2;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(flAvatar, layoutParams);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
            }
            FrameLayout flAvatar2 = getFlAvatar();
            if (flAvatar2 != null) {
                float f4 = 64;
                flAvatar2.addView(interfaceC19372810jz.asView(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            this.a = abstractC19374510kG;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateListItemLeftArea(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 433));
        View.inflate(context, R.layout.__res_0x7f0d1334, this);
    }
}
