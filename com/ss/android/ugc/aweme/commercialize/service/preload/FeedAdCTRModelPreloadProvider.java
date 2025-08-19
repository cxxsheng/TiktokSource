package com.ss.android.ugc.aweme.commercialize.service.preload;

import X.C13DR;
import X.C13DS;
import X.C13DT;
import X.C19522411Jj;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.Log;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.IPitayaCore;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.ss.android.ugc.aweme.commercialize.feed.FeedAdComponentPreloadStage;
import com.ss.android.ugc.aweme.commercialize.feed.FeedAdComponentPreloadState;
import com.ss.android.ugc.aweme.commercialize.feed.IFeedAdComponentPreloadProvider;
import com.ss.android.ugc.aweme.commercialize.pitaya.ab.CommerceClientCtrModelAB;
import com.ss.android.ugc.aweme.commercialize.service.preload.clientmodel.FeedAdCTRModelPreloadStrategy;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class FeedAdCTRModelPreloadProvider implements IFeedAdComponentPreloadProvider {
    public static volatile FeedAdCTRModelPreloadProvider LIZIZ;
    public FeedAdComponentPreloadState LIZ = FeedAdComponentPreloadState.IDLE;

    public static FeedAdCTRModelPreloadProvider LIZLLL() {
        if (LIZIZ == null) {
            synchronized (FeedAdCTRModelPreloadProvider.class) {
                if (LIZIZ == null) {
                    LIZIZ = new FeedAdCTRModelPreloadProvider();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedAdComponentPreloadProvider
    public final long LIZJ() {
        return 0L;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedAdComponentPreloadProvider
    public final void release(Context context) {
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedAdComponentPreloadProvider
    public final FeedAdComponentPreloadState state() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedAdComponentPreloadProvider
    public final C19522411Jj condition() {
        return new C19522411Jj(FeedAdComponentPreloadStage.STAGE_SELECTED, ((C13DS) FeedAdCTRModelPreloadStrategy.LIZIZ.getValue()).LIZIZ());
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedAdComponentPreloadProvider
    public final void LIZIZ(FeedAdComponentPreloadState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZ = state;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedAdComponentPreloadProvider
    public final void LIZ(Context context, Aweme aweme, boolean z) throws JSONException {
        long jLongValue;
        Long creativeId;
        if (aweme == null) {
            return;
        }
        final String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        if (!((C13DT) CommerceClientCtrModelAB.LIZIZ.getValue()).LIZIZ()) {
            return;
        }
        Lazy lazy = FeedAdCTRModelPreloadStrategy.LIZIZ;
        if (!((C13DS) lazy.getValue()).LIZ()) {
            return;
        }
        if (((C13DS) lazy.getValue()).LIZIZ() <= 1) {
            Log.d("FeedAdCTRModelPreloadProvider", "preload offset must > 1");
            return;
        }
        if (C13DR.LIZIZ(aid)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preload cache already has ");
            sb.append(aid);
            sb.append("-aweme_android_commerce_ctr_model");
            Log.d("FeedAdCTRModelPreloadProvider", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("preload trigger ctr model predict ");
        sb2.append(aid);
        sb2.append("-aweme_android_commerce_ctr_model");
        Log.d("FeedAdCTRModelPreloadProvider", StringBuilderCache.release(sb2));
        IPitayaCore core = PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId()));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("item_id", aweme.getAid());
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null && (creativeId = awemeRawAdLIZIZ.getCreativeId()) != null) {
            jLongValue = creativeId.longValue();
        } else {
            jLongValue = 0;
        }
        jSONObject.put("creative_id", jLongValue);
        IPitayaCore.DefaultImpls.runTask$default(core, "aweme_android_commerce_ctr_model", new PTYTaskData(jSONObject), null, new PTYTaskResultCallback() { // from class: com.ss.android.ugc.aweme.commercialize.service.preload.FeedAdCTRModelPreloadProvider$preload$2
            @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
            public void onResult(boolean z2, PTYError pTYError, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo) {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                JSONObject params;
                ConcurrentHashMap<String, JSONObject> concurrentHashMapPutIfAbsent;
                JSONObject params2;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("data: ");
                if (pTYTaskData != null && (params2 = pTYTaskData.getParams()) != null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params2);
                } else {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                }
                sb3.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                Log.d("FeedAdCTRModelPreloadProvider", StringBuilderCache.release(sb3));
                if (pTYTaskData != null && (params = pTYTaskData.getParams()) != null) {
                    String aid2 = aid;
                    Intrinsics.checkNotNullParameter(aid2, "aid");
                    synchronized (C13DR.LIZIZ) {
                        ConcurrentHashMap<String, ConcurrentHashMap<String, JSONObject>> concurrentHashMap = C13DR.LIZ;
                        ConcurrentHashMap<String, JSONObject> concurrentHashMap2 = concurrentHashMap.get(aid2);
                        if (concurrentHashMap2 == null && (concurrentHashMapPutIfAbsent = concurrentHashMap.putIfAbsent(aid2, (concurrentHashMap2 = new ConcurrentHashMap<>()))) != null) {
                            concurrentHashMap2 = concurrentHashMapPutIfAbsent;
                        }
                        concurrentHashMap2.put("aweme_android_commerce_ctr_model", params);
                    }
                }
            }
        }, 4, null);
    }
}
