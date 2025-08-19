package com.ss.android.ugc.campaign.coin.manager;

import X.AbstractC1106960enr;
import X.AbstractC1107270eoM;
import X.C04CE;
import X.C0UKK;
import X.C1033403uD;
import X.C1034803uR;
import X.C1037303uq;
import X.C1039703vE;
import X.C1102620egr;
import X.C1102720eh1;
import X.C1107380eoX;
import X.C1107490eoi;
import X.C1107550eoo;
import X.C1107560eop;
import X.C1107600eot;
import X.C1107610eou;
import X.C1107640eox;
import X.C1107700ep3;
import X.C1107920epP;
import X.C537801wT;
import X.InterfaceC1103330ei0;
import X.InterfaceC1106530enA;
import X.InterfaceC1107250eoK;
import X.InterfaceC1107320eoR;
import X.InterfaceC1107450eoe;
import X.InterfaceC1107590eos;
import X.InterfaceC1107880epL;
import X.InterfaceC786540UmX;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.aweme.ug.CoinStrategyParamsServiceImpl;
import com.ss.android.ugc.aweme.ug.ICoinStrategyParamsService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.coin.bubble.CoinBubbleManager;
import com.ss.android.ugc.campaign.coin.pendant.CoinPendantView;
import com.ss.android.ugc.campaign.coin.pendant.UnloginStateManager;
import com.ss.android.ugc.campaign.coin.task.CoinTaskManager;
import com.ss.android.ugc.campaign.coin.task.digg.CoinFriendDiggTaskServiceImpl;
import com.ss.android.ugc.campaign.coin.task.follow.CoinFollowTaskManager;
import com.ss.android.ugc.campaign.coin.task.share.CoinShareTaskManager;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.io.File;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS201S1100000_25;
import kotlin.jvm.internal.ALambdaS27S0100001_1;
import kotlin.jvm.internal.ALambdaS550S0200000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS85S0210000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes19.dex */
public abstract class BaseCoinManager extends AbstractC1106960enr<C1107600eot> implements InterfaceC1107320eoR, InterfaceC1107250eoK, InterfaceC1107880epL, View.OnClickListener {
    public static final /* synthetic */ int H = 0;
    public C1107560eop A;
    public UnloginStateManager B;
    public long C;
    public final BaseCoinManager$resourceDownloadListener$1 D;
    public boolean E;
    public final Object F;
    public volatile long G;
    public Context d;
    public C1107600eot e;
    public volatile Function0<? extends InterfaceC1107590eos> f;
    public volatile ViewGroup g;
    public volatile CoinTaskManager h;
    public volatile CoinShareTaskManager i;
    public volatile CoinFollowTaskManager j;
    public volatile C1102620egr k;
    public CoinBubbleManager l;

    /* renamed from: m, reason: collision with root package name */
    public C1107550eoo f13757m;
    public volatile boolean n;
    public CoinChecker o;
    public long p;
    public InterfaceC1107450eoe q;
    public volatile boolean r;
    public volatile boolean s;

    /* renamed from: t, reason: collision with root package name */
    public String f13758t;
    public volatile boolean u;
    public volatile String v;
    public volatile boolean w;
    public volatile boolean x;
    public C1107490eoi y;
    public C1107490eoi z;

    public abstract String LJII();

    public abstract void LJIIIIZZ();

    public abstract void LJIIJ();

    public abstract void LJIILIIL(String str);

    public abstract void LJIJI(int i);

    @Override // X.InterfaceC1107320eoR
    public void cancelTimer(boolean z) {
    }

    @Override // X.InterfaceC1107320eoR
    public void hideFromCrowIncentive() {
    }

    @Override // X.AbstractC1106960enr, X.AbstractC1106950enq, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1107320eoR
    public void tryShowBubble(C1107550eoo c1107550eoo) {
    }

    @Override // X.InterfaceC1107320eoR
    public final String getCoinVersion() {
        return this.v;
    }

    static {
        new Object() { // from class: X.0enk
        };
    }

    @Override // X.InterfaceC1107250eoK
    public final void LIZJ() {
        LJIL(0.0f);
    }

    @Override // X.AbstractC1106950enq
    public final void onPause() {
        super.onPause();
        this.r = false;
    }

    @Override // X.AbstractC1106950enq
    public final void onResume() {
        super.onResume();
        this.r = true;
    }

    public final String LJIIIZ() {
        String str;
        CoinTaskManager coinTaskManager = this.h;
        if (coinTaskManager == null || (str = coinTaskManager.c) == null) {
            return "default";
        }
        return str;
    }

