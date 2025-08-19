package com.ss.android.ugc.aweme.live.hostbusiness;

import X.C1254790ieI;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C296420Bcr;
import android.app.Dialog;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class LiveRenQiBaoDialog extends LiveDouPlusDialog {
    @Override // com.ss.android.ugc.aweme.live.hostbusiness.LiveDouPlusDialog
    public void onDisableGestureEvent(JSONObject jSONObject) {
    }

    @Override // com.ss.android.ugc.aweme.live.hostbusiness.LiveDouPlusDialog, android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_live_hostbusiness_LiveRenQiBaoDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        Window window = getWindow();
        if (window != null) {
            window.setWindowAnimations(R.style.__res_0x7f120945);
        }
    }

    @Override // com.ss.android.ugc.aweme.live.hostbusiness.LiveDouPlusDialog
    public void onLiveEndToast() {
        DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f1175e9).show();
    }

    @Override // com.ss.android.ugc.aweme.live.hostbusiness.LiveDouPlusDialog
    public void initDialogMonitor() throws JSONException {
        Long longOrNull;
        Uri uri = Uri.parse(this.mUrl);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("entrance_type", uri.getQueryParameter("entrance_type"));
            String queryParameter = uri.getQueryParameter("room_id");
            if (!TextUtils.isEmpty(queryParameter) && queryParameter != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(queryParameter)) != null && longOrNull.longValue() > 0) {
                jSONObject.put("room_id", queryParameter);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.hos2.liv736", "indimo", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        this.dialogMonitor = LiveOuterService.LLLLLLIL().LLJI(this.mUrl, jSONObject);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_live_hostbusiness_LiveRenQiBaoDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(LiveDouPlusDialog liveDouPlusDialog) {
        super.show();
        DialogLancet.injectIfEnable(liveDouPlusDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_live_hostbusiness_LiveRenQiBaoDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(LiveDouPlusDialog liveDouPlusDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_live_hostbusiness_LiveRenQiBaoDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(liveDouPlusDialog);
        C1254790ieI.LIZ(liveDouPlusDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_live_hostbusiness_LiveRenQiBaoDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(LiveDouPlusDialog liveDouPlusDialog) {
        Intrinsics.checkNotNull(liveDouPlusDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(liveDouPlusDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(liveDouPlusDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_live_hostbusiness_LiveRenQiBaoDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(liveDouPlusDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_live_hostbusiness_LiveRenQiBaoDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(LiveDouPlusDialog liveDouPlusDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_live_hostbusiness_LiveRenQiBaoDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(liveDouPlusDialog);
        } else {
            ModalEventMonitor.record(3, liveDouPlusDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_live_hostbusiness_LiveRenQiBaoDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(liveDouPlusDialog);
        }
    }

    @Override // com.ss.android.ugc.aweme.live.hostbusiness.LiveDouPlusDialog
    public LiveRenQiBaoDialog getNewWebDialog(C296420Bcr c296420Bcr) {
        String str;
        FragmentActivity fragmentActivity = this.mActivity;
        if (c296420Bcr != null) {
            str = c296420Bcr.LIZ;
        } else {
            str = null;
        }
        return new LiveRenQiBaoDialog(fragmentActivity, str, new WeakReference(this));
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_live_hostbusiness_LiveRenQiBaoDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(LiveDouPlusDialog liveDouPlusDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_live_hostbusiness_LiveRenQiBaoDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(liveDouPlusDialog);
        if (liveDouPlusDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((liveDouPlusDialog instanceof BottomSheetDialog) || (liveDouPlusDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (liveDouPlusDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(liveDouPlusDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(liveDouPlusDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_live_hostbusiness_LiveRenQiBaoDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(LiveDouPlusDialog liveDouPlusDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_live_hostbusiness_LiveRenQiBaoDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(liveDouPlusDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((liveDouPlusDialog instanceof Dialog) && liveDouPlusDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(liveDouPlusDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (liveDouPlusDialog instanceof Dialog) && liveDouPlusDialog != null) {
                c2252541CzJ.LJIIIIZZ(liveDouPlusDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (liveDouPlusDialog instanceof Dialog) && liveDouPlusDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(liveDouPlusDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (liveDouPlusDialog instanceof Dialog) && liveDouPlusDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(liveDouPlusDialog));
        }
    }

    public LiveRenQiBaoDialog(Context context, String str) {
        super(context, str);
    }

    public LiveRenQiBaoDialog(Context context, String str, WeakReference<LiveDouPlusDialog> weakReference) {
        super(context, str, weakReference);
    }
}
