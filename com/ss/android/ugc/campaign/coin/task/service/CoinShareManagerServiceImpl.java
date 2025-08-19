package com.ss.android.ugc.campaign.coin.task.service;

import O.O;
import X.C0UKK;
import X.C0XZN;
import X.C1025390cgI;
import X.C1039703vE;
import X.C1104490ejs;
import X.C1104650ek8;
import X.C1104980ekf;
import X.C1105000ekh;
import X.C1105240el5;
import X.C1105470elS;
import X.C1106570enE;
import X.C1107600eot;
import X.C1107610eou;
import X.InterfaceC1102640egt;
import X.InterfaceC1103330ei0;
import X.InterfaceC1104470ejq;
import X.InterfaceC1105040ekl;
import X.InterfaceC1105210el2;
import X.InterfaceC1105220el3;
import X.InterfaceC1106530enA;
import X.InterfaceC786540UmX;
import Y.ACallableS120S0200000_25;
import Y.ACallableS412S0100000_25;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.bytedance.apm.util.ThreadUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.NewUserFirstLaunchOptAB;
import com.ss.android.ugc.aweme.im.service.model.CarrierShareCompleteEvent;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.LongPressRealShareCompleteEvent;
import com.ss.android.ugc.aweme.im.service.model.ShareCompleteEvent;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.promotion.api.campaign.service.SocialCampaignServiceObj;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.task.core.api.ITaskService;
import com.ss.android.ugc.aweme.task.core.impl.TaskServiceImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.campaign.api.coin.ICoinShareManagerService;
import com.ss.android.ugc.campaign.api.coin.bean.CoinReplaceTaskData;
import com.ss.android.ugc.campaign.api.coin.common.type.CoinReplaceTaskStatus;
import com.ss.android.ugc.campaign.api.coin.common.type.ReplaceType;
import com.ss.android.ugc.campaign.coin.task.follow.CoinFollowTaskManager;
import com.ss.android.ugc.campaign.coin.task.service.CoinShareManagerServiceImpl;
import com.ss.android.ugc.campaign.coin.task.share.decouple.FeedShareCoinDecoupleSettings;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes19.dex */
public final class CoinShareManagerServiceImpl implements ICoinShareManagerService {
    public static volatile CoinShareManagerServiceImpl v;
    public InterfaceC1104470ejq a;
    public InterfaceC1105210el2 b;
    public InterfaceC1105210el2 c;
    public InterfaceC1105040ekl d;
    public InterfaceC1105220el3 e;
    public volatile CoinReplaceTaskData i;
    public volatile boolean k;
    public volatile boolean l;

    /* renamed from: m, reason: collision with root package name */
    public volatile boolean f13775m;
    public Function1<? super Boolean, Unit> n;
    public volatile Drawable o;
    public volatile Drawable p;
    public volatile Drawable q;
    public volatile Drawable r;
    public volatile Drawable s;

    /* renamed from: t, reason: collision with root package name */
    public volatile boolean f13776t;
    public volatile boolean u;
    public volatile HashSet<String> f = new HashSet<>();
    public volatile CoinReplaceTaskStatus g = CoinReplaceTaskStatus.UNDEFINED;
    public volatile Map<ReplaceType, CoinReplaceTaskStatus> h = new LinkedHashMap();
    public volatile MutableLiveData<C1105240el5> j = new MutableLiveData<>();

    public static CoinShareManagerServiceImpl LJJIL() {
        if (v == null) {
            synchronized (CoinShareManagerServiceImpl.class) {
                if (v == null) {
                    v = new CoinShareManagerServiceImpl();
                }
            }
        }
        return v;
    }

    @Override // com.ss.android.ugc.campaign.api.coin.ICoinShareManagerService
    public final void LJIIJJI() {
    }

    @Override // com.ss.android.ugc.campaign.api.coin.ICoinShareManagerService
    public final void LJIILJJIL() {
    }

    @Override // com.ss.android.ugc.campaign.api.coin.ICoinShareManagerService
    public final CoinReplaceTaskData LIZJ() {
        return this.i;
    }

    @Override // com.ss.android.ugc.campaign.api.coin.ICoinShareManagerService
    public final void LIZLLL() {
        C1104650ek8 c1104650ek8 = C1104650ek8.LIZ;
    }

    @Override // com.ss.android.ugc.campaign.api.coin.ICoinShareManagerService
    public final CoinReplaceTaskStatus LJJI() {
        return this.g;
    }

    @Override // com.ss.android.ugc.campaign.api.coin.ICoinShareManagerService
    public final C1104490ejs LJJIIZ() {
        C1104650ek8 c1104650ek8 = C1104650ek8.LIZ;
        return C1104650ek8.LIZLLL();
    }

    @Override // X.InterfaceC1105250el6
    public final C1105240el5 LJIL() {
        return this.j.getValue();
    }

    @Override // com.ss.android.ugc.campaign.api.coin.ICoinShareManagerService
    public final boolean isFeedShareDecoupleOptEnable() {
        return ((Boolean) FeedShareCoinDecoupleSettings.LIZ.getValue()).booleanValue();
    }

