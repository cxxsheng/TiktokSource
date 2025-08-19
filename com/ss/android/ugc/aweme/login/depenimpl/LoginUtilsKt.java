package com.ss.android.ugc.aweme.login.depenimpl;

import X.C812010VmW;
import X.C812020VmX;
import X.C812030VmY;
import X.C812040VmZ;
import X.C812050Vma;
import X.C812060Vmb;
import X.C812070Vmc;
import X.C812080Vmd;
import X.C812090Vme;
import X.C812100Vmf;
import X.C812110Vmg;
import X.C812120Vmh;
import X.C812130Vmi;
import X.C812140Vmj;
import X.C812150Vmk;
import X.C812160Vml;
import X.InterfaceC812000VmV;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.common.applog.AppLog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.experiment.AccountListenerTypeManager;
import com.ss.android.ugc.aweme.account.experiment.AccountLoginConsumeSettings;
import com.ss.android.ugc.aweme.account.experiment.AccountLoginSuccessThreadPart2Experiment;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.model.AccountListenerWorkType;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorListService;
import com.ss.android.ugc.aweme.commercialize.anchor.IAnchorListManager;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoRequest;
import com.ss.android.ugc.aweme.live.ILive;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.settings.LiveSDKSettingManager;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import com.ss.android.ugc.aweme.requesttask.p0.FetchUnifiedSettingRequest;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.services.video.ISyncToBeautyMeService;
import com.ss.android.ugc.aweme.setting.SettingManager;
import com.ss.android.ugc.aweme.setting.model.AwemeSettings;
import com.ss.android.ugc.aweme.specact.legacy.FestivalRequestImpl;
import com.ss.android.ugc.aweme.specact.legacy.IFestivalRequest;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS544S0200000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes13.dex */
public final class LoginUtilsKt {
    public static final C812160Vml LIZ = new InterfaceC812000VmV() { // from class: X.0Vml
        @Override // X.InterfaceC812000VmV
        public final String getListenerTag() {
            return "noticeManagerCallBack";
        }

        @Override // X.InterfaceC812000VmV
        public final AccountListenerParam getListenerParam() {
            return C812020VmX.LIZ();
        }

        @Override // X.InterfaceC812000VmV
        public final void LIZ(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            NoticeManager.LIZJ().clearNoticeCountMessage();
        }
    };
    public static final C812040VmZ LIZIZ = new InterfaceC812000VmV() { // from class: X.0VmZ
        @Override // X.InterfaceC812000VmV
        public final String getListenerTag() {
            return "updateAppLogSessionCallBack";
        }

        @Override // X.InterfaceC812000VmV
        public final AccountListenerParam getListenerParam() {
            return C812020VmX.LIZ();
        }

        @Override // X.InterfaceC812000VmV
        public final void LIZ(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            try {
                String curUserId = AccountProxyService.userService().getCurUserId();
                Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
                AppLog.setUserId(Long.parseLong(curUserId));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.log4.depenimpl.LoginUtilsKt$updateAppLogSessionCallBack$1", "act", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
            }
            AppLog.setSessionKey(AccountProxyService.userService().getSessionKey());
        }
    };
    public static final C812150Vmk LIZJ = new InterfaceC812000VmV() { // from class: X.0Vmk
        @Override // X.InterfaceC812000VmV
        public final String getListenerTag() {
            return "liveCanLiveCallBack";
        }

        @Override // X.InterfaceC812000VmV
        public final AccountListenerParam getListenerParam() {
            return C812020VmX.LIZ();
        }

        @Override // X.InterfaceC812000VmV
        public final void LIZ(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            SettingManager.inst().addListener(new SettingManager.SetSettingCallback() { // from class: X.0Vmu
                @Override // com.ss.android.ugc.aweme.setting.SettingManager.SetSettingCallback
                public final void setServerSetting(AwemeSettings awemeSettings) {
                    C2270671DnS.LIZ(AppContextManager.INSTANCE.getApplicationContext());
                    ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
                    if (iLiveOuterServiceLLLLLLIL != null && iLiveOuterServiceLLLLLLIL.LLJJJJ() != null) {
                        awemeSettings.getClass();
                        if (SettingsManager.getInstance().getBooleanValue("can_be_live_podcast", false)) {
                            C2322291FoW.LIZ.getClass();
                            C2322291FoW.LIZIZ = true;
                        }
                    }
                }
            });
        }
    };
    public static final C812060Vmb LIZLLL = new InterfaceC812000VmV() { // from class: X.0Vmb
        @Override // X.InterfaceC812000VmV
        public final String getListenerTag() {
            return "reFetchSettingsCallBack";
        }

        @Override // X.InterfaceC812000VmV
        public final AccountListenerParam getListenerParam() {
            return C812020VmX.LIZ();
        }

        @Override // X.InterfaceC812000VmV
        public final void LIZ(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Lego.Transaction transaction = Lego.INSTANCE.transaction();
            transaction.add((LegoRequest) new FetchUnifiedSettingRequest("after_login"));
            transaction.commit();
        }
    };
    public static final C812100Vmf LJ = new InterfaceC812000VmV() { // from class: X.0Vmf
        @Override // X.InterfaceC812000VmV
        public final String getListenerTag() {
            return "checkInCallBack";
        }

        @Override // X.InterfaceC812000VmV
        public final AccountListenerParam getListenerParam() {
            return C812020VmX.LIZ();
        }

        @Override // X.InterfaceC812000VmV
        public final void LIZ(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            AccountProxyService.userService().checkIn();
        }
    };
    public static final C812140Vmj LJFF = new InterfaceC812000VmV() { // from class: X.0Vmj
        @Override // X.InterfaceC812000VmV
        public final String getListenerTag() {
            return "festivalCallBack";
        }

        @Override // X.InterfaceC812000VmV
        public final AccountListenerParam getListenerParam() {
            return C812020VmX.LIZ();
        }

        @Override // X.InterfaceC812000VmV
        public final void LIZ(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            IFestivalRequest iFestivalRequestLIZJ = FestivalRequestImpl.LIZJ();
            if (iFestivalRequestLIZJ != null) {
                iFestivalRequestLIZJ.LIZIZ("", "", "", "", "", "", true, bundle.getBoolean("is_from_coin_pendant", false), true);
            }
        }
    };
    public static final LoginUtilsKt$imCallBack$1 LJI = new InterfaceC812000VmV() { // from class: com.ss.android.ugc.aweme.login.depenimpl.LoginUtilsKt$imCallBack$1
        @Override // X.InterfaceC812000VmV
        public final String getListenerTag() {
            return "imCallBack";
        }

        @Override // X.InterfaceC812000VmV
        public final AccountListenerParam getListenerParam() {
            return C812020VmX.LIZ();
        }

        @Override // X.InterfaceC812000VmV
        public final void LIZ(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new LoginUtilsKt$imCallBack$1$action$1(null), 2, null);
        }
    };
    public static final C812070Vmc LJII = new InterfaceC812000VmV() { // from class: X.0Vmc
        @Override // X.InterfaceC812000VmV
        public final String getListenerTag() {
            return "sharePrefCacheCallBack";
        }

        @Override // X.InterfaceC812000VmV
        public final AccountListenerParam getListenerParam() {
            return C812020VmX.LIZ();
        }

        @Override // X.InterfaceC812000VmV
        public final void LIZ(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            SharePrefCache.inst().getTodayVideoPlayTime().LIZLLL(0L, false);
            if (SharePrefCache.inst().getIsFirstLaunch().getCache().booleanValue()) {
                SharePrefCache.inst().getIsFirstLaunch().LIZLLL(Boolean.FALSE, false);
            }
        }
    };
    public static final C812080Vmd LJIIIIZZ = new InterfaceC812000VmV() { // from class: X.0Vmd
        @Override // X.InterfaceC812000VmV
        public final String getListenerTag() {
            return "liveOuterServiceCallBack";
        }

        @Override // X.InterfaceC812000VmV
        public final AccountListenerParam getListenerParam() {
            return C812020VmX.LIZ();
        }

        @Override // X.InterfaceC812000VmV
        public final void LIZ(Bundle bundle) {
            ILive live;
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
            if (iLiveOuterServiceLLLLLLIL != null && (live = iLiveOuterServiceLLLLLLIL.getLive()) != null) {
                live.refreshLoginState();
            }
        }
    };
    public static final LoginUtilsKt$anchorListManagerCallBack$1 LJIIIZ = new InterfaceC812000VmV() { // from class: com.ss.android.ugc.aweme.login.depenimpl.LoginUtilsKt$anchorListManagerCallBack$1
        @Override // X.InterfaceC812000VmV
        public final String getListenerTag() {
            return "anchorListManagerCallBack";
        }

        @Override // X.InterfaceC812000VmV
        public final AccountListenerParam getListenerParam() {
            return C812020VmX.LIZ();
        }

        @Override // X.InterfaceC812000VmV
        public final void LIZ(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            IAnchorListManager iAnchorListManagerLJIIIIZZ = AnchorListService.LJIIIIZZ();
            if (iAnchorListManagerLJIIIIZZ != null) {
                iAnchorListManagerLJIIIIZZ.LJI(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.login.depenimpl.LoginUtilsKt$anchorListManagerCallBack$1$action$1
                    @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                    public final int triggerType() {
                        return 1;
                    }
                });
            }
        }
    };
    public static final C812050Vma LJIIJ = new InterfaceC812000VmV() { // from class: X.0Vma
        @Override // X.InterfaceC812000VmV
        public final String getListenerTag() {
            return "syncLiveSDKSettingsCallBack";
        }

        @Override // X.InterfaceC812000VmV
        public final AccountListenerParam getListenerParam() {
            return C812020VmX.LIZ();
        }

        @Override // X.InterfaceC812000VmV
        public final void LIZ(Bundle bundle) {
            LiveSDKSettingManager liveSDKSettingManager;
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            if (LiveOuterService.LLLLLLIL().LLJJJJ() != null && (liveSDKSettingManager = LiveSDKSettingManager.LIZIZ) != null) {
                liveSDKSettingManager.LIZJ(AppContextManager.INSTANCE.getApplicationContext(), false);
            }
        }
    };
    public static final C812010VmW LJIIJJI = new InterfaceC812000VmV() { // from class: X.0VmW
        @Override // X.InterfaceC812000VmV
        public final String getListenerTag() {
            return "syncLiveDynamicStrategyCallBack";
        }

        @Override // X.InterfaceC812000VmV
        public final AccountListenerParam getListenerParam() {
            AccountListenerWorkType accountListenerWorkType;
            if (AccountLoginSuccessThreadPart2Experiment.LIZ() != 2 && AccountLoginSuccessThreadPart2Experiment.LIZ() != 4) {
                accountListenerWorkType = AccountListenerWorkType.DURING_LOGIN_MAIN_THREAD;
            } else {
                accountListenerWorkType = AccountListenerWorkType.AFTER_LOGIN_WORKER_THREAD;
            }
            return new AccountListenerParam(accountListenerWorkType);
        }

        @Override // X.InterfaceC812000VmV
        public final void LIZ(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            ILive live = LiveOuterService.LLLLLLIL().getLive();
            if (live != null) {
                live.updateDynamicStrategyInfo();
            }
        }
    };
    public static final C812110Vmg LJIIL = new InterfaceC812000VmV() { // from class: X.0Vmg
        @Override // X.InterfaceC812000VmV
        public final String getListenerTag() {
            return "userUtilsCallBack";
        }

        @Override // X.InterfaceC812000VmV
        public final AccountListenerParam getListenerParam() {
            return C812020VmX.LIZ();
        }

        @Override // X.InterfaceC812000VmV
        public final void LIZ(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            C10W6.LIZ = null;
        }
    };
    public static final C812120Vmh LJIILIIL = new InterfaceC812000VmV() { // from class: X.0Vmh
        @Override // X.InterfaceC812000VmV
        public final String getListenerTag() {
            return "xiaoyiLoginTriggerCallBack";
        }

        @Override // X.InterfaceC812000VmV
        public final AccountListenerParam getListenerParam() {
            return C812020VmX.LIZ();
        }

        @Override // X.InterfaceC812000VmV
        public final void LIZ(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            C463930I1c.LIZIZ();
        }
    };
    public static final C812090Vme LJIILJJIL = new InterfaceC812000VmV() { // from class: X.0Vme
        @Override // X.InterfaceC812000VmV
        public final String getListenerTag() {
            return "profileServiceCallBack";
        }

        @Override // X.InterfaceC812000VmV
        public final AccountListenerParam getListenerParam() {
            return C812020VmX.LIZ();
        }

        @Override // X.InterfaceC812000VmV
        public final void LIZ(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            C19512111Fk.LIZIZ.getAccountService().LIZ(bundle);
        }
    };
    public static final C812130Vmi LJIILL = new InterfaceC812000VmV() { // from class: X.0Vmi
        @Override // X.InterfaceC812000VmV
        public final String getListenerTag() {
            return "ugUndertakeFrameCallBack";
        }

        @Override // X.InterfaceC812000VmV
        public final AccountListenerParam getListenerParam() {
            return C812020VmX.LIZ();
        }

        @Override // X.InterfaceC812000VmV
        public final void LIZ(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            C1108620eqX c1108620eqX = C1108620eqX.LIZ;
            C1108620eqX.LIZIZ(bundle);
        }
    };
    public static final C812030VmY LJIILLIIL = new InterfaceC812000VmV() { // from class: X.0VmY
        @Override // X.InterfaceC812000VmV
        public final String getListenerTag() {
            return "refreshBeautyMeAccountStatusCallBack";
        }

        @Override // X.InterfaceC812000VmV
        public final AccountListenerParam getListenerParam() {
            return C812020VmX.LIZ();
        }

        @Override // X.InterfaceC812000VmV
        public final void LIZ(Bundle bundle) {
            IAVPublishService iAVPublishServicePublishService;
            ISyncToBeautyMeService iSyncToBeautyMeServiceCreationSyncService;
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            try {
                IExternalService orNull = IExternalService.Companion.getOrNull();
                if (orNull != null && (iAVPublishServicePublishService = orNull.publishService()) != null && (iSyncToBeautyMeServiceCreationSyncService = iAVPublishServicePublishService.creationSyncService()) != null) {
                    iSyncToBeautyMeServiceCreationSyncService.refreshBeautyMeAccountStatus();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.log4.depenimpl.LoginUtilsKt$refreshBeautyMeAccountStatusCallBack$1", "act", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    };
    public static final Lazy LJIIZILJ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(760));

    @JvmStatic
    public static final void LIZIZ(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        AccountLoginConsumeSettings.LIZ.LIZ("login_utils_login", new ALambdaS850S0100000_19(bundle, 523));
    }

    @JvmStatic
    public static final void LIZ(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        List list = (List) LJIIZILJ.getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            InterfaceC812000VmV interfaceC812000VmV = (InterfaceC812000VmV) obj;
            AccountListenerWorkType accountListenerWorkType = interfaceC812000VmV.getListenerParam().LIZ;
            AccountListenerWorkType accountListenerWorkType2 = AccountListenerWorkType.AFTER_LOGIN_WORKER_THREAD;
            if ((accountListenerWorkType == accountListenerWorkType2 && AccountListenerTypeManager.LIZIZ(interfaceC812000VmV.getListenerTag(), AccountListenerTypeManager.Type.AFTER_LOGIN, interfaceC812000VmV.getListenerParam().LIZ)) || AccountListenerTypeManager.LIZ(interfaceC812000VmV.getListenerTag(), AccountListenerTypeManager.Type.AFTER_LOGIN, accountListenerWorkType2)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            InterfaceC812000VmV interfaceC812000VmV2 = (InterfaceC812000VmV) it.next();
            AccountLoginConsumeSettings accountLoginConsumeSettings = AccountLoginConsumeSettings.LIZ;
            AccountLoginConsumeSettings.LIZIZ("login_utils_login_listener", interfaceC812000VmV2.getListenerTag(), interfaceC812000VmV2.getListenerParam().LIZ.name(), new ALambdaS544S0200000_19(interfaceC812000VmV2, bundle, 77));
        }
    }
}
