package com.bytedance.oscar.common.view.panel;

import X.C0WG2;
import X.C0WG4;
import X.C1261570ipE;
import X.C818860VxZ;
import Y.ACListenerS41S0100000_3;
import Y.ACListenerS47S0100000_10;
import Y.ACListenerS57S0100000_20;
import Y.AObserverS250S0100000_20;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.oscar.common.lifecircle.AppLifeCircleMgr;
import com.bytedance.oscar.common.utils.app.AppUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes14.dex */
public final class CaseInfoPanelDialog extends Dialog {
    public static final C0WG4 Companion = new Object() { // from class: X.0WG4
    };
    public final Observer<RecordStatusEnum> uiStateObserver;

    public void com_bytedance_oscar_common_view_panel_CaseInfoPanelDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_oscar_common_view_panel_CaseInfoPanelDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_oscar_common_view_panel_CaseInfoPanelDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_oscar_common_view_panel_CaseInfoPanelDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_oscar_common_view_panel_CaseInfoPanelDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_oscar_common_view_panel_CaseInfoPanelDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_oscar_common_view_panel_CaseInfoPanelDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        FloatPanel.LIZLLL.getClass();
        FloatPanel.LIZJ.observeForever(this.uiStateObserver);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        FloatPanel.LIZLLL.getClass();
        FloatPanel.LIZJ.removeObserver(this.uiStateObserver);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final RecordStatusEnum getUiState() {
        FloatPanel.LIZLLL.getClass();
        RecordStatusEnum recordStatusEnum = (RecordStatusEnum) FloatPanel.LIZJ.getValue();
        if (recordStatusEnum == null) {
            recordStatusEnum = RecordStatusEnum.RECORDING_NOT_START;
        }
        Intrinsics.checkExpressionValueIsNotNull(recordStatusEnum, "FloatPanel.uiState.value…sEnum.RECORDING_NOT_START");
        return recordStatusEnum;
    }