    public static ICoinShareManagerService LJJIJLIJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICoinShareManagerService.class, false);
        if (serviceFromMap != null) {
            return (ICoinShareManagerService) serviceFromMap;
        }
        return LJJIL();
    }

    @Override // X.InterfaceC1105040ekl
    public final void LJIIIZ() {
        CampaignLogger.INSTANCE.d("CoinShareManagerServiceImpl", "onShareCancelled");
        InterfaceC1105040ekl interfaceC1105040ekl = this.d;
        if (interfaceC1105040ekl != null) {
            interfaceC1105040ekl.LJIIIZ();
        }
    }

    @Override // X.InterfaceC1105040ekl
    public final void LJIIL() {
        CampaignLogger.INSTANCE.d("CoinShareManagerServiceImpl", "onShareFailed");
        InterfaceC1105040ekl interfaceC1105040ekl = this.d;
        if (interfaceC1105040ekl != null) {
            interfaceC1105040ekl.LJIIL();
        }
    }

    @Override // com.ss.android.ugc.campaign.api.coin.ICoinShareManagerService
    public final Drawable LJIJ() {
        String strLJIIIIZZ;
        C1104980ekf c1104980ekfLJ;
        CoinReplaceTaskData coinReplaceTaskData = this.i;
        if (coinReplaceTaskData != null && (c1104980ekfLJ = coinReplaceTaskData.LJ()) != null) {
            strLJIIIIZZ = c1104980ekfLJ.LJIIIIZZ();
        } else {
            strLJIIIIZZ = null;
        }
        C1107610eou.LJIIIZ(strLJIIIIZZ, "feed_icon");
        return this.q;
    }

    @Override // X.InterfaceC1105040ekl
    public final void LJIJJLI() {
        CampaignLogger.INSTANCE.d("CoinShareManagerServiceImpl", "onShareSuccess");
        synchronized (this.g) {
            if (this.g == CoinReplaceTaskStatus.EXECUTING) {
                LJJIZ();
            }
        }
    }

    public final void LJJIJL() {
        synchronized (this.g) {
            ALog.i("CoinShareManagerServiceImpl", "directly finish share task");
            LJJIZ();
        }
    }

    public CoinShareManagerServiceImpl() {
        AccountProxyService.get().userService().addUserChangeListener(new IAccountUserService.IAccountUserChangeListener() { // from class: X.0ejt
            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final String getListenerTag() {
                return "CoinShareManagerServiceImpl";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserInfoUpdate(User user, User newUser) {
                Intrinsics.checkNotNullParameter(newUser, "newUser");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogin(User user) {
                this.a.j.postValue(null);
                ALog.i("CoinShareManagerServiceImpl", "followTaskData clear:login");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogout(User user) {
                Intrinsics.checkNotNullParameter(user, "user");
                CoinShareManagerServiceImpl coinShareManagerServiceImpl = this.a;
                coinShareManagerServiceImpl.getClass();
                coinShareManagerServiceImpl.g = CoinReplaceTaskStatus.UNDEFINED;
                this.a.j.postValue(null);
                ALog.i("CoinShareManagerServiceImpl", "followTaskData clear:logout");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserSwitched(User oldUser, User newUser) {
                Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                Intrinsics.checkNotNullParameter(newUser, "newUser");
                CoinShareManagerServiceImpl coinShareManagerServiceImpl = this.a;
                coinShareManagerServiceImpl.getClass();
                coinShareManagerServiceImpl.g = CoinReplaceTaskStatus.UNDEFINED;
                this.a.j.postValue(null);
                ALog.i("CoinShareManagerServiceImpl", "followTaskData clear:logout");
            }
        });
    }

    @Override // com.ss.android.ugc.campaign.api.coin.ICoinShareManagerService
    public final boolean LIZ() {
        C1105000ekh c1105000ekh;
        if (NewUserFirstLaunchOptAB.LIZIZ()) {
            return false;
        }
        ITaskService iTaskServiceLJJII = TaskServiceImpl.LJJII();
        Boolean boolValueOf = null;
        if (iTaskServiceLJJII != null && (c1105000ekh = (C1105000ekh) iTaskServiceLJJII.LJI(C1105000ekh.class, false)) != null) {
            boolValueOf = Boolean.valueOf(c1105000ekh.LJIIIZ);
        }
        if (this.g != CoinReplaceTaskStatus.EXECUTING || Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.campaign.api.coin.ICoinShareManagerService
    public final Drawable LIZIZ() {
        String strLJIIIIZZ;
        C1104980ekf c1104980ekfLJ;
        CoinReplaceTaskData coinReplaceTaskData = this.i;
        if (coinReplaceTaskData != null && (c1104980ekfLJ = coinReplaceTaskData.LJ()) != null) {
            strLJIIIIZZ = c1104980ekfLJ.LJIIIIZZ();
        } else {
            strLJIIIIZZ = null;
        }
        C1107610eou.LJIIIZ(strLJIIIIZZ, "share_icon");
        if (TiktokSkinHelper.isNightMode()) {
            return this.p;
        }
        return this.o;
    }

    @Override // X.InterfaceC1104470ejq
    public final void LJFF() {
        this.f13775m = false;
        CampaignLogger.INSTANCE.d("CoinShareManagerServiceImpl", "onBackToOrigin");
        try {
            InterfaceC1104470ejq interfaceC1104470ejq = this.a;
            if (interfaceC1104470ejq != null) {
                interfaceC1104470ejq.LJFF();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.cam.coi.ta.se.coi11", "obactori", "java/lang/Exception", ProfileManager.VERSION);
            CampaignLogger.INSTANCE.e("CoinShareManagerServiceImpl", "onBackToOrigin: " + e);
        }
    }

    @Override // com.ss.android.ugc.campaign.api.coin.ICoinShareManagerService
    public final Drawable LJJIJIL() {
        String strLJIIIIZZ;
        C1104980ekf c1104980ekfLJ;
        CoinReplaceTaskData coinReplaceTaskData = this.i;
        if (coinReplaceTaskData != null && (c1104980ekfLJ = coinReplaceTaskData.LJ()) != null) {
            strLJIIIIZZ = c1104980ekfLJ.LJIIIIZZ();
        } else {
            strLJIIIIZZ = null;
        }
        C1107610eou.LJIIIZ(strLJIIIIZZ, "share_cover_bg");
        if (TiktokSkinHelper.isNightMode()) {
            return this.s;
        }
        return this.r;
    }

    @Override // com.ss.android.ugc.campaign.api.coin.ICoinShareManagerService
    public final void LJI() {
        String str;
        C1025390cgI c1025390cgI;
        C1025390cgI c1025390cgI2;
        C1039703vE c1039703vE = C1039703vE.LIZ;
        c1039703vE.getClass();
        ConcurrentHashMap<KClass<?>, Object> concurrentHashMap = C1039703vE.LIZIZ;
        Object obj = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1102640egt.class));
        if (obj == null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inject not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1102640egt.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
        }
        String str2 = null;
        if (!(obj instanceof InterfaceC1102640egt)) {
            obj = null;
        }
        InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) obj;
        if (interfaceC1103330ei0 != null && (c1025390cgI2 = (C1025390cgI) interfaceC1103330ei0.getValue()) != null) {
            str = c1025390cgI2.LIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "recommend")) {
            str2 = "homepage_hot";
        } else {
            c1039703vE.getClass();
            Object obj2 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1102640egt.class));
            if (obj2 == null) {
                CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("inject not found: ");
                sb2.append(Reflection.getOrCreateKotlinClass(InterfaceC1102640egt.class).getQualifiedName());
                campaignLogger2.e("CampaignServiceManager", StringBuilderCache.release(sb2));
            }
            if (!(obj2 instanceof InterfaceC1102640egt)) {
                obj2 = null;
            }
            InterfaceC1103330ei0 interfaceC1103330ei02 = (InterfaceC1103330ei0) obj2;
            if (interfaceC1103330ei02 != null && (c1025390cgI = (C1025390cgI) interfaceC1103330ei02.getValue()) != null) {
                str2 = c1025390cgI.LIZ;
            }
        }
        if (this.f13775m) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", str2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("video_share_btn_to_coin_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.campaign.coin.task.common.CoinShareMobHelper", "com.ss.android.ugc.campaign.coin.task.common.CoinShareMobHelper", "mobShareBtnClickEvent", "(Ljava/lang/String;)V", "0");
        }
    }

    @Override // com.ss.android.ugc.campaign.api.coin.ICoinShareManagerService
    public final boolean LJIIJ() {
        String strLJII;
        Boolean boolValueOf;
        String str;
        C1104980ekf c1104980ekfLJ;
        String strLJII2;
        C1105000ekh c1105000ekh;
        C1104980ekf c1104980ekfLJ2;
        CoinReplaceTaskData coinReplaceTaskData = this.i;
        Boolean boolValueOf2 = null;
        if (coinReplaceTaskData != null && (c1104980ekfLJ2 = coinReplaceTaskData.LJ()) != null) {
            strLJII = c1104980ekfLJ2.LJII();
        } else {
            strLJII = null;
        }
        ITaskService iTaskServiceLJJII = TaskServiceImpl.LJJII();
        if (iTaskServiceLJJII != null && (c1105000ekh = (C1105000ekh) iTaskServiceLJJII.LJI(C1105000ekh.class, false)) != null) {
            boolValueOf2 = Boolean.valueOf(c1105000ekh.LJIIIIZZ);
            boolValueOf = Boolean.valueOf(c1105000ekh.LJIIIZ);
            str = c1105000ekh.LIZLLL;
        } else {
            boolValueOf = null;
            str = null;
        }
        if (Intrinsics.areEqual(str, "mole_share_video") || Intrinsics.areEqual(str, "atom_share_video") || Intrinsics.areEqual(strLJII, "single_v2") || Intrinsics.areEqual(strLJII, "multi_v1") || Intrinsics.areEqual(strLJII, "multi_v2") || Intrinsics.areEqual(strLJII, "multi_v3") || Intrinsics.areEqual(strLJII, "multi_v4") || Intrinsics.areEqual(strLJII, "single_v1")) {
            return false;
        }
        CoinReplaceTaskData coinReplaceTaskData2 = this.i;
        if (((coinReplaceTaskData2 != null && (c1104980ekfLJ = coinReplaceTaskData2.LJ()) != null && (strLJII2 = c1104980ekfLJ.LJII()) != null && strLJII2.length() != 0) || Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) && (Intrinsics.areEqual(boolValueOf2, Boolean.TRUE) || Intrinsics.areEqual(boolValueOf, Boolean.FALSE))) {
            return false;
        }
        return true;
    }

    public final void LJJIZ() {
        String strLJIIIIZZ;
        C1107600eot c1107600eot;
        String strLJI;
        JsonObject jsonObject;
        C1104980ekf c1104980ekfLJ;
        if (!ThreadUtils.isMainThread()) {
            Task.call(new ACallableS412S0100000_25(this, 32), Task.UI_THREAD_EXECUTOR);
            return;
        }
        EventBusWrapper.unregister(this);
        if (this.g == CoinReplaceTaskStatus.EXECUTING) {
            CoinReplaceTaskData coinReplaceTaskData = this.i;
            if (coinReplaceTaskData != null && (c1104980ekfLJ = coinReplaceTaskData.LJ()) != null) {
                strLJIIIIZZ = c1104980ekfLJ.LJIIIIZZ();
            } else {
                strLJIIIIZZ = null;
            }
            ConcurrentHashMap<KClass<?>, Object> concurrentHashMap = C1039703vE.LIZIZ;
            Object obj = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(C0UKK.class));
            if (obj == null) {
                CampaignLogger.INSTANCE.e("CampaignServiceManager", O.C("inject not found: ", Reflection.getOrCreateKotlinClass(C0UKK.class).getQualifiedName()));
            }
            if (!(obj instanceof C0UKK)) {
                obj = null;
            }
            InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) obj;
            if (interfaceC1103330ei0 != null) {
                c1107600eot = (C1107600eot) interfaceC1103330ei0.getValue();
            } else {
                c1107600eot = null;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("task_id", strLJIIIIZZ);
            if (c1107600eot != null) {
                strLJI = c1107600eot.LJI();
            } else {
                strLJI = null;
            }
            eventMapBuilderNewBuilder.appendParam("pendant_id", strLJI);
            Object obj2 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC786540UmX.class));
            if (obj2 == null) {
                CampaignLogger.INSTANCE.e("CampaignServiceManager", O.C("inject not found: ", Reflection.getOrCreateKotlinClass(InterfaceC786540UmX.class).getQualifiedName()));
            }
            if (!(obj2 instanceof InterfaceC786540UmX)) {
                obj2 = null;
            }
            InterfaceC1103330ei0 interfaceC1103330ei02 = (InterfaceC1103330ei0) obj2;
            if (interfaceC1103330ei02 != null) {
                jsonObject = (JsonObject) interfaceC1103330ei02.getValue();
            } else {
                jsonObject = null;
            }
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            C1107610eou.LIZ(jsonObject, eventMapBuilderNewBuilder);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("coin_share_task_finish", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.campaign.coin.CoinMobClickHelper", "com.ss.android.ugc.campaign.coin.CoinMobClickHelper", "mobShareTaskFinish", "(Ljava/lang/String;)V", "0");
            this.g = CoinReplaceTaskStatus.FINISHED;
            LJFF();
            this.q = null;
            this.o = null;
            this.p = null;
            this.r = null;
            this.s = null;
            InterfaceC1105040ekl interfaceC1105040ekl = this.d;
            if (interfaceC1105040ekl != null) {
                interfaceC1105040ekl.LJIJJLI();
                return;
            }
            return;
        }
        ALog.i("CoinShareManagerServiceImpl", "not in EXECUTING");
    }

    @Override // X.InterfaceC1105250el6
    public final void LJIILIIL(CoinFollowTaskManager coinFollowTaskManager) {
        this.e = coinFollowTaskManager;
    }

    @Override // X.InterfaceC1105250el6
    public final void LJIILL(C0XZN c0xzn) {
        this.b = c0xzn;
    }

    @Override // X.InterfaceC1105250el6
    public final void LJJIIJ(C1106570enE c1106570enE) {
        this.c = c1106570enE;
    }

    @Override // com.ss.android.ugc.campaign.api.coin.ICoinShareManagerService
    public final void LJJIJIIJIL(Drawable drawable) {
        this.q = drawable;
    }

    @Override // com.ss.android.ugc.campaign.api.coin.ICoinShareManagerService
    public final void LJIJJ(CoinReplaceTaskStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.g = status;
    }

    @Override // com.ss.android.ugc.campaign.api.coin.ICoinShareManagerService
    public final void LJJII(InterfaceC1105040ekl coinImShareTaskManager) {
        Intrinsics.checkNotNullParameter(coinImShareTaskManager, "coinImShareTaskManager");
        this.d = coinImShareTaskManager;
    }

    @Override // com.ss.android.ugc.campaign.api.coin.ICoinShareManagerService
    public final void LJJIIJZLJL(Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.n = callback;
    }

    @Override // X.InterfaceC1105040ekl
    public final void LJII(CoinReplaceTaskData coinShareTaskData) {
        Intrinsics.checkNotNullParameter(coinShareTaskData, "coinShareTaskData");
        InterfaceC1105040ekl interfaceC1105040ekl = this.d;
        if (interfaceC1105040ekl != null) {
            interfaceC1105040ekl.LJII(coinShareTaskData);
        }
    }

    @Override // com.ss.android.ugc.campaign.api.coin.ICoinShareManagerService
    public final void LJJIJIIJI(boolean z) {
        this.u = this.k;
        if (!this.u) {
            this.f13776t = true;
        }
        this.k = true;
    }

    @Override // X.InterfaceC1104790ekM
    public final CoinReplaceTaskStatus LJIJI(ReplaceType replaceType) {
        Intrinsics.checkNotNullParameter(replaceType, "replaceType");
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getCoinTaskStatus: ");
        sb.append(((LinkedHashMap) this.h).get(replaceType));
        sb.append(", ");
        sb.append(replaceType);
        sb.append(", ");
        campaignLogger.d("CoinShareManagerServiceImpl", StringBuilderCache.release(sb));
        CoinReplaceTaskStatus coinReplaceTaskStatus = (CoinReplaceTaskStatus) ((LinkedHashMap) this.h).get(replaceType);
        if (coinReplaceTaskStatus == null) {
            return CoinReplaceTaskStatus.UNDEFINED;
        }
        return coinReplaceTaskStatus;
    }

    @Override // com.ss.android.ugc.campaign.api.coin.ICoinShareManagerService
    public final void LJJ(String batchId) {
        Intrinsics.checkNotNullParameter(batchId, "batchId");
        if (batchId.length() != 0) {
            C1104650ek8 c1104650ek8 = C1104650ek8.LIZ;
            C1104650ek8.LIZLLL = batchId;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setBatchID:");
            sb.append(C1104650ek8.LIZLLL);
            ALog.i("CoinShareExitHelper", StringBuilderCache.release(sb));
            C1104650ek8.LIZIZ.storeString("batch_id", batchId);
        }
    }

    @Override // com.ss.android.ugc.campaign.api.coin.ICoinShareManagerService
    public final void LJJIJ(InterfaceC1104470ejq interfaceC1104470ejq) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("the call back is ");
        sb.append(interfaceC1104470ejq);
        ALog.i("CoinShareManagerServiceImpl", StringBuilderCache.release(sb));
        if (interfaceC1104470ejq instanceof InterfaceC1105210el2) {
            CampaignLogger.INSTANCE.d("CoinShareManagerServiceImpl", "setCoinShareReplaceCallback ICoinFollowReplaceCallback");
            this.b = (InterfaceC1105210el2) interfaceC1104470ejq;
        } else {
            CampaignLogger.INSTANCE.d("CoinShareManagerServiceImpl", "setCoinShareReplaceCallback ICoinShareReplaceCallback");
            if (this.f13775m) {
                return;
            }
            this.a = interfaceC1104470ejq;
        }
    }

    @Override // com.ss.android.ugc.campaign.api.coin.ICoinShareManagerService
    public final void LJJIII(boolean z) {
        CoinReplaceTaskData coinReplaceTaskData;
        C1104980ekf c1104980ekfLJ;
        String strLIZJ;
        this.l = z;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onShareEvadeValid ");
        sb.append(z);
        sb.append(", shareCoinShow: ");
        sb.append(this.f13775m);
        sb.append(", scrollEnabled: ");
        sb.append(this.k);
        campaignLogger.d("CoinShareManagerServiceImpl", StringBuilderCache.release(sb));
        if (this.f13776t && !this.f13775m && this.l && (coinReplaceTaskData = this.i) != null && (c1104980ekfLJ = coinReplaceTaskData.LJ()) != null && (strLIZJ = c1104980ekfLJ.LIZJ()) != null && LIZ()) {
            this.f13776t = false;
            Function1<? super Boolean, Unit> function1 = this.n;
            if (function1 != null) {
                function1.invoke(Boolean.TRUE);
            }
            LJIIZILJ(strLIZJ);
            this.k = false;
        }
    }

    @Override // X.InterfaceC1105190el0
    public final void onCoinFollowTaskSuccess(C1105470elS coinFollowTaskSuccessBean) {
        Intrinsics.checkNotNullParameter(coinFollowTaskSuccessBean, "coinFollowTaskSuccessBean");
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCoinFollowTaskSuccess: ");
        sb.append(coinFollowTaskSuccessBean);
        campaignLogger.d("CoinShareManagerServiceImpl", StringBuilderCache.release(sb));
        if (!ThreadUtils.isMainThread()) {
            Task.call(new ACallableS120S0200000_25(coinFollowTaskSuccessBean, this, 6), Task.UI_THREAD_EXECUTOR);
            return;
        }
        if (((LinkedHashMap) this.h).get(coinFollowTaskSuccessBean.LJFF) == CoinReplaceTaskStatus.EXECUTING) {
            this.h.put(coinFollowTaskSuccessBean.LJFF, CoinReplaceTaskStatus.FINISHED);
        }
        String str = coinFollowTaskSuccessBean.LJ;
        if (str != null) {
            this.f.add(StringsKt__StringsKt.trim((CharSequence) str).toString());
        }
        InterfaceC1105210el2 interfaceC1105210el2 = this.b;
        if (interfaceC1105210el2 != null) {
            interfaceC1105210el2.LJFF();
        }
        InterfaceC1105210el2 interfaceC1105210el22 = this.c;
        if (interfaceC1105210el22 != null) {
            interfaceC1105210el22.LJFF();
        }
        InterfaceC1105220el3 interfaceC1105220el3 = this.e;
        if (interfaceC1105220el3 != null) {
            interfaceC1105220el3.onCoinFollowTaskSuccess(coinFollowTaskSuccessBean);
        }
    }

    @Override // com.ss.android.ugc.campaign.api.coin.ICoinShareManagerService
    public final void LJIIIIZZ(CoinReplaceTaskData coinShareTaskData) {
        String strLJIIJ;
        String strLJIIJ2;
        CoinReplaceTaskData coinReplaceTaskData;
        C1104980ekf c1104980ekfLJ;
        String str;
        C1104980ekf c1104980ekfLJ2;
        C1104980ekf c1104980ekfLJ3;
        Intrinsics.checkNotNullParameter(coinShareTaskData, "coinShareTaskData");
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        campaignLogger.d("CoinShareManagerServiceImpl", "setCoinShareTask");
        C1104980ekf c1104980ekfLJ4 = coinShareTaskData.LJ();
        if (c1104980ekfLJ4 != null && c1104980ekfLJ4.LJIIIZ() == 3) {
            campaignLogger.i("CoinShareManagerServiceImpl", "task has finished, return");
            return;
        }
        CoinReplaceTaskData coinReplaceTaskData2 = this.i;
        String str2 = null;
        if (coinReplaceTaskData2 != null && (c1104980ekfLJ3 = coinReplaceTaskData2.LJ()) != null) {
            strLJIIJ = c1104980ekfLJ3.LJIIJ();
        } else {
            strLJIIJ = null;
        }
        C1104980ekf c1104980ekfLJ5 = coinShareTaskData.LJ();
        if (c1104980ekfLJ5 != null) {
            strLJIIJ2 = c1104980ekfLJ5.LJIIJ();
        } else {
            strLJIIJ2 = null;
        }
        if (!Intrinsics.areEqual(strLJIIJ, strLJIIJ2) && (c1104980ekfLJ2 = coinShareTaskData.LJ()) != null && c1104980ekfLJ2.LJIIJ() != null) {
            EventBusWrapper.register(this);
            this.i = coinShareTaskData;
            campaignLogger.d("CoinShareManagerServiceImpl", "setCoinShareTask executing");
            this.g = CoinReplaceTaskStatus.EXECUTING;
            return;
        }
        CoinReplaceTaskData coinReplaceTaskData3 = this.i;
        if (coinReplaceTaskData3 != null) {
            C1104980ekf c1104980ekfLJ6 = coinReplaceTaskData3.LJ();
            if (c1104980ekfLJ6 != null) {
                C1104980ekf c1104980ekfLJ7 = coinShareTaskData.LJ();
                if (c1104980ekfLJ7 != null) {
                    str = c1104980ekfLJ7.LIZ;
                } else {
                    str = null;
                }
                c1104980ekfLJ6.LIZ = str;
            }
            C1104980ekf c1104980ekfLJ8 = coinReplaceTaskData3.LJ();
            if (c1104980ekfLJ8 != null) {
                C1104980ekf c1104980ekfLJ9 = coinShareTaskData.LJ();
                if (c1104980ekfLJ9 != null) {
                    str2 = c1104980ekfLJ9.LJIILIIL;
                }
                c1104980ekfLJ8.LJIILIIL = str2;
            }
        }
        if (this.i == null || (coinReplaceTaskData = this.i) == null || (c1104980ekfLJ = coinReplaceTaskData.LJ()) == null || c1104980ekfLJ.LJIIJ() == null) {
            return;
        }
        campaignLogger.d("CoinShareManagerServiceImpl", "setCoinShareTask same token, not null ");
        this.g = CoinReplaceTaskStatus.EXECUTING;
    }

    @Override // X.InterfaceC1104470ejq
    public final void LJIIZILJ(String feedUrl) {
        String str;
        C1025390cgI c1025390cgI;
        C1025390cgI c1025390cgI2;
        Intrinsics.checkNotNullParameter(feedUrl, "feedUrl");
        if (this.g != CoinReplaceTaskStatus.EXECUTING || this.q == null) {
            return;
        }
        this.f13775m = true;
        CampaignLogger.INSTANCE.d("CoinShareManagerServiceImpl", "onReplaceStart");
        try {
            InterfaceC1104470ejq interfaceC1104470ejq = this.a;
            if (interfaceC1104470ejq != null) {
                interfaceC1104470ejq.LJIIZILJ(feedUrl);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.cam.coi.ta.se.coi11", "orepst", "java/lang/Exception", ProfileManager.VERSION);
            CampaignLogger.INSTANCE.e("CoinShareManagerServiceImpl", "onReplaceStart: " + e);
        }
        C1039703vE.LIZ.getClass();
        ConcurrentHashMap<KClass<?>, Object> concurrentHashMap = C1039703vE.LIZIZ;
        Object obj = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1102640egt.class));
        if (obj == null) {
            CampaignLogger.INSTANCE.e("CampaignServiceManager", "inject not found: " + Reflection.getOrCreateKotlinClass(InterfaceC1102640egt.class).getQualifiedName());
        }
        String str2 = null;
        if (!(obj instanceof InterfaceC1102640egt)) {
            obj = null;
        }
        InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) obj;
        if (interfaceC1103330ei0 != null && (c1025390cgI2 = (C1025390cgI) interfaceC1103330ei0.getValue()) != null) {
            str = c1025390cgI2.LIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "recommend")) {
            str2 = "homepage_hot";
        } else {
            Object obj2 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1102640egt.class));
            if (obj2 == null) {
                CampaignLogger.INSTANCE.e("CampaignServiceManager", "inject not found: " + Reflection.getOrCreateKotlinClass(InterfaceC1102640egt.class).getQualifiedName());
            }
            if (!(obj2 instanceof InterfaceC1102640egt)) {
                obj2 = null;
            }
            InterfaceC1103330ei0 interfaceC1103330ei02 = (InterfaceC1103330ei0) obj2;
            if (interfaceC1103330ei02 != null && (c1025390cgI = (C1025390cgI) interfaceC1103330ei02.getValue()) != null) {
                str2 = c1025390cgI.LIZ;
            }
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("video_share_btn_to_coin_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.campaign.coin.task.common.CoinShareMobHelper", "com.ss.android.ugc.campaign.coin.task.common.CoinShareMobHelper", "mobShareBtnShowEvent", "(Ljava/lang/String;)V", "0");
    }

    @Override // X.InterfaceC1105250el6
    public final void LJJIFFI(C1105240el5 followTaskData) {
        Intrinsics.checkNotNullParameter(followTaskData, "followTaskData");
        CampaignLogger.INSTANCE.d("CoinShareManagerServiceImpl", "setFollowTaskData, executing now");
        this.j.postValue(followTaskData);
        this.h.put(ReplaceType.F_COIN_FEED, CoinReplaceTaskStatus.EXECUTING);
        List<String> listLIZLLL = followTaskData.LIZLLL();
        if (listLIZLLL != null) {
            for (String str : listLIZLLL) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_TOPIC, str);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("fcoin_follow_task_get_task", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.campaign.coin.task.service.CoinShareManagerServiceImpl", "com.ss.android.ugc.campaign.coin.task.service.CoinShareManagerServiceImpl", "setFollowTaskData", "(Lcom/ss/android/ugc/campaign/api/coin/bean/CoinFollowTaskData;)V", "0");
                CampaignLogger.INSTANCE.d("CoinShareManagerServiceImpl", O.C("setFollowTaskData, init task for:", str));
                Bundle bundle = new Bundle();
                String strLIZ = followTaskData.LIZ();
                if (strLIZ == null) {
                    strLIZ = "";
                }
                bundle.putString("activity_id", strLIZ);
                bundle.putString(MiPushMessage.KEY_TOPIC, str);
                bundle.putString("task_token", followTaskData.LJ());
                SocialCampaignServiceObj.INSTANCE.getSocialCampaignManager().initTask(bundle, null);
            }
        }
        InterfaceC1105210el2 interfaceC1105210el2 = this.c;
        if (interfaceC1105210el2 != null) {
            interfaceC1105210el2.LJIIZILJ("");
        }
    }

    @Subscribe
    public final void onCarrierShareCompleteEventReceived(CarrierShareCompleteEvent carrierShareCompleteEvent) {
        String userId;
        Intrinsics.checkNotNullParameter(carrierShareCompleteEvent, "carrierShareCompleteEvent");
        List<IMContact> listArrayListOf = carrierShareCompleteEvent.contactList;
        if (listArrayListOf == null) {
            listArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(carrierShareCompleteEvent.contact);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("the contact size ");
        sb.append(listArrayListOf.size());
        ALog.i("CoinShareManagerServiceImpl", StringBuilderCache.release(sb));
        if (listArrayListOf.size() == 1) {
            for (IMContact iMContact : listArrayListOf) {
                if (iMContact instanceof IMUser) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("user ");
                    IMUser iMUser = (IMUser) iMContact;
                    sb2.append(iMUser.getUid());
                    sb2.append(" current user ");
                    C1039703vE c1039703vE = C1039703vE.LIZ;
                    c1039703vE.getClass();
                    ConcurrentHashMap<KClass<?>, Object> concurrentHashMap = C1039703vE.LIZIZ;
                    Object obj = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class));
                    if (obj == null) {
                        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("inject not found: ");
                        sb3.append(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class).getQualifiedName());
                        campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb3));
                    }
                    String userId2 = null;
                    if (!(obj instanceof InterfaceC1106530enA)) {
                        obj = null;
                    }
                    InterfaceC1106530enA interfaceC1106530enA = (InterfaceC1106530enA) obj;
                    if (interfaceC1106530enA != null) {
                        userId = interfaceC1106530enA.getUserId();
                    } else {
                        userId = null;
                    }
                    sb2.append(userId);
                    ALog.i("CoinShareManagerServiceImpl", StringBuilderCache.release(sb2));
                    String uid = iMUser.getUid();
                    c1039703vE.getClass();
                    Object obj2 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class));
                    if (obj2 == null) {
                        CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("inject not found: ");
                        sb4.append(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class).getQualifiedName());
                        campaignLogger2.e("CampaignServiceManager", StringBuilderCache.release(sb4));
                    }
                    if (!(obj2 instanceof InterfaceC1106530enA)) {
                        obj2 = null;
                    }
                    InterfaceC1106530enA interfaceC1106530enA2 = (InterfaceC1106530enA) obj2;
                    if (interfaceC1106530enA2 != null) {
                        userId2 = interfaceC1106530enA2.getUserId();
                    }
                    if (Intrinsics.areEqual(uid, userId2)) {
                        return;
                    }
                }
            }
        }
        LJJIJL();
    }

    @Subscribe
    public final void onLongPressShareSuccess(LongPressRealShareCompleteEvent event) {
        String userId;
        Intrinsics.checkNotNullParameter(event, "event");
        List<IMContact> contactList = event.getContactList();
        if (contactList == null) {
            contactList = CollectionsKt__CollectionsKt.arrayListOf(event.getContact());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("the contact size ");
        sb.append(contactList.size());
        ALog.i("CoinShareManagerServiceImpl", StringBuilderCache.release(sb));
        if (contactList.size() == 1) {
            for (IMContact iMContact : contactList) {
                if (iMContact instanceof IMUser) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("user ");
                    IMUser iMUser = (IMUser) iMContact;
                    sb2.append(iMUser.getUid());
                    sb2.append(" current user ");
                    C1039703vE c1039703vE = C1039703vE.LIZ;
                    c1039703vE.getClass();
                    ConcurrentHashMap<KClass<?>, Object> concurrentHashMap = C1039703vE.LIZIZ;
                    Object obj = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class));
                    if (obj == null) {
                        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("inject not found: ");
                        sb3.append(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class).getQualifiedName());
                        campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb3));
                    }
                    String userId2 = null;
                    if (!(obj instanceof InterfaceC1106530enA)) {
                        obj = null;
                    }
                    InterfaceC1106530enA interfaceC1106530enA = (InterfaceC1106530enA) obj;
                    if (interfaceC1106530enA != null) {
                        userId = interfaceC1106530enA.getUserId();
                    } else {
                        userId = null;
                    }
                    sb2.append(userId);
                    ALog.i("CoinShareManagerServiceImpl", StringBuilderCache.release(sb2));
                    String uid = iMUser.getUid();
                    c1039703vE.getClass();
                    Object obj2 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class));
                    if (obj2 == null) {
                        CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("inject not found: ");
                        sb4.append(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class).getQualifiedName());
                        campaignLogger2.e("CampaignServiceManager", StringBuilderCache.release(sb4));
                    }
                    if (!(obj2 instanceof InterfaceC1106530enA)) {
                        obj2 = null;
                    }
                    InterfaceC1106530enA interfaceC1106530enA2 = (InterfaceC1106530enA) obj2;
                    if (interfaceC1106530enA2 != null) {
                        userId2 = interfaceC1106530enA2.getUserId();
                    }
                    if (Intrinsics.areEqual(uid, userId2)) {
                        return;
                    }
                }
            }
        }
        LJJIJL();
    }

    @Subscribe
    public final void onShareCompleteEventReceived(ShareCompleteEvent event) {
        String userId;
        Intrinsics.checkNotNullParameter(event, "event");
        List<IMContact> listArrayListOf = event.contactList;
        if (listArrayListOf == null) {
            listArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(event.contact);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("the contact size ");
        sb.append(listArrayListOf.size());
        ALog.i("CoinShareManagerServiceImpl", StringBuilderCache.release(sb));
        if (listArrayListOf.size() == 1) {
            for (IMContact iMContact : listArrayListOf) {
                if (iMContact instanceof IMUser) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("user ");
                    IMUser iMUser = (IMUser) iMContact;
                    sb2.append(iMUser.getUid());
                    sb2.append(" current user ");
                    C1039703vE c1039703vE = C1039703vE.LIZ;
                    c1039703vE.getClass();
                    ConcurrentHashMap<KClass<?>, Object> concurrentHashMap = C1039703vE.LIZIZ;
                    Object obj = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class));
                    if (obj == null) {
                        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("inject not found: ");
                        sb3.append(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class).getQualifiedName());
                        campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb3));
                    }
                    String userId2 = null;
                    if (!(obj instanceof InterfaceC1106530enA)) {
                        obj = null;
                    }
                    InterfaceC1106530enA interfaceC1106530enA = (InterfaceC1106530enA) obj;
                    if (interfaceC1106530enA != null) {
                        userId = interfaceC1106530enA.getUserId();
                    } else {
                        userId = null;
                    }
                    sb2.append(userId);
                    ALog.i("CoinShareManagerServiceImpl", StringBuilderCache.release(sb2));
                    String uid = iMUser.getUid();
                    c1039703vE.getClass();
                    Object obj2 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class));
                    if (obj2 == null) {
                        CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("inject not found: ");
                        sb4.append(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class).getQualifiedName());
                        campaignLogger2.e("CampaignServiceManager", StringBuilderCache.release(sb4));
                    }
                    if (!(obj2 instanceof InterfaceC1106530enA)) {
                        obj2 = null;
                    }
                    InterfaceC1106530enA interfaceC1106530enA2 = (InterfaceC1106530enA) obj2;
                    if (interfaceC1106530enA2 != null) {
                        userId2 = interfaceC1106530enA2.getUserId();
                    }
                    if (Intrinsics.areEqual(uid, userId2)) {
                        return;
                    }
                }
            }
        }
        LJJIJL();
    }

    @Override // X.InterfaceC1104790ekM
    public final void LJ(ReplaceType replaceType, CoinReplaceTaskStatus taskStatus) {
        Intrinsics.checkNotNullParameter(replaceType, "replaceType");
        Intrinsics.checkNotNullParameter(taskStatus, "taskStatus");
        this.h.put(replaceType, taskStatus);
    }

    @Override // com.ss.android.ugc.campaign.api.coin.ICoinShareManagerService
    public final void LJIILLIIL(Drawable drawable, Drawable drawable2) {
        if (drawable != null) {
            this.o = drawable;
        }
        if (drawable2 != null) {
            this.p = drawable2;
        }
    }

    @Override // com.ss.android.ugc.campaign.api.coin.ICoinShareManagerService
    public final void LJJIIZI(Drawable drawable, Drawable drawable2) {
        if (drawable != null) {
            this.r = drawable;
        }
        if (drawable2 != null) {
            this.s = drawable2;
        }
    }

    @Override // X.InterfaceC1105190el0
    public final void onCoinFollowTaskFailed(int i, String str) {
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCoinFollowTaskFailed: ");
        sb.append(-1);
        campaignLogger.d("CoinShareManagerServiceImpl", StringBuilderCache.release(sb));
        InterfaceC1105220el3 interfaceC1105220el3 = this.e;
        if (interfaceC1105220el3 != null) {
            interfaceC1105220el3.onCoinFollowTaskFailed(-1, str);
        }
        if (str != null) {
            this.f.add(StringsKt__StringsKt.trim((CharSequence) str).toString());
        }
    }
}
