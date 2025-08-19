package com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.dcard;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.basic.experiment.OfflineBubbleCacheExp;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbySyncData;
import com.ss.android.ugc.aweme.feed.model.poi.FeedShopCardStruct;
import com.ss.android.ugc.aweme.feed.model.poi.FeedShopCardStructKt;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.poi.dcard.DCardVH;
import com.ss.android.ugc.aweme.poi.dcard.DCardVHDelegate;
import com.ss.android.ugc.aweme.poi.dcard.IPoiDCardVHDelegateProvider;
import com.ss.ugc.aweme.PoiDcardStruct;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class NearbyFeedShopCardDCardVHDelegateProvider implements IPoiDCardVHDelegateProvider {
    public static NearbyFeedShopCardDCardVHDelegateProvider LIZJ() {
        return new NearbyFeedShopCardDCardVHDelegateProvider();
    }

    @Override // com.ss.android.ugc.aweme.poi.dcard.IPoiDCardVHDelegateProvider
    public final DCardVHDelegate LIZIZ(final VideoViewHolderProducerParams params, final DCardVH viewHolder, final Aweme aweme, final PoiDcardStruct poiDCardStruct) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(poiDCardStruct, "poiDCardStruct");
        return new DCardVHDelegate(params, viewHolder, aweme, poiDCardStruct) { // from class: X.0cHt
            @Override // com.ss.android.ugc.aweme.poi.dcard.DCardVHDelegate
            public final C1011590cK2 LIZJ() {
                return new C1011590cK2() { // from class: X.0cIh
                    {
                        super(this.LIZIZ);
                    }

                    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                    @Override // X.C1011590cK2
                    public void onJsEvent(Js2NativeEvent event) {
                        String string;
                        boolean z;
                        FeedShopCardStruct feedShopCardStruct;
                        SimplePoiInfoStruct poiInfoStruct;
                        XReadableMap params2;
                        String string2;
                        Intrinsics.checkNotNullParameter(event, "event");
                        XReadableMap params3 = event.getParams();
                        if (params3 != null) {
                            string = params3.getString("event");
                        } else {
                            string = null;
                        }
                        XReadableMap params4 = event.getParams();
                        if (params4 != null) {
                            z = params4.getBoolean("needJump");
                        } else {
                            z = true;
                        }
                        Aweme aweme2 = this.LIZIZ.LJ;
                        if (aweme2 == null || (feedShopCardStruct = aweme2.getFeedShopCardStruct()) == null || (poiInfoStruct = feedShopCardStruct.getPoiInfoStruct()) == null) {
                        }
                        Context context = this.LIZIZ.LIZIZ.I;
                        if (string != null) {
                            switch (string.hashCode()) {
                                case -787373648:
                                    if (string.equals("clickTitle") && z) {
                                        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//poi/detail");
                                        C1010780cIj c1010780cIj = C1010780cIj.LIZ;
                                        boolean zLIZIZ = FeedShopCardStructKt.LIZIZ(feedShopCardStruct);
                                        c1010780cIj.getClass();
                                        smartRouteBuildRoute.withParam("poi_bundle", C1010780cIj.LIZIZ(poiInfoStruct, "click_title", zLIZIZ));
                                        smartRouteBuildRoute.open();
                                        break;
                                    }
                                    break;
                                case 901188060:
                                    if (string.equals("clickSeeDetail") && z) {
                                        SmartRoute smartRouteBuildRoute2 = SmartRouter.buildRoute(context, "//poi/detail");
                                        C1010780cIj c1010780cIj2 = C1010780cIj.LIZ;
                                        boolean zLIZIZ2 = FeedShopCardStructKt.LIZIZ(feedShopCardStruct);
                                        c1010780cIj2.getClass();
                                        smartRouteBuildRoute2.withParam("poi_bundle", C1010780cIj.LIZIZ(poiInfoStruct, "click_detail", zLIZIZ2));
                                        smartRouteBuildRoute2.open();
                                        break;
                                    }
                                    break;
                                case 906441488:
                                    if (string.equals("clickSpu") && z && (params2 = event.getParams()) != null && (string2 = params2.getString("spuId")) != null) {
                                        C1010780cIj c1010780cIj3 = C1010780cIj.LIZ;
                                        boolean zLIZIZ3 = FeedShopCardStructKt.LIZIZ(feedShopCardStruct);
                                        c1010780cIj3.getClass();
                                        SmartRouter.buildRoute(context, C1010780cIj.LIZJ(poiInfoStruct, string2, zLIZIZ3)).open();
                                        break;
                                    }
                                    break;
                                case 1636727714:
                                    if (string.equals("clickRecDish") && z) {
                                        SmartRoute smartRouteBuildRoute3 = SmartRouter.buildRoute(context, "//poi/detail");
                                        C1010780cIj c1010780cIj4 = C1010780cIj.LIZ;
                                        boolean zLIZIZ4 = FeedShopCardStructKt.LIZIZ(feedShopCardStruct);
                                        c1010780cIj4.getClass();
                                        smartRouteBuildRoute3.withParam("poi_bundle", C1010780cIj.LIZIZ(poiInfoStruct, "click_rec_dish", zLIZIZ4));
                                        smartRouteBuildRoute3.open();
                                        break;
                                    }
                                    break;
                            }
                        }
                    }

                    @Override // X.C1011590cK2
                    public final void LIZ(final String scene, InterfaceC1012060cKn params2, CompletionBlock<InterfaceC1012110cKs> callback) {
                        Intrinsics.checkNotNullParameter(scene, "scene");
                        Intrinsics.checkNotNullParameter(params2, "params");
                        Intrinsics.checkNotNullParameter(callback, "callback");
                        if (!Intrinsics.areEqual(scene, "PoiShopCard_dc_card_style") && !Intrinsics.areEqual(scene, "PoiShopCard_dc_immersed_style")) {
                            super.LIZ(scene, params2, callback);
                            return;
                        }
                        C1010780cIj c1010780cIj = C1010780cIj.LIZ;
                        Context context = this.LIZIZ.LIZIZ.I;
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        final C1010260cHt c1010260cHt = this.LIZIZ;
                        Aweme aweme2 = c1010260cHt.LJ;
                        InterfaceC1010840cIp interfaceC1010840cIp = new InterfaceC1010840cIp() { // from class: X.0cIi
                            @Override // X.InterfaceC1010840cIp
                            public final void dismiss() {
                            }

                            @Override // X.InterfaceC1010840cIp
                            public final void LLIILZL(String str) {
                                FeedShopCardStruct feedShopCardStruct;
                                int i;
                                Aweme aweme3 = c1010260cHt.LJ;
                                if (aweme3 != null) {
                                    feedShopCardStruct = aweme3.getFeedShopCardStruct();
                                } else {
                                    feedShopCardStruct = null;
                                }
                                if (Intrinsics.areEqual(scene, "PoiShopCard_dc_card_style")) {
                                    i = 2;
                                } else {
                                    i = 3;
                                }
                                C1010650cIW.LIZLLL(feedShopCardStruct, str, i);
                            }
                        };
                        c1010780cIj.getClass();
                        C1010780cIj.LJFF(context, aweme2, interfaceC1010840cIp);
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1012110cKs.class), null, 2, null);
                    }
                };
            }

            @Override // com.ss.android.ugc.aweme.poi.dcard.DCardVHDelegate
            public final String LIZLLL(Aweme aweme2) {
                UrlModel music;
                List<String> urlList;
                Intrinsics.checkNotNullParameter(aweme2, "aweme");
                FeedShopCardStruct feedShopCardStruct = aweme2.getFeedShopCardStruct();
                if (feedShopCardStruct != null && (music = feedShopCardStruct.getMusic()) != null && (urlList = music.getUrlList()) != null) {
                    return (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
                }
                return null;
            }

            @Override // com.ss.android.ugc.aweme.poi.dcard.DCardVHDelegate
            public final void LJIIIIZZ(int i) {
                NearbySyncData syncData;
                NearbySyncData syncData2;
                Integer cacheSource;
                String poiId;
                SimplePoiInfoStruct poiInfoStruct;
                super.LJIIIIZZ(i);
                Aweme aweme2 = this.LJ;
                String linkType = null;
                if (aweme2 == null) {
                    C1005630cAQ.LJ(new C1005610cAO("poi_shop_card_show_result", 0, "aweme_card_disposed", null, null, null, null, 120), C1005630cAQ.LIZJ(null, null, null));
                    return;
                }
                Keva keva = C1003920c7f.LIZ;
                if (!CollectionsKt___CollectionsKt.contains(C1003920c7f.LIZLLL, aweme2.getAid())) {
                    FeedShopCardStruct feedShopCardStruct = aweme2.getFeedShopCardStruct();
                    if (feedShopCardStruct != null) {
                        syncData2 = feedShopCardStruct.getSyncData();
                    } else {
                        syncData2 = null;
                    }
                    C1005610cAO c1005610cAO = new C1005610cAO("poi_shop_card_show_result", 1, null, syncData2, null, aweme2.getAid(), Boolean.TRUE, 16);
                    String aid = aweme2.getAid();
                    FeedShopCardStruct feedShopCardStruct2 = aweme2.getFeedShopCardStruct();
                    if (feedShopCardStruct2 != null) {
                        cacheSource = feedShopCardStruct2.getCacheSource();
                    } else {
                        cacheSource = null;
                    }
                    C1005630cAQ.LJ(c1005610cAO, C1005630cAQ.LIZJ(syncData2, aid, C1005810cAi.LIZJ(cacheSource)));
                    aweme2.getAid();
                    FeedShopCardStruct feedShopCardStruct3 = aweme2.getFeedShopCardStruct();
                    if (feedShopCardStruct3 != null) {
                        feedShopCardStruct3.getSyncData();
                    }
                    MapsKt__MapsKt.mutableMapOf(TuplesKt.to("is_gecko_ready", ProfileManager.VERSION));
                    Context context = this.LIZIZ.I;
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    String str = "";
                    C1010620cIT.LJI(context, 3, aweme2.getAid(), "");
                    if (OfflineBubbleCacheExp.LIZ()) {
                        FeedShopCardStruct feedShopCardStruct4 = aweme2.getFeedShopCardStruct();
                        if (feedShopCardStruct4 != null && (poiInfoStruct = feedShopCardStruct4.getPoiInfoStruct()) != null) {
                            poiId = poiInfoStruct.getPoiId();
                        } else {
                            poiId = null;
                        }
                        if (poiId != null) {
                            str = poiId;
                        }
                        C1004820c97.LJ(str);
                    }
                }
                C1003920c7f.LIZIZ(C547560LSt.LJFF(aweme2.getAid()));
                C1005600cAN.LIZ.LIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("linkType: ");
                FeedShopCardStruct feedShopCardStruct5 = aweme2.getFeedShopCardStruct();
                if (feedShopCardStruct5 != null && (syncData = feedShopCardStruct5.getSyncData()) != null) {
                    linkType = syncData.getLinkType();
                }
                sb.append(linkType);
                String msg = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(msg, "msg");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(params, viewHolder, aweme, poiDCardStruct);
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                Intrinsics.checkNotNullParameter(poiDCardStruct, "poiDCardStruct");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.poi.dcard.IPoiDCardVHDelegateProvider
    public final boolean LIZ(VideoViewHolderProducerParams params, DCardVH viewHolder, Aweme aweme, PoiDcardStruct poiDCardStruct) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(poiDCardStruct, "poiDCardStruct");
        if (!Intrinsics.areEqual(poiDCardStruct.scene, "PoiShopCard_dc_card_style") && !Intrinsics.areEqual(poiDCardStruct.scene, "PoiShopCard_dc_immersed_style")) {
            return false;
        }
        return true;
    }
}