    public final void showKillAppDialog() {
        AppLifeCircleMgr.g.getClass();
        Activity topActivity = AppLifeCircleMgr.getTopActivity();
        if (topActivity != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new RecordKillAppDialog(topActivity));
        }
    }

    private final void clickRecorderOk() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id._24m_res_0x7f0abcde), new ACListenerS47S0100000_10(this, 4));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.by5), new ACListenerS41S0100000_3(this, 269));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id._24j_res_0x7f0abcdb), new ACListenerS41S0100000_3(this, 270));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id._24k_res_0x7f0abcdc), new ACListenerS57S0100000_20(this, 53));
    }

    public final void setStatus() {
        int i = C0WG2.LIZIZ[getUiState().ordinal()];
        Drawable drawable = null;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    View tv_record_ok = findViewById(R.id._24k_res_0x7f0abcdc);
                    Intrinsics.checkExpressionValueIsNotNull(tv_record_ok, "tv_record_ok");
                    Drawable background = tv_record_ok.getBackground();
                    if (background instanceof GradientDrawable) {
                        drawable = background;
                    }
                    GradientDrawable gradientDrawable = (GradientDrawable) drawable;
                    if (gradientDrawable != null) {
                        Context context = getContext();
                        Intrinsics.checkExpressionValueIsNotNull(context, "context");
                        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f061699));
                    }
                    TextView tv_record_ok2 = (TextView) findViewById(R.id._24k_res_0x7f0abcdc);
                    Intrinsics.checkExpressionValueIsNotNull(tv_record_ok2, "tv_record_ok");
                    tv_record_ok2.setText(getContext().getString(R.string.__res_0x7f110d6a));
                    return;
                }
                return;
            }
            View tv_record_ok3 = findViewById(R.id._24k_res_0x7f0abcdc);
            Intrinsics.checkExpressionValueIsNotNull(tv_record_ok3, "tv_record_ok");
            Drawable background2 = tv_record_ok3.getBackground();
            if (background2 instanceof GradientDrawable) {
                drawable = background2;
            }
            GradientDrawable gradientDrawable2 = (GradientDrawable) drawable;
            if (gradientDrawable2 != null) {
                Context context2 = getContext();
                Intrinsics.checkExpressionValueIsNotNull(context2, "context");
                gradientDrawable2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context2.getResources(), R.color.__res_0x7f061699));
            }
            TextView tv_record_ok4 = (TextView) findViewById(R.id._24k_res_0x7f0abcdc);
            Intrinsics.checkExpressionValueIsNotNull(tv_record_ok4, "tv_record_ok");
            tv_record_ok4.setText(getContext().getString(R.string.__res_0x7f110d6c));
            return;
        }
        View tv_record_ok5 = findViewById(R.id._24k_res_0x7f0abcdc);
        Intrinsics.checkExpressionValueIsNotNull(tv_record_ok5, "tv_record_ok");
        Drawable background3 = tv_record_ok5.getBackground();
        if (background3 instanceof GradientDrawable) {
            drawable = background3;
        }
        GradientDrawable gradientDrawable3 = (GradientDrawable) drawable;
        if (gradientDrawable3 != null) {
            Context context3 = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context3, "context");
            gradientDrawable3.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context3.getResources(), R.color.__res_0x7f06169b));
        }
        TextView tv_record_ok6 = (TextView) findViewById(R.id._24k_res_0x7f0abcdc);
        Intrinsics.checkExpressionValueIsNotNull(tv_record_ok6, "tv_record_ok");
        tv_record_ok6.setText(getContext().getString(R.string.__res_0x7f110d6e));
    }

    public CaseInfoPanelDialog(Context context) {
        super(context);
        this.uiStateObserver = new AObserverS250S0100000_20(this, 4);
    }

    public static void INVOKESPECIAL_com_bytedance_oscar_common_view_panel_CaseInfoPanelDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_oscar_common_view_panel_CaseInfoPanelDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(CaseInfoPanelDialog caseInfoPanelDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(caseInfoPanelDialog, false);
        }
        caseInfoPanelDialog.com_bytedance_oscar_common_view_panel_CaseInfoPanelDialog__hide$___twin___();
    }

    public static void com_bytedance_oscar_common_view_panel_CaseInfoPanelDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(CaseInfoPanelDialog caseInfoPanelDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(caseInfoPanelDialog, true);
        }
        caseInfoPanelDialog.com_bytedance_oscar_common_view_panel_CaseInfoPanelDialog__onStart$___twin___();
    }

    public static void com_bytedance_oscar_common_view_panel_CaseInfoPanelDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(CaseInfoPanelDialog caseInfoPanelDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(caseInfoPanelDialog, false);
        }
        caseInfoPanelDialog.com_bytedance_oscar_common_view_panel_CaseInfoPanelDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        String simpleName;
        WindowManager.LayoutParams attributes;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setTag("ignore_window");
        }
        setContentView(R.layout.__res_0x7f0d2772);
        setCanceledOnTouchOutside(false);
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setBackgroundDrawableResource(R.drawable.__res_0x7f080ee5);
        }
        Window window3 = getWindow();
        if (window3 != null && (attributes = window3.getAttributes()) != null) {
            Context context = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            Resources resources = context.getResources();
            Intrinsics.checkExpressionValueIsNotNull(resources, "context.resources");
            attributes.width = (int) (resources.getDisplayMetrics().density * 250.0f);
        }
        clickRecorderOk();
        TextView tv_version_name = (TextView) findViewById(R.id._3jb_res_0x7f0abfd3);
        Intrinsics.checkExpressionValueIsNotNull(tv_version_name, "tv_version_name");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("App version: ");
        AppUtils.LJII.getClass();
        Lazy lazy = AppUtils.LJFF;
        KProperty[] kPropertyArr = AppUtils.LIZ;
        sb.append((String) lazy.getValue());
        sb.append(" SDK version：1.0-debug ");
        tv_version_name.setText(StringBuilderCache.release(sb));
        TextView bi_tv_activity_name = (TextView) findViewById(R.id.by7);
        Intrinsics.checkExpressionValueIsNotNull(bi_tv_activity_name, "bi_tv_activity_name");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Current Page Name: ");
        AppLifeCircleMgr.g.getClass();
        Activity topActivity = AppLifeCircleMgr.getTopActivity();
        if (topActivity != null) {
            simpleName = topActivity.getClass().getSimpleName();
        } else {
            simpleName = null;
        }
        sb2.append(simpleName);
        bi_tv_activity_name.setText(StringBuilderCache.release(sb2));
    }
}