    @Override // X.InterfaceC1107320eoR
    public boolean isCoinUsable() {
        Function0<? extends InterfaceC1107590eos> function0 = this.f;
        if (function0 != null && function0.invoke() != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1107250eoK
    public final void onCancel() {
        CoinTaskManager coinTaskManager = this.h;
        if (coinTaskManager != null) {
            coinTaskManager.k = 0L;
        }
        LJIL(0.0f);
    }

    public final String LJI() {
        CoinBubbleManager coinBubbleManager = this.l;
        boolean z = false;
        if (coinBubbleManager != null && coinBubbleManager.LIZJ) {
            z = true;
        }
        if (z || C04CE.LIZIZ.eventHelper().LJII()) {
            return "show";
        }
        return "not_show";
    }

    @Override // X.InterfaceC1107320eoR
    public final boolean isCoinVisible() {
        Object obj;
        Function0<? extends InterfaceC1107590eos> function0 = this.f;
        View view = null;
        if (function0 != null) {
            obj = (InterfaceC1107590eos) function0.invoke();
        } else {
            obj = null;
        }
        if (obj instanceof View) {
            view = (View) obj;
        }
        if (view == null || view.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1107320eoR
    public final boolean isUserClose() {
        boolean z;
        CoinChecker coinChecker = this.o;
        if (coinChecker != null) {
            z = coinChecker.k;
        } else {
            z = true;
        }
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isUserClose = ");
        sb.append(z);
        campaignLogger.i("CoinManager", StringBuilderCache.release(sb));
        return z;
    }

    @Override // X.AbstractC1106960enr
    public final C0UKK LJFF() {
        C1039703vE.LIZ.getClass();
        Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(C0UKK.class));
        if (obj == null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inject not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(C0UKK.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
        }
        if (!(obj instanceof C0UKK)) {
            obj = null;
        }
        return (C0UKK) obj;
    }

    @Override // X.InterfaceC1107320eoR
    public final boolean inServerTime() {
        CoinChecker coinChecker = this.o;
        if (coinChecker == null) {
            return false;
        }
        ICoinStrategyParamsService iCoinStrategyParamsServiceLIZ = CoinStrategyParamsServiceImpl.LIZ();
        if (iCoinStrategyParamsServiceLIZ == null || !iCoinStrategyParamsServiceLIZ.openSeparateActivityExp()) {
            long j = coinChecker.d;
            long j2 = coinChecker.e;
            long serverTime = coinChecker.LJIIIZ().getServerTime();
            if (j > serverTime || serverTime >= j2) {
                return false;
            }
        }
        return true;
    }

    @Override // X.InterfaceC1107250eoK
    public void onFinish() {
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        campaignLogger.i("CoinManager", "CoinManager onFinish");
        CoinChecker coinChecker = this.o;
        if (coinChecker != null && coinChecker.LJIIJJI()) {
            LJIL(1.0f);
            InterfaceC1107450eoe interfaceC1107450eoe = this.q;
            if (interfaceC1107450eoe != null) {
                interfaceC1107450eoe.LIZIZ(0L, new ALambdaS856S0100000_25(this, 400));
                return;
            }
            return;
        }
        campaignLogger.e("CoinManager", "not in task time");
        LJIL(0.0f);
        CoinTaskManager coinTaskManager = this.h;
        if (coinTaskManager == null) {
            return;
        }
        coinTaskManager.LJ();
    }

    @Override // X.InterfaceC1107320eoR
    public final JsonObject getGoldFeature() {
        C1039703vE.LIZ.getClass();
        Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC786540UmX.class));
        if (obj == null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inject not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(InterfaceC786540UmX.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
        }
        if (!(obj instanceof InterfaceC786540UmX)) {
            obj = null;
        }
        InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) obj;
        if (interfaceC1103330ei0 == null) {
            return null;
        }
        return (JsonObject) interfaceC1103330ei0.getValue();
    }

    @Override // X.AbstractC1106960enr, X.AbstractC1106950enq
    public void onDestroy() {
        Object obj;
        super.onDestroy();
        onCancel();
        this.s = false;
        this.e = null;
        CoinTaskManager coinTaskManager = this.h;
        if (coinTaskManager != null) {
            coinTaskManager.LJ();
        }
        CoinTaskManager coinTaskManager2 = this.h;
        if (coinTaskManager2 != null) {
            coinTaskManager2.onDestroy();
        }
        Function0<? extends InterfaceC1107590eos> function0 = this.f;
        if (function0 != null && (obj = (InterfaceC1107590eos) function0.invoke()) != null && (obj instanceof View)) {
            View view = (View) obj;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, null);
            ViewGroup viewGroup = this.g;
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
            }
        }
        this.y = null;
        this.z = null;
        this.h = null;
        CoinShareTaskManager coinShareTaskManager = this.i;
        if (coinShareTaskManager != null) {
            coinShareTaskManager.LJFF();
        }
        CoinFollowTaskManager coinFollowTaskManager = this.j;
        if (coinFollowTaskManager != null) {
            coinFollowTaskManager.onDestroy();
        }
        C1102620egr c1102620egr = this.k;
        if (c1102620egr != null) {
            CoinFriendDiggTaskServiceImpl.LJI().LIZLLL(null);
            EventBusWrapper.unregister(c1102620egr);
            c1102620egr.LIZJ = null;
        }
        this.f = null;
        this.g = null;
        this.q = null;
        CoinChecker coinChecker = this.o;
        if (coinChecker != null) {
            coinChecker.onDestroy();
        }
        this.o = null;
        CampaignLogger.INSTANCE.e("CoinManager", "main activity destroy");
        this.d = null;
        EventBusWrapper.unregister(this);
    }

