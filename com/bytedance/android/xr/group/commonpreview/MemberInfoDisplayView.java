package com.bytedance.android.xr.group.commonpreview;

import X.C0XNL;
import X.C1821510xOM;
import X.C1822230xPW;
import X.C1822560xQ3;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.xr.business.floatwindow.MovedFrameLayout;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.impl.env.XrEnvImpl;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.xrsdk_api.base.env.IXrEnvApi;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public abstract class MemberInfoDisplayView extends MovedFrameLayout {
    public C1821510xOM p;
    public String q;
    public final Lazy r;

    public abstract void LJ();

    public void LJII() {
    }

    public abstract ViewGroup getAvatarContainerView();

    public abstract ViewGroup getDisplayContainerView();

    public abstract ViewGroup getTextureContainerView();

    public abstract int getUserAvatarSize();

    public void setTextureViewSize(boolean z) {
    }

    public final String getAvatarUrl() {
        return this.q;
    }

    public final C1821510xOM getCurrentModel() {
        return this.p;
    }

    static {
        new Object() { // from class: X.0xKf
        };
    }

    public final IXrEnvApi getXrEnvApi() {
        return (IXrEnvApi) this.r.getValue();
    }

    public final void LJFF() {
        C1822230xPW.LIZ(1.0f, this);
        C1822230xPW.LIZIZ(1.0f, this);
        setTranslationY(0.0f);
        setTranslationX(0.0f);
        setClickable(false);
    }

    public final void setAvatarUrl(String str) {
        this.q = str;
    }

    public final void setCurrentModel(C1821510xOM c1821510xOM) {
        this.p = c1821510xOM;
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        super.setScaleX(f);
        LJ();
    }

    @Override // com.bytedance.android.xr.business.floatwindow.MovedFrameLayout, android.view.View
    public void setScaleY(float f) {
        super.setScaleY(f);
        LJ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemberInfoDisplayView(Context context) {
        super(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.r = LazyKt__LazyJVMKt.lazy((MemberInfoDisplayView$xrEnvApi$2) new Function0<XrEnvImpl>() { // from class: com.bytedance.android.xr.group.commonpreview.MemberInfoDisplayView$xrEnvApi$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ XrEnvImpl invoke() {
                return XrEnvImpl.LIZ;
            }
        });
    }

    @Override // com.bytedance.android.xr.business.floatwindow.MovedFrameLayout, com.bytedance.android.xr.business.floatwindow.RoundKornerFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.x.gr.com26.MemberInfoDisplayView", "com_bytedance_android_xr_group_commonpreview_MemberInfoDisplayView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public boolean LJI(C1821510xOM multiCallerModel) {
        C1821510xOM c1821510xOM;
        Intrinsics.checkNotNullParameter(multiCallerModel, "multiCallerModel");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setModel, multiCallerModel = ");
        sb.append(multiCallerModel);
        String strRelease = StringBuilderCache.release(sb);
        View childAt = null;
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] MemberInfoDisplayView", strRelease, 1);
        if (Intrinsics.areEqual(this.p, multiCallerModel)) {
            ViewGroup displayContainerView = getDisplayContainerView();
            if (displayContainerView != null) {
                childAt = displayContainerView.getChildAt(0);
            }
            if (Intrinsics.areEqual(childAt, multiCallerModel.LIZJ) && ((c1821510xOM = this.p) == null || c1821510xOM.LIZ != XrUserManager.LIZJ())) {
                return false;
            }
        }
        this.p = multiCallerModel;
        return true;
    }
}
