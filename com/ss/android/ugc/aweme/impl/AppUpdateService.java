package com.ss.android.ugc.aweme.impl;

import X.AbstractC192212101n;
import X.AnonymousClass1204;
import X.AnonymousClass1205;
import X.C08HS;
import X.C0XNL;
import X.C102R;
import X.C103K;
import X.C12F0;
import X.C12F1;
import X.C12GW;
import X.C192206101h;
import X.C192207101i;
import X.C19765312Eu;
import X.C19768612Gb;
import X.C19769112Gg;
import X.C19769412Gj;
import X.C19770412Gt;
import X.C19770712Gw;
import X.C19771612Hf;
import X.C530400KkN;
import X.InterfaceC19768512Ga;
import X.InterfaceC19768712Gc;
import X.InterfaceC19770612Gv;
import X.InterfaceC19771812Hh;
import Y.ACListenerS103S0300000_19;
import Y.ADListenerS720S0100000_39;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.widget.Button;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.outertest.cn.OuterTestServiceImplCN;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.timemanager.TimeManager;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.ies.uikit.util.IESUIUtils;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.lib.MobClickCombiner;
import com.ss.android.socialbase.downloader.constants.DownloadConstants;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoRequest;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.main.service.IAppUpdateService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.requesttask.idle.CheckUpdateRequest;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.update.AwemeOuterTestRequestTagProvider;
import com.ss.android.ugc.aweme.update.HomePageSideBarShowUpdateDotAB;
import com.ss.android.ugc.aweme.update.UpdateCheckApi;
import com.ss.android.ugc.aweme.update.UpdateGrayApkPreDownloadHelper;
import com.ss.android.ugc.aweme.update.UpdateHelper;
import com.ss.android.ugc.aweme.update.UpdateInfoModel;
import com.ss.android.ugc.aweme.update.UpdateLogKt;
import com.ss.android.ugc.aweme.update.UpdateManager;
import com.ss.android.ugc.aweme.update.ab.UpdateCheckApiSchemaExp;
import com.ss.android.ugc.aweme.update.ab.UpdateDotFrequencyExp;
import com.ss.android.ugc.aweme.update.ab.UpdateGrayApkExitTriggerExp;
import com.ss.android.ugc.aweme.update.ab.UpdateGrayApkPreDownloadExp;
import com.ss.android.ugc.aweme.update.dialog.ui.CommonUpdateDialogKt;
import com.ss.android.ugc.aweme.update.dialog.ui.UpdateNotifyDialog;
import com.ss.android.ugc.aweme.update.request.AppVersionUpdateCheckInterceptor;
import com.ss.android.ugc.aweme.update.request.HomePageSideBarSettingDotComponent;
import com.ss.android.ugc.aweme.update.storage.UpdateApkInfoManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.IBDNetworkTagContextProvider;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes35.dex */
public final class AppUpdateService implements IAppUpdateService {
    public static volatile AppUpdateService LIZ;

