package com.bytedance.android.livesdk.livecommerce.dialog;

import X.C0XNL;
import X.C1356905Cq;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ECLiveImageUtils;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class ECExplainPlaybackTipDialog extends AppCompatDialog implements View.OnClickListener {
    public final float dialogContentTextSize;
    public View.OnClickListener mConfirmClickListener;
    public TextView mTvConfirmExplainPlayBack;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_android_livesdk_livecommerce_dialog_ECExplainPlaybackTipDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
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

    public ECExplainPlaybackTipDialog(Context context) {
        super(context);
        this.dialogContentTextSize = 14.0f;
        initView();
    }

    public void com_bytedance_android_livesdk_livecommerce_dialog_ECExplainPlaybackTipDialog__onClick$___twin___(View view) {
        if (Intrinsics.areEqual(view, this.mTvConfirmExplainPlayBack)) {
            View.OnClickListener onClickListener = this.mConfirmClickListener;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
            dismiss();
        }
    }

    public final void showDialogInfo(C1356905Cq c1356905Cq) {
        LinearLayout.LayoutParams layoutParams;
        if (c1356905Cq != null) {
            ((TextView) findViewById(R.id.gy__res_0x7f0a30f6)).setText(c1356905Cq.LIZ);
            ECUrlModel eCUrlModel = c1356905Cq.LIZJ;
            if (eCUrlModel != null) {
                ViewGroup.LayoutParams layoutParams2 = findViewById(R.id.gy_).getLayoutParams();
                if ((layoutParams2 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams2) != null) {
                    layoutParams.height = (int) UtilityKotlinExtentionsKt.LIZIZ(Integer.valueOf(eCUrlModel.getHeight()));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(findViewById(R.id.gy_), layoutParams);
                }
                ECLiveImageUtils.bindImageToTargetSize((SimpleDraweeView) findViewById(R.id.gy_), eCUrlModel);
            }
            List<String> list = c1356905Cq.LIZIZ;
            if (list != null) {
                for (String str : list) {
                    TextView textView = new TextView(getContext());
                    LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams3.setMargins(0, 0, 0, textView.getResources().getDimensionPixelOffset(R.dimen.__res_0x7f07052d));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams3);
                    textView.setTextSize(1, this.dialogContentTextSize);
                    Context context = textView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    textView.setTextColor(PluginResourcesKt.color(context, R.color.__res_0x7f060b60));
                    textView.setText(str);
                    ((ViewGroup) findViewById(R.id.gy__res_0x7f0a30f5)).addView(textView);
                    findViewById(R.id.gy__res_0x7f0a30f5).setVisibility(0);
                }
            }
            ((TextView) findViewById(R.id.g_6_res_0x7f0a3347)).setText(c1356905Cq.LIZLLL);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this);
        }
    }

    public static void com_bytedance_android_livesdk_livecommerce_dialog_ECExplainPlaybackTipDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(ECExplainPlaybackTipDialog eCExplainPlaybackTipDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_android_livesdk_livecommerce_dialog_ECExplainPlaybackTipDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(eCExplainPlaybackTipDialog, view);
        } else {
            OperateMonitor.onClick(view, eCExplainPlaybackTipDialog.getClass().getName());
            com_bytedance_android_livesdk_livecommerce_dialog_ECExplainPlaybackTipDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(eCExplainPlaybackTipDialog, view);
        }
    }

    public static void com_bytedance_android_livesdk_livecommerce_dialog_ECExplainPlaybackTipDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(ECExplainPlaybackTipDialog eCExplainPlaybackTipDialog, View view) {
        String simpleName;
        eCExplainPlaybackTipDialog.com_bytedance_android_livesdk_livecommerce_dialog_ECExplainPlaybackTipDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(eCExplainPlaybackTipDialog.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.di.ECExplainPlaybackTipDialog", "com_bytedance_android_livesdk_livecommerce_dialog_ECExplainPlaybackTipDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
