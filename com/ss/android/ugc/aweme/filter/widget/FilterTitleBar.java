package com.ss.android.ugc.aweme.filter.widget;

import X.C0XNL;
import X.InterfaceC1654306Ta;
import Y.ACListenerS41S0100000_3;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class FilterTitleBar extends ConstraintLayout {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public InterfaceC1654306Ta j;

    private final ViewGroup getMAdjustmentGroup() {
        return (ViewGroup) this.i.getValue();
    }

    private final View getMAdjustmentLine() {
        return (View) this.g.getValue();
    }

    private final TextView getMAdjustmentNewTag() {
        return (TextView) this.e.getValue();
    }

    private final TextView getMAdjustmentText() {
        return (TextView) this.d.getValue();
    }

    private final ImageView getMCancelButton() {
        return (ImageView) this.a.getValue();
    }

    private final ImageView getMConfirmButton() {
        return (ImageView) this.b.getValue();
    }

    private final ViewGroup getMFilterGroup() {
        return (ViewGroup) this.h.getValue();
    }

    private final View getMFilterLine() {
        return (View) this.f.getValue();
    }

    private final TextView getMFilterText() {
        return (TextView) this.c.getValue();
    }

    public final void setOnTitleBarClickListener(InterfaceC1654306Ta listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.j = listener;
    }

    public final void setAdjustmentGroupVisible(boolean z) {
        int i;
        ViewGroup mAdjustmentGroup = getMAdjustmentGroup();
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        mAdjustmentGroup.setVisibility(i);
    }

    public final void setAdjustmentNewTagVisible(boolean z) {
        int i;
        TextView mAdjustmentNewTag = getMAdjustmentNewTag();
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        mAdjustmentNewTag.setVisibility(i);
    }

    public final void setCancelButtonVisible(boolean z) {
        int i;
        ImageView mCancelButton = getMCancelButton();
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        mCancelButton.setVisibility(i);
    }

    public final void setConfirmButtonVisible(boolean z) {
        int i;
        ImageView mConfirmButton = getMConfirmButton();
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        mConfirmButton.setVisibility(i);
    }

    public final void setFilterGroupVisible(boolean z) {
        int i;
        ViewGroup mFilterGroup = getMFilterGroup();
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        mFilterGroup.setVisibility(i);
    }

    public final void setAdjustmentTabSelected(boolean z) {
        float f;
        int i;
        ViewGroup mAdjustmentGroup = getMAdjustmentGroup();
        if (z) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        mAdjustmentGroup.setAlpha(f);
        View mAdjustmentLine = getMAdjustmentLine();
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        mAdjustmentLine.setVisibility(i);
    }

    public final void setFilterTabSelected(boolean z) {
        float f;
        int i;
        ViewGroup mFilterGroup = getMFilterGroup();
        if (z) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        mFilterGroup.setAlpha(f);
        View mFilterLine = getMFilterLine();
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        mFilterLine.setVisibility(i);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fi.w.FilterTitleBar", "com_ss_android_ugc_aweme_filter_widget_FilterTitleBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FilterTitleBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilterTitleBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 520));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 521));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 524));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 519));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 518));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 523));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 517));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 522));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 516));
        ViewGroup.inflate(context, R.layout.__res_0x7f0d1f8a, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getMCancelButton(), new ACListenerS41S0100000_3(this, 332));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getMConfirmButton(), new ACListenerS41S0100000_3(this, 333));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getMFilterGroup(), new ACListenerS41S0100000_3(this, 334));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getMAdjustmentGroup(), new ACListenerS41S0100000_3(this, 335));
    }
}