    public void LJIIZILJ() {
        CoinChecker coinChecker;
        CoinTaskManager coinTaskManager;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        campaignLogger.d("CoinManager", "readyToStartTask");
        C1039703vE.LIZ.getClass();
        Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class));
        if (obj == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inject not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
        }
        if (!(obj instanceof InterfaceC1106530enA)) {
            obj = null;
        }
        InterfaceC1106530enA interfaceC1106530enA = (InterfaceC1106530enA) obj;
        if ((interfaceC1106530enA != null && interfaceC1106530enA.isLogin()) || C1037303uq.LIZ() || (this.B != null && UnloginStateManager.LIZJ())) {
            CoinChecker coinChecker2 = this.o;
            if (coinChecker2 != null && coinChecker2.LJIIJJI() && (coinChecker = this.o) != null && !coinChecker.k && (coinTaskManager = this.h) != null) {
                Function0<? extends InterfaceC1107590eos> function0 = this.f;
                if (function0 != null) {
                    function0.invoke();
                }
                CoinTaskManager.LIZIZ(coinTaskManager, false, new ALambdaS909S0100000_25(this, 238), 14);
                return;
            }
            return;
        }
        campaignLogger.i("CoinManager", "load task: not login");
    }

    public void LJIL(float f) {
        InterfaceC1107450eoe interfaceC1107450eoe = this.q;
        if (interfaceC1107450eoe != null) {
            interfaceC1107450eoe.LIZJ(0L, new ALambdaS27S0100001_1(f, this, 1));
        }
    }

    public final void LJIILJJIL(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        String message = e.getMessage();
        if (message == null) {
            message = "load error";
        }
        campaignLogger.e("CoinManager", message);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.ss.android.ugc.campaign.coin.manager.BaseCoinManager$resourceDownloadListener$1] */
    public BaseCoinManager(LifecycleOwner lifecycleOwner) {
        super(lifecycleOwner);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.p = 20000L;
        this.v = "";
        this.A = new C1107560eop();
        EventBusWrapper.register(this);
        this.D = new C1107920epP() { // from class: com.ss.android.ugc.campaign.coin.manager.BaseCoinManager$resourceDownloadListener$1
            public long a;

            @Override // X.C1107920epP, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onStart(DownloadInfo downloadInfo) {
                this.a = SystemClock.elapsedRealtime();
            }

            @Override // X.C1107920epP, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onPause(DownloadInfo downloadInfo) {
                CampaignLogger.INSTANCE.e("CoinManager", "CoinManager download failed cause onPause");
                if (downloadInfo != null) {
                    Downloader.getInstance(this.b.d).removeSubThreadListener(downloadInfo.getId(), this);
                }
            }

            @Override // X.C1107920epP, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(DownloadInfo downloadInfo) {
                String targetFilePath;
                long jElapsedRealtime = SystemClock.elapsedRealtime() - this.a;
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - this.b.C;
                if (jElapsedRealtime >= 30) {
                    Long lValueOf = Long.valueOf(jElapsedRealtime);
                    this.b.LJIIIIZZ();
                    C1107700ep3.LIZ(lValueOf, "success", "pendant");
                } else {
                    Long lValueOf2 = Long.valueOf(jElapsedRealtime);
                    this.b.LJIIIIZZ();
                    C1107700ep3.LIZ(lValueOf2, "success_without_downloading", "pendant");
                }
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("download resource onSuccessed, duration=");
                sb.append(jElapsedRealtime);
                sb.append(", totalDuration=");
                sb.append(jElapsedRealtime2);
                campaignLogger.i("CoinManager", StringBuilderCache.release(sb));
                if (downloadInfo != null && (targetFilePath = downloadInfo.getTargetFilePath()) != null) {
                    BaseCoinManager baseCoinManager = this.b;
                    InterfaceC1107450eoe interfaceC1107450eoe = baseCoinManager.q;
                    if (interfaceC1107450eoe != null) {
                        interfaceC1107450eoe.LIZLLL(0L, new ALambdaS909S0100000_25(this.b, 239), new ALambdaS201S1100000_25(baseCoinManager, targetFilePath, 15));
                    }
                    Downloader.getInstance(this.b.d).removeMainThreadListener(downloadInfo.getId(), this);
                    return;
                }
                this.b.LJIILJJIL(new Exception("CoinManager download error: path is null"));
                this.b.LJIIIIZZ();
                C1107640eox.LIZ(null, "pendant", "return_path_null");
            }

            @Override // X.C1107920epP, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CoinManager download failed ");
                sb.append(baseException);
                campaignLogger.e("CoinManager", StringBuilderCache.release(sb));
                this.b.LJIIIIZZ();
                C1107700ep3.LIZ(0L, "failed", "pendant");
                BaseCoinManager baseCoinManager = this.b;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("CoinManager download failed ");
                sb2.append(baseException);
                baseCoinManager.LJIILJJIL(new Exception(StringBuilderCache.release(sb2)));
                if (downloadInfo != null) {
                    Downloader.getInstance(this.b.d).removeMainThreadListener(downloadInfo.getId(), this);
                }
            }
        };
        this.F = new Object();
    }

    @Override // X.InterfaceC1107250eoK
    public void onTick(long j) {
        InterfaceC1107590eos interfaceC1107590eosInvoke;
        Function0<? extends InterfaceC1107590eos> function0 = this.f;
        if (function0 == null || function0.invoke() == null) {
            CampaignLogger.INSTANCE.e("CoinManager", "onTick: coin view is null");
        }
        final float f = (r4 - j) / this.p;
        if (f >= 0.0f) {
            Function0<? extends InterfaceC1107590eos> function02 = this.f;
            if (function02 != null && (interfaceC1107590eosInvoke = function02.invoke()) != null) {
                interfaceC1107590eosInvoke.setProgress(f);
            }
            C537801wT.LIZIZ(new Runnable() { // from class: X.04CV
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C04CE.LIZIZ.progressChange(f);
                }
            });
        }
    }

    @Override // X.InterfaceC1107320eoR
    public final void updatePendantData(String pendantData) {
        Intrinsics.checkNotNullParameter(pendantData, "pendantData");
        CoinTaskManager coinTaskManager = this.h;
        if (coinTaskManager != null) {
            Object objFromJson = GsonUtil.fromJson(pendantData, (Class<Object>) C1034803uR.class);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            coinTaskManager.LJI(new C1033403uD((C1034803uR) objFromJson, new C1102720eh1(null, false), 0), "", System.currentTimeMillis(), LiveAudienceAvatarConfig.DEFAULT, true, AFLambdaS383S0000000_25.get$arr$(603));
        }
    }

    public static C1107490eoi LJIILL(File lottieDir) {
        File file;
        Intrinsics.checkNotNullParameter(lottieDir, "lottieDir");
        File[] fileArrListFiles = lottieDir.listFiles();
        File file2 = null;
        if (fileArrListFiles != null) {
            int length = fileArrListFiles.length;
            for (int i = 0; i < length; i++) {
                file = fileArrListFiles[i];
                String name = file.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                if (StringsKt__StringsJVMKt.endsWith$default(name, "data_edge.json", false, 2, null)) {
                    break;
                }
            }
            file = null;
        } else {
            file = null;
        }
        File[] fileArrListFiles2 = lottieDir.listFiles();
        if (fileArrListFiles2 != null) {
            int length2 = fileArrListFiles2.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length2) {
                    break;
                }
                File file3 = fileArrListFiles2[i2];
                if (file3.isDirectory()) {
                    String name2 = file3.getName();
                    Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                    if (!StringsKt__StringsKt.contains$default((CharSequence) name2, (CharSequence) "__MACOSX", false, 2, (Object) null)) {
                        String name3 = file3.getName();
                        Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
                        if (!StringsKt__StringsKt.contains$default((CharSequence) name3, (CharSequence) ".DS_Store", false, 2, (Object) null)) {
                            file2 = file3;
                            break;
                        }
                    } else {
                        continue;
                    }
                }
                i2++;
            }
        }
        return new C1107490eoi(file, file2);
    }

    public static C1107490eoi LJIILLIIL(File lottieDir) {
        File file;
        Intrinsics.checkNotNullParameter(lottieDir, "lottieDir");
        File[] fileArrListFiles = lottieDir.listFiles();
        File file2 = null;
        if (fileArrListFiles != null) {
            int length = fileArrListFiles.length;
            for (int i = 0; i < length; i++) {
                file = fileArrListFiles[i];
                String name = file.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                if (StringsKt__StringsJVMKt.endsWith$default(name, "data.json", false, 2, null)) {
                    break;
                }
            }
            file = null;
        } else {
            file = null;
        }
        File[] fileArrListFiles2 = lottieDir.listFiles();
        if (fileArrListFiles2 != null) {
            int length2 = fileArrListFiles2.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length2) {
                    break;
                }
                File file3 = fileArrListFiles2[i2];
                if (file3.isDirectory()) {
                    String name2 = file3.getName();
                    Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                    if (!StringsKt__StringsKt.contains$default((CharSequence) name2, (CharSequence) "__MACOSX", false, 2, (Object) null)) {
                        String name3 = file3.getName();
                        Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
                        if (!StringsKt__StringsKt.contains$default((CharSequence) name3, (CharSequence) ".DS_Store", false, 2, (Object) null)) {
                            file2 = file3;
                            break;
                        }
                    } else {
                        continue;
                    }
                }
                i2++;
            }
        }
        return new C1107490eoi(file, file2);
    }

    @Override // X.InterfaceC1107250eoK
    public final void LIZIZ(long j) {
        String strLJI;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoinManager onStart ");
        sb.append(j);
        campaignLogger.i("CoinManager", StringBuilderCache.release(sb));
        this.p = j;
        C1107600eot c1107600eot = this.e;
        JsonObject jsonObject = null;
        if (c1107600eot != null) {
            strLJI = c1107600eot.LJI();
        } else {
            strLJI = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("pendant_id", strLJI);
        C1039703vE.LIZ.getClass();
        Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC786540UmX.class));
        if (obj == null) {
            campaignLogger.e("CampaignServiceManager", "inject not found: " + Reflection.getOrCreateKotlinClass(InterfaceC786540UmX.class).getQualifiedName());
        }
        if (!(obj instanceof InterfaceC786540UmX)) {
            obj = null;
        }
        InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) obj;
        if (interfaceC1103330ei0 != null) {
            jsonObject = (JsonObject) interfaceC1103330ei0.getValue();
        }
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        C1107610eou.LIZ(jsonObject, eventMapBuilderNewBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("read_progress_bar_start_task", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.campaign.coin.CoinMobClickHelper", "com.ss.android.ugc.campaign.coin.CoinMobClickHelper", "mobStartVideoTask", "(Ljava/lang/String;)V", "0");
    }

    @Override // X.InterfaceC1107320eoR
    public void onClickBubbleEvent(String str) {
        int iIntValue;
        String strLJI;
        InterfaceC1107590eos interfaceC1107590eosInvoke;
        Integer numLIZ;
        C1039703vE.LIZ.getClass();
        Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class));
        if (obj == null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inject not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
        }
        String bodyStatue = null;
        if (!(obj instanceof InterfaceC1106530enA)) {
            obj = null;
        }
        InterfaceC1106530enA interfaceC1106530enA = (InterfaceC1106530enA) obj;
        if (interfaceC1106530enA != null && (numLIZ = C1107380eoX.LIZ(Boolean.valueOf(interfaceC1106530enA.isLogin()))) != null) {
            iIntValue = numLIZ.intValue();
        } else {
            iIntValue = 0;
        }
        Integer numValueOf = Integer.valueOf(iIntValue);
        C1107600eot c1107600eot = this.e;
        if (c1107600eot != null) {
            strLJI = c1107600eot.LJI();
        } else {
            strLJI = null;
        }
        String strLJIIIZ = LJIIIZ();
        Function0<? extends InterfaceC1107590eos> function0 = this.f;
        if (function0 != null && (interfaceC1107590eosInvoke = function0.invoke()) != null) {
            bodyStatue = interfaceC1107590eosInvoke.getBodyStatue();
        }
        C1107610eou.LIZLLL(null, numValueOf, strLJI, strLJIIIZ, bodyStatue, str, LJII(), "", "", "", 0);
    }

    @Override // X.InterfaceC1107320eoR
    public void onShowBubbleEvent(String str) {
        int iIntValue;
        String strLJI;
        InterfaceC1107590eos interfaceC1107590eosInvoke;
        Integer numLIZ;
        C1039703vE.LIZ.getClass();
        Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class));
        if (obj == null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inject not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
        }
        String bodyStatue = null;
        if (!(obj instanceof InterfaceC1106530enA)) {
            obj = null;
        }
        InterfaceC1106530enA interfaceC1106530enA = (InterfaceC1106530enA) obj;
        if (interfaceC1106530enA != null && (numLIZ = C1107380eoX.LIZ(Boolean.valueOf(interfaceC1106530enA.isLogin()))) != null) {
            iIntValue = numLIZ.intValue();
        } else {
            iIntValue = 0;
        }
        Integer numValueOf = Integer.valueOf(iIntValue);
        C1107600eot c1107600eot = this.e;
        if (c1107600eot != null) {
            strLJI = c1107600eot.LJI();
        } else {
            strLJI = null;
        }
        String strLJIIIZ = LJIIIZ();
        Function0<? extends InterfaceC1107590eos> function0 = this.f;
        if (function0 != null && (interfaceC1107590eosInvoke = function0.invoke()) != null) {
            bodyStatue = interfaceC1107590eosInvoke.getBodyStatue();
        }
        C1107610eou.LJ(null, numValueOf, strLJI, strLJIIIZ, bodyStatue, str, LJII(), "", "", "", 0);
    }

    @Override // androidx.lifecycle.Observer
    /* renamed from: LJIIJJI, reason: merged with bridge method [inline-methods] */
    public void onChanged(C1107600eot c1107600eot) {
        boolean z;
        String strLJIJ;
        String strLJIJ2;
        String strLJIJ3;
        C1107600eot c1107600eot2;
        String strLJIJ4;
        String strLJIJ5;
        LJIIIIZZ();
        boolean z2 = false;
        if (Intrinsics.areEqual("pendant", "pendant")) {
            C1107640eox.LIZ = false;
        } else {
            C1107640eox.LIZIZ = false;
        }
        if (c1107600eot != null && c1107600eot.LJJIII) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            LJIIIIZZ();
            C1107640eox.LIZ(null, "pendant", "avoid_by_other_pendant");
            return;
        }
        this.e = c1107600eot;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoinManager onChanged: ");
        sb.append(this.e);
        campaignLogger.i("CoinManager", StringBuilderCache.release(sb));
        if (this.f13758t == null && (c1107600eot2 = this.e) != null && (strLJIJ4 = c1107600eot2.LJIJ()) != null && LoaderUtil.INSTANCE.isNotNullOrEmpty(strLJIJ4)) {
            C1107600eot c1107600eot3 = this.e;
            if (c1107600eot3 != null) {
                strLJIJ5 = c1107600eot3.LJIJ();
            } else {
                strLJIJ5 = null;
            }
            this.f13758t = strLJIJ5;
        } else {
            C1107600eot c1107600eot4 = this.e;
            if (c1107600eot4 != null && (strLJIJ = c1107600eot4.LJIJ()) != null && LoaderUtil.INSTANCE.isNotNullOrEmpty(strLJIJ)) {
                String str = this.f13758t;
                C1107600eot c1107600eot5 = this.e;
                if (c1107600eot5 != null) {
                    strLJIJ2 = c1107600eot5.LJIJ();
                } else {
                    strLJIJ2 = null;
                }
                if (!Intrinsics.areEqual(str, strLJIJ2)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onChanged: current style is ");
                    sb2.append(this.f13758t);
                    campaignLogger.e("CoinManager", StringBuilderCache.release(sb2));
                    return;
                }
            }
        }
        if (this.A != null) {
            Function0<? extends InterfaceC1107590eos> function0 = this.f;
            if (function0 == null || function0.invoke() == null) {
                z2 = true;
            }
            ALambdaS856S0100000_25 aLambdaS856S0100000_25 = new ALambdaS856S0100000_25(this, 398);
            ALambdaS856S0100000_25 aLambdaS856S0100000_252 = new ALambdaS856S0100000_25(this, 399);
            if (c1107600eot != null) {
                strLJIJ3 = c1107600eot.LJIJ();
            } else {
                strLJIJ3 = null;
            }
            if (Intrinsics.areEqual(strLJIJ3, "pendant")) {
                campaignLogger.d("PendantCoinStyleChecker", "normal show pendant");
                aLambdaS856S0100000_25.invoke();
                C1107560eop.LIZ(c1107600eot);
                return;
            }
            campaignLogger.d("PendantCoinStyleChecker", "not pendant, may need downgrade");
            if (c1107600eot != null) {
                if (true ^ HomeSideBarServiceProxy.INSTANCE.isLeftSideBarPageInMain()) {
                    c1107600eot.LJJIIJ = "navigation";
                    campaignLogger.d("PendantCoinStyleChecker", "onDowngrade");
                    aLambdaS856S0100000_25.invoke();
                    C1107560eop.LIZ(c1107600eot);
                } else {
                    c1107600eot.LJJIIJ = "pendant";
                    campaignLogger.e("PendantCoinStyleChecker", "onChanged: style is not match");
                    aLambdaS856S0100000_252.invoke();
                }
                C1107640eox.LIZ(null, "sidebar", "illegal_coin_style");
                return;
            }
            campaignLogger.i("PendantCoinStyleChecker", "current conf is null, will not init");
            C1107640eox.LIZ(Boolean.valueOf(z2), "pendant", "resource_config_null");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIL(X.C1107550eoo r11) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.campaign.coin.manager.BaseCoinManager.LJIIL(X.0eoo):void");
    }

    @Override // X.InterfaceC1107320eoR
    public void changePendantStatus(int i, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
    }

    @Override // X.InterfaceC1107320eoR
    public synchronized void attachView(Context context, ViewGroup root) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(root, "root");
        CampaignLogger.INSTANCE.d("CoinManager", "attachView");
        this.d = context;
        this.g = root;
    }

    @Override // X.InterfaceC1107320eoR
    public final int restartCoinTask(long j, boolean z) {
        AbstractC1107270eoM abstractC1107270eoM;
        if (z) {
            CampaignLogger.INSTANCE.i("CoinManager", "restartCoinTask force:true");
            this.u = true;
            InterfaceC1107450eoe interfaceC1107450eoe = this.q;
            if (interfaceC1107450eoe != null) {
                interfaceC1107450eoe.LIZIZ(j, new ALambdaS856S0100000_25(this, 401));
            }
            return 0;
        }
        if (isCoinUsable() && !isUserClose()) {
            CoinTaskManager coinTaskManager = this.h;
            if (coinTaskManager != null && (abstractC1107270eoM = coinTaskManager.b) != null && abstractC1107270eoM.a) {
                CampaignLogger.INSTANCE.i("CoinManager", "restartCoinTask REJECTED. anther task is running");
                return 2;
            }
            if (this.u) {
                CampaignLogger.INSTANCE.i("CoinManager", "restartCoinTask REJECTED. duplex invoke");
                return 3;
            }
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("restartCoinTask DELAY. ");
            sb.append(j);
            sb.append(" mills");
            campaignLogger.i("CoinManager", StringBuilderCache.release(sb));
            this.u = true;
            InterfaceC1107450eoe interfaceC1107450eoe2 = this.q;
            if (interfaceC1107450eoe2 != null) {
                interfaceC1107450eoe2.LIZIZ(j, new ALambdaS856S0100000_25(this, 402));
            }
            return 0;
        }
        CampaignLogger.INSTANCE.i("CoinManager", "restartCoinTask REJECTED. coin is invisible");
        return 1;
    }

    public final void LJIJ(C1107600eot conf, boolean z) {
        boolean z2;
        InterfaceC1107590eos interfaceC1107590eosInvoke;
        InterfaceC1107590eos interfaceC1107590eosInvoke2;
        CoinPendantView coinPendantView;
        LottieAnimationView edgeLottieView;
        LottieAnimationView expandLottieView;
        InterfaceC1107590eos interfaceC1107590eosInvoke3;
        Intrinsics.checkNotNullParameter(conf, "conf");
        Function0<? extends InterfaceC1107590eos> function0 = this.f;
        if (function0 != null && (interfaceC1107590eosInvoke3 = function0.invoke()) != null && interfaceC1107590eosInvoke3.isAnimating()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            campaignLogger.i("CoinManager", "coinView is Animating");
            Function0<? extends InterfaceC1107590eos> function02 = this.f;
            if (function02 != null) {
                interfaceC1107590eosInvoke = function02.invoke();
            } else {
                interfaceC1107590eosInvoke = null;
            }
            if ((interfaceC1107590eosInvoke instanceof CoinPendantView) && (((edgeLottieView = (coinPendantView = (CoinPendantView) interfaceC1107590eosInvoke).getEdgeLottieView()) != null && edgeLottieView.getRepeatCount() == -1) || ((expandLottieView = coinPendantView.getExpandLottieView()) != null && expandLottieView.getRepeatCount() == -1))) {
                campaignLogger.d("CoinManager", "repeat infinite, before setOnAnimationEndListener");
                return;
            }
            Function0<? extends InterfaceC1107590eos> function03 = this.f;
            if (function03 != null && (interfaceC1107590eosInvoke2 = function03.invoke()) != null) {
                interfaceC1107590eosInvoke2.setOnAnimationEndListener(new ALambdaS550S0200000_25(this, conf, 71));
                return;
            }
            return;
        }
        CampaignLogger.INSTANCE.i("CoinManager", "coinView is not Animating");
        InterfaceC1107450eoe interfaceC1107450eoe = this.q;
        if (interfaceC1107450eoe != null) {
            interfaceC1107450eoe.LIZJ(0L, new ALambdaS85S0210000_25(this, z, conf, 2));
        }
    }

    @Override // X.InterfaceC1107320eoR
    public boolean setUserClose(boolean z, boolean z2, boolean z3) {
        if (this.o == null) {
            CampaignLogger.INSTANCE.e("CoinManager", "setUserClose: coinChecker == null");
        }
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setUserClose = ");
        sb.append(z);
        campaignLogger.i("CoinManager", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("close=");
        sb2.append(z);
        sb2.append(", getTask=");
        sb2.append(z3);
        campaignLogger.i("coinHideManager", StringBuilderCache.release(sb2));
        boolean z4 = true;
        if (!z) {
            CoinChecker coinChecker = this.o;
            if (coinChecker != null) {
                coinChecker.LJIILIIL(z, z2, false, new ALambdaS856S0100000_25(this, 405));
            } else {
                z4 = false;
            }
            if (z3) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("getTask, coinTaskManager=");
                sb3.append(this.h);
                campaignLogger.i("coinHideManager", StringBuilderCache.release(sb3));
                InterfaceC1107450eoe interfaceC1107450eoe = this.q;
                if (interfaceC1107450eoe != null) {
                    interfaceC1107450eoe.LIZIZ(0L, new ALambdaS856S0100000_25(this, 403));
                }
            }
            return z4;
        }
        CoinChecker coinChecker2 = this.o;
        if (coinChecker2 != null) {
            coinChecker2.LJIILIIL(z, z2, false, new ALambdaS856S0100000_25(this, 404));
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x0123 A[Catch: all -> 0x01dd, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0006, B:6:0x000c, B:8:0x0010, B:13:0x001b, B:14:0x0023, B:16:0x003c, B:18:0x0043, B:21:0x004b, B:23:0x0050, B:24:0x0054, B:32:0x0069, B:34:0x006d, B:36:0x0072, B:37:0x0076, B:39:0x007e, B:41:0x008a, B:43:0x0094, B:45:0x0098, B:46:0x009e, B:48:0x00a2, B:51:0x00a9, B:53:0x00af, B:55:0x00b5, B:58:0x00e7, B:60:0x00eb, B:61:0x00f9, B:62:0x00fb, B:64:0x0103, B:66:0x0107, B:67:0x010a, B:69:0x010e, B:71:0x0116, B:72:0x011a, B:74:0x0123, B:76:0x0127, B:77:0x012d, B:79:0x0131, B:85:0x013d, B:87:0x0143, B:88:0x0147, B:90:0x014b, B:92:0x0156, B:93:0x0158, B:97:0x0165, B:99:0x0169, B:100:0x016f, B:102:0x0173, B:103:0x0175, B:105:0x017d, B:107:0x0185, B:108:0x0189, B:116:0x019e, B:118:0x01a4, B:119:0x01a8, B:121:0x01be, B:122:0x01c2, B:115:0x019a, B:95:0x015d, B:125:0x01d2), top: B:133:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x014b A[Catch: all -> 0x01dd, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0006, B:6:0x000c, B:8:0x0010, B:13:0x001b, B:14:0x0023, B:16:0x003c, B:18:0x0043, B:21:0x004b, B:23:0x0050, B:24:0x0054, B:32:0x0069, B:34:0x006d, B:36:0x0072, B:37:0x0076, B:39:0x007e, B:41:0x008a, B:43:0x0094, B:45:0x0098, B:46:0x009e, B:48:0x00a2, B:51:0x00a9, B:53:0x00af, B:55:0x00b5, B:58:0x00e7, B:60:0x00eb, B:61:0x00f9, B:62:0x00fb, B:64:0x0103, B:66:0x0107, B:67:0x010a, B:69:0x010e, B:71:0x0116, B:72:0x011a, B:74:0x0123, B:76:0x0127, B:77:0x012d, B:79:0x0131, B:85:0x013d, B:87:0x0143, B:88:0x0147, B:90:0x014b, B:92:0x0156, B:93:0x0158, B:97:0x0165, B:99:0x0169, B:100:0x016f, B:102:0x0173, B:103:0x0175, B:105:0x017d, B:107:0x0185, B:108:0x0189, B:116:0x019e, B:118:0x01a4, B:119:0x01a8, B:121:0x01be, B:122:0x01c2, B:115:0x019a, B:95:0x015d, B:125:0x01d2), top: B:133:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void LJIJJ(X.C1107550eoo r9, int r10, android.view.View r11) {
        /*
            Method dump skipped, instructions count: 480
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.campaign.coin.manager.BaseCoinManager.LJIJJ(X.0eoo, int, android.view.View):void");
    }
}
