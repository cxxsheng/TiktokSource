package com.ss.android.ugc.aweme.hotspot.service;

import X.C1321160kNL;
import X.C14HE;
import X.C1677140tdV;
import X.C1677340tdp;
import X.C920003bv;
import X.InterfaceC1653600t1X;
import X.InterfaceC1659530tB6;
import X.InterfaceC1677110tdS;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.hunter.base.HunterContext;
import com.bytedance.ies.hunter.cache.HunterCachePool;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.FeedEventCardInfo;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class HotSpotArticleBulletProviderFactory implements IBulletHolderProviderFactory {
    public final String LIZ = "https://aweme.snssdk.com/falcon/fe_app_react/hotspot_feed_article/index.html";

    public static HotSpotArticleBulletProviderFactory LJIILLIIL() {
        return new HotSpotArticleBulletProviderFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final Map LIZIZ(Aweme aweme, InterfaceC1659530tB6 interfaceC1659530tB6) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final int LIZJ(Aweme aweme) {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final boolean LJ(Aweme aweme, InterfaceC1659530tB6 interfaceC1659530tB6) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final String LJFF() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final boolean LJII() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final boolean LJIIIIZZ(Aweme aweme) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final HunterCachePool LJIIIZ(Aweme aweme, InterfaceC1659530tB6 interfaceC1659530tB6) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final Map LJIIJ(Aweme aweme, InterfaceC1659530tB6 interfaceC1659530tB6) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final void LJIIJJI() {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final String LJIIL(Aweme aweme) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final void LJIILJJIL() {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final Bundle LJIILL(Aweme aweme) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final int getAwemeType() {
        return 114;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final void getScene() {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final C1677340tdp LIZ() {
        return C1677340tdp.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final InterfaceC1677110tdS LJIILIIL() {
        return new InterfaceC1677110tdS() { // from class: X.0tdY
            @Override // X.InterfaceC1677110tdS
            public final boolean LIZ() {
                return true;
            }

            @Override // X.InterfaceC1677110tdS
            public final boolean LIZJ() {
                return false;
            }

            @Override // X.InterfaceC1677110tdS
            public final void LJ(int i, int i2, int i3, String str, String str2) {
            }

            @Override // X.InterfaceC1677110tdS
            public final void LJI() {
            }

            @Override // X.InterfaceC1677110tdS
            public final String LIZIZ(Context context) {
                if (context != null) {
                    return context.getString(R.string.__res_0x7f11b77c);
                }
                return null;
            }

            @Override // X.InterfaceC1677110tdS
            public final String LIZLLL(Context context) {
                if (context != null) {
                    return context.getString(R.string.__res_0x7f113a12);
                }
                return null;
            }

            @Override // X.InterfaceC1677110tdS
            public final String LJFF(Context context) {
                if (context != null) {
                    return context.getString(R.string.__res_0x7f111a23);
                }
                return null;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final InterfaceC1653600t1X getCallback() {
        return new C1321160kNL() { // from class: X.0kNM
            public long e;
            public long f;
            public long g;
            public long h;
            public long i;
            public boolean j;
            public boolean k;
            public boolean l;

            /* renamed from: m, reason: collision with root package name */
            public boolean f3166m;

            @Override // X.C1321160kNL, X.InterfaceC1653600t1X
            public final void LIZIZ(InterfaceC1659530tB6 context) {
                Intrinsics.checkNotNullParameter(context, "context");
                if (!this.f3166m) {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", "trending_page");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("hotspot_article_disappear", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.service.HotSpotArticleBulletHolderCallback", "com.ss.android.ugc.aweme.hotspot.service.HotSpotArticleBulletHolderCallback", "onViewHolderUnSelected", "(Lcom/ss/android/ugc/aweme/feed/plato/core/IFeedContext;)V", "0");
                }
                this.l = true;
                super.LIZIZ(context);
            }

            @Override // X.C1321160kNL, X.InterfaceC1653600t1X
            public final void LIZ(InterfaceC1659530tB6 context) {
                Intrinsics.checkNotNullParameter(context, "context");
                super.LIZ(context);
                if (!this.k) {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", "trending_page");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("hotspot_article_appear", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.service.HotSpotArticleBulletHolderCallback", "com.ss.android.ugc.aweme.hotspot.service.HotSpotArticleBulletHolderCallback", "onViewHolderSelected", "(Lcom/ss/android/ugc/aweme/feed/plato/core/IFeedContext;)V", "0");
                    this.k = true;
                }
                if (this.l) {
                    EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder2.appendParam("enter_from", "trending_page");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("hotspot_article_reselect", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.hotspot.service.HotSpotArticleBulletHolderCallback", "com.ss.android.ugc.aweme.hotspot.service.HotSpotArticleBulletHolderCallback", "onViewHolderSelected", "(Lcom/ss/android/ugc/aweme/feed/plato/core/IFeedContext;)V", "0");
                    this.l = false;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                this.g = jCurrentTimeMillis;
                LJIIJ(this.f, jCurrentTimeMillis, this.e);
            }

            @Override // X.C1321160kNL, X.InterfaceC1653600t1X
            public final void LJ(Aweme aweme, InterfaceC1659530tB6 feedContext) {
                Intrinsics.checkNotNullParameter(feedContext, "feedContext");
                super.LJ(aweme, feedContext);
                this.e = System.currentTimeMillis();
            }

            @Override // X.C1321160kNL, X.InterfaceC1653600t1X
            public void onJsBroadCastEvent(String eventName, JSONObject optJSONObject) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(optJSONObject, "optJSONObject");
                Intrinsics.areEqual(eventName, "loadDataSuccess");
            }

            @Override // X.C1321160kNL, X.InterfaceC1653600t1X
            public final void LJII(InterfaceC1659530tB6 context, IKitViewService iKitViewService) {
                Intrinsics.checkNotNullParameter(context, "context");
                long jCurrentTimeMillis = System.currentTimeMillis();
                this.f = jCurrentTimeMillis;
                LJIIJ(jCurrentTimeMillis, this.g, this.e);
                C1321190kNO.LIZ = false;
                this.f3166m = true;
                super.LJII(context, iKitViewService);
            }

            public final void LJIIJ(long j, long j2, long j3) {
                if (!this.j && j != 0 && j2 != 0) {
                    long j4 = j - j2;
                    if (j4 > 0) {
                        this.h = j4;
                    } else if (j4 < 0) {
                        this.h = 0L;
                    }
                    this.i = j - j3;
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", "trending_page");
                    eventMapBuilderNewBuilder.appendParam("showInterval", this.h);
                    eventMapBuilderNewBuilder.appendParam("loadInterval", this.i);
                    eventMapBuilderNewBuilder.appendParam("isFirstIntoArticle", Boolean.valueOf(C1321190kNO.LIZ));
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("hotspot_article_load", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.service.HotSpotArticleBulletHolderCallback", "com.ss.android.ugc.aweme.hotspot.service.HotSpotArticleBulletHolderCallback", "handleValid", "(JJJ)V", "0");
                    this.j = true;
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final Boolean LJI(HunterContext hunterContext, HunterContext hunterContext2) {
        C1677140tdV.LIZ(hunterContext, hunterContext2);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final String LIZLLL(Aweme aweme, InterfaceC1659530tB6 interfaceC1659530tB6) {
        FeedEventCardInfo feedEventCardInfo;
        String str;
        Context contextP = null;
        if (aweme != null && (feedEventCardInfo = aweme.feedEventCardInfo) != null && feedEventCardInfo.feData != null) {
            FeedEventCardInfo feedEventCardInfo2 = aweme.feedEventCardInfo;
            if (feedEventCardInfo2 != null) {
                str = feedEventCardInfo2.feData;
            } else {
                str = null;
            }
            if (!Intrinsics.areEqual(str, "")) {
                return "";
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append("?status_bar_height=");
        sb.append(UnitUtils.px2dp(ScreenUtils.getStatusBarHeight()));
        sb.append("&is_fullscreen=");
        int i = C14HE.LJIIL;
        sb.append(C920003bv.LIZ.LJIIIIZZ);
        sb.append("&screen_height=");
        if (interfaceC1659530tB6 != null) {
            contextP = interfaceC1659530tB6.getContextP();
        }
        sb.append(UnitUtils.px2dp(ScreenUtils.getFullScreenHeight(contextP)));
        return StringBuilderCache.release(sb);
    }
}
