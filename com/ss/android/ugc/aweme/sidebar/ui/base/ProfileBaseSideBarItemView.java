package com.ss.android.ugc.aweme.sidebar.ui.base;

import X.C0XNL;
import X.C829500WZd;
import X.C849860XFl;
import X.InterfaceC565180LzN;
import X.InterfaceC829820Wa9;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public abstract class ProfileBaseSideBarItemView extends ConstraintLayout implements InterfaceC565180LzN {
    public final C849860XFl a;
    public C829500WZd b;
    public boolean c;
    public boolean d;
    public final Lazy e;
    public final Lazy f;

    public abstract void D1();

    @Override // X.InterfaceC565180LzN
    public final void onClose() {
    }

    public final C849860XFl getSContext() {
        return this.a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b = null;
    }

    private final ImageDisplayListener getImgDisplayListener() {
        return (ImageDisplayListener) this.f.getValue();
    }

    public final InterfaceC829820Wa9 getSideBarAbility() {
        return (InterfaceC829820Wa9) this.e.getValue();
    }

    @Override // X.InterfaceC565180LzN
    public final void onOpen() {
        C829500WZd c829500WZd;
        if (this.c && (c829500WZd = this.b) != null) {
            E1(c829500WZd);
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.ui.ba.ProfileBaseSideBarItemView", "com_ss_android_ugc_aweme_sidebar_ui_base_ProfileBaseSideBarItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void E1(C829500WZd imgLoadConfig) {
        Intrinsics.checkNotNullParameter(imgLoadConfig, "imgLoadConfig");
        this.c = false;
        this.b = imgLoadConfig;
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(imgLoadConfig.LIZIZ);
        lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
        String businessId = imgLoadConfig.LIZ;
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProfileSideBar_");
        sb.append(businessId);
        sb.append('_');
        sb.append("ProfileBaseSideBarItemView");
        lightenImageRequestBuilderLoad.callerId(StringBuilderCache.release(sb));
        lightenImageRequestBuilderLoad.into(imgLoadConfig.LIZJ);
        lightenImageRequestBuilderLoad.placeholder(imgLoadConfig.LIZLLL);
        lightenImageRequestBuilderLoad.display(getImgDisplayListener());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileBaseSideBarItemView(C849860XFl sContext, Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = sContext;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 797));
        this.f = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS851S0100000_20(this, 796));
        D1();
    }
}
