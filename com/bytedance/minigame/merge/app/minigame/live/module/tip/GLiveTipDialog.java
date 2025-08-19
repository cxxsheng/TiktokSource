package com.bytedance.minigame.merge.app.minigame.live.module.tip;

import X.C0XNL;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.ui.BdpGameHostBaseUIService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomUiConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.minigame.merge.appbase.helper.AlertDialogHelper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.dialog.BdpDialogFragment;
import com.minigame.merge.miniapp.dialog.NoLeakDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class GLiveTipDialog extends BdpDialogFragment implements View.OnClickListener {
    public static final Companion Companion = new Companion();
    public final Context appCtx;
    public String mBtnLeft;
    public String mBtnRight;
    public String mContent;
    public DialogInterface.OnClickListener mOnClickListener;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_minigame_merge_app_minigame_live_module_tip_GLiveTipDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        Window window2;
        Dialog dialog = getDialog();
        Window window3 = null;
        if (dialog != null) {
            window = dialog.getWindow();
        } else {
            window = null;
        }
        AlertDialogHelper.unfocused(window);
        super.onStart();
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            window3 = dialog2.getWindow();
        }
        AlertDialogHelper.focusable(window3);
        Dialog dialog3 = getDialog();
        if (dialog3 == null || (window2 = dialog3.getWindow()) == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window2, 1024, 1024);
        window2.setBackgroundDrawable(new ColorDrawable(0));
        WindowManager.LayoutParams attributes = window2.getAttributes();
        Intrinsics.checkNotNullExpressionValue(attributes, "win.attributes");
        attributes.width = (int) UIUtils.dip2Px(this.appCtx, 290.0f);
        window2.setAttributes(attributes);
    }

    public final void setOnBtnListener(DialogInterface.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mOnClickListener = listener;
    }

    public GLiveTipDialog(Context appCtx) {
        Intrinsics.checkNotNullParameter(appCtx, "appCtx");
        this.appCtx = appCtx;
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        NoLeakDialog noLeakDialog = new NoLeakDialog(getActivity(), getTheme());
        noLeakDialog.setCancelable(false);
        noLeakDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.bytedance.minigame.merge.app.minigame.live.module.tip.GLiveTipDialog.onCreateDialog.1
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return 4 == i;
            }
        });
        noLeakDialog.setCanceledOnTouchOutside(false);
        return noLeakDialog;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(2, R.style.__res_0x7f120968);
        Bundle arguments = getArguments();
        if (arguments == null) {
            return;
        }
        this.mContent = arguments.getString("key_content", "");
        this.mBtnLeft = arguments.getString("key_left", "");
        this.mBtnRight = arguments.getString("key_right", "");
    }

    public void com_bytedance_minigame_merge_app_minigame_live_module_tip_GLiveTipDialog__onClick$___twin___(View view) {
        Integer numValueOf;
        if (view != null && (numValueOf = Integer.valueOf(view.getId())) != null) {
            if (numValueOf.intValue() == R.id.q00) {
                DialogInterface.OnClickListener onClickListener = this.mOnClickListener;
                if (onClickListener != null) {
                    onClickListener.onClick(getDialog(), -2);
                    if (Unit.INSTANCE != null) {
                        return;
                    }
                }
                dismissAllowingStateLoss();
                return;
            }
            if (numValueOf.intValue() != R.id.q01) {
                return;
            }
            DialogInterface.OnClickListener onClickListener2 = this.mOnClickListener;
            if (onClickListener2 != null) {
                onClickListener2.onClick(getDialog(), -1);
                if (Unit.INSTANCE != null) {
                    return;
                }
            }
            dismissAllowingStateLoss();
        }
    }

    public static void com_bytedance_minigame_merge_app_minigame_live_module_tip_GLiveTipDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(GLiveTipDialog gLiveTipDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_minigame_merge_app_minigame_live_module_tip_GLiveTipDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(gLiveTipDialog, view);
        } else {
            OperateMonitor.onClick(view, gLiveTipDialog.getClass().getName());
            com_bytedance_minigame_merge_app_minigame_live_module_tip_GLiveTipDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(gLiveTipDialog, view);
        }
    }

    public static void com_bytedance_minigame_merge_app_minigame_live_module_tip_GLiveTipDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(GLiveTipDialog gLiveTipDialog, View view) {
        String simpleName;
        gLiveTipDialog.com_bytedance_minigame_merge_app_minigame_live_module_tip_GLiveTipDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(gLiveTipDialog.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.l.mod.tip1.GLiveTipDialog", "com_bytedance_minigame_merge_app_minigame_live_module_tip_GLiveTipDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        BdpCustomUiConfig hostCustomUiConfig = ((BdpGameHostBaseUIService) BdpManager.getInst().getService(BdpGameHostBaseUIService.class)).getHostCustomUiConfig();
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.q00);
        if (TextUtils.isEmpty(this.mBtnLeft)) {
            textView.setVisibility(8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.q0z).setVisibility(8);
        } else {
            textView.setText(this.mBtnLeft);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, this);
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.q01);
        if (textView.getVisibility() == 0) {
            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(hostCustomUiConfig.getBdpCustomColorConfig().getMglPositiveTextColor()));
        }
        textView2.setText(this.mBtnRight);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, this);
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.q02);
        if (textView3 != null) {
            textView3.setText(this.mContent);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d256d, viewGroup, false);
    }

    public static final class Companion {
        public final GLiveTipDialog newInst(Context ctx, String content, String str, String str2) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            Intrinsics.checkNotNullParameter(content, "content");
            GLiveTipDialog gLiveTipDialog = new GLiveTipDialog(ctx);
            Bundle bundle = new Bundle();
            bundle.putString("key_content", content);
            bundle.putString("key_left", str);
            bundle.putString("key_right", str2);
            gLiveTipDialog.setArguments(bundle);
            return gLiveTipDialog;
        }
    }
}
