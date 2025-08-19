package com.ss.android.ugc.aweme.sidebar.templateui;

import X.AbstractC829770Wa4;
import X.C0WY7;
import X.C0XNL;
import X.C829680WZv;
import X.C829780Wa5;
import X.C849860XFl;
import X.InterfaceC565180LzN;
import X.InterfaceC829760Wa3;
import X.InterfaceC829820Wa9;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public abstract class BaseSideBarItemView extends ConstraintLayout implements InterfaceC565180LzN {
    public final C849860XFl a;
    public SideBarRouteManager b;
    public C829680WZv c;
    public boolean d;
    public AbstractC829770Wa4 e;
    public final Lazy f;
    public final Lazy g;

    public abstract void D1();

    @Override // X.InterfaceC565180LzN
    public final void onClose() {
    }

    public final void setExposureCallback(InterfaceC829760Wa3 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    public final void setMinEffectiveMills(int i) {
    }

    public final void setMinEffectivePercentage(float f) {
    }

    public final AbstractC829770Wa4 getCurrentTipsType() {
        return this.e;
    }

    public final C849860XFl getSContext() {
        return this.a;
    }

    private final ImageDisplayListener getImgDisplayListener() {
        return (ImageDisplayListener) this.g.getValue();
    }

    public final InterfaceC829820Wa9 getSideBarAbility() {
        return (InterfaceC829820Wa9) this.f.getValue();
    }

    @Override // X.InterfaceC565180LzN
    public final void onOpen() {
        C829680WZv c829680WZv;
        if (this.d && (c829680WZv = this.c) != null) {
            E1(c829680WZv);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c = null;
        InterfaceC829820Wa9 sideBarAbility = getSideBarAbility();
        if (sideBarAbility != null) {
            sideBarAbility.LJJJJZ(this);
        }
        SideBarRouteManager sideBarRouteManager = this.b;
        if (sideBarRouteManager != null) {
            Disposable disposable = sideBarRouteManager.LIZLLL;
            if (disposable != null) {
                disposable.dispose();
            }
            sideBarRouteManager.LIZLLL = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        InterfaceC829820Wa9 sideBarAbility = getSideBarAbility();
        if (sideBarAbility != null) {
            sideBarAbility.LJLJJLL(this);
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.b = new SideBarRouteManager(context, this.a.LIZJ);
    }

    @Override // android.view.View
    public final void onVisibilityAggregated(boolean z) {
        super.onVisibilityAggregated(z);
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }

    public final void setCurrentTipsType(AbstractC829770Wa4 abstractC829770Wa4) {
        Intrinsics.checkNotNullParameter(abstractC829770Wa4, "<set-?>");
        this.e = abstractC829770Wa4;
    }

    public final void E1(C829680WZv imgLoadConfig) {
        Intrinsics.checkNotNullParameter(imgLoadConfig, "imgLoadConfig");
        this.d = false;
        this.c = imgLoadConfig;
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(imgLoadConfig.LIZIZ);
        lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
        C0WY7.LIZ(lightenImageRequestBuilderLoad, "BaseSideBarItemView", imgLoadConfig.LIZ);
        lightenImageRequestBuilderLoad.into(imgLoadConfig.LIZJ);
        lightenImageRequestBuilderLoad.placeholder(imgLoadConfig.LIZLLL);
        lightenImageRequestBuilderLoad.display(getImgDisplayListener());
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.tem2.BaseSideBarItemView", "com_ss_android_ugc_aweme_sidebar_templateui_BaseSideBarItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void H1(String schema, Activity activity, Bundle params, List<String> list) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        SideBarRouteManager sideBarRouteManager = this.b;
        if (sideBarRouteManager != null) {
            sideBarRouteManager.LIZIZ(schema, (FragmentActivity) activity, params);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseSideBarItemView(C849860XFl sContext, Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = sContext;
        this.e = C829780Wa5.LIZ;
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(655));
        this.g = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS851S0100000_20(this, 791));
        D1();
    }
}
