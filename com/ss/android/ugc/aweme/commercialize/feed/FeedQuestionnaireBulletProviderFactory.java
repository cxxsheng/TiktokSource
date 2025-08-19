package com.ss.android.ugc.aweme.commercialize.feed;

import X.C0G0D;
import X.C1677140tdV;
import X.C1677340tdp;
import X.InterfaceC1653600t1X;
import X.InterfaceC1659530tB6;
import X.InterfaceC1677110tdS;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.hunter.base.HunterContext;
import com.bytedance.ies.hunter.cache.HunterCachePool;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderManager;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory;
import com.ss.android.ugc.aweme.feed.model.AdFeedLynxCard;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class FeedQuestionnaireBulletProviderFactory implements IBulletHolderProviderFactory {
    public static FeedQuestionnaireBulletProviderFactory LJIILLIIL() {
        return new FeedQuestionnaireBulletProviderFactory();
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
        return "ad_commerce";
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final boolean LJII() {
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
    public final int getAwemeType() {
        return 0;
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
        return new InterfaceC1677110tdS() { // from class: X.0tdo
            @Override // X.InterfaceC1677110tdS
            public final boolean LIZ() {
                return true;
            }

            @Override // X.InterfaceC1677110tdS
            public final boolean LIZJ() {
                return true;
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
                    return context.getString(R.string.__res_0x7f11b77c);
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
        return new InterfaceC1653600t1X() { // from class: X.0fq6
            @Override // X.InterfaceC1653600t1X
            public final void unBind() {
            }

            @Override // X.InterfaceC1653600t1X
            public final void LIZ(InterfaceC1659530tB6 context) {
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // X.InterfaceC1653600t1X
            public final void LIZIZ(InterfaceC1659530tB6 context) {
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // X.InterfaceC1653600t1X
            public final void LIZJ(InterfaceC1659530tB6 context) {
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // X.InterfaceC1653600t1X
            public final void LIZLLL(FeedPlayProgressParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // X.InterfaceC1653600t1X
            public final void LJFF(InterfaceC1659530tB6 context) {
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // X.InterfaceC1653600t1X
            public void onJsBroadCastEvent(String str, JSONObject jSONObject) {
                C1146800fq7.onJsBroadCastEvent(this, str, jSONObject);
            }

            @Override // X.InterfaceC1653600t1X
            public final void LJ(Aweme aweme, InterfaceC1659530tB6 feedContext) {
                Intrinsics.checkNotNullParameter(feedContext, "feedContext");
            }

            @Override // X.InterfaceC1653600t1X
            public final void LJII(InterfaceC1659530tB6 context, IKitViewService iKitViewService) {
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // X.InterfaceC1653600t1X
            public final void LJIIIIZZ(Aweme aweme, InterfaceC1659530tB6 feedContext) {
                Intrinsics.checkNotNullParameter(feedContext, "feedContext");
            }

            @Override // X.InterfaceC1653600t1X
            public final void LJIIIZ(InterfaceC1659530tB6 context, Throwable th) {
                Intrinsics.checkNotNullParameter(context, "context");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final boolean LJIIIIZZ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        AdFeedLynxCard adFeedLynxCard;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (adFeedLynxCard = awemeRawAdLIZIZ.getAdFeedLynxCard()) != null) {
            return adFeedLynxCard.checkSelf();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final Bundle LJIILL(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        List<String> urlList;
        Bundle bundle = new Bundle();
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            if (awemeRawAdLIZIZ.getCreativeId() != null) {
                bundle.putLong("ad_id", C0G0D.LJII(awemeRawAdLIZIZ.getCreativeId()));
            }
            if (awemeRawAdLIZIZ.getGroupId() != null) {
                bundle.putString("aweme_group_id", String.valueOf(awemeRawAdLIZIZ.getGroupId()));
            }
            UrlModel clickTrackUrlList = awemeRawAdLIZIZ.getClickTrackUrlList();
            if (clickTrackUrlList != null && (urlList = clickTrackUrlList.getUrlList()) != null) {
                JSONArray jSONArray = new JSONArray();
                Iterator<String> it = urlList.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
                bundle.putString("track_url_list", jSONArray.toString());
            }
            bundle.putString("bundle_download_app_log_extra", awemeRawAdLIZIZ.getLogExtra());
            bundle.putInt("ad_system_origin", awemeRawAdLIZIZ.getSystemOrigin());
        }
        return bundle;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final Boolean LJI(HunterContext hunterContext, HunterContext hunterContext2) {
        C1677140tdV.LIZ(hunterContext, hunterContext2);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final String LIZLLL(Aweme aweme, InterfaceC1659530tB6 interfaceC1659530tB6) {
        BulletHolderManager.LIZ.getClass();
        return BulletHolderManager.LJ(aweme);
    }
}
