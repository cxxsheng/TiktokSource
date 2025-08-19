package com.tt.miniapp.component.nativeview.textarea;

import X.C0XNL;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ConfirmBarLayout extends FrameLayout {
    public static final Companion Companion = new Companion();
    public View.OnClickListener confirmListener;

    public static final class Companion {
    }

    public boolean com_tt_miniapp_component_nativeview_textarea_ConfirmBarLayout__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_component_nativeview_textarea_ConfirmBarLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final View.OnClickListener getConfirmListener() {
        return this.confirmListener;
    }

    private final TextView initConfirmButton() {
        TextView textView = new TextView(getContext());
        textView.setText("完成");
        textView.setTextColor(-16726431);
        textView.setGravity(16);
        textView.setTextSize(18.0f);
        textView.setPadding((int) UIUtils.dip2Px(textView.getContext(), 12.0f), 0, (int) UIUtils.dip2Px(textView.getContext(), 12.0f), 0);
        return textView;
    }

    public final void setConfirmListener(View.OnClickListener onClickListener) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, onClickListener);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConfirmBarLayout(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        setClickable(true);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) UIUtils.dip2Px(context, 48.0f));
        layoutParams.gravity = 80;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
        setBackgroundColor(-12698050);
        TextView textViewInitConfirmButton = initConfirmButton();
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -1);
        layoutParams2.gravity = 8388613;
        addView(textViewInitConfirmButton, layoutParams2);
    }

    public static boolean com_tt_miniapp_component_nativeview_textarea_ConfirmBarLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(ConfirmBarLayout confirmBarLayout, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(confirmBarLayout.com_tt_miniapp_component_nativeview_textarea_ConfirmBarLayout__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, confirmBarLayout);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.textarea.ConfirmBarLayout", "com_tt_miniapp_component_nativeview_textarea_ConfirmBarLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
