package com.bytedance.gamecp.cloudgame_impl.view;

import X.C0WS4;
import X.C1254790ieI;
import X.C1261570ipE;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818860VxZ;
import X.C827040WPr;
import Y.AActionS584S0100000_20;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS107S0100000_20;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class DownloadProgressDialog extends Dialog {
    public static final C827040WPr Companion = new Object() { // from class: X.0WPr
    };
    public View cancelBtn;
    public View.OnClickListener cancelViewClickListener;
    public Disposable fakeProgressDisposable;
    public AtomicBoolean fakeProgressRunning;
    public View mRootView;
    public ProgressBar progressBar;
    public TextView progressTxt;
    public TextView titleText;
    public TextView tvDesc;

    public void com_bytedance_gamecp_cloudgame_impl_view_DownloadProgressDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_gamecp_cloudgame_impl_view_DownloadProgressDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_gamecp_cloudgame_impl_view_DownloadProgressDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_gamecp_cloudgame_impl_view_DownloadProgressDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_gamecp_cloudgame_impl_view_DownloadProgressDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_gamecp_cloudgame_impl_view_DownloadProgressDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_gamecp_cloudgame_impl_view_DownloadProgressDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_bytedance_gamecp_cloudgame_impl_view_DownloadProgressDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        startFakeProgress();
    }

    private final void initEvents() {
        View view = this.cancelBtn;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 1073));
        }
        setCancelable(false);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        ProgressBar progressBar = this.progressBar;
        if (progressBar != null) {
            progressBar.setProgress(0);
        }
        TextView textView = this.progressTxt;
        if (textView != null) {
            textView.setText("0%");
        }
        TextView textView2 = this.titleText;
        if (textView2 != null) {
            textView2.setText("游戏录像下载中");
        }
        Disposable disposable = this.fakeProgressDisposable;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    private final void setupViews() {
        TextView textView;
        requestWindowFeature(1);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        this.cancelBtn = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id._35s_res_0x7f0ac35e);
        this.progressTxt = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.xwy);
        this.titleText = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.tv_title);
        this.progressBar = (ProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.ger);
        this.tvDesc = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.wx__res_0x7f0a95ee);
        if (C0WS4.LIZ.getValue().LIZLLL() == 0 && (textView = this.progressTxt) != null) {
            textView.setVisibility(4);
        }
    }

    private final void startFakeProgress() {
        this.fakeProgressRunning.set(true);
        this.fakeProgressDisposable = Observable.interval(0L, 100L, TimeUnit.MILLISECONDS).take(21L).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS107S0100000_20((Function1) new ALambdaS904S0100000_20(this, 41), 8), new AConsumerS107S0100000_20((Function1) new ALambdaS904S0100000_20(this, 42), 8), new AActionS584S0100000_20(this, 0));
    }

    public static void INVOKESPECIAL_com_bytedance_gamecp_cloudgame_impl_view_DownloadProgressDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public final void setCloseViewClickListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.cancelViewClickListener = listener;
    }

    public static void INVOKESPECIAL_com_bytedance_gamecp_cloudgame_impl_view_DownloadProgressDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_gamecp_cloudgame_impl_view_DownloadProgressDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(DownloadProgressDialog downloadProgressDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(downloadProgressDialog, false);
        }
        downloadProgressDialog.com_bytedance_gamecp_cloudgame_impl_view_DownloadProgressDialog__hide$___twin___();
    }

    public static void com_bytedance_gamecp_cloudgame_impl_view_DownloadProgressDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(DownloadProgressDialog downloadProgressDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(downloadProgressDialog, true);
        }
        downloadProgressDialog.com_bytedance_gamecp_cloudgame_impl_view_DownloadProgressDialog__onStart$___twin___();
    }

    public static void com_bytedance_gamecp_cloudgame_impl_view_DownloadProgressDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(DownloadProgressDialog downloadProgressDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(downloadProgressDialog, false);
        }
        downloadProgressDialog.com_bytedance_gamecp_cloudgame_impl_view_DownloadProgressDialog__onStop$___twin___();
    }

    public final void setDesc(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        TextView textView = this.tvDesc;
        if (textView != null) {
            textView.setText(text);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_gamecp_cloudgame_impl_view_DownloadProgressDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_bytedance_gamecp_cloudgame_impl_view_DownloadProgressDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_gamecp_cloudgame_impl_view_DownloadProgressDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_gamecp_cloudgame_impl_view_DownloadProgressDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_gamecp_cloudgame_impl_view_DownloadProgressDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadProgressDialog(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d137e, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.mRootView = viewInflate;
        this.fakeProgressRunning = new AtomicBoolean(false);
        setupViews();
        initEvents();
        setContentView(this.mRootView);
    }

    public static void INVOKESPECIAL_com_bytedance_gamecp_cloudgame_impl_view_DownloadProgressDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_gamecp_cloudgame_impl_view_DownloadProgressDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
        if (dialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((dialog instanceof BottomSheetDialog) || (dialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (dialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        DialogLancet.addEyeProtectionMaskView(dialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(dialog);
    }

    public final void setProgress(int i) {
        if (i > 20) {
            this.fakeProgressRunning.set(false);
        } else if (i < 20 && !this.fakeProgressRunning.get()) {
            return;
        }
        TextView textView = this.progressTxt;
        if (textView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i);
            sb.append('%');
            textView.setText(StringBuilderCache.release(sb));
        }
        ProgressBar progressBar = this.progressBar;
        if (progressBar != null) {
            progressBar.setProgress(i);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_gamecp_cloudgame_impl_view_DownloadProgressDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_bytedance_gamecp_cloudgame_impl_view_DownloadProgressDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((dialog instanceof Dialog) && dialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(dialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (dialog instanceof Dialog) && dialog != null) {
                c2252541CzJ.LJIIIIZZ(dialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (dialog instanceof Dialog) && dialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(dialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (dialog instanceof Dialog) && dialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(dialog));
        }
    }

    public final void setRemainSize(float f) {
        if (this.fakeProgressRunning.get()) {
            return;
        }
        String str = new DecimalFormat("#.##").format(Float.valueOf(f));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("游戏录像下载中 剩余");
        sb.append(str);
        sb.append('M');
        String str2 = String.format(StringBuilderCache.release(sb), Arrays.copyOf(new Object[0], 0));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        TextView textView = this.titleText;
        if (textView != null) {
            textView.setText(str2);
        }
    }
}
