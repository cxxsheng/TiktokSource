package com.ss.android.ugc.aweme.shortvideo.ui.common.floatmanager;

import X.C046S;
import X.C046T;
import X.C0XNL;
import X.InterfaceC2347761GoV;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.ui.common.floatmanager.child.StableFloatChild;
import com.ss.android.ugc.aweme.shortvideo.ui.common.floatmanager.floatgroup.StableFloatFloatGroup;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class FloatManager extends FrameLayout {
    public static final /* synthetic */ int c = 0;
    public C046S a;
    public C046T b;

    public final int getClippedHeight() {
        return (getHeight() - getPaddingTop()) - getPaddingBottom();
    }

    public final int getClippedWidth() {
        return (getWidth() - getPaddingLeft()) - getPaddingRight();
    }

    public final void LIZIZ(StableFloatChild stableFloatChild) {
        Intrinsics.checkNotNullParameter(stableFloatChild, "stableFloatChild");
        C046S c046s = this.a;
        if (c046s == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stableFloatContainer");
            c046s = null;
        }
        c046s.getClass();
        stableFloatChild.getClass();
        if (Intrinsics.areEqual(stableFloatChild.a, c046s)) {
            stableFloatChild.a = null;
            StableFloatFloatGroup stableFloatFloatGroupRemove = c046s.a.remove(stableFloatChild);
            if (stableFloatFloatGroupRemove != null) {
                stableFloatFloatGroupRemove.LIZJ();
            }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.com.floatmanager.FloatManager", "com_ss_android_ugc_aweme_shortvideo_ui_common_floatmanager_FloatManager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatManager(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        C046S c046s = new C046S(context2);
        this.a = c046s;
        addView(c046s, new FrameLayout.LayoutParams(-1, -1));
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        C046T c046t = new C046T(context3);
        this.b = c046t;
        addView(c046t, new FrameLayout.LayoutParams(-1, -1));
    }

    public final void LIZ(StableFloatChild stableFloatChild, InterfaceC2347761GoV interfaceC2347761GoV) {
        Intrinsics.checkNotNullParameter(stableFloatChild, "stableFloatChild");
        C046S c046s = this.a;
        if (c046s == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stableFloatContainer");
            c046s = null;
        }
        c046s.getClass();
        stableFloatChild.getClass();
        if (stableFloatChild.a == null) {
            stableFloatChild.a = c046s;
            c046s.a.put(stableFloatChild, new StableFloatFloatGroup(stableFloatChild, c046s, interfaceC2347761GoV));
        }
    }
}
