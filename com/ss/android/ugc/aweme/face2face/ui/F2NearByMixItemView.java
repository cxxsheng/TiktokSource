package com.ss.android.ugc.aweme.face2face.ui;

import X.C0XNL;
import X.C1352050lBA;
import X.C1361090lPk;
import X.C1361110lPm;
import X.C1361220lPx;
import X.InterfaceC1361150lPq;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.widget.RoundCornerFrameLayout;
import defpackage.v2;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class F2NearByMixItemView extends RoundCornerFrameLayout {
    public final Lazy c;
    public final C1361110lPm d;
    public final Map<Integer, InterfaceC1361150lPq> e;

    public final C1352050lBA getMobViewModel() {
        return (C1352050lBA) this.c.getValue();
    }

    @Override // com.ss.android.ugc.aweme.widget.RoundCornerFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fac1.ui.F2NearByMixItemView", "com_ss_android_ugc_aweme_face2face_ui_F2NearByMixItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F2NearByMixItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(context, 264));
        View f2fNearbyUserItemView = new F2fNearbyUserItemView(context);
        View c1361220lPx = new C1361220lPx(context);
        View f2fGroupCreateItemView = new F2fGroupCreateItemView(context);
        C1361110lPm c1361110lPm = new C1361110lPm(context);
        this.d = c1361110lPm;
        View c1361090lPk = new C1361090lPk(context);
        this.e = MapsKt__MapsKt.mapOf(TuplesKt.to(0, f2fNearbyUserItemView), TuplesKt.to(1, c1361220lPx), TuplesKt.to(-2, f2fGroupCreateItemView), TuplesKt.to(-10, c1361110lPm), TuplesKt.to(-1, c1361090lPk));
        addView(f2fNearbyUserItemView);
        addView(c1361220lPx);
        ViewExtensionFunctionsKt.onDebounceClick(500L, f2fGroupCreateItemView, new ALambdaS502S0200000_29(context, this, 30));
        addView(f2fGroupCreateItemView);
        addView(c1361110lPm, ViewExtensionFunctionsKt.matchWrapLayoutParams());
        ViewExtensionFunctionsKt.onDebounceClick(500L, c1361110lPm, new ALambdaS913S0100000_29(context, 303));
        addView(c1361090lPk);
    }
}
