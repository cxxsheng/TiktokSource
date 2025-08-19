package com.ss.android.ugc.pendant_base.pipeline.video;

import X.C0IJR;
import X.C1114080ezL;
import X.C1126810fJs;
import X.C1129430fO6;
import X.C1129690fOW;
import X.C1129760fOd;
import X.C1129790fOg;
import X.C1132590fTC;
import X.C1133640fUt;
import X.C1134430fWA;
import X.C1138670fd0;
import X.C1139710feg;
import X.C779860Ubl;
import X.C817760Vvn;
import X.InterfaceC1128650fMq;
import X.InterfaceC1128660fMr;
import X.InterfaceC1129480fOB;
import X.InterfaceC1129700fOX;
import X.InterfaceC1130900fQT;
import X.InterfaceC1130990fQc;
import X.InterfaceC1131930fS8;
import X.InterfaceC1131950fSA;
import X.InterfaceC1132130fSS;
import X.InterfaceC1132140fST;
import X.InterfaceC1132170fSW;
import X.InterfaceC1132430fSw;
import X.InterfaceC518780KGb;
import Y.AConsumerS112S0100000_25;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.feature.FeatureCoreFactory;
import com.bytedance.pitaya.api.feature.IFeatureCore;
import com.bytedance.pitaya.api.feature.IKVStore;
import com.bytedance.pitaya.api.mutilinstance.HostSetupListener;
import com.bytedance.pitaya.api.mutilinstance.HostSetupWatcher;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.goldbooster.ug_common.common_service.UgLocalCacheService;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.pendant.IPendantConfig;
import com.ss.android.ugc.pendant.IVideoPendant;
import com.ss.android.ugc.pendant.ability.GoldPendantService;
import com.ss.android.ugc.pendant.abtest.PlayletIncentiveRoiAb;
import com.ss.android.ugc.pendant.abtest.PlayletIncentiveRoiHotAb;
import com.ss.android.ugc.pendant.feed_vv_style.FeedVVType;
import com.ss.android.ugc.pendant.pipeline.DoneReadAwardType;
import com.ss.android.ugc.pendant_base.enhance_pendant.EnhanceVideoInfoManager;
import com.ss.android.ugc.pendant_base.enhance_pendant.VideoPendantAwardManager;
import com.ss.android.ugc.pendant_base.experiment.CoinFeatureExperiment;
import com.ss.android.ugc.pendant_base.impl.PendantConfigImpl;
import com.ss.android.ugc.pendant_base.impl.PendantFactoryImpl;
import com.ss.android.ugc.pendant_base.pipeline.video.VideoAwardPipeline;
import com.ss.android.ugc.pendant_base.playlet_incentive.PlayletIncentiveComponent;
import com.ss.android.ugc.pendant_base.presenter.BasePendantPresenter;
import com.ss.android.ugc.pendant_base.watch_video_task.WatchVideoTaskComponent$submitTask$1;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS5S1300100_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class VideoAwardPipeline extends C1129760fOd implements InterfaceC1129480fOB, InterfaceC1129700fOX {
    public final List<InterfaceC1129700fOX> b = new ArrayList();
    public IKVStore c;
    public boolean d;
    public FeedVVType e;

    @Override // X.InterfaceC1129480fOB
    public final void LIZ() {
        if (CoinFeatureExperiment.LIZ()) {
            Intrinsics.checkNotNull(Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0fSv
                public CallbackRunnable _d_p;
                public final /* synthetic */ InterfaceC1129700fOX b = null;

                @Override // java.lang.Runnable
                public final void run() {
                    VideoAwardPipeline.LJJIFFI(this.a, this.b, true, null, null, 12);
                }
            }));
        } else {
            LJJIFFI(this, null, false, null, null, 14);
        }
    }

    @Override // X.InterfaceC1129480fOB
    public final void LJIJJLI(InterfaceC1129700fOX listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.b).add(listener);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoinFeatureExperiment: open: ");
        sb.append(CoinFeatureExperiment.LIZ());
        ALog.i("VideoAwardPipeline", StringBuilderCache.release(sb));
        if (CoinFeatureExperiment.LIZ()) {
            HostSetupWatcher.INSTANCE.registerHostSetupListener(new HostSetupListener() { // from class: com.ss.android.ugc.pendant_base.pipeline.video.VideoAwardPipeline$addAwardListener$1
                @Override // com.bytedance.pitaya.api.mutilinstance.HostSetupListener
                public void onHostSetup(boolean z) {
                    IKVStore iKVStoreCreateInMemoryKVStore;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onHostSetup: success: ");
                    sb2.append(z);
                    ALog.i("VideoAwardPipeline", StringBuilderCache.release(sb2));
                    if (z) {
                        VideoAwardPipeline videoAwardPipeline = this.this$0;
                        IFeatureCore featureCore = FeatureCoreFactory.INSTANCE.getFeatureCore(String.valueOf(AppContextManager.INSTANCE.getAppId()));
                        if (featureCore != null) {
                            iKVStoreCreateInMemoryKVStore = featureCore.createInMemoryKVStore("douyin_lite_coins_features");
                        } else {
                            iKVStoreCreateInMemoryKVStore = null;
                        }
                        videoAwardPipeline.c = iKVStoreCreateInMemoryKVStore;
                    }
                }
            });
        }
    }

    @Override // X.InterfaceC1129480fOB
    public final void LIZLLL(DoneReadAwardType awardType, JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(awardType, "awardType");
        LJJIFFI(this, null, false, awardType, jsonObject, 2);
    }

    @Override // X.InterfaceC1129480fOB
    public final void LJI(WatchVideoTaskComponent$submitTask$1 watchVideoTaskComponent$submitTask$1, JsonObject jsonObject) {
        LJJIFFI(this, watchVideoTaskComponent$submitTask$1, false, null, jsonObject, 6);
    }

    @Override // X.InterfaceC1129700fOX
    public final void LLLLJ(Throwable t2, DoneReadAwardType awardType) {
        boolean z;
        InterfaceC1130900fQT topView;
        InterfaceC1128660fMr interfaceC1128660fMr;
        InterfaceC1132130fSS interfaceC1132130fSS;
        C1129430fO6 c1129430fO6B;
        InterfaceC1128650fMq interfaceC1128650fMq;
        String strLJFF;
        boolean z2;
        boolean z3;
        boolean z4;
        Intrinsics.checkNotNullParameter(t2, "t");
        Intrinsics.checkNotNullParameter(awardType, "awardType");
        GoldPendantService goldPendantService = GoldPendantService.INSTANCE;
        InterfaceC1130990fQc interfaceC1130990fQc = (InterfaceC1130990fQc) goldPendantService.query(InterfaceC1130990fQc.class);
        if (interfaceC1130990fQc != null) {
            interfaceC1130990fQc.LJLJLJ(t2);
        }
        InterfaceC1131930fS8 interfaceC1131930fS8 = (InterfaceC1131930fS8) goldPendantService.query(InterfaceC1131930fS8.class);
        if (interfaceC1131930fS8 != null && interfaceC1131930fS8.LJIJJLI()) {
            z = true;
        } else {
            z = false;
        }
        BasePendantPresenter basePendantPresenterLJJI = LJJI();
        if (basePendantPresenterLJJI != null) {
            topView = basePendantPresenterLJJI.getTopView();
        } else {
            topView = null;
        }
        if ((topView instanceof InterfaceC1128660fMr) && (interfaceC1128660fMr = (InterfaceC1128660fMr) topView) != null && !z && awardType == DoneReadAwardType.NORMAL) {
            BasePendantPresenter basePendantPresenterLJJI2 = LJJI();
            if (basePendantPresenterLJJI2 != null && (c1129430fO6B = basePendantPresenterLJJI2.b()) != null && (interfaceC1128650fMq = c1129430fO6B.LJ) != null) {
                InterfaceC1132130fSS interfaceC1132130fSS2 = (InterfaceC1132130fSS) goldPendantService.query(InterfaceC1132130fSS.class);
                if (interfaceC1132130fSS2 != null && interfaceC1132130fSS2.LLIIIZ()) {
                    strLJFF = "";
                } else {
                    strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f116b3c);
                }
                Intrinsics.checkNotNull(strLJFF);
                C1129790fOg c1129790fOg = new C1129790fOg(true, true, null, strLJFF, new C1129690fOW(0), null, 153);
                c1129790fOg.LJIIJ = false;
                InterfaceC1131950fSA interfaceC1131950fSA = (InterfaceC1131950fSA) goldPendantService.query(InterfaceC1131950fSA.class);
                if (interfaceC1131950fSA != null && interfaceC1131950fSA.LLF()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                c1129790fOg.LJIIJJI = z2;
                InterfaceC1132130fSS interfaceC1132130fSS3 = (InterfaceC1132130fSS) goldPendantService.query(InterfaceC1132130fSS.class);
                if (interfaceC1132130fSS3 != null && interfaceC1132130fSS3.LLIIIZ()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                c1129790fOg.LJIIL = z3;
                InterfaceC1132130fSS interfaceC1132130fSS4 = (InterfaceC1132130fSS) goldPendantService.query(InterfaceC1132130fSS.class);
                if (interfaceC1132130fSS4 != null && interfaceC1132130fSS4.LL()) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                c1129790fOg.LJIILIIL = z4;
                interfaceC1128650fMq.LJIJI(c1129790fOg, interfaceC1128660fMr, null);
            }
            InterfaceC1132130fSS interfaceC1132130fSS5 = (InterfaceC1132130fSS) goldPendantService.query(InterfaceC1132130fSS.class);
            if (interfaceC1132130fSS5 != null && interfaceC1132130fSS5.LLIIIZ() && (interfaceC1132130fSS = (InterfaceC1132130fSS) goldPendantService.query(InterfaceC1132130fSS.class)) != null) {
                interfaceC1132130fSS.LJLJI();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:134:0x0280  */
    @Override // X.InterfaceC1129700fOX
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLLLL(java.lang.Object r15, com.ss.android.ugc.pendant.pipeline.DoneReadAwardType r16) {
        /*
            Method dump skipped, instructions count: 683
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.pendant_base.pipeline.video.VideoAwardPipeline.LLLLLL(java.lang.Object, com.ss.android.ugc.pendant.pipeline.DoneReadAwardType):void");
    }

    public final void LJJII(Throwable t2, InterfaceC1129700fOX interfaceC1129700fOX, DoneReadAwardType awardType) {
        Intrinsics.checkNotNullParameter(t2, "t");
        Intrinsics.checkNotNullParameter(awardType, "awardType");
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            ((InterfaceC1129700fOX) it.next()).LLLLJ(t2, awardType);
        }
        if (interfaceC1129700fOX != null) {
            ((ArrayList) this.b).remove(interfaceC1129700fOX);
        }
    }

    public static void LJJIFFI(final VideoAwardPipeline videoAwardPipeline, final InterfaceC1129700fOX interfaceC1129700fOX, boolean z, DoneReadAwardType doneReadAwardType, JsonObject jsonObject, int i) {
        boolean z2;
        String str;
        String curShowScene;
        String strLIZ;
        long jLIZ;
        boolean zLLIIIJ;
        FeedVVType feedVVTypeLLIZLLLIL;
        String type;
        Boolean boolValueOf;
        int i2;
        Set<String> setKeySet;
        Object valueForKey;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        InterfaceC1132140fST pendantBubbleTipsManager;
        String str2;
        JsonObject jsonObject2 = jsonObject;
        DoneReadAwardType awardType = doneReadAwardType;
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            awardType = DoneReadAwardType.NORMAL;
        }
        if ((i & 8) != 0) {
            jsonObject2 = null;
        }
        videoAwardPipeline.getClass();
        Intrinsics.checkNotNullParameter(awardType, "awardType");
        if (interfaceC1129700fOX != null) {
            ((ArrayList) videoAwardPipeline.b).add(interfaceC1129700fOX);
        }
        Pair<String, String> pairBuildBDNetworkTag = BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.pendant_base.pipeline.video.VideoAwardPipeline$doRealStartAward$buildBDNetworkTag$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 0;
            }
        });
        JsonObject jsonObject3 = new JsonObject();
        final IPendantConfig iPendantConfigLIZ = PendantConfigImpl.LIZ();
        int pendantHideStatus = iPendantConfigLIZ.getPendantHideStatus();
        C1134430fWA.LIZ.getClass();
        boolean z3 = C1134430fWA.LJIILLIIL.get();
        if (z3) {
            String str3 = "playlet_task_page";
            if (C1134430fWA.LJ()) {
                C1134430fWA.LJIJJ.set(true);
                str2 = "playlet_task_page";
            } else {
                str2 = "playlet";
            }
            if (C1134430fWA.LJI()) {
                str2 = "playlet_task_page";
            }
            if (C1134430fWA.LIZ() == null) {
                str3 = str2;
            }
            jsonObject3.addProperty("local_scene", str3);
        }
        String str4 = C1134430fWA.LJIIIIZZ;
        if (str4 != null) {
            jsonObject3.addProperty("playlet_token", str4);
        }
        String strLIZ2 = C1134430fWA.LIZ();
        if (strLIZ2 != null) {
            jsonObject3.addProperty("biz_param", strLIZ2);
        }
        if ((PlayletIncentiveRoiAb.LIZ() || PlayletIncentiveRoiHotAb.LIZ() || PlayletIncentiveComponent.l) && z3) {
            String strLIZLLL = C1134430fWA.LIZLLL();
            if (strLIZLLL == null) {
                strLIZLLL = null;
            }
            jsonObject3.addProperty("forward_server", strLIZLLL);
        }
        GoldPendantService goldPendantService = GoldPendantService.INSTANCE;
        InterfaceC1132130fSS interfaceC1132130fSS = (InterfaceC1132130fSS) goldPendantService.query(InterfaceC1132130fSS.class);
        if (interfaceC1132130fSS != null && interfaceC1132130fSS.LLIIIZ()) {
            z2 = true;
        } else {
            z2 = false;
        }
        jsonObject3.addProperty("is_hit_pendant_version2_experiment", Boolean.valueOf(z2));
        InterfaceC1132130fSS interfaceC1132130fSS2 = (InterfaceC1132130fSS) goldPendantService.query(InterfaceC1132130fSS.class);
        if (interfaceC1132130fSS2 != null && interfaceC1132130fSS2.LLIIIZ()) {
            jsonObject3.addProperty("is_recommendation_feed", Integer.valueOf(EnhanceVideoInfoManager.LJ() ? 1 : 0));
        }
        jsonObject3.addProperty("hidden_status", Integer.valueOf(pendantHideStatus));
        jsonObject3.addProperty("is_user_active", Boolean.valueOf(iPendantConfigLIZ.isUserActive()));
        jsonObject3.addProperty("widget_style", "default");
        if (C0IJR.LIZIZ("com.eg.android.AlipayGphone")) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        jsonObject3.addProperty("has_alipay", str);
        IVideoPendant iVideoPendantLIZIZ = PendantFactoryImpl.LJII().LIZIZ();
        if (iVideoPendantLIZIZ == null || (curShowScene = iVideoPendantLIZIZ.getCurShowScene()) == null) {
            curShowScene = "";
        }
        jsonObject3.addProperty("pendant_show_scene", curShowScene);
        IGoldBoosterService iGoldBoosterService = (IGoldBoosterService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IGoldBoosterService.class));
        if (iGoldBoosterService != null && (pendantBubbleTipsManager = iGoldBoosterService.getPendantBubbleTipsManager()) != null) {
            jsonObject3.addProperty("task_id", Integer.valueOf(pendantBubbleTipsManager.getTaskId()));
            jsonObject3.addProperty("task_key", pendantBubbleTipsManager.getTaskKey());
            jsonObject3.addProperty("is_click_icon", Boolean.valueOf(pendantBubbleTipsManager.LJI()));
        }
        if (z) {
            IKVStore iKVStore = videoAwardPipeline.c;
            if (iKVStore != null) {
                valueForKey = iKVStore.getValueForKey("pitaya_douyin_lite_coins_features_key");
            } else {
                valueForKey = null;
            }
            JSONObject jSONObject = (JSONObject) valueForKey;
            if (jSONObject == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)) == null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
            }
            jsonObject3.addProperty("online_feature", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
        if (jsonObject2 != null && (setKeySet = jsonObject2.keySet()) != null) {
            for (String str5 : setKeySet) {
                JsonElement jsonElement = jsonObject2.get(str5);
                if (jsonElement != null) {
                    jsonObject3.add(str5, jsonElement);
                }
            }
        }
        InterfaceC518780KGb.LIZ.getClass();
        InterfaceC518780KGb interfaceC518780KGbLIZ = C1126810fJs.LIZ();
        if (interfaceC518780KGbLIZ == null || (strLIZ = ((UgLocalCacheService) interfaceC518780KGbLIZ).LIZ("client_local_cache")) == null) {
            strLIZ = "";
        }
        jsonObject3.addProperty("client_local_cache", strLIZ);
        GoldPendantService goldPendantService2 = GoldPendantService.INSTANCE;
        InterfaceC1131950fSA interfaceC1131950fSA = (InterfaceC1131950fSA) goldPendantService2.query(InterfaceC1131950fSA.class);
        if (interfaceC1131950fSA != null) {
            jLIZ = interfaceC1131950fSA.LJZL();
        } else {
            jLIZ = C1114080ezL.LIZ();
        }
        jsonObject3.addProperty("cold_start_time_stamp_ms", Long.valueOf(jLIZ));
        InterfaceC1132170fSW interfaceC1132170fSW = (InterfaceC1132170fSW) goldPendantService2.query(InterfaceC1132170fSW.class);
        if (interfaceC1132170fSW != null) {
            zLLIIIJ = interfaceC1132170fSW.LLIIIJ();
        } else {
            zLLIIIJ = false;
        }
        videoAwardPipeline.d = zLLIIIJ;
        jsonObject3.addProperty("is_ad_vv", Boolean.valueOf(zLLIIIJ));
        C1134430fWA.LIZ.getClass();
        if (C1134430fWA.LIZIZ) {
            jsonObject3.addProperty("playlet_ad_skip_once", Boolean.TRUE);
            C1134430fWA.LIZIZ = false;
        }
        InterfaceC1132430fSw interfaceC1132430fSw = (InterfaceC1132430fSw) goldPendantService2.query(InterfaceC1132430fSw.class);
        if (interfaceC1132430fSw != null) {
            feedVVTypeLLIZLLLIL = interfaceC1132430fSw.LLIZLLLIL();
        } else {
            feedVVTypeLLIZLLLIL = null;
        }
        videoAwardPipeline.e = feedVVTypeLLIZLLLIL;
        if (feedVVTypeLLIZLLLIL != null && (i2 = C1132590fTC.LIZ[feedVVTypeLLIZLLLIL.ordinal()]) != -1 && i2 != 1 && i2 != 2) {
            type = feedVVTypeLLIZLLLIL.getType();
        } else {
            type = FeedVVType.NORMAL.getType();
        }
        String strPoll = C1134430fWA.LJJI.poll();
        if (strPoll != null && !Intrinsics.areEqual(strPoll, "disable")) {
            jsonObject3.addProperty("playlet_ad_token", strPoll);
        }
        jsonObject3.addProperty("playlet_ad", Boolean.valueOf(C1134430fWA.LIZJ));
        jsonObject3.addProperty("vv_type", type);
        if (!z3) {
            InterfaceC1132430fSw interfaceC1132430fSw2 = (InterfaceC1132430fSw) goldPendantService2.query(InterfaceC1132430fSw.class);
            if (interfaceC1132430fSw2 != null) {
                boolValueOf = Boolean.valueOf(interfaceC1132430fSw2.LLIIJLIL());
            } else {
                boolValueOf = null;
            }
            jsonObject3.addProperty("speed_status", boolValueOf);
        } else if (PlayletIncentiveComponent.l) {
            jsonObject3.addProperty("speed_status", Boolean.TRUE);
        }
        if (PlayletIncentiveComponent.f14060m) {
            jsonObject3.addProperty("strengthen_status", Boolean.TRUE);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request luckycat/aweme/v1/task/done/read\nappColdStartTimeStampMs=");
        sb.append(jLIZ);
        sb.append("\nisAdVV=");
        sb.append(videoAwardPipeline.d);
        sb.append(", vv_type=");
        sb.append(type);
        C779860Ubl.LIZJ("VideoAwardPipeline", StringBuilderCache.release(sb));
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final String str6 = "/luckycat/aweme/v1/task/done/read";
        final boolean z4 = C1134430fWA.LJIILLIIL.get();
        Lazy lazy = VideoPendantAwardManager.LIZ;
        VideoPendantAwardManager.LIZJ = 0;
        final DoneReadAwardType doneReadAwardType2 = awardType;
        C1138670fd0.LIZ.watchVideoTaskDone("", jsonObject3, (String) pairBuildBDNetworkTag.second).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS112S0100000_25((Function1) new Function1<C1139710feg<C1133640fUt>, Unit>() { // from class: com.ss.android.ugc.pendant_base.pipeline.video.VideoAwardPipeline$doRealStartAward$7
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Can't wrap try/catch for region: R(11:0|2|(1:206)(4:6|(33:8|(2:14|(1:16))|17|(1:19)|20|(1:38)|39|(1:162)|44|(1:50)|51|(1:53)|54|(4:56|(1:66)|67|(4:71|(1:73)(1:149)|74|(7:76|(7:78|(2:83|(1:89))|90|(1:138)(1:96)|97|(1:137)(1:103)|104)(2:139|(2:142|(1:148)))|105|(1:135)(4:111|(1:113)|114|(1:116))|136|114|(0))))|117|(5:119|(1:121)(1:134)|122|(1:124)(1:133)|125)|126|(1:128)|129|(2:132|130)|237|163|(3:167|(1:169)|170)|171|(2:179|(1:183))|184|(2:188|(2:190|(1:196)))|197|(2:201|(3:233|203|(1:205)))|209|(1:215)|216|(1:227)(1:220))|231|232)|221|(1:223)|224|(1:226)|235|228|231|232) */
            /* JADX WARN: Code restructure failed: missing block: B:229:0x04f7, code lost:
            
                r3 = move-exception;
             */
            /* JADX WARN: Code restructure failed: missing block: B:230:0x04f8, code lost:
            
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, "c.s.a.u.pen.pip1.vi.VideoAwardPipeline$doRealStartAward$7", "inv1", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
             */
            /* JADX WARN: Removed duplicated region for block: B:116:0x021a  */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(X.C1139710feg<X.C1133640fUt> r18) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 1284
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.pendant_base.pipeline.video.VideoAwardPipeline$doRealStartAward$7.invoke(java.lang.Object):java.lang.Object");
            }
        }, 163), new AConsumerS112S0100000_25((Function1) new ALambdaS5S1300100_25("/luckycat/aweme/v1/task/done/read", jCurrentTimeMillis, videoAwardPipeline, interfaceC1129700fOX, awardType, 1), 163));
    }
}
