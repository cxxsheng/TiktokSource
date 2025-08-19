package com.ss.android.ugc.aweme.specact.f2;

import X.C0UTH;
import X.C1107600eot;
import X.C1108560eqR;
import X.C1108820eqr;
import X.C1108830eqs;
import X.C1109350eri;
import X.C1125720fI7;
import X.C1140990fgk;
import X.C1GSE;
import X.C21643319gK;
import X.C2184181ATl;
import X.C2310611FPs;
import X.C980360bVf;
import X.InterfaceC1108810eqq;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.storage.utils.NativeProviderFactory;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.ss.android.agilelogger.ALog;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.global.config.settings.pojo.ActivityCardResource;
import com.ss.android.ugc.aweme.global.config.settings.pojo.UgAwemeActivitySetting;
import com.ss.android.ugc.aweme.specact.activityButton.ActivityButtonResourceManager;
import com.ss.android.ugc.aweme.specact.activityButton.IActivityButtonResourceManager;
import com.ss.android.ugc.aweme.specact.activitycard.ActivityCardResourceStore;
import com.ss.android.ugc.aweme.specact.f2.AdRewardResponse;
import com.ss.android.ugc.aweme.specact.f2.GrantAdRewardResponse;
import com.ss.android.ugc.aweme.specact.f2.KproActivityResponse;
import com.ss.android.ugc.aweme.specact.f2.KproPopupRequestManager;
import com.ss.android.ugc.aweme.specact.f2.KproPopupRequestManager$polling$1;
import com.ss.android.ugc.aweme.specact.legacy.FestivalRequestImpl;
import com.ss.android.ugc.aweme.specact.legacy.ISpecActService;
import com.ss.android.ugc.aweme.specact.legacy.SpecActServiceImpl;
import com.ss.android.ugc.aweme.specact.pendant.manager.FeedPendantSettingsHolder;
import com.ss.android.ugc.aweme.specact.pendant.manager.Reason;
import com.ss.android.ugc.aweme.specact.pendant.sync.PendantSyncData;
import com.ss.android.ugc.aweme.ug.CoinStrategyParamsServiceImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.api.coin.ICoinService;
import com.ss.android.ugc.campaign.api.coin.awardpendant.IBigAwardService;
import com.ss.android.ugc.campaign.coin.awardpendant.service.BigAwardServiceImpl;
import com.ss.android.ugc.campaign.coin.manager.CoinGlobalManager;
import com.ss.android.ugc.campaign.host.CoinServiceImpl;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes19.dex */
public final class KproPopupRequestManager implements IKproPopupRequestService {
    public static volatile KproPopupRequestManager LJIIIIZZ;
    public volatile KproActivityResponse LIZLLL;
    public C980360bVf LJFF;
    public long LJII;
    public final long LIZ = 3600;
    public long LIZIZ = 3600;
    public final String LIZJ = "KproPopupRequestManager";
    public final KproPopupApi LJ = (KproPopupApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(KproPopupApi.class);
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy((KproPopupRequestManager$keva$2) new Function0<Keva>() { // from class: com.ss.android.ugc.aweme.specact.f2.KproPopupRequestManager$keva$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Keva invoke() {
            return Keva.getRepo("KproPopupRequestManager");
        }
    });

    public static KproPopupRequestManager LIZIZ() {
        if (LJIIIIZZ == null) {
            synchronized (KproPopupRequestManager.class) {
                if (LJIIIIZZ == null) {
                    LJIIIIZZ = new KproPopupRequestManager();
                }
            }
        }
        return LJIIIIZZ;
    }

    @Override // com.ss.android.ugc.aweme.specact.f2.IKproPopupRequestService
    public final KproActivityResponse getCurrentActivityResponse() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.specact.f2.IKproPopupRequestService
    public final int getSettingVersion() {
        return ((Keva) this.LJI.getValue()).getInt("settingVersion", 0);
    }

