package com.ss.android.ugc.luckybird.pendant.core.data.source;

import X.C0G8K;
import X.C1132620fTF;
import X.C1133650fUu;
import X.C1133690fUy;
import X.C1133850fVE;
import X.C1134360fW3;
import X.C1134720fWd;
import X.C1134960fX1;
import X.C1135780fYL;
import X.C1137170faa;
import X.C1137200fad;
import X.C1137210fae;
import X.C1137290fam;
import X.C1138670fd0;
import X.C21032085r;
import X.C790710UtG;
import X.C997103oM;
import X.InterfaceC1129310fNu;
import X.InterfaceC1134140fVh;
import X.InterfaceC1137250fai;
import X.InterfaceC1137420faz;
import Y.AConsumerS112S0100000_25;
import android.content.ComponentCallbacks2;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.playlet.model.PlayletVideoParam;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.luckybird.pendant.core.IncentivePendantPresenter;
import com.ss.android.ugc.luckybird.pendant.feature.playlet.PlayletPendantManager;
import com.ss.android.ugc.luckybird.pendant.service.LuckyPageSceneServiceImpl;
import com.ss.android.ugc.luckybird.pendant.service.NewPendantFeedComponent;
import com.ss.android.ugc.pendant.abtest.PlayletIncentiveRoiAb;
import com.ss.android.ugc.pendant.feed_vv_style.FeedVVType;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS107S1200000_25;
import kotlin.jvm.internal.ALambdaS34S0200100_25;
import kotlin.jvm.internal.ALambdaS498S0200000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class PendantDataSourceForDylite implements InterfaceC1137420faz {
    public final InterfaceC1134140fVh<Object, Object> LIZ;
    public boolean LIZIZ;
    public Disposable LIZJ;
    public Disposable LIZLLL;
    public final Lazy LJ;

    public PendantDataSourceForDylite(C1133850fVE originDataAdapter) {
        Intrinsics.checkNotNullParameter(originDataAdapter, "originDataAdapter");
        this.LIZ = originDataAdapter;
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(574));
    }

    @Override // X.InterfaceC1137420faz
    public final void updatePendantData(Object obj, Function1<? super C1137290fam, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1137170faa.LIZ(6, "PendantDataSourceForDylite", "updatePendantData. do nothing.");
    }

    @Override // X.InterfaceC1137420faz
    public final void LIZ(String str, Function1<? super C1137290fam, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (Intrinsics.areEqual(str, "PLAYLET")) {
            boolean z = PlayletPendantManager.LIZ;
            PlayletPendantManager.LJFF(new ALambdaS107S1200000_25(this, (PendantDataSourceForDylite) str, (String) callback, (Function1<? super C1137290fam, Unit>) 14));
            return;
        }
        C1133650fUu barResponse = GoldBoosterDowngradeImpl.LIZ().getBarResponse();
        if (barResponse != null) {
            C1137170faa.LIZ(4, "PendantDataSourceForDylite", "网络数据更新挂件");
            LIZLLL(barResponse, new ALambdaS107S1200000_25(this, (PendantDataSourceForDylite) str, (String) callback, (Function1<? super C1137290fam, Unit>) 15));
        } else {
            C1137170faa.LIZ(4, "PendantDataSourceForDylite", "冷启使用兜底挂件数据展示挂件");
            LIZLLL((C1133650fUu) this.LJ.getValue(), new ALambdaS107S1200000_25(this, (PendantDataSourceForDylite) str, (String) callback, (Function1<? super C1137290fam, Unit>) 16));
        }
    }

    @Override // X.InterfaceC1137420faz
    public final void LIZIZ(JsonObject requestInfo, Function1<? super C1137290fam, Unit> callback) {
        boolean asBoolean;
        Intrinsics.checkNotNullParameter(requestInfo, "requestInfo");
        Intrinsics.checkNotNullParameter(callback, "callback");
        JsonElement jsonElement = requestInfo.get("is_slide_request");
        if (jsonElement != null) {
            asBoolean = jsonElement.getAsBoolean();
        } else {
            asBoolean = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateData, isSlideRequest");
        sb.append(asBoolean);
        C1137170faa.LIZ(4, "PendantDataSourceForDylite", StringBuilderCache.release(sb));
        try {
            C1137170faa.LIZ(4, "PendantDataSourceForDylite", "updateData");
            if (asBoolean) {
                LJFF(requestInfo, new ALambdaS498S0200000_25(this, (PendantDataSourceForDylite) callback, (Function1<? super C1137290fam, Unit>) 69), false);
            } else {
                LJ(requestInfo, new ALambdaS498S0200000_25(this, (PendantDataSourceForDylite) callback, (Function1<? super C1137290fam, Unit>) 70), false);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.luckybird.pen1.co.dat.sou.PendantDataSourceForDylite", "postData", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("updateData, catch error:");
            sb2.append(e.getMessage());
            C1137170faa.LIZ(6, "VideoTaskDataSources", StringBuilderCache.release(sb2));
            callback.invoke(new C1137290fam(null, null, null));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0062, code lost:
    
        if (r10 != null) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x015e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(java.lang.String r9, X.C1137290fam r10) {
        /*
            Method dump skipped, instructions count: 356
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.luckybird.pendant.core.data.source.PendantDataSourceForDylite.LIZJ(java.lang.String, X.0fam):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(X.C1133650fUu r13, kotlin.jvm.functions.Function1<? super X.C1137290fam, kotlin.Unit> r14) {
        /*
            Method dump skipped, instructions count: 576
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.luckybird.pendant.core.data.source.PendantDataSourceForDylite.LIZLLL(X.0fUu, kotlin.jvm.functions.Function1):void");
    }

    public final void LJFF(final JsonObject jsonObject, final Function1<? super C1137290fam, Unit> function1, final boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("1swipeTaskRequest, isRetry:");
        sb.append(z);
        C1137170faa.LIZ(4, "PendantDataSourceForDylite", StringBuilderCache.release(sb));
        Disposable disposable = this.LIZLLL;
        if (disposable != null && !disposable.isDisposed()) {
            C1137170faa.LIZ(4, "PendantDataSourceForDylite", "request data has not Dispose and need dispose swipe");
            Disposable disposable2 = this.LIZLLL;
            if (disposable2 != null) {
                disposable2.dispose();
            }
        }
        this.LIZLLL = C1138670fd0.LIZ.doneSwipeTaskOnIo(jsonObject).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS498S0200000_25(this, (PendantDataSourceForDylite) function1, (Function1<? super C1137290fam, Unit>) 71), 145), new AConsumerS112S0100000_25((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.luckybird.pendant.core.data.source.PendantDataSourceForDylite$swipeTaskRequest$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("swipeTaskRequest ");
                sb2.append(th);
                sb2.append(", isRetry:");
                sb2.append(z);
                C1137170faa.LIZ(4, "PendantDataSourceForDylite", StringBuilderCache.release(sb2));
                if (!z) {
                    this.LJFF(jsonObject, function1, true);
                } else {
                    C1134360fW3 c1134360fW3 = C1134360fW3.LIZ;
                    C1134360fW3.LIZJ();
                }
                return Unit.INSTANCE;
            }
        }, 145));
    }

    public final void LJ(final JsonObject jsonObject, final Function1<? super C1137290fam, Unit> function1, final boolean z) {
        String str;
        String str2;
        Aweme aweme;
        Aweme aweme2;
        C1133690fUy c1133690fUy;
        C1134720fWd c1134720fWd;
        String bizParam;
        PlayletVideoParam playletVideoParamM;
        Object obj;
        String type;
        String str3;
        boolean z2;
        String seriesId;
        Map<String, Object> map;
        InterfaceC1137250fai interfaceC1137250faiLIZ;
        C790710UtG currentScene;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C1137200fad c1137200fad = C1137210fae.LIZIZ;
        String str4 = null;
        if (c1137200fad != null && (interfaceC1137250faiLIZ = c1137200fad.LIZ()) != null && (currentScene = interfaceC1137250faiLIZ.getCurrentScene()) != null) {
            str = currentScene.LIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "playlet_center") || Intrinsics.areEqual(str, "playlet_detail") || C0G8K.LJFF) {
            jsonObject.addProperty("forward_server", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(PlayletPendantManager.LIZ()));
            ComponentCallbacks2 currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if (currentActivity == null) {
                currentActivity = ActivityStack.getTopActivity();
            }
            if (currentActivity instanceof InterfaceC1129310fNu) {
                InterfaceC1129310fNu interfaceC1129310fNu = (InterfaceC1129310fNu) currentActivity;
                if (interfaceC1129310fNu != null && (playletVideoParamM = interfaceC1129310fNu.M()) != null) {
                    bizParam = playletVideoParamM.getBizParam();
                } else {
                    bizParam = null;
                }
                jsonObject.addProperty("biz_param", bizParam);
            }
            if ((Intrinsics.areEqual(str, "playlet_center") && !PlayletIncentiveRoiAb.LIZ()) || Intrinsics.areEqual(str, "playlet_detail")) {
                IncentivePendantPresenter.LIZ.getClass();
                C1135780fYL c1135780fYL = IncentivePendantPresenter.LJII;
                if (c1135780fYL != null && (c1134720fWd = c1135780fYL.LIZLLL) != null) {
                    c1133690fUy = c1134720fWd.LIZ;
                } else {
                    c1133690fUy = null;
                }
                if (PlayletPendantManager.LJI(c1133690fUy)) {
                    jsonObject.addProperty("local_scene", PlayletPendantManager.LIZJ());
                }
            }
            if (C1134960fX1.LJFF) {
                jsonObject.addProperty("playlet_ad_skip_once", Boolean.TRUE);
                C1134960fX1.LJFF = false;
            }
            int i = C1134960fX1.LJ;
            if (i != 0) {
                if (i == 1) {
                    str2 = C1134960fX1.LIZIZ;
                    C1134960fX1.LIZIZ = null;
                }
                NewPendantFeedComponent.l.getClass();
                aweme = NewPendantFeedComponent.f14053m;
                if (aweme != null && aweme.isAd() && (aweme2 = NewPendantFeedComponent.f14053m) != null && !aweme2.isLive()) {
                    jsonObject.addProperty("playlet_ad", Boolean.TRUE);
                }
            } else {
                str2 = C1134960fX1.LIZ;
                C1134960fX1.LIZ = null;
            }
            if (str2 != null) {
                jsonObject.addProperty("playlet_ad_token", str2);
            }
            NewPendantFeedComponent.l.getClass();
            aweme = NewPendantFeedComponent.f14053m;
            if (aweme != null) {
                jsonObject.addProperty("playlet_ad", Boolean.TRUE);
            }
        }
        IncentivePendantPresenter.LIZ.getClass();
        C1135780fYL c1135780fYL2 = IncentivePendantPresenter.LJII;
        if (c1135780fYL2 != null && (map = c1135780fYL2.LJFF) != null) {
            obj = map.get("playlet_black_box_node");
        } else {
            obj = null;
        }
        if (obj != null) {
            C1137170faa.LIZ(4, "PendantDataSourceForDylite", "add cold start time millis");
            jsonObject.addProperty("cold_start_time_stamp_ms", Long.valueOf(C997103oM.LIZ.LJJIFFI));
        }
        NewPendantFeedComponent.l.getClass();
        jsonObject.addProperty("is_ad_vv", Boolean.valueOf(NewPendantFeedComponent.o));
        FeedVVType feedVVType = NewPendantFeedComponent.s;
        int i2 = C1132620fTF.LIZ[feedVVType.ordinal()];
        if (i2 != 1 && i2 != 2) {
            type = feedVVType.getType();
        } else {
            type = FeedVVType.NORMAL.getType();
        }
        LuckyPageSceneServiceImpl.LIZ.getClass();
        C790710UtG c790710UtG = LuckyPageSceneServiceImpl.LIZJ;
        if (c790710UtG != null) {
            str4 = c790710UtG.LIZ;
        }
        if (Intrinsics.areEqual(str4, "homepage_playlet_stream")) {
            type = FeedVVType.NORMAL.getType();
        }
        Aweme aweme3 = NewPendantFeedComponent.f14053m;
        if (aweme3 != null && (seriesId = aweme3.getSeriesId()) != null) {
            HashMap<String, Integer> map2 = C0G8K.LIZ;
            C0G8K.LIZ(seriesId, null);
        }
        LuckyPageSceneServiceImpl.LIZ.getClass();
        C790710UtG c790710UtG2 = LuckyPageSceneServiceImpl.LIZJ;
        if (c790710UtG2 != null) {
            str3 = c790710UtG2.LIZ;
        } else {
            str3 = null;
        }
        if (Intrinsics.areEqual(str3, "playlet_detail") && PlayletPendantManager.LJII()) {
            z2 = true;
        } else {
            z2 = C0G8K.LJFF;
        }
        jsonObject.addProperty("speed_status", Boolean.valueOf(z2));
        jsonObject.addProperty("vv_type", type);
        Disposable disposable = this.LIZJ;
        if (disposable != null && !disposable.isDisposed()) {
            C1137170faa.LIZ(4, "PendantDataSourceForDylite", "request data has not Dispose and need dispose done");
            Disposable disposable2 = this.LIZJ;
            if (disposable2 != null) {
                disposable2.dispose();
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("1doneReadRequest, isRetry:");
        sb.append(z);
        sb.append(", pageName");
        sb.append(str);
        sb.append(", requestBodyInfo");
        sb.append(jsonObject);
        C1137170faa.LIZ(4, "PendantDataSourceForDylite", StringBuilderCache.release(sb));
        this.LIZJ = C1138670fd0.LIZ.watchVideoTaskDone("", jsonObject, (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.luckybird.pendant.core.data.source.PendantDataSourceForDylite$doneReadRequest$2
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 0;
            }
        }).second).subscribeOn(Schedulers.io()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS34S0200100_25(this, (PendantDataSourceForDylite) function1, (Function1<? super C1137290fam, Unit>) jCurrentTimeMillis, 8L), 145), new AConsumerS112S0100000_25((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.luckybird.pendant.core.data.source.PendantDataSourceForDylite$doneReadRequest$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Throwable th2 = th;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("doneReadRequest ");
                sb2.append(th2);
                sb2.append(", isRetry:");
                sb2.append(z);
                C1137170faa.LIZ(4, "PendantDataSourceForDylite", StringBuilderCache.release(sb2));
                if (!z) {
                    this.LJ(jsonObject, function1, true);
                } else {
                    C1134360fW3 c1134360fW3 = C1134360fW3.LIZ;
                    C1134360fW3.LIZJ();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("request error: ");
                    sb3.append(th2.getMessage());
                    C21032085r.LIZ(-1, System.currentTimeMillis() - jCurrentTimeMillis, "/luckycat/aweme/v1/task/done/read", StringBuilderCache.release(sb3));
                }
                return Unit.INSTANCE;
            }
        }, 145));
    }
}
