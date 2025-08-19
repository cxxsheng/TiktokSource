package com.ss.android.ugc.aweme.homepage.commonsubscribe.ui.view;

import X.C0FUK;
import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.duxswitch.DuxSwitch;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class CommonSubscribeSwitchItemView extends ConstraintLayout {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;

    private final DuxTextView getSubTitleView() {
        return (DuxTextView) this.b.getValue();
    }

    private final DuxSwitch getSwitchView() {
        return (DuxSwitch) this.c.getValue();
    }

    private final DuxTextView getTitleView() {
        return (DuxTextView) this.a.getValue();
    }

    public final boolean D1() {
        DuxSwitch switchView = getSwitchView();
        if (switchView != null) {
            return switchView.isChecked();
        }
        return false;
    }

    public final void setSubTitle(int i) {
        DuxTextView subTitleView = getSubTitleView();
        if (subTitleView != null) {
            subTitleView.setText(i);
        }
    }

    public final void setSubTitleVisibility(int i) {
        DuxTextView subTitleView = getSubTitleView();
        if (subTitleView != null) {
            subTitleView.setVisibility(i);
        }
    }

    public final void setSwitchChecked(boolean z) {
        DuxSwitch switchView = getSwitchView();
        if (switchView != null) {
            switchView.setChecked(z);
        }
    }

    public final void setSwitchClickable(boolean z) {
        DuxSwitch switchView = getSwitchView();
        if (switchView != null) {
            switchView.setClickable(z);
        }
    }

    public final void setSwitchEnabled(boolean z) {
        DuxSwitch switchView = getSwitchView();
        if (switchView != null) {
            switchView.setEnabled(z);
        }
    }

    public final void setSwitchOnClickListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        DuxSwitch switchView = getSwitchView();
        if (switchView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(switchView, listener);
        }
    }

    public final void setTitle(String str) {
        DuxTextView titleView = getTitleView();
        if (titleView != null) {
            titleView.setText(str);
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.com60.ui.v.CommonSubscribeSwitchItemView", "com_ss_android_ugc_aweme_homepage_commonsubscribe_ui_view_CommonSubscribeSwitchItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonSubscribeSwitchItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = IMExtKt.LJIIIZ(new ALambdaS839S0100000_8(this, BalanceExecutionNormalLow.ID));
        this.b = IMExtKt.LJIIIZ(new ALambdaS839S0100000_8(this, 158));
        this.c = IMExtKt.LJIIIZ(new ALambdaS839S0100000_8(this, 159));
        ViewGroup.inflate(context, R.layout.__res_0x7f0d1549, this);
        setBackgroundResource(R.drawable.__res_0x7f08241c);
        float f = C0FUK.LIZ;
        int i = C0FUK.LIZLLL;
        setPadding(i, i, i, i);
    }
}