    public static AppUpdateService LIZIZ() {
        if (LIZ == null) {
            synchronized (AppUpdateService.class) {
                if (LIZ == null) {
                    LIZ = new AppUpdateService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.main.service.IAppUpdateService
    public final LegoRequest getCheckUpdateTask() {
        return new CheckUpdateRequest();
    }

    @Override // com.ss.android.ugc.aweme.main.service.IAppUpdateService
    public final BaseComponent<?> getSideBarShowRedDotComponent() {
        if (!HomePageSideBarShowUpdateDotAB.LIZ()) {
            return null;
        }
        return new HomePageSideBarSettingDotComponent();
    }

    @Override // com.ss.android.ugc.aweme.main.service.IAppUpdateService
    public final C19765312Eu getUpdateInfoData() {
        UpdateApkInfoManager.LIZ.getClass();
        return UpdateApkInfoManager.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.main.service.IAppUpdateService
    public final boolean isUpdating() {
        UpdateHelper.LJIIIIZZ();
        return UpdateHelper.LJJJ.LJIIJJI();
    }

    public static IAppUpdateService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAppUpdateService.class, false);
        if (serviceFromMap != null) {
            return (IAppUpdateService) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.main.service.IAppUpdateService
    public final void addUpdateCheckInterceptor() {
        Lazy lazy = UpdateCheckApiSchemaExp.LIZ;
        if (!((Boolean) UpdateCheckApiSchemaExp.LIZ.getValue()).booleanValue()) {
            return;
        }
        SmartRouter.addInterceptor(AppVersionUpdateCheckInterceptor.a);
    }

    @Override // com.ss.android.ugc.aweme.main.service.IAppUpdateService
    public final void startCheckUpdateTask() {
        Lego.Transaction transaction = Lego.INSTANCE.transaction();
        transaction.add((LegoRequest) new CheckUpdateRequest());
        transaction.commit();
    }

    @Override // com.ss.android.ugc.aweme.main.service.IAppUpdateService
    public final boolean canRunInstallApkTrigger() {
        String strCurrentShowTab;
        String strCurrentShowTab2;
        int i;
        if (!((Boolean) UpdateGrayApkExitTriggerExp.LIZ.getValue()).booleanValue() || !((Boolean) UpdateGrayApkPreDownloadExp.LIZ.getValue()).booleanValue() || !(AppMonitor.INSTANCE.getCurrentActivity() instanceof IMainActivity)) {
            return false;
        }
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            strCurrentShowTab = bottomTabAbility.currentShowTab();
        } else {
            strCurrentShowTab = null;
        }
        if (!Intrinsics.areEqual(strCurrentShowTab, "homepage_home")) {
            return false;
        }
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility == null || (strCurrentShowTab2 = topTabAbility.currentShowTab(true)) == null) {
            strCurrentShowTab2 = "";
        }
        if (!Intrinsics.areEqual(strCurrentShowTab2, "homepage_hot")) {
            return false;
        }
        boolean z = UpdateGrayApkPreDownloadHelper.LIZ;
        UpdateManager.LIZ.getClass();
        if (UpdateManager.LJIIL() == null || (i = UpdateManager.LJI) == 0 || i == 3) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.main.service.IAppUpdateService
    public final void startInHouseCheckTask(InterfaceC19771812Hh interfaceC19771812Hh) {
        C19771612Hf c19771612Hf = C19771612Hf.LIZIZ;
        C19771612Hf.LIZIZ.LIZ(interfaceC19771812Hh);
    }

    @Override // com.ss.android.ugc.aweme.main.service.IAppUpdateService
    public final boolean canShowRedDot(AbstractC192212101n redDotModel) {
        Intrinsics.checkNotNullParameter(redDotModel, "redDotModel");
        C102R.LIZ.getClass();
        return C102R.LIZ(redDotModel);
    }

    @Override // com.ss.android.ugc.aweme.main.service.IAppUpdateService
    public final void downloadThenInstall(IBDNetworkTagContextProvider provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        UpdateHelper.LJIIIIZZ();
        UpdateHelper.LJJJ.LJIJJ(provider, false);
    }

    @Override // com.ss.android.ugc.aweme.main.service.IAppUpdateService
    public final void addUpdateListener(AnonymousClass1205 updateListener) {
        Intrinsics.checkNotNullParameter(updateListener, "updateListener");
        UpdateHelper.LJIIIIZZ();
        ((ArrayList) UpdateHelper.LJJJ.LJJIZ).add(updateListener);
    }

    @Override // com.ss.android.ugc.aweme.main.service.IAppUpdateService
    public final boolean checkForUpdate(IBDNetworkTagContextProvider provider) throws JSONException {
        Intrinsics.checkNotNullParameter(provider, "provider");
        UpdateHelper.LJIIIIZZ();
        UpdateHelper updateHelper = UpdateHelper.LJJJ;
        updateHelper.LIZLLL(provider);
        return updateHelper.LJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.main.service.IAppUpdateService
    public final void removeUpdateListener(AnonymousClass1205 updateListener) {
        Intrinsics.checkNotNullParameter(updateListener, "updateListener");
        UpdateHelper.LJIIIIZZ();
        ((ArrayList) UpdateHelper.LJJJ.LJJIZ).remove(updateListener);
    }

    @Override // com.ss.android.ugc.aweme.main.service.IAppUpdateService
    public final void onRedDotClick(AbstractC192212101n redDotModel) {
        Intrinsics.checkNotNullParameter(redDotModel, "redDotModel");
        C102R.LIZ.getClass();
        UpdateApkInfoManager updateApkInfoManager = UpdateApkInfoManager.LIZ;
        String id = redDotModel.LIZ;
        updateApkInfoManager.getClass();
        Intrinsics.checkNotNullParameter(id, "id");
        UpdateApkInfoManager.LIZIZ.erase(UpdateApkInfoManager.LIZ(id));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRedDotClick: id ");
        sb.append(redDotModel.LIZ);
        ALog.d("UpdateRedDotInfoManager", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v31, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r7v0, types: [X.12Gd] */
    @Override // com.ss.android.ugc.aweme.main.service.IAppUpdateService
    public final void checkGuideDialogShouldShow(final boolean z) {
        AwemeOuterTestRequestTagProvider awemeOuterTestRequestTagProviderLIZLLL;
        C19769112Gg c19769112Gg = C19769112Gg.LIZ;
        boolean z2 = true;
        if (!SettingsManager.getInstance().getBooleanValue("enable_outer_test", true)) {
            CrashlyticsWrapper.log(4, "OuterTestGuide", "no need check without enabled");
            return;
        }
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        if (!Intrinsics.areEqual(appContextManager.getChannel(), "douyin_outer_test") && !Intrinsics.areEqual(appContextManager.getChannel(), "douyin_outer_abtest") && !Intrinsics.areEqual(appContextManager.getChannel(), "testflight")) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Boolean.FALSE;
            }
            if (!((Boolean) callScope.getCallResult().value).booleanValue()) {
                CrashlyticsWrapper.log(4, "OuterTestGuide", "not in outer_test_channel");
                return;
            }
        }
        if (appContextManager.isDouyinOS()) {
            CrashlyticsWrapper.log(4, "OuterTestGuide", "google play version");
            return;
        }
        final OuterTestServiceImplCN outerTestServiceImplCN = C19770412Gt.LIZ;
        final ?? r7 = new InterfaceC19770612Gv() { // from class: X.12Gd
            @Override // X.InterfaceC19770612Gv
            public final boolean LIZ() {
                return z;
            }
        };
        outerTestServiceImplCN.getClass();
        Map<String, String> mapLIZ = null;
        C19769412Gj.LIZJ("Service checkGuide invoke", null);
        InterfaceC19768712Gc interfaceC19768712Gc = outerTestServiceImplCN.LIZ;
        if (interfaceC19768712Gc == null) {
            return;
        }
        Uri.Builder builderBuildUpon = Uri.parse("https://ies-beta.snssdk.com/api/v3/device/judge/").buildUpon();
        builderBuildUpon.appendQueryParameter("outertest_sdk_version", "0.2.43-alpha.1.1-bugfix");
        builderBuildUpon.appendQueryParameter(Constants.APP_ID, interfaceC19768712Gc.getAppInfo().LIZJ());
        builderBuildUpon.appendQueryParameter("device_id", interfaceC19768712Gc.getAppInfo().LJII());
        try {
            InterfaceC19768712Gc interfaceC19768712Gc2 = outerTestServiceImplCN.LIZ;
            if (interfaceC19768712Gc2 != null && (awemeOuterTestRequestTagProviderLIZLLL = interfaceC19768712Gc2.LIZLLL()) != null) {
                if (z) {
                    z2 = false;
                }
                mapLIZ = awemeOuterTestRequestTagProviderLIZLLL.LIZ(z2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.out.cn.out1", "chgu", "java/lang/Exception", ProfileManager.VERSION);
        }
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "builder.build().toString()");
        interfaceC19768712Gc.LJ(string, mapLIZ, new C08HS(r7) { // from class: X.12Gn
            public final /* synthetic */ InterfaceC19770312Gs LIZIZ = new InterfaceC19770312Gs() { // from class: X.12Gi
                @Override // X.InterfaceC19770312Gs
                public final void LIZ() {
                    CrashlyticsWrapper.log(4, "OuterTestGuide", "guide showing");
                }

                @Override // X.InterfaceC19770312Gs
                public final void LIZIZ(Throwable e2) {
                    Intrinsics.checkNotNullParameter(e2, "e");
                    CrashlyticsWrapper.log(4, "OuterTestGuide", "guide has showed");
                }
            };

            @Override // X.C08HS
            public final void LIZ(Throwable th) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Service checkGuide fail : ");
                sb.append(th.toString());
                C19769412Gj.LIZJ(StringBuilderCache.release(sb), null);
                InterfaceC19770312Gs interfaceC19770312Gs = this.LIZIZ;
                if (interfaceC19770312Gs != null) {
                    interfaceC19770312Gs.LIZIZ(th);
                }
            }

            @Override // X.C08HS
            public final void onSuccess(String str) {
                C19769412Gj.LIZJ("Service checkVersions success ", null);
                try {
                    if (C19770112Gq.LIZ()) {
                        C19769412Gj.LIZJ("checkGuide passed cause this did has shown", null);
                        return;
                    }
                    if (JSONObjectProtectorUtils.getBoolean(JSONObjectProtectorUtils.getJSONObject(new JSONObject(str), "data"), "is_exist") && !C19770112Gq.LIZ()) {
                        InterfaceC19770312Gs interfaceC19770312Gs = this.LIZIZ;
                        if (interfaceC19770312Gs != null) {
                            interfaceC19770312Gs.LIZ();
                        }
                        C12HD c12hd = new C12HD(1, "", "", "", "", "", "");
                        OuterTestServiceImplCN outerTestServiceImplCN2 = this.LIZ;
                        if (outerTestServiceImplCN2.LIZLLL) {
                            outerTestServiceImplCN2.LIZLLL(c12hd);
                        } else {
                            outerTestServiceImplCN2.LJ = c12hd;
                        }
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.ie.out.cn.OuterTestServiceImplCN$checkGuide$$inlined$let$lambda$1", "osu", "java/lang/Exception", ProfileManager.VERSION);
                    C12HT.LIZ(e2);
                    InterfaceC19770312Gs interfaceC19770312Gs2 = this.LIZIZ;
                    if (interfaceC19770312Gs2 != null) {
                        interfaceC19770312Gs2.LIZIZ(e2);
                    }
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.main.service.IAppUpdateService
    public final void onRedDotShow(AbstractC192212101n redDotModel) {
        C192206101h c192206101hLIZ;
        Intrinsics.checkNotNullParameter(redDotModel, "redDotModel");
        C102R.LIZ.getClass();
        C192207101i c192207101iLIZ = UpdateDotFrequencyExp.LIZ(redDotModel);
        if (c192207101iLIZ != null && (c192206101hLIZ = c192207101iLIZ.LIZ()) != null) {
            int iLIZ = c192206101hLIZ.LIZ();
            UpdateApkInfoManager updateApkInfoManager = UpdateApkInfoManager.LIZ;
            String id = redDotModel.LIZ;
            updateApkInfoManager.getClass();
            Intrinsics.checkNotNullParameter(id, "id");
            Keva keva = UpdateApkInfoManager.LIZIZ;
            int i = keva.getInt(UpdateApkInfoManager.LIZ(id), 0);
            if (i >= iLIZ) {
                String id2 = redDotModel.LIZ;
                Intrinsics.checkNotNullParameter(id2, "id");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("show_time_");
                sb.append(id2);
                String strRelease = StringBuilderCache.release(sb);
                TimeManager timeManager = TimeManager.INSTANCE;
                timeManager.LIZ(AppContextManager.INSTANCE.getApplicationContext());
                keva.storeLong(strRelease, timeManager.getCurrentTime());
                keva.storeInt(UpdateApkInfoManager.LIZ(id2), 1);
            } else {
                String id3 = redDotModel.LIZ;
                Intrinsics.checkNotNullParameter(id3, "id");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("show_time_");
                sb2.append(id3);
                String strRelease2 = StringBuilderCache.release(sb2);
                TimeManager timeManager2 = TimeManager.INSTANCE;
                timeManager2.LIZ(AppContextManager.INSTANCE.getApplicationContext());
                keva.storeLong(strRelease2, timeManager2.getCurrentTime());
                keva.storeInt(UpdateApkInfoManager.LIZ(id3), i + 1);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("onRedDotShow: id ");
            sb3.append(redDotModel.LIZ);
            sb3.append(" limitNum ");
            sb3.append(iLIZ);
            sb3.append(" hasShowTime ");
            sb3.append(i);
            ALog.d("UpdateRedDotInfoManager", StringBuilderCache.release(sb3));
        }
    }

    @Override // com.ss.android.ugc.aweme.main.service.IAppUpdateService
    public final void showUpdateDialog(C19765312Eu updateInfoData, C12F1 requestScene) {
        Intrinsics.checkNotNullParameter(updateInfoData, "updateInfoData");
        Intrinsics.checkNotNullParameter(requestScene, "requestScene");
        CommonUpdateDialogKt.LIZ(updateInfoData, requestScene, null);
    }

    @Override // com.ss.android.ugc.aweme.main.service.IAppUpdateService
    public final void checkForUpdateNew(IBDNetworkTagContextProvider provider, boolean z) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        UpdateManager.LIZ(UpdateManager.LIZ, provider, z, 0, false, 12);
    }

    @Override // com.ss.android.ugc.aweme.main.service.IAppUpdateService
    public final void checkUpdateForPay(IBDNetworkTagContextProvider provider, final C12F0 c12f0) {
        Observable<UpdateInfoModel> observableSubscribeOn;
        Observable<UpdateInfoModel> observableObserveOn;
        Intrinsics.checkNotNullParameter(provider, "provider");
        UpdateManager.LIZ.getClass();
        UpdateLogKt.LJI("check update for pay", null);
        UpdateManager.LJIILLIIL(0, "precheck_for_pay", null);
        UpdateCheckApi.LIZ.getClass();
        Observable<UpdateInfoModel> observableLIZ = C19770712Gw.LIZ(C103K.LIZ(), UpdateManager.LIZJ(), provider, 0);
        if (observableLIZ != null && (observableSubscribeOn = observableLIZ.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
            observableObserveOn.subscribe(new Observer<UpdateInfoModel>() { // from class: X.12Ex
                @Override // io.reactivex.Observer
                public final void onComplete() {
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    C12F0 c12f02 = c12f0;
                    if (c12f02 != null) {
                        c12f02.canOpenDialog(false, "request api error");
                    }
                    int iLIZ = C819590Vyk.LIZ(AppContextManager.INSTANCE.getApplicationContext(), e);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("pay update info fetch error ");
                    sb.append(iLIZ);
                    sb.append(' ');
                    sb.append(e.getMessage());
                    UpdateLogKt.LJI(StringBuilderCache.release(sb), null);
                    HashMap map = new HashMap();
                    map.put("errorCode", String.valueOf(iLIZ));
                    String message = e.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    map.put("errorMsg", message);
                    UpdateManager.LIZ.getClass();
                    UpdateManager.LJIILLIIL(0, "check_for_pay", map);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }

                @Override // io.reactivex.Observer
                public final void onNext(UpdateInfoModel updateInfoModel) {
                    int iIntValue;
                    boolean z;
                    String str;
                    Integer numLJ;
                    UpdateInfoModel t2 = updateInfoModel;
                    Intrinsics.checkNotNullParameter(t2, "t");
                    UpdateLogKt.LJI("pay update info reach", t2.LJJLIIIJLJLI());
                    UpdateManager.LIZ.getClass();
                    UpdateManager.LJIILLIIL(0, "check_for_pay", null);
                    C19765312Eu c19765312EuLJJLIIIJLJLI = t2.LJJLIIIJLJLI();
                    UpdateManager.LIZJ = c19765312EuLJJLIIIJLJLI;
                    if (c19765312EuLJJLIIIJLJLI != null && (numLJ = c19765312EuLJJLIIIJLJLI.LJ()) != null) {
                        iIntValue = numLJ.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    Keva repo = Keva.getRepo("update_version_repo");
                    if (iIntValue == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    UpdateManager.LJII = z;
                    repo.storeInt("force_update", iIntValue);
                    C12F0 c12f02 = c12f0;
                    Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                    String str2 = "";
                    if (currentActivity != null && !currentActivity.isFinishing()) {
                        if (UpdateManager.LJIIIZ) {
                            str = "update dialog showed";
                        } else if (UpdateManager.LJIILJJIL()) {
                            str = "";
                        } else {
                            str = "version not out";
                        }
                    } else {
                        str = "activity is null or finishing";
                    }
                    if (!Intrinsics.areEqual(str, "")) {
                        if (c12f02 != null) {
                            c12f02.canOpenDialog(false, str);
                        }
                        UpdateLogKt.LJ(str);
                        return;
                    }
                    Intrinsics.checkNotNull(currentActivity, "null cannot be cast to non-null type android.content.Context");
                    UpdateNotifyDialog updateNotifyDialog = new UpdateNotifyDialog(currentActivity, UpdateManager.LJII, true, "pay", 0);
                    UpdateLogKt.LJFF("show dialog in pay page");
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(updateNotifyDialog, new ADListenerS720S0100000_39(c12f02, 10));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(updateNotifyDialog);
                    if (c12f02 != null) {
                        c12f02.canOpenDialog(true, "");
                    }
                    UpdateManager.LJIIIZ = true;
                    HashMap map = new HashMap();
                    String strLJFF = UpdateManager.LJFF();
                    if (strLJFF != null) {
                        str2 = strLJFF;
                    }
                    map.put("download_url", str2);
                    UpdateManager.LJIILLIIL(0, "show_for_pay", map);
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.main.service.IAppUpdateService
    public final InterfaceC19768512Ga requestUpdateInfoAndShowDialog(IBDNetworkTagContextProvider provider, C12F1 requestScene, C19768612Gb requestParams) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(requestScene, "requestScene");
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        return C12GW.LIZ(provider, requestScene, requestParams.LIZ, requestParams.LIZIZ, requestParams.LIZJ, requestParams.LIZLLL, requestParams.LJ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.main.service.IAppUpdateService
    public final void onForceAppUpdate(final String str, final Activity activity, AlertDialog alertDialog, final Function1<? super AlertDialog, Unit> setForeUpdateDialog) {
        Intrinsics.checkNotNullParameter(setForeUpdateDialog, "setForeUpdateDialog");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = alertDialog;
        if (activity != null) {
            TimonTransmit.android_app_Activity_runOnUiThread(activity, new Runnable() { // from class: com.ss.android.ugc.aweme.impl.AppUpdateService.onForceAppUpdate.1
                public CallbackRunnable _d_p;

                /* JADX WARN: Type inference failed for: r0v16, types: [T, com.bytedance.ies.uikit.dialog.AlertDialog] */
                @Override // java.lang.Runnable
                public final void run() {
                    Button button;
                    if (objectRef.element == null) {
                        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
                        builder.setMessage(str);
                        builder.setPositiveButton(R.string.__res_0x7f114fd2, (DialogInterface.OnClickListener) null);
                        builder.setNegativeButton(R.string.__res_0x7f110cca, new ACListenerS103S0300000_19(objectRef, setForeUpdateDialog, activity, 2));
                        objectRef.element = builder.create();
                        setForeUpdateDialog.invoke(objectRef.element);
                        AlertDialog alertDialog2 = objectRef.element;
                        if (alertDialog2 != null) {
                            alertDialog2.setCancelable(false);
                        }
                    }
                    if (objectRef.element != null) {
                        MobClickCombiner.onEvent(activity, "force_update_popup", "show");
                        AlertDialog alertDialog3 = objectRef.element;
                        if (alertDialog3 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(alertDialog3);
                        }
                        AlertDialog alertDialog4 = objectRef.element;
                        if (alertDialog4 != null && (button = alertDialog4.getButton(-1)) != null) {
                            final Activity activity2 = activity;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.impl.AppUpdateService.onForceAppUpdate.1.2
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    ViewEventTracker.onViewClick(view);
                                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                        LIZ(this, view);
                                    } else {
                                        OperateMonitor.onClick(view, AnonymousClass2.class.getName());
                                        LIZ(this, view);
                                    }
                                }

                                public static void LIZ(AnonymousClass2 anonymousClass2, View view) {
                                    String simpleName;
                                    MobClickCombiner.onEvent(activity2, "force_update_popup", "confirm");
                                    UpdateHelper.LJIIIIZZ();
                                    UpdateHelper updateHelper = UpdateHelper.LJJJ;
                                    AnonymousClass1204 anonymousClass1204 = updateHelper.LJ;
                                    if (anonymousClass1204 != null) {
                                        anonymousClass1204.sendEmptyMessage(11);
                                    }
                                    File fileLJII = updateHelper.LJII();
                                    if (fileLJII != null) {
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(C530400KkN.LIZ(activity2, fileLJII), DownloadConstants.MIME_APK);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity2, intent);
                                    } else {
                                        updateHelper.LJIJJ(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.impl.AppUpdateService.onForceAppUpdate.1.2.1
                                            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                                            public final int triggerType() {
                                                return 1;
                                            }
                                        }, true);
                                        IESUIUtils.displayToast(activity2, R.string.__res_0x7f1132df);
                                    }
                                    try {
                                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                            String strLIZ = v2.LIZ();
                                            StringBuilder sb = new StringBuilder();
                                            sb.append(System.currentTimeMillis());
                                            sb.append(",2,");
                                            sb.append(anonymousClass2.toString());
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
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.im.AppUpdateService$onForceAppUpdate$1$2", "com_ss_android_ugc_aweme_impl_AppUpdateService$onForceAppUpdate$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                }
                            });
                        }
                    }
                }
            });
        }
    }
}
