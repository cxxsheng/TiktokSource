package com.tt.miniapp.titlemenu.view;

import X.C0E4J;
import X.C0XNL;
import X.C1254720ieB;
import X.C1261570ipE;
import X.ViewOnClickListenerC303160Bnj;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.event.EcoCoreEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.douyin.IUITrackerService;
import com.bytedance.timon.douyin.service.UITrackerServiceImpl;
import com.bytedance.timon.douyin.uitracker.model.OnClickListenerDelegate;
import com.ss.android.ugc.aweme.lancet.AdViewOnClickDelegate;
import com.ss.android.ugc.aweme.lancet.ViewClickLancet;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;

/* loaded from: classes4.dex */
public class IMenuItemView extends LinearLayout {
    public boolean isReportHostCustomClickEvent;
    public int mIconHeight;
    public ImageView mIconImageView;
    public int mIconWidth;
    public int mItemHeight;
    public int mItemWidth;
    public int mLabelHeight;
    public TextView mLabelTextView;
    public int mLabelWidth;

    public boolean com_tt_miniapp_titlemenu_view_IMenuItemView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_titlemenu_view_IMenuItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public int getIconWidth() {
        return this.mIconWidth;
    }

    public int getItemHeight() {
        return this.mItemHeight;
    }

    public int getItemWidth() {
        return this.mItemWidth;
    }

    @Override // android.view.View
    public boolean performClick() {
        if (this.isReportHostCustomClickEvent) {
            reportHostCustomClickEvent();
        }
        return super.performClick();
    }

    private void reportHostCustomClickEvent() {
        EcoCoreEvent.Builder builder = EcoCoreEvent.builder("mp_host_custom_click", null, null, null);
        builder.kv("params_title", this.mLabelTextView.getText());
        builder.flush();
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        INVOKESPECIAL_com_tt_miniapp_titlemenu_view_IMenuItemView_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener(this, onClickListener);
    }

    public void setReportHostCustomClickEvent(boolean z) {
        this.isReportHostCustomClickEvent = z;
    }

    public IMenuItemView(Context context) {
        super(context);
        this.isReportHostCustomClickEvent = true;
    }

    public void setIcon(Drawable drawable) {
        this.mIconImageView.setImageDrawable(drawable);
    }

    public void setLabel(String str) {
        this.mLabelTextView.setText(str);
    }

    public void setLabelColor(int i) {
        this.mLabelTextView.setTextColor(i);
    }

    public static void INVOKESPECIAL_com_tt_miniapp_titlemenu_view_IMenuItemView_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LinearLayout linearLayout, View.OnClickListener onClickListener) {
        if (onClickListener != null && C1254720ieB.LIZIZ) {
            onClickListener = new ViewOnClickListenerC303160Bnj(onClickListener);
        }
        super.setOnClickListener(onClickListener);
    }

    public static void INVOKESPECIAL_com_tt_miniapp_titlemenu_view_IMenuItemView_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener(LinearLayout linearLayout, View.OnClickListener onClickListener) {
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && LocalTest.get().isAdSnapShotInited()) {
            onClickListener = new AdViewOnClickDelegate(onClickListener);
        }
        INVOKESPECIAL_com_tt_miniapp_titlemenu_view_IMenuItemView_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, onClickListener);
    }

    public static void INVOKESPECIAL_com_tt_miniapp_titlemenu_view_IMenuItemView_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener(LinearLayout linearLayout, View.OnClickListener onClickListener) {
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && C1261570ipE.LIZIZ()) {
            onClickListener = new C0E4J(linearLayout, onClickListener);
        }
        INVOKESPECIAL_com_tt_miniapp_titlemenu_view_IMenuItemView_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener(linearLayout, onClickListener);
    }

    public static void INVOKESPECIAL_com_tt_miniapp_titlemenu_view_IMenuItemView_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener(LinearLayout linearLayout, View.OnClickListener onClickListener) {
        IUITrackerService iUITrackerServiceLIZ = UITrackerServiceImpl.LIZ();
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && (iUITrackerServiceLIZ.enableClickHook() || ViewClickLancet.isUserMonkeyFunc(iUITrackerServiceLIZ))) {
            onClickListener = new OnClickListenerDelegate(linearLayout, onClickListener);
        }
        INVOKESPECIAL_com_tt_miniapp_titlemenu_view_IMenuItemView_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener(linearLayout, onClickListener);
    }

    public static boolean com_tt_miniapp_titlemenu_view_IMenuItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(IMenuItemView iMenuItemView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(iMenuItemView.com_tt_miniapp_titlemenu_view_IMenuItemView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, iMenuItemView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.tit2.v.IMenuItemView", "com_tt_miniapp_titlemenu_view_IMenuItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
