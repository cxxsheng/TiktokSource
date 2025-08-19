package com.ss.android.ugc.aweme.familiar.ui;

import X.C0XNL;
import X.C20611015eD;
import X.C20611215eF;
import X.ViewOnTouchListenerC1362880lSd;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS54S0200000_42;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.familiar.widget.CornerExtensionsOperationsPopupWindow;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class CornerExtensionsView extends FrameLayout {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public boolean d;
    public Function1<? super C20611215eF, Unit> e;
    public Function1<? super List<C20611215eF>, Unit> f;
    public List<C20611215eF> g;
    public Function1<? super View, Unit> h;
    public Function0<Boolean> i;
    public C20611015eD j;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CornerExtensionsView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final C20611015eD getPopupWindowAnchorOffSet() {
        return this.j;
    }

    public final ImageView getDotView() {
        return (ImageView) this.b.getValue();
    }

    public final View getIconView() {
        ImageView imageViewM833getIconView = m833getIconView();
        Intrinsics.checkNotNullExpressionValue(imageViewM833getIconView, "<get-iconView>(...)");
        return imageViewM833getIconView;
    }

    public final CornerExtensionsOperationsPopupWindow getPopupWindow() {
        return (CornerExtensionsOperationsPopupWindow) this.c.getValue();
    }

    /* renamed from: getIconView, reason: collision with other method in class */
    public final ImageView m833getIconView() {
        return (ImageView) this.a.getValue();
    }

    public final void setExtensionsOperationsList(List<C20611215eF> list) {
        this.g = list;
    }

    public final void setClickEnableBlock(Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.i = function0;
    }

    public final void setExtensionsOperationsItemClickListener(Function1<? super C20611215eF, Unit> itemClickListener) {
        Intrinsics.checkNotNullParameter(itemClickListener, "itemClickListener");
        this.e = itemClickListener;
    }

    public final void setExtensionsOperationsWindowShowListener(Function1<? super List<C20611215eF>, Unit> itemShowListener) {
        Intrinsics.checkNotNullParameter(itemShowListener, "itemShowListener");
        this.f = itemShowListener;
    }

    public final void setMarginStart(int i) {
        getPopupWindow().LJIILJJIL = i;
    }

    public final void setNeedShadowMask(boolean z) {
        getPopupWindow().LJIIL = z;
    }

    public final void setOnExtensionsViewClickListener(Function1<? super View, Unit> l) {
        Intrinsics.checkNotNullParameter(l, "l");
        this.h = l;
    }

    public final void setPopupWindowAnchorOffSet(C20611015eD c20611015eD) {
        Intrinsics.checkNotNullParameter(c20611015eD, "<set-?>");
        this.j = c20611015eD;
    }

    public final void setDotVisible(boolean z) {
        ViewUtils.LJIILL(z, getDotView());
    }

    public final void setDrawableRes(Integer num) {
        if (num != null) {
            m833getIconView().setImageResource(num.intValue());
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.ui.CornerExtensionsView", "com_ss_android_ugc_aweme_familiar_ui_CornerExtensionsView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CornerExtensionsView(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.a = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS873S0100000_42(this, 191));
        this.b = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS873S0100000_42(this, BuildConfig.VERSION_CODE));
        this.c = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS873S0100000_42(this, 192));
        this.i = AFLambdaS340S0000000_42.get$arr$(108);
        this.j = new C20611015eD(0);
        FrameLayout.inflate(context, R.layout.__res_0x7f0d355b, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS40S0100000_2(this, 2004));
        setClipChildren(false);
        setAlpha(1.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(m833getIconView(), new ACListenerS54S0200000_42(this, context, 30));
        double d = 34;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new FrameLayout.LayoutParams(UnitUtils.dp2px(d), UnitUtils.dp2px(d)));
        new ViewOnTouchListenerC1362880lSd().LIZ(this, m833getIconView());
    }
}
