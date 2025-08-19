package com.ss.android.ugc.aweme.commercialize.feed.normalvideo;

import X.C1318760kJT;
import X.C1544500qBZ;
import X.C938950aQs;
import X.InterfaceC1666790tMo;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ad.feed.IFeedFirstItemLoadingReportDelegate;
import com.ss.android.ugc.aweme.commercialize.feed.FeedFirstItemLoadingReportAB;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class FeedFirstItemLoadingReportDelegate implements InterfaceC1666790tMo, IFeedFirstItemLoadingReportDelegate {
    public static final FeedFirstItemLoadingReportDelegate$Companion$lastRequestIds$1 LJ = new FeedFirstItemLoadingReportDelegate$Companion$lastRequestIds$1();
    public long LIZ = -1;
    public long LIZIZ = -1;
    public long LIZJ = -1;
    public Aweme LIZLLL;

    public static FeedFirstItemLoadingReportDelegate LJIIJJI() {
        return new FeedFirstItemLoadingReportDelegate();
    }

    @Override // X.InterfaceC1666790tMo
    public final void LIZ() {
    }

    @Override // X.InterfaceC1666790tMo
    public final void LIZJ() {
    }

    @Override // X.InterfaceC1666790tMo
    public final void LJI() {
    }

    @Override // X.InterfaceC1666790tMo
    public final void LJII(C1318760kJT c1318760kJT) {
    }

    @Override // X.InterfaceC1666790tMo
    public final void LJIIIIZZ(String str) {
    }

    @Override // X.InterfaceC1666790tMo
    public final void LLJ() {
    }

    @Override // X.InterfaceC1666790tMo
    public final void LLLJIL(String str, boolean z) {
    }

    @Override // X.InterfaceC1666790tMo
    public final void onDestroy() {
    }

    @Override // X.InterfaceC1666790tMo
    public final void onPageScrollStateChanged(int i) {
    }

    @Override // X.InterfaceC1666790tMo
    public final void onPlayComplete() {
    }

    @Override // X.InterfaceC1666790tMo
    public final void onPlaying() {
    }

    @Override // X.InterfaceC1666790tMo
    public final void onRecycle() {
    }

    @Override // X.InterfaceC1666790tMo
    public final void onUnBind() {
        this.LIZLLL = null;
    }

    @Override // X.InterfaceC1666790tMo
    public final void LIZIZ() {
        if (this.LIZLLL != null) {
            this.LIZ = System.currentTimeMillis();
        }
    }

    @Override // X.InterfaceC1666790tMo
    public final void LIZLLL() throws JSONException {
        Aweme aweme = this.LIZLLL;
        if (aweme != null) {
            this.LIZIZ = System.currentTimeMillis();
            LJIIL(1, aweme);
        }
    }

    public static IFeedFirstItemLoadingReportDelegate LJIIJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFeedFirstItemLoadingReportDelegate.class, false);
        if (serviceFromMap != null) {
            return (IFeedFirstItemLoadingReportDelegate) serviceFromMap;
        }
        return new FeedFirstItemLoadingReportDelegate();
    }

    @Override // X.InterfaceC1666790tMo
    public final void LJ() throws JSONException {
        Aweme aweme = this.LIZLLL;
        if (aweme != null) {
            this.LIZJ = System.currentTimeMillis();
            if (this.LIZIZ == -1) {
                LJIIL(0, aweme);
            }
            this.LIZ = -1L;
            this.LIZIZ = -1L;
            this.LIZJ = -1L;
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.feed.IFeedFirstItemLoadingReportDelegate
    public final boolean LJIIIZ(Aweme aweme) {
        String requestId;
        String str;
        if (aweme == null || (requestId = aweme.getRequestId()) == null) {
            return false;
        }
        FeedFirstItemLoadingReportDelegate$Companion$lastRequestIds$1 feedFirstItemLoadingReportDelegate$Companion$lastRequestIds$1 = LJ;
        if (!feedFirstItemLoadingReportDelegate$Companion$lastRequestIds$1.containsKey((Object) requestId) || (str = (String) feedFirstItemLoadingReportDelegate$Companion$lastRequestIds$1.get((Object) requestId)) == null) {
            return false;
        }
        return str.equals(aweme.getAid());
    }

    public final void LJIIL(int i, Aweme aweme) throws JSONException {
        Long creativeId;
        Long adId;
        FeedFirstItemLoadingReportDelegate$Companion$lastRequestIds$1 feedFirstItemLoadingReportDelegate$Companion$lastRequestIds$1 = LJ;
        if (feedFirstItemLoadingReportDelegate$Companion$lastRequestIds$1.containsKey((Object) aweme.getRequestId())) {
            return;
        }
        feedFirstItemLoadingReportDelegate$Companion$lastRequestIds$1.put(aweme.getRequestId(), aweme.getAid());
        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
        if (iAppLogDepend != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("rt", aweme.getPullType());
            jSONObject.put("start_ts", this.LIZ);
            jSONObject.put("receive_ts", aweme.getLocalCreateTime());
            jSONObject.put("end_ts", this.LIZIZ);
            if (i == 1) {
                jSONObject.put("duration", this.LIZIZ - this.LIZ);
            } else {
                jSONObject.put("duration", this.LIZ - this.LIZJ);
            }
            jSONObject.put("result", 0);
            jSONObject.put("message", "success");
            jSONObject.put("aweme_type", String.valueOf(aweme.getAwemeType()));
            jSONObject.put("aweme_id", aweme.getAid());
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ != null) {
                creativeId = awemeRawAdLIZIZ.getCreativeId();
            } else {
                creativeId = null;
            }
            jSONObject.put("cid", creativeId);
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ2 != null) {
                adId = awemeRawAdLIZIZ2.getAdId();
            } else {
                adId = null;
            }
            jSONObject.put("ad_id", adId);
            jSONObject.put("request_id", aweme.getRequestId());
            StringBuilder sb = StringBuilderCache.get();
            sb.append('3');
            sb.append(i);
            jSONObject.put("failed_type", StringBuilderCache.release(sb));
            jSONObject.put("event_type", (Object) null);
            iAppLogDepend.onEventV3Json("feed_stream_first_item_loading", jSONObject);
        }
    }

    @Override // X.InterfaceC1666790tMo
    public final void LJFF(Aweme aweme, IFeedViewHolder iFeedViewHolder, String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (!((C938950aQs) FeedFirstItemLoadingReportAB.LIZJ.getValue()).LIZ()) {
            return;
        }
        this.LIZLLL = aweme;
    }
}
