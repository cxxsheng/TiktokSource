package com.tt.miniapp.video.plugin.feature.cast;

import X.C0XNL;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.bdpbase.util.DensityUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapphost.util.UIUtils;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class CenterCastStatusLayout extends LinearLayout implements View.OnClickListener {
    public int mCastConnectState;
    public boolean mIsFullScreen;
    public IOnCastStatusBtnClick mOnCastStatusBtnClick;
    public final Button vBtnExitCastLeft;
    public final Button vBtnReConnectRight;
    public final Button vBtnSingleExitCasting;
    public final ViewGroup vExitBtnContainer;
    public final ViewGroup vExitOrReConnectBtnContainer;
    public final ImageView vIvConnectStatusIcon;
    public final TextView vTvConnectStatusText;
    public final TextView vTvDeviceName;

    public boolean com_tt_miniapp_video_plugin_feature_cast_CenterCastStatusLayout__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_tt_miniapp_video_plugin_feature_cast_CenterCastStatusLayout_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_video_plugin_feature_cast_CenterCastStatusLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    private final void initSettingInMerge() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new LinearLayout.LayoutParams(-2, -2));
        setOrientation(1);
        setGravity(17);
    }

    private final void uiUpdateConnectStateInner() {
        int i = this.mCastConnectState;
        if (i != 10000) {
            if (i != 10003) {
                if (i == 10005) {
                    UIUtils.setViewVisibility(this.vIvConnectStatusIcon, 0);
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setShape(0);
                    gradientDrawable.setCornerRadius(DensityUtil.dip2px(getContext(), 60.0f));
                    gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FACE15"));
                    this.vIvConnectStatusIcon.setImageDrawable(gradientDrawable);
                    this.vTvConnectStatusText.setText(getContext().getString(R.string.__res_0x7f11595f));
                    UIUtils.setViewVisibility(this.vBtnSingleExitCasting, 0);
                    UIUtils.setViewVisibility(this.vExitOrReConnectBtnContainer, 8);
                    return;
                }
                return;
            }
            UIUtils.setViewVisibility(this.vIvConnectStatusIcon, 8);
            this.vTvConnectStatusText.setText(getContext().getString(R.string.__res_0x7f115960));
            UIUtils.setViewVisibility(this.vBtnSingleExitCasting, 0);
            UIUtils.setViewVisibility(this.vExitOrReConnectBtnContainer, 8);
            return;
        }
        UIUtils.setViewVisibility(this.vIvConnectStatusIcon, 0);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        gradientDrawable2.setCornerRadius(DensityUtil.dip2px(getContext(), 60.0f));
        gradientDrawable2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#959595"));
        this.vIvConnectStatusIcon.setImageDrawable(gradientDrawable2);
        this.vTvConnectStatusText.setText(getContext().getString(R.string.__res_0x7f11596b));
        UIUtils.setViewVisibility(this.vTvDeviceName, 4);
        UIUtils.setViewVisibility(this.vBtnSingleExitCasting, 8);
        UIUtils.setViewVisibility(this.vExitOrReConnectBtnContainer, 0);
    }

    public final void setOnCastStatusBtnClickListener(IOnCastStatusBtnClick iOnCastStatusBtnClick) {
        this.mOnCastStatusBtnClick = iOnCastStatusBtnClick;
    }

    public final void uiSetCastDeviceName(String str) {
        if (str != null && str.length() != 0) {
            this.vTvDeviceName.setText(str);
        }
    }

    public final void uiSetCastConnectState(Integer num) {
        if (num != null) {
            num.intValue();
            if (this.mCastConnectState != num.intValue()) {
                this.mCastConnectState = num.intValue();
                uiUpdateConnectStateInner();
            }
        }
    }

    public void com_tt_miniapp_video_plugin_feature_cast_CenterCastStatusLayout__onClick$___twin___(View view) {
        IOnCastStatusBtnClick iOnCastStatusBtnClick;
        if (view == null) {
            return;
        }
        int id = view.getId();
        if (id != R.id._335_res_0x7f0ac31a && id != R.id._333_res_0x7f0ac318) {
            if (id == R.id._334_res_0x7f0ac319 && (iOnCastStatusBtnClick = this.mOnCastStatusBtnClick) != null) {
                iOnCastStatusBtnClick.onReConnectClick();
                return;
            }
            return;
        }
        IOnCastStatusBtnClick iOnCastStatusBtnClick2 = this.mOnCastStatusBtnClick;
        if (iOnCastStatusBtnClick2 == null) {
            return;
        }
        iOnCastStatusBtnClick2.onExitClick();
    }

    public final void uiUpdateWhenFullScreen(Boolean bool) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        float f;
        if (bool != null) {
            bool.booleanValue();
            if (!Intrinsics.areEqual(Boolean.valueOf(this.mIsFullScreen), bool)) {
                this.mIsFullScreen = bool.booleanValue();
                ViewGroup.LayoutParams layoutParams = this.vExitBtnContainer.getLayoutParams();
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    Context context = getContext();
                    if (this.mIsFullScreen) {
                        f = 32.0f;
                    } else {
                        f = 16.0f;
                    }
                    marginLayoutParams.topMargin = DensityUtil.dip2px(context, f);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CenterCastStatusLayout(Context context) throws Throwable {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mCastConnectState = 10003;
        initSettingInMerge();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d24c7, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._34p_res_0x7f0ac332);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(R.id.vIvConnectStatusIcon)");
        this.vIvConnectStatusIcon = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._341_res_0x7f0ac33e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(R.id.vTvConnectStatusText)");
        this.vTvConnectStatusText = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._342_res_0x7f0ac33f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(R.id.vTvDeviceName)");
        this.vTvDeviceName = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._335_res_0x7f0ac31a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(R.id.vBtnSingleExitCasting)");
        Button button = (Button) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.vBtnSingleExitCasting = button;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._34j_res_0x7f0ac32c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(R.id.vExitOrReConnectBtnContainer)");
        this.vExitOrReConnectBtnContainer = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._333_res_0x7f0ac318);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(R.id.vBtnExitCastLeft)");
        Button button2 = (Button) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.vBtnExitCastLeft = button2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._334_res_0x7f0ac319);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(R.id.vBtnReConnectRight)");
        Button button3 = (Button) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        this.vBtnReConnectRight = button3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._34i_res_0x7f0ac32b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(R.id.vExitBtnContainer)");
        this.vExitBtnContainer = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button2, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button3, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, this);
        uiUpdateConnectStateInner();
    }

    public static void com_tt_miniapp_video_plugin_feature_cast_CenterCastStatusLayout_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(CenterCastStatusLayout centerCastStatusLayout, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_tt_miniapp_video_plugin_feature_cast_CenterCastStatusLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(centerCastStatusLayout, view);
        } else {
            OperateMonitor.onClick(view, centerCastStatusLayout.getClass().getName());
            com_tt_miniapp_video_plugin_feature_cast_CenterCastStatusLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(centerCastStatusLayout, view);
        }
    }

    public static boolean com_tt_miniapp_video_plugin_feature_cast_CenterCastStatusLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(CenterCastStatusLayout centerCastStatusLayout, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(centerCastStatusLayout.com_tt_miniapp_video_plugin_feature_cast_CenterCastStatusLayout__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, centerCastStatusLayout);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.vi.plu.fea.cas.CenterCastStatusLayout", "com_tt_miniapp_video_plugin_feature_cast_CenterCastStatusLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static void com_tt_miniapp_video_plugin_feature_cast_CenterCastStatusLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(CenterCastStatusLayout centerCastStatusLayout, View view) {
        String simpleName;
        centerCastStatusLayout.com_tt_miniapp_video_plugin_feature_cast_CenterCastStatusLayout__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(centerCastStatusLayout.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.vi.plu.fea.cas.CenterCastStatusLayout", "com_tt_miniapp_video_plugin_feature_cast_CenterCastStatusLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CenterCastStatusLayout(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mCastConnectState = 10003;
        initSettingInMerge();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d24c7, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._34p_res_0x7f0ac332);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(R.id.vIvConnectStatusIcon)");
        this.vIvConnectStatusIcon = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._341_res_0x7f0ac33e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(R.id.vTvConnectStatusText)");
        this.vTvConnectStatusText = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._342_res_0x7f0ac33f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(R.id.vTvDeviceName)");
        this.vTvDeviceName = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._335_res_0x7f0ac31a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(R.id.vBtnSingleExitCasting)");
        Button button = (Button) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.vBtnSingleExitCasting = button;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._34j_res_0x7f0ac32c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(R.id.vExitOrReConnectBtnContainer)");
        this.vExitOrReConnectBtnContainer = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._333_res_0x7f0ac318);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(R.id.vBtnExitCastLeft)");
        Button button2 = (Button) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.vBtnExitCastLeft = button2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._334_res_0x7f0ac319);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(R.id.vBtnReConnectRight)");
        Button button3 = (Button) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        this.vBtnReConnectRight = button3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._34i_res_0x7f0ac32b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(R.id.vExitBtnContainer)");
        this.vExitBtnContainer = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button2, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button3, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, this);
        uiUpdateConnectStateInner();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CenterCastStatusLayout(Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mCastConnectState = 10003;
        initSettingInMerge();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d24c7, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._34p_res_0x7f0ac332);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(R.id.vIvConnectStatusIcon)");
        this.vIvConnectStatusIcon = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._341_res_0x7f0ac33e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(R.id.vTvConnectStatusText)");
        this.vTvConnectStatusText = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._342_res_0x7f0ac33f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(R.id.vTvDeviceName)");
        this.vTvDeviceName = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._335_res_0x7f0ac31a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(R.id.vBtnSingleExitCasting)");
        Button button = (Button) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.vBtnSingleExitCasting = button;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._34j_res_0x7f0ac32c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(R.id.vExitOrReConnectBtnContainer)");
        this.vExitOrReConnectBtnContainer = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._333_res_0x7f0ac318);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(R.id.vBtnExitCastLeft)");
        Button button2 = (Button) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.vBtnExitCastLeft = button2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._334_res_0x7f0ac319);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(R.id.vBtnReConnectRight)");
        Button button3 = (Button) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        this.vBtnReConnectRight = button3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._34i_res_0x7f0ac32b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(R.id.vExitBtnContainer)");
        this.vExitBtnContainer = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button2, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button3, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, this);
        uiUpdateConnectStateInner();
    }
}
