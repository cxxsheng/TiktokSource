package com.ss.android.ugc.aweme.ad_xplayer_impl.download;

import X.C05KJ;
import X.C1881280ywl;
import X.C19766412Ff;
import Y.ADListenerS720S0100000_39;
import android.content.Context;
import android.content.DialogInterface;
import com.GlobalProxyLancet;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.socialbase.appdownloader.AppDownloader;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad_xplayer_impl.views.AdXPlayerInstallDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public /* synthetic */ class AdXPlayerInstallDialogController$bind$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public AdXPlayerInstallDialogController$bind$1(Object obj) {
        super(0, obj, AdXPlayerInstallDialogController.class, "onDownloadFinish", "onDownloadFinish()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        String downloadUrl;
        String str;
        final AdXPlayerInstallDialogController adXPlayerInstallDialogController = (AdXPlayerInstallDialogController) this.receiver;
        adXPlayerInstallDialogController.getClass();
        AdDownloadModel adDownloadModel = adXPlayerInstallDialogController.LJFF;
        Context context = adXPlayerInstallDialogController.LIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        String str2 = null;
        if (adDownloadModel != null && (downloadUrl = adDownloadModel.getDownloadUrl()) != null) {
            DownloadInfo appDownloadInfo = AppDownloader.getInstance().getAppDownloadInfo(context, downloadUrl);
            int i = 0;
            if (appDownloadInfo != null && !appDownloadInfo.isAutoInstall() && !adXPlayerInstallDialogController.LIZLLL && adXPlayerInstallDialogController.LIZJ.invoke().booleanValue()) {
                adXPlayerInstallDialogController.LIZLLL = true;
                if (adXPlayerInstallDialogController.LJI == null) {
                    Context context2 = adXPlayerInstallDialogController.LIZ;
                    C19766412Ff c19766412Ff = C1881280ywl.LIZ.LIZ;
                    if (c19766412Ff != null && c19766412Ff.LIZIZ) {
                        i = 1;
                    }
                    C19766412Ff c19766412Ff2 = adXPlayerInstallDialogController.LJ;
                    if (c19766412Ff2 != null) {
                        str = c19766412Ff2.LJIIIIZZ;
                        str2 = c19766412Ff2.LJI;
                    } else {
                        str = null;
                    }
                    AdXPlayerInstallDialog adXPlayerInstallDialog = new AdXPlayerInstallDialog(context2, i, new C05KJ(str, str2, context2.getString(R.string.__res_0x7f11b99f), adXPlayerInstallDialogController.LIZ.getString(R.string.__res_0x7f11b99a), adXPlayerInstallDialogController.LIZ.getString(R.string.__res_0x7f11b9ae), adXPlayerInstallDialogController.LIZ.getString(R.string.__res_0x7f11b99d), true, new ALambdaS870S0100000_39(adXPlayerInstallDialogController, 460), new ALambdaS870S0100000_39(adXPlayerInstallDialogController, 461), new ALambdaS870S0100000_39(adXPlayerInstallDialogController, 462)));
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(adXPlayerInstallDialog, new ADListenerS720S0100000_39(adXPlayerInstallDialogController, 5));
                    adXPlayerInstallDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.12Fj
                        @Override // android.content.DialogInterface.OnShowListener
                        public final void onShow(DialogInterface dialogInterface) throws JSONException {
                            String str3;
                            String str4;
                            C1556780qVN c1556780qVN = C19718311yc.LIZ;
                            JSONObject jSONObject = new JSONObject();
                            C19766412Ff c19766412Ff3 = adXPlayerInstallDialogController.LJ;
                            if (c19766412Ff3 != null) {
                                str3 = c19766412Ff3.LJFF;
                            } else {
                                str3 = null;
                            }
                            jSONObject.put("log_extra", str3);
                            jSONObject.put("refer", "install_bar");
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("click_type", "xplay");
                            jSONObject2.put("bar_type", 0);
                            jSONObject.put("ad_extra_data", jSONObject2);
                            C19766412Ff c19766412Ff4 = adXPlayerInstallDialogController.LJ;
                            if (c19766412Ff4 == null || (str4 = c19766412Ff4.LIZJ) == null) {
                                str4 = "0";
                            }
                            c1556780qVN.onV1Event("landing_ad", "othershow", jSONObject, str4, null);
                        }
                    });
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(adXPlayerInstallDialog);
                }
            }
        }
    }
}
