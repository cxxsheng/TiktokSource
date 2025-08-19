package com.bytedance.android.livesdk.livecommerce.dialog;

import X.C0XNL;
import X.C1279304sm;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class ECAskExplainTipDialog extends AppCompatDialog implements View.OnClickListener {
    public final float dialogContentTextSize;
    public View.OnClickListener mConfirmClickListener;
    public TextView mTvConfirmExplainPlayBack;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_android_livesdk_livecommerce_dialog_ECAskExplainTipDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    private final void initView() {
        setContentView(R.layout.__res_0x7f0d0db8);
        TextView textView = (TextView) findViewById(R.id.g_6_res_0x7f0a3347);
        this.mTvConfirmExplainPlayBack = textView;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, this);
        }
        setCanceledOnTouchOutside(false);
    }

    public final void setConfirmClickListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mConfirmClickListener = listener;
    }

    public ECAskExplainTipDialog(Context context) {
        super(context);
        this.dialogContentTextSize = 14.0f;
        initView();
    }

    public void com_bytedance_android_livesdk_livecommerce_dialog_ECAskExplainTipDialog__onClick$___twin___(View view) {
        if (Intrinsics.areEqual(view, this.mTvConfirmExplainPlayBack)) {
            View.OnClickListener onClickListener = this.mConfirmClickListener;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
            dismiss();
        }
    }

    public final void showDialogInfo(C1279304sm c1279304sm) {
        if (c1279304sm != null) {
            ((TextView) findViewById(R.id.gy__res_0x7f0a30f6)).setText(c1279304sm.LIZJ());
            List<String> listLIZIZ = c1279304sm.LIZIZ();
            if (listLIZIZ != null) {
                for (String str : listLIZIZ) {
                    TextView textView = new TextView(getContext());
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.setMargins(0, 0, 0, textView.getResources().getDimensionPixelOffset(R.dimen.__res_0x7f07052d));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
                    textView.setTextSize(1, this.dialogContentTextSize);
                    Context context = textView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    textView.setTextColor(PluginResourcesKt.color(context, R.color.__res_0x7f060b60));
                    textView.setText(str);
                    ((ViewGroup) findViewById(R.id.gy__res_0x7f0a30f5)).addView(textView);
                    findViewById(R.id.gy__res_0x7f0a30f5).setVisibility(0);
                }
            }
            ((TextView) findViewById(R.id.g_6_res_0x7f0a3347)).setText(c1279304sm.LIZ());
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this);
        }
    }

    public static void com_bytedance_android_livesdk_livecommerce_dialog_ECAskExplainTipDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(ECAskExplainTipDialog eCAskExplainTipDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_android_livesdk_livecommerce_dialog_ECAskExplainTipDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(eCAskExplainTipDialog, view);
        } else {
            OperateMonitor.onClick(view, eCAskExplainTipDialog.getClass().getName());
            com_bytedance_android_livesdk_livecommerce_dialog_ECAskExplainTipDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(eCAskExplainTipDialog, view);
        }
    }

    public static void com_bytedance_android_livesdk_livecommerce_dialog_ECAskExplainTipDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(ECAskExplainTipDialog eCAskExplainTipDialog, View view) {
        String simpleName;
        eCAskExplainTipDialog.com_bytedance_android_livesdk_livecommerce_dialog_ECAskExplainTipDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(eCAskExplainTipDialog.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.di.ECAskExplainTipDialog", "com_bytedance_android_livesdk_livecommerce_dialog_ECAskExplainTipDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
