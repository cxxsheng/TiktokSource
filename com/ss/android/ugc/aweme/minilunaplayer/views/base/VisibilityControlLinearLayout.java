package com.ss.android.ugc.aweme.minilunaplayer.views.base;

import X.C0XNL;
import X.InterfaceC299790BiI;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class VisibilityControlLinearLayout extends LinearLayout implements InterfaceC299790BiI {
    public final CopyOnWriteArraySet<VisibilityControlScene> a;

    @Override // X.InterfaceC299790BiI
    public View getTargetView() {
        return this;
    }

    @Override // X.InterfaceC299790BiI
    public CopyOnWriteArraySet<VisibilityControlScene> getHideSceneSet() {
        return this.a;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min7.vie3.ba.VisibilityControlLinearLayout", "com_ss_android_ugc_aweme_minilunaplayer_views_base_VisibilityControlLinearLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VisibilityControlLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new CopyOnWriteArraySet<>();
    }

    @Override // X.InterfaceC299790BiI
    public final void LIZ(VisibilityControlScene scene, int i) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (i != 0) {
            if (i != 4 && i != 8) {
                return;
            }
            getHideSceneSet().add(scene);
            getTargetView();
            setVisibility(i);
            return;
        }
        getHideSceneSet().remove(scene);
        if (!getHideSceneSet().isEmpty()) {
            return;
        }
        getTargetView();
        setVisibility(0);
    }
}
