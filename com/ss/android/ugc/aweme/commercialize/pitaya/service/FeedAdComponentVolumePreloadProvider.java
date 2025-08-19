package com.ss.android.ugc.aweme.commercialize.pitaya.service;

import X.C19522411Jj;
import android.content.Context;
import com.ss.android.ugc.aweme.commercialize.feed.FeedAdComponentPreloadStage;
import com.ss.android.ugc.aweme.commercialize.feed.FeedAdComponentPreloadState;
import com.ss.android.ugc.aweme.commercialize.feed.IFeedAdComponentPreloadProvider;
import com.ss.android.ugc.aweme.commercialize.service.preload.FeedAdVolumePreloadStrategy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FeedAdComponentVolumePreloadProvider implements IFeedAdComponentPreloadProvider {
    public static volatile FeedAdComponentVolumePreloadProvider LIZIZ;
    public FeedAdComponentPreloadState LIZ = FeedAdComponentPreloadState.IDLE;

    public static FeedAdComponentVolumePreloadProvider LIZLLL() {
        if (LIZIZ == null) {
            synchronized (FeedAdComponentVolumePreloadProvider.class) {
                if (LIZIZ == null) {
                    LIZIZ = new FeedAdComponentVolumePreloadProvider();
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
        return new C19522411Jj(FeedAdComponentPreloadStage.STAGE_SELECTED, ((Number) FeedAdVolumePreloadStrategy.LIZ.getValue()).intValue());
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedAdComponentPreloadProvider
    public final void LIZIZ(FeedAdComponentPreloadState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZ = state;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003f A[Catch: JSONException -> 0x0066, TryCatch #0 {JSONException -> 0x0066, blocks: (B:16:0x0039, B:19:0x0045, B:21:0x0056, B:23:0x0060, B:18:0x003f), top: B:28:0x0039 }] */
    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedAdComponentPreloadProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.content.Context r8, final com.ss.android.ugc.aweme.feed.model.Aweme r9, boolean r10) throws org.json.JSONException {
        /*
            r7 = this;
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.commercialize.service.preload.FeedAdVolumeModelPTYEnable.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto Lf
            return
        Lf:
            java.util.HashMap<java.lang.String, java.lang.Float> r1 = X.C0WQA.LIZ
            if (r9 == 0) goto L19
            java.lang.String r0 = r9.getAid()
            if (r0 != 0) goto L1b
        L19:
            java.lang.String r0 = ""
        L1b:
            boolean r0 = r1.containsKey(r0)
            if (r0 == 0) goto L22
            return
        L22:
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            int r0 = r0.getAppId()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            com.bytedance.pitaya.api.IPitayaCore r5 = com.bytedance.pitaya.api.PitayaCoreFactory.getCore(r0)
            org.json.JSONObject r6 = new org.json.JSONObject
            r6.<init>()
            java.lang.String r2 = "item_id"
            if (r9 == 0) goto L3f
            java.lang.String r0 = r9.getAid()     // Catch: org.json.JSONException -> L66
            if (r0 != 0) goto L45
        L3f:
            r0 = 0
            java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch: org.json.JSONException -> L66
        L45:
            r6.put(r2, r0)     // Catch: org.json.JSONException -> L66
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.commercialize.service.preload.FeedAdVolumeModelRandomInputEnable.LIZ     // Catch: org.json.JSONException -> L66
            java.lang.Object r0 = r0.getValue()     // Catch: org.json.JSONException -> L66
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: org.json.JSONException -> L66
            boolean r0 = r0.booleanValue()     // Catch: org.json.JSONException -> L66
            if (r0 == 0) goto L72
            double r1 = com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils.LJIILJJIL(r9)     // Catch: org.json.JSONException -> L66
            r3 = 0
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 >= 0) goto L72
            java.lang.String r0 = "android_random_volume_input"
            r6.put(r0, r1)     // Catch: org.json.JSONException -> L66
            goto L72
        L66:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.com1.pit.se.fee218"
            java.lang.String r2 = "pre"
            java.lang.String r1 = "org/json/JSONException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L72:
            com.bytedance.pitaya.api.bean.PTYTaskData r4 = new com.bytedance.pitaya.api.bean.PTYTaskData
            r4.<init>(r6)
            com.bytedance.pitaya.api.bean.PTYTaskConfig r3 = new com.bytedance.pitaya.api.bean.PTYTaskConfig
            r2 = 0
            r1 = 0
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            r3.<init>(r2, r1, r0)
            com.ss.android.ugc.aweme.commercialize.pitaya.service.FeedAdComponentVolumePreloadProvider$preload$2 r1 = new com.ss.android.ugc.aweme.commercialize.pitaya.service.FeedAdComponentVolumePreloadProvider$preload$2
            r1.<init>()
            java.lang.String r0 = "douyin_ad_volume_adjust"
            r5.runTask(r0, r4, r3, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.pitaya.service.FeedAdComponentVolumePreloadProvider.LIZ(android.content.Context, com.ss.android.ugc.aweme.feed.model.Aweme, boolean):void");
    }
}
