package com.ss.android.ugc.aweme.minigame.merge.bdp.service.live;

import com.bytedance.android.livesdkapi.minigame.AudienceCountListener;
import com.bytedance.android.livesdkapi.minigame.IAudienceModule;
import com.bytedance.android.livesdkapi.minigame.LikeCountListener;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.minigame.live.api.IActionCallback;
import com.bytedance.minigame.merge.app.minigame.live.api.audience.IAudienceCountListener;
import com.bytedance.minigame.merge.app.minigame.live.api.audience.ILiveAudience;
import com.google.gson.Gson;
import com.tt.miniapphost.AppBrandLogger;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS165S1200000_39;
import kotlin.jvm.internal.ALambdaS564S0200000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class LiveAudienceProxyImpl implements ILiveAudience {
    public final IAudienceModule LIZ;
    public final Gson LIZIZ = new Gson();
    public volatile IAudienceCountListener LIZJ;

    @Override // com.bytedance.minigame.merge.app.minigame.live.api.audience.ILiveAudience
    public final void destroy() {
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.api.audience.ILiveAudience
    public final void setAudienceCountListener(IAudienceCountListener iAudienceCountListener) {
        this.LIZJ = iAudienceCountListener;
    }

    public LiveAudienceProxyImpl(IAudienceModule iAudienceModule) {
        this.LIZ = iAudienceModule;
        AudienceCountListener audienceCountListener = new AudienceCountListener() { // from class: X.11Iu
            @Override // com.bytedance.android.livesdkapi.minigame.AudienceCountListener
            public final void onUpdated(String countStr, long j) {
                Intrinsics.checkNotNullParameter(countStr, "countStr");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onAudienceUpdated: str=");
                sb.append(countStr);
                sb.append(", num=");
                sb.append(j);
                sb.append(", listener=");
                sb.append(this.LIZ.LIZJ);
                AppBrandLogger.i("GLive.host.audience", StringBuilderCache.release(sb));
                IAudienceCountListener iAudienceCountListener = this.LIZ.LIZJ;
                if (iAudienceCountListener != null) {
                    iAudienceCountListener.onAudienceUpdated(countStr, j);
                }
            }
        };
        LikeCountListener likeCountListener = new LikeCountListener() { // from class: X.11Iv
            @Override // com.bytedance.android.livesdkapi.minigame.LikeCountListener
            public final void onUpdated(String countStr, long j) {
                Intrinsics.checkNotNullParameter(countStr, "countStr");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPraiseUpdated: str=");
                sb.append(countStr);
                sb.append(", num=");
                sb.append(j);
                sb.append(", listener=");
                sb.append(this.LIZ.LIZJ);
                AppBrandLogger.i("GLive.host.audience", StringBuilderCache.release(sb));
                IAudienceCountListener iAudienceCountListener = this.LIZ.LIZJ;
                if (iAudienceCountListener != null) {
                    iAudienceCountListener.onPraiseUpdated(countStr, j);
                }
            }
        };
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveAudienceProxyImpl init, proxy=");
        sb.append(iAudienceModule);
        AppBrandLogger.i("GLive.host.audience", StringBuilderCache.release(sb));
        if (iAudienceModule != null) {
            iAudienceModule.setAudienceCountListener(audienceCountListener);
            iAudienceModule.setLikeCountListener(likeCountListener);
        }
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.api.audience.ILiveAudience
    public final void fetchLiveData(Function1<? super JSONObject, Unit> onResult) {
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchLiveData start, proxy=");
        sb.append(this.LIZ);
        AppBrandLogger.i("GLive.host.audience", StringBuilderCache.release(sb));
        if (this.LIZ == null) {
            onResult.invoke(new JSONObject());
        } else {
            BdpPool.runOnMain(new ALambdaS564S0200000_39(this, (LiveAudienceProxyImpl) onResult, (Function1<? super JSONObject, Unit>) 89));
        }
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.api.audience.ILiveAudience
    public final void fetchAudienceList(Function1<? super JSONObject, Unit> onResult) {
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchAudienceList start, proxy=");
        sb.append(this.LIZ);
        AppBrandLogger.i("GLive.host.audience", StringBuilderCache.release(sb));
        if (this.LIZ == null) {
            SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
            sandboxJsonObject.put("ranks", new JSONArray());
            onResult.invoke(sandboxJsonObject.toJson());
            return;
        }
        BdpPool.runOnMain(new ALambdaS564S0200000_39(this, (LiveAudienceProxyImpl) onResult, (Function1<? super JSONObject, Unit>) 88));
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.api.audience.ILiveAudience
    public final void follow(String targetUid, IActionCallback cb) {
        Intrinsics.checkNotNullParameter(targetUid, "targetUid");
        Intrinsics.checkNotNullParameter(cb, "cb");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("follow: uid=");
        sb.append(targetUid);
        sb.append(", proxy=");
        sb.append(this.LIZ);
        AppBrandLogger.d("GLive.host.audience", StringBuilderCache.release(sb));
        if (this.LIZ == null) {
            cb.onResult(-255);
        } else {
            BdpPool.runOnMain(new ALambdaS165S1200000_39(this, targetUid, cb, 21));
        }
    }
}