    public static IKproPopupRequestService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IKproPopupRequestService.class, false);
        if (serviceFromMap != null) {
            return (IKproPopupRequestService) serviceFromMap;
        }
        return LIZIZ();
    }

    public static void LJ() {
        EventBusWrapper.postSticky(new KproActivityResponse(new C1108820eqr(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null)));
    }

    public static void LIZJ(int i) {
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (!(currentActivity instanceof FragmentActivity)) {
            currentActivity = null;
        }
        C2310611FPs.LIZ(currentActivity, i, "pendant_activity_settings_sync", new LinkedHashMap());
    }

    @Override // com.ss.android.ugc.aweme.specact.f2.IKproPopupRequestService
    public final void request(boolean z) {
        doAwemeSettingRequest(false, null, false, false, true, "", "", "", "", "", "", null, false, false);
    }

    @Override // com.ss.android.ugc.aweme.specact.f2.IKproPopupRequestService
    public final void onActivitySettingFailed(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        if (StringsKt__StringsKt.contains$default((CharSequence) throwable.toString(), (CharSequence) "ERR_TTNET_TRAFFIC_CONTROL_DROP", false, 2, (Object) null)) {
            LJ();
        }
        Reason reason = C1108560eqR.LIZ;
        C1108560eqR.LIZ(Reason.NO_ACTIVITY_SETTINGS);
        ALog.d(this.LIZJ, "onActivitySettingFailed");
        LIZJ(1);
        long j = this.LIZIZ;
        this.LIZIZ = j;
        C980360bVf c980360bVf = this.LJFF;
        if (c980360bVf != null) {
            c980360bVf.LIZ();
        }
        C980360bVf c980360bVf2 = new C980360bVf();
        this.LJFF = c980360bVf2;
        c980360bVf2.LIZIZ(j * 1000, new KproPopupRequestManager$polling$1(this));
    }

    @Override // com.ss.android.ugc.aweme.specact.f2.IKproPopupRequestService
    public final void processUpdateCommand(PendantSyncData lifeNoticeStruct) {
        long jLongValue;
        Long onlineVersion;
        Intrinsics.checkNotNullParameter(lifeNoticeStruct, "lifeNoticeStruct");
        Long onlineVersion2 = lifeNoticeStruct.getOnlineVersion();
        if (onlineVersion2 != null) {
            long jLongValue2 = onlineVersion2.longValue();
            UgAwemeActivitySetting ugAwemeActivitySettingLIZ = FeedPendantSettingsHolder.LIZ();
            if (ugAwemeActivitySettingLIZ != null && (onlineVersion = ugAwemeActivitySettingLIZ.getOnlineVersion()) != null) {
                jLongValue = onlineVersion.longValue();
            } else {
                jLongValue = 0;
            }
            if (jLongValue2 < jLongValue) {
                return;
            }
        }
        doAwemeSettingRequest(true, String.valueOf(lifeNoticeStruct.getResourceType()), true, false, true, "", "", "", "", "", "", null, false, false);
    }

    @Override // com.ss.android.ugc.aweme.specact.f2.IKproPopupRequestService
    public final void onActivitySettingSucceed(KproActivityResponse response) {
        String strLJIJ;
        int iIntValue;
        long jLongValue;
        C2184181ATl[] c2184181ATlArrLJIIJ;
        C1140990fgk[] c1140990fgkArrLIZJ;
        IActivityButtonResourceManager iActivityButtonResourceManagerLIZIZ;
        C21643319gK[] c21643319gKArrLIZ;
        final ActivityCardResource[] activityCardResourceArrLIZIZ;
        JsonObject jsonObjectLJI;
        C1108820eqr c1108820eqrLJJLIIIJLJLI;
        JsonObject jsonObjectLJI2;
        C1108830eqs c1108830eqsLJFF;
        Long lLJIIIIZZ;
        Integer numLJIILIIL;
        C1107600eot c1107600eotLIZLLL;
        Intrinsics.checkNotNullParameter(response, "response");
        C1108820eqr c1108820eqrLJJLIIIJLJLI2 = response.LJJLIIIJLJLI();
        C1125720fI7 c1125720fI7LJII = null;
        if (c1108820eqrLJJLIIIJLJLI2 != null && (c1107600eotLIZLLL = c1108820eqrLJJLIIIJLJLI2.LIZLLL()) != null) {
            strLJIJ = c1107600eotLIZLLL.LJIJ();
        } else {
            strLJIJ = null;
        }
        if (Intrinsics.areEqual(strLJIJ, "pendant")) {
            CoinGlobalManager.LIZ().eventShowFunnel("kpro_activity_response", "stick");
        }
        C1108820eqr c1108820eqrLJJLIIIJLJLI3 = response.LJJLIIIJLJLI();
        if (c1108820eqrLJJLIIIJLJLI3 != null && (numLJIILIIL = c1108820eqrLJJLIIIJLJLI3.LJIILIIL()) != null) {
            iIntValue = numLJIILIIL.intValue();
        } else {
            iIntValue = 0;
        }
        String str = this.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onActivitySettingSucceed，version=");
        sb.append(iIntValue);
        ALog.d(str, StringBuilderCache.release(sb));
        ICoinService iCoinServiceLJIIIZ = CoinServiceImpl.LJIIIZ();
        if (iCoinServiceLJIIIZ != null) {
            iCoinServiceLJIIIZ.LIZIZ(response);
        }
        this.LJII = System.currentTimeMillis();
        C1108820eqr c1108820eqrLJJLIIIJLJLI4 = response.LJJLIIIJLJLI();
        if (c1108820eqrLJJLIIIJLJLI4 != null && (lLJIIIIZZ = c1108820eqrLJJLIIIJLJLI4.LJIIIIZZ()) != null) {
            jLongValue = lLJIIIIZZ.longValue();
        } else {
            jLongValue = this.LIZ;
        }
        this.LIZIZ = jLongValue;
        C980360bVf c980360bVf = this.LJFF;
        if (c980360bVf != null) {
            c980360bVf.LIZ();
        }
        C980360bVf c980360bVf2 = new C980360bVf();
        this.LJFF = c980360bVf2;
        c980360bVf2.LIZIZ(jLongValue * 1000, new KproPopupRequestManager$polling$1(this));
        this.LIZLLL = response;
        WeakReference<LifecycleOwner> weakReference = GlobalPopupManager.LIZ;
        GlobalPopupManager.LJFF("GlobalPopupManager [dealGlobalPopupData]");
        C1108820eqr c1108820eqrLJJLIIIJLJLI5 = response.LJJLIIIJLJLI();
        if (c1108820eqrLJJLIIIJLJLI5 != null && (c1108830eqsLJFF = c1108820eqrLJJLIIIJLJLI5.LJFF()) != null) {
            C1109350eri c1109350eri = GlobalPopupManager.LIZIZ;
            c1109350eri.LIZIZ(c1108830eqsLJFF.LIZIZ());
            c1109350eri.LIZLLL = c1108830eqsLJFF.LIZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("GlobalPopupManager [dealGlobalPopupData]: popupIds = ");
            Enumeration<String> enumerationKeys = c1109350eri.LIZJ.keys();
            Intrinsics.checkNotNullExpressionValue(enumerationKeys, "keys(...)");
            ArrayList list = Collections.list(enumerationKeys);
            Intrinsics.checkNotNullExpressionValue(list, "list(...)");
            sb2.append(list);
            GlobalPopupManager.LJFF(StringBuilderCache.release(sb2));
        }
        ISpecActService iSpecActServiceLJIILJJIL = SpecActServiceImpl.LJIILJJIL();
        C1108820eqr c1108820eqrLJJLIIIJLJLI6 = response.LJJLIIIJLJLI();
        if (c1108820eqrLJJLIIIJLJLI6 != null) {
            c2184181ATlArrLJIIJ = c1108820eqrLJJLIIIJLJLI6.LJIIJ();
        } else {
            c2184181ATlArrLJIIJ = null;
        }
        iSpecActServiceLJIILJJIL.LJI(c2184181ATlArrLJIIJ);
        ISpecActService iSpecActServiceLJIILJJIL2 = SpecActServiceImpl.LJIILJJIL();
        C1108820eqr c1108820eqrLJJLIIIJLJLI7 = response.LJJLIIIJLJLI();
        if (c1108820eqrLJJLIIIJLJLI7 != null) {
            c1140990fgkArrLIZJ = c1108820eqrLJJLIIIJLJLI7.LIZJ();
        } else {
            c1140990fgkArrLIZJ = null;
        }
        iSpecActServiceLJIILJJIL2.LJIIIZ(c1140990fgkArrLIZJ);
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IActivityButtonResourceManager.class, false);
        if (serviceFromMap != null) {
            iActivityButtonResourceManagerLIZIZ = (IActivityButtonResourceManager) serviceFromMap;
        } else {
            iActivityButtonResourceManagerLIZIZ = ActivityButtonResourceManager.LIZIZ();
        }
        C1108820eqr c1108820eqrLJJLIIIJLJLI8 = response.LJJLIIIJLJLI();
        if (c1108820eqrLJJLIIIJLJLI8 != null) {
            c21643319gKArrLIZ = c1108820eqrLJJLIIIJLJLI8.LIZ();
        } else {
            c21643319gKArrLIZ = null;
        }
        iActivityButtonResourceManagerLIZIZ.onSettingsCallback(c21643319gKArrLIZ);
        LIZLLL(response, false);
        boolean z = ActivityCardResourceStore.LIZ;
        C1108820eqr c1108820eqrLJJLIIIJLJLI9 = response.LJJLIIIJLJLI();
        if (c1108820eqrLJJLIIIJLJLI9 != null) {
            activityCardResourceArrLIZIZ = c1108820eqrLJJLIIIJLJLI9.LIZIZ();
        } else {
            activityCardResourceArrLIZIZ = null;
        }
        ActivityCardResourceStore.LIZIZ = activityCardResourceArrLIZIZ;
        ActivityCardResourceStore.LIZ = true;
        Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0eqt
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    ActivityCardResourceStore.LIZLLL.storeString("activity_card_resource_setting", ((Gson) ActivityCardResourceStore.LJ.getValue()).toJson(activityCardResourceArrLIZIZ));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe.act72.ActivityCardResourceStore$storeSettings$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e, "ensure");
                }
            }
        });
        EventBusWrapper.postSticky(response);
        if (iIntValue > getSettingVersion()) {
            ((Keva) this.LJI.getValue()).storeInt("settingVersion", iIntValue);
        }
        try {
            String str2 = this.LIZJ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("setFeinfo ");
            C1108820eqr c1108820eqrLJJLIIIJLJLI10 = response.LJJLIIIJLJLI();
            if (c1108820eqrLJJLIIIJLJLI10 != null) {
                jsonObjectLJI = c1108820eqrLJJLIIIJLJLI10.LJI();
            } else {
                jsonObjectLJI = null;
            }
            sb3.append(jsonObjectLJI);
            ALog.i(str2, StringBuilderCache.release(sb3));
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if (currentActivity != null && (c1108820eqrLJJLIIIJLJLI = response.LJJLIIIJLJLI()) != null && (jsonObjectLJI2 = c1108820eqrLJJLIIIJLJLI.LJI()) != null) {
                NativeProviderFactory.providerNativeStorage(currentActivity).setStorageItem("gold_feature", jsonObjectLJI2.toString(), null, "x.setStorageItem", "");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe.f2.kpr4", "sefei", "java/lang/Exception", ProfileManager.VERSION);
            String str3 = this.LIZJ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("setFeinfoError ");
            sb4.append(e);
            ALog.w(str3, StringBuilderCache.release(sb4));
        }
        IBigAwardService iBigAwardServiceLIZJ = BigAwardServiceImpl.LIZJ();
        C1108820eqr c1108820eqrLJJLIIIJLJLI11 = response.LJJLIIIJLJLI();
        if (c1108820eqrLJJLIIIJLJLI11 != null) {
            c1125720fI7LJII = c1108820eqrLJJLIIIJLJLI11.LJII();
        }
        iBigAwardServiceLIZJ.LIZIZ(c1125720fI7LJII, true);
    }

    @Override // com.ss.android.ugc.aweme.specact.f2.IKproPopupRequestService
    public final void coldSettingRequest(final Function1<? super KproActivityResponse, Unit> onSuccess, final Function1<? super Throwable, Unit> onFail) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        String str = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.specact.f2.KproPopupRequestManager$coldSettingRequest$requestTag$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 0;
            }
        }).second;
        FestivalRequestImpl.LIZJ().LIZ();
        KproPopupApi kproPopupApi = this.LJ;
        Intrinsics.checkNotNull(str);
        kproPopupApi.obtainPopupSettings(str, "3,4,5,6,7,9,10", false, CoinStrategyParamsServiceImpl.LIZ().getLaunchMode(), "", "", "", "", "", "", null).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<KproActivityResponse>() { // from class: X.08Cb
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
                onFail.invoke(e);
            }

            @Override // io.reactivex.Observer
            public final void onNext(KproActivityResponse t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                onSuccess.invoke(t2);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZLLL(KproActivityResponse kproActivityResponse, boolean z) {
        final UgAwemeActivitySetting ugAwemeActivitySettingLJIIJJI;
        boolean z2;
        long jLongValue;
        Long onlineVersion;
        C1108820eqr c1108820eqrLJJLIIIJLJLI = kproActivityResponse.LJJLIIIJLJLI();
        Long resourceId = null;
        Object[] objArr = 0;
        if (c1108820eqrLJJLIIIJLJLI != null) {
            ugAwemeActivitySettingLJIIJJI = c1108820eqrLJJLIIIJLJLI.LJIIJJI();
        } else {
            ugAwemeActivitySettingLJIIJJI = null;
        }
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("processUgPendant() 接口是是否为null = [");
        if (ugAwemeActivitySettingLJIIJJI == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        sb.append(z2);
        sb.append("], fromByteSyncRefresh = [");
        sb.append(z);
        sb.append(']');
        campaignLogger.d("newpendant", StringBuilderCache.release(sb));
        if (ugAwemeActivitySettingLJIIJJI == null) {
            Reason reason = C1108560eqR.LIZ;
            C1108560eqR.LIZ(Reason.NO_ACTIVITY_SETTINGS);
            LIZJ(-1);
            FeedPendantSettingsHolder.LIZIZ = null;
            FeedPendantSettingsHolder.LIZ = true;
            Scheduler schedulerIo = Schedulers.io();
            final Object[] objArr2 = objArr == true ? 1 : 0;
            schedulerIo.scheduleDirect(new Runnable() { // from class: X.0equ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        FeedPendantSettingsHolder.LIZLLL.storeString("aweme_activity_setting", ((Gson) FeedPendantSettingsHolder.LJ.getValue()).toJson(objArr2));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe.pen1.man.FeedPendantSettingsHolder$storeSettings$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(e, "ensure");
                    }
                }
            });
            EventBusWrapper.postSticky(new C0UTH(null));
            return;
        }
        LIZJ(0);
        UgAwemeActivitySetting ugAwemeActivitySettingLIZ = FeedPendantSettingsHolder.LIZ();
        if (z) {
            Long resourceId2 = ugAwemeActivitySettingLJIIJJI.getResourceId();
            if (ugAwemeActivitySettingLIZ != null) {
                resourceId = ugAwemeActivitySettingLIZ.getResourceId();
            }
            if (Intrinsics.areEqual(resourceId2, resourceId)) {
                long jLongValue2 = ugAwemeActivitySettingLJIIJJI.getOnlineVersion().longValue();
                if (ugAwemeActivitySettingLIZ != null && (onlineVersion = ugAwemeActivitySettingLIZ.getOnlineVersion()) != null) {
                    jLongValue = onlineVersion.longValue();
                } else {
                    jLongValue = 0;
                }
                if (jLongValue2 < jLongValue) {
                    Reason reason2 = C1108560eqR.LIZ;
                    C1108560eqR.LIZ(Reason.ACTIVITY_SETTINGS_VERSION_EXCEPTION);
                    return;
                }
            }
        }
        FeedPendantSettingsHolder.LIZIZ = ugAwemeActivitySettingLJIIJJI;
        FeedPendantSettingsHolder.LIZ = true;
        Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0equ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    FeedPendantSettingsHolder.LIZLLL.storeString("aweme_activity_setting", ((Gson) FeedPendantSettingsHolder.LJ.getValue()).toJson(ugAwemeActivitySettingLJIIJJI));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe.pen1.man.FeedPendantSettingsHolder$storeSettings$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e, "ensure");
                }
            }
        });
        EventBusWrapper.postSticky(new C0UTH(ugAwemeActivitySettingLJIIJJI));
    }

    @Override // com.ss.android.ugc.aweme.specact.f2.IKproPopupRequestService
    public final void requestAdReward(String reqFrom, boolean z, final InterfaceC1108810eqq callback) {
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LJ.requestAdReward(reqFrom, z, CoinStrategyParamsServiceImpl.LIZ().getLaunchMode()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<AdRewardResponse>() { // from class: X.0eqo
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
                callback.onError(e.toString());
            }

            @Override // io.reactivex.Observer
            public final void onNext(AdRewardResponse t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                callback.onSuccess(t2);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.specact.f2.IKproPopupRequestService
    public final void grantAdReward(String reqFrom, String token, Integer num, InterfaceC1108810eqq callback) {
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final C1GSE c1gse = (C1GSE) callback;
        this.LJ.grantAdReward(reqFrom, token, num, CoinStrategyParamsServiceImpl.LIZ().getLaunchMode()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<GrantAdRewardResponse>() { // from class: X.0eqp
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
                c1gse.onError(e.toString());
            }

            @Override // io.reactivex.Observer
            public final void onNext(GrantAdRewardResponse t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                c1gse.onSuccess(t2);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.specact.f2.IKproPopupRequestService
    public final void doAwemeSettingRequest(boolean z, final String str, boolean z2, final boolean z3, final boolean z4, String diversionChannel, String diversionType, String crossToken, String taskType, String gdLabel, String diversionChannelType, Boolean bool, final boolean z5, boolean z6) {
        Intrinsics.checkNotNullParameter(diversionChannel, "diversionChannel");
        Intrinsics.checkNotNullParameter(diversionType, "diversionType");
        Intrinsics.checkNotNullParameter(crossToken, "crossToken");
        Intrinsics.checkNotNullParameter(taskType, "taskType");
        Intrinsics.checkNotNullParameter(gdLabel, "gdLabel");
        Intrinsics.checkNotNullParameter(diversionChannelType, "diversionChannelType");
        if (!z && this.LJII + 60000 > System.currentTimeMillis()) {
            ALog.i(this.LIZJ, "doAwemeSettingRequest: already request");
            return;
        }
        String str2 = this.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doAwemeSettingRequest START. force=");
        sb.append(z);
        ALog.i(str2, StringBuilderCache.release(sb));
        String str3 = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.specact.f2.KproPopupRequestManager$doAwemeSettingRequest$requestTag$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return z5 ? 1 : 0;
            }
        }).second;
        this.LJII = System.currentTimeMillis();
        KproPopupApi kproPopupApi = this.LJ;
        Intrinsics.checkNotNull(str3);
        kproPopupApi.obtainPopupSettings(str3, str, z2, CoinStrategyParamsServiceImpl.LIZ().getLaunchMode(), diversionChannel, diversionType, crossToken, taskType, gdLabel, diversionChannelType, bool).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<KproActivityResponse>() { // from class: X.0eq9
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
                this.getClass();
                if (StringsKt__StringsKt.contains$default((CharSequence) e.toString(), (CharSequence) "ERR_TTNET_TRAFFIC_CONTROL_DROP", false, 2, (Object) null)) {
                    this.getClass();
                    KproPopupRequestManager.LJ();
                }
                KproPopupRequestManager kproPopupRequestManager = this;
                kproPopupRequestManager.getClass();
                Reason reason = C1108560eqR.LIZ;
                C1108560eqR.LIZ(Reason.NO_ACTIVITY_SETTINGS);
                ALog.d(kproPopupRequestManager.LIZJ, "onActivitySettingFailed");
                KproPopupRequestManager.LIZJ(1);
                long j = kproPopupRequestManager.LIZIZ;
                kproPopupRequestManager.LIZIZ = j;
                C980360bVf c980360bVf = kproPopupRequestManager.LJFF;
                if (c980360bVf != null) {
                    c980360bVf.LIZ();
                }
                C980360bVf c980360bVf2 = new C980360bVf();
                kproPopupRequestManager.LJFF = c980360bVf2;
                c980360bVf2.LIZIZ(j * 1000, new KproPopupRequestManager$polling$1(kproPopupRequestManager));
            }

            @Override // io.reactivex.Observer
            public final void onNext(KproActivityResponse kproActivityResponse) {
                C1108820eqr c1108820eqrLJJLIIIJLJLI;
                C1107600eot c1107600eotLIZLLL;
                C1107670ep0 c1107670ep0LJIIL;
                C1107600eot c1107600eotLIZLLL2;
                KproActivityResponse t2 = kproActivityResponse;
                Intrinsics.checkNotNullParameter(t2, "t");
                C1108820eqr c1108820eqrLJJLIIIJLJLI2 = t2.LJJLIIIJLJLI();
                String strLJIJ = null;
                if (c1108820eqrLJJLIIIJLJLI2 != null && (c1107600eotLIZLLL2 = c1108820eqrLJJLIIIJLJLI2.LIZLLL()) != null) {
                    strLJIJ = c1107600eotLIZLLL2.LJIJ();
                }
                if (Intrinsics.areEqual(strLJIJ, "pendant")) {
                    CoinGlobalManager.LIZ().eventShowFunnel("get_coin_conf", "activity_settings");
                }
                if (Intrinsics.areEqual(str, "6")) {
                    this.getClass();
                    KproPopupRequestManager.LIZLLL(t2, true);
                    return;
                }
                C1108820eqr c1108820eqrLJJLIIIJLJLI3 = t2.LJJLIIIJLJLI();
                if ((c1108820eqrLJJLIIIJLJLI3 == null || c1108820eqrLJJLIIIJLJLI3.LJIIL() == null) && (c1108820eqrLJJLIIIJLJLI = t2.LJJLIIIJLJLI()) != null) {
                    c1108820eqrLJJLIIIJLJLI.LJIILJJIL(new C1107670ep0(30, "3", false, false, "登录有机会领取", "登录有机会领取", "登录有机会领取", "很抱歉，当前活动已结束，期待下一次活动", 0, 3, null, null, "待开启", null, MapsKt__MapsKt.emptyMap(), "", "", false));
                }
                C1108820eqr c1108820eqrLJJLIIIJLJLI4 = t2.LJJLIIIJLJLI();
                if (c1108820eqrLJJLIIIJLJLI4 != null && (c1107670ep0LJIIL = c1108820eqrLJJLIIIJLJLI4.LJIIL()) != null) {
                    c1107670ep0LJIIL.LJIIZILJ = z3;
                }
                C1108820eqr c1108820eqrLJJLIIIJLJLI5 = t2.LJJLIIIJLJLI();
                if (c1108820eqrLJJLIIIJLJLI5 != null && (c1107600eotLIZLLL = c1108820eqrLJJLIIIJLJLI5.LIZLLL()) != null) {
                    c1107600eotLIZLLL.LJJIIJZLJL = z4;
                }
                this.onActivitySettingSucceed(t2);
            }
        });
    }
}
