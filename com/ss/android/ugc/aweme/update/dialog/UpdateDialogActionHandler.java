package com.ss.android.ugc.aweme.update.dialog;

import X.C12E7;
import X.C12F3;
import X.C12FB;
import X.C12FU;
import X.C19765312Eu;
import X.C19765412Ev;
import X.C964300b5l;
import Y.AConsumerS126S0100000_39;
import android.content.Context;
import android.content.Intent;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.lib.MobClickCombiner;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.update.UpdateLogKt;
import com.ss.android.ugc.aweme.update.UpdateManager;
import com.ss.android.ugc.aweme.update.UpdateReportApi;
import com.ss.android.ugc.aweme.update.UpdateTokenCertHelper;
import com.ss.android.ugc.aweme.update.ab.UpdateDialogIgnoreServerStrategyExp;
import com.ss.android.ugc.aweme.update.ab.UpdateDialogSplitPackageTypeExp;
import com.ss.android.ugc.aweme.update.dialog.UpdateDialogActionHandler;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS20S0001000_3;
import kotlin.jvm.internal.ALambdaS27S0001000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class UpdateDialogActionHandler {
    public final Context LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final C19765412Ev LJ;
    public final C12F3 LJFF;
    public File LJI;
    public boolean LJII;

    public final void LIZ() {
        LIZLLL(3);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("press cancel forceUpdate:");
        sb.append(this.LIZJ);
        sb.append(" downloaded:");
        sb.append(this.LJII);
        UpdateLogKt.LJFF(StringBuilderCache.release(sb));
        LIZJ(new C12FU() { // from class: X.12FO
        }.LIZ(this.LIZJ, this.LJII));
        if (this.LIZJ) {
            LocalBroadcastManager.getInstance(this.LIZ).sendBroadcast(new Intent("com.ss.android.common.app.action.exit_app"));
        }
        UpdateLogKt.LJFF("dialog dismiss");
        UpdateManager updateManager = UpdateManager.LIZ;
        int i = this.LIZIZ;
        updateManager.getClass();
        UpdateManager.LJIILLIIL(i, "cancel", null);
    }

    public final void LIZIZ() {
        String strLIZIZ;
        C964300b5l c964300b5lLIZLLL;
        String strLIZ;
        LIZLLL(2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("press update forceUpdate:");
        sb.append(this.LIZJ);
        sb.append(" downloaded:");
        sb.append(this.LJII);
        UpdateLogKt.LJFF(StringBuilderCache.release(sb));
        LIZJ(new C12FU() { // from class: X.12FS
        }.LIZ(this.LIZJ, this.LJII));
        File file = this.LJI;
        if (file != null) {
            UpdateLogKt.LJFF("press update and downloaded");
            UpdateTokenCertHelper updateTokenCertHelper = UpdateTokenCertHelper.LIZ;
            Context context = this.LIZ;
            UpdateManager.LIZ.getClass();
            int iLJII = UpdateManager.LJII();
            updateTokenCertHelper.getClass();
            UpdateTokenCertHelper.LIZIZ(context, file, iLJII, true);
        } else {
            UpdateManager.LIZ.getClass();
            C964300b5l c964300b5lLIZLLL2 = UpdateManager.LIZLLL();
            if (c964300b5lLIZLLL2 != null && (strLIZIZ = c964300b5lLIZLLL2.LIZIZ()) != null && strLIZIZ.length() != 0 && (c964300b5lLIZLLL = UpdateManager.LIZLLL()) != null && (strLIZ = c964300b5lLIZLLL.LIZ()) != null && strLIZ.length() != 0) {
                UpdateLogKt.LJFF("press update and start to diff download");
                this.LJFF.LIZ();
            } else {
                UpdateLogKt.LJFF("press update and start to full download");
                this.LJFF.LIZIZ();
            }
        }
        if (!this.LIZJ && !this.LJII) {
            DmtToast.makeNeutralToast(this.LIZ, R.string.__res_0x7f11b53e).show();
        }
        UpdateManager updateManager = UpdateManager.LIZ;
        int i = this.LIZIZ;
        HashMap map = new HashMap();
        updateManager.getClass();
        String strLJFF = UpdateManager.LJFF();
        if (strLJFF == null) {
            strLJFF = "";
        }
        map.put("download_url", strLJFF);
        UpdateManager.LJIILLIIL(i, "confirm", map);
    }

    public final void LIZJ(String str) {
        int iIntValue;
        MobClickCombiner.onEvent(this.LIZ, "upgrade_pop", str);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("eventType", str);
        eventMapBuilderNewBuilder.appendParam("enter_from", this.LIZLLL);
        eventMapBuilderNewBuilder.appendParam("version_id", ProfileManager.VERSION);
        UpdateManager.LIZ.getClass();
        eventMapBuilderNewBuilder.appendParam("current_update_version_code", UpdateManager.LJ());
        eventMapBuilderNewBuilder.appendParam("download_real_version_code", UpdateManager.LJII());
        eventMapBuilderNewBuilder.appendParam("source", UpdateManager.LJIIJJI(UpdateManager.LJI()));
        Integer numLJI = UpdateManager.LJI();
        if (numLJI != null) {
            iIntValue = numLJI.intValue();
        } else {
            iIntValue = -10086;
        }
        eventMapBuilderNewBuilder.appendParam("origin_source", iIntValue);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("upgrade_pop", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.update.dialog.UpdateDialogActionHandler", "com.ss.android.ugc.aweme.update.dialog.UpdateDialogActionHandler", "onEvent", "(Ljava/lang/String;)V", "0");
    }

    public final void LIZLLL(int i) {
        Observable<BaseResponse> observableSubscribeOn;
        Observable<BaseResponse> observableObserveOn;
        if (((Boolean) UpdateDialogIgnoreServerStrategyExp.LIZ.getValue()).booleanValue()) {
            if (!((Boolean) UpdateDialogSplitPackageTypeExp.LIZ.getValue()).booleanValue()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("event");
                sb.append(i);
                sb.append(" ignore server strategy");
                UpdateLogKt.LJFF(StringBuilderCache.release(sb));
                return;
            }
            UpdateManager.LIZ.getClass();
            Integer numLJI = UpdateManager.LJI();
            if (numLJI != null && numLJI.intValue() == 3) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("event");
                sb2.append(i);
                sb2.append(" split package type and current package type is online package");
                UpdateLogKt.LJFF(StringBuilderCache.release(sb2));
                return;
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("event");
        sb3.append(i);
        sb3.append(" report server");
        UpdateLogKt.LJFF(StringBuilderCache.release(sb3));
        this.LJ.LIZ(Integer.valueOf(i));
        UpdateReportApi.LIZ.getClass();
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(Api.LIZIZ).create(UpdateReportApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        Observable<BaseResponse> observableReportInfo = ((UpdateReportApi) objCreate).reportInfo(this.LJ);
        if (observableReportInfo != null && (observableSubscribeOn = observableReportInfo.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
            observableObserveOn.subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS27S0001000_12(i, 7), 135), new AConsumerS126S0100000_39((Function1) new ALambdaS20S0001000_3(i, 3), 135));
        }
    }

    public UpdateDialogActionHandler(Context context, int i, boolean z, String enterFrom, final C12FB c12fb) {
        String strLIZLLL;
        Integer numLIZIZ;
        String str;
        String strLJIIJJI;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = context;
        this.LIZIZ = i;
        this.LIZJ = z;
        this.LIZLLL = enterFrom;
        UpdateManager updateManager = UpdateManager.LIZ;
        updateManager.getClass();
        C19765312Eu c19765312Eu = UpdateManager.LIZJ;
        if (c19765312Eu != null) {
            strLIZLLL = c19765312Eu.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        C19765312Eu c19765312Eu2 = UpdateManager.LIZJ;
        if (c19765312Eu2 != null) {
            numLIZIZ = c19765312Eu2.LIZIZ();
        } else {
            numLIZIZ = null;
        }
        String deviceId = DeviceRegisterManager.getDeviceId();
        int i2 = C12E7.LIZ[NetworkUtils.LIZIZ(AppContextManager.INSTANCE.getApplicationContext(), TokenCert.Companion.with("bpea-inAppUpdate_getNetworkAccessType")).ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            str = "";
                        } else {
                            str = "mobile";
                        }
                    } else {
                        str = "4g";
                    }
                } else {
                    str = "3g";
                }
            } else {
                str = "2g";
            }
        } else {
            str = "wifi";
        }
        Integer numLJI = UpdateManager.LJI();
        Integer numValueOf = Integer.valueOf(UpdateManager.LJIIIZ());
        C19765312Eu c19765312Eu3 = UpdateManager.LIZJ;
        if (c19765312Eu3 != null) {
            strLJIIJJI = c19765312Eu3.LJIIJJI();
        } else {
            strLJIIJJI = null;
        }
        this.LJ = new C19765412Ev(null, strLIZLLL, numLIZIZ, deviceId, str, numLJI, numValueOf, strLJIIJJI, Integer.valueOf(i));
        this.LJFF = new C12F3(i, new C12FB() { // from class: X.12FK
            @Override // X.C12FB
            public final void LIZ(DownloadInfo downloadInfo) {
            }

            @Override // X.C12FB
            public final void LIZIZ(DownloadInfo downloadInfo) {
            }

            @Override // X.C12FB
            public final void onProgress(DownloadInfo downloadInfo) {
                C12FB c12fb2 = c12fb;
                if (c12fb2 != null) {
                    c12fb2.onProgress(downloadInfo);
                }
            }

            @Override // X.C12FB
            public final void onSuccessed(DownloadInfo downloadInfo) {
                UpdateDialogActionHandler updateDialogActionHandler = this.LIZ;
                if (updateDialogActionHandler.LIZJ) {
                    boolean z2 = false;
                    File fileLJIILIIL = UpdateManager.LIZ.LJIILIIL(false);
                    updateDialogActionHandler.LJI = fileLJIILIIL;
                    if (fileLJIILIIL != null) {
                        z2 = true;
                    }
                    updateDialogActionHandler.LJII = z2;
                }
                C12FB c12fb2 = c12fb;
                if (c12fb2 != null) {
                    c12fb2.onSuccessed(downloadInfo);
                }
            }
        }, false);
        File fileLJIILIIL = updateManager.LJIILIIL(false);
        this.LJI = fileLJIILIIL;
        this.LJII = fileLJIILIIL != null;
    }
}
