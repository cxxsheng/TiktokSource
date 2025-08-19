package com.ss.android.ugc.aweme.poi.dcard.poi.shopcard.component;

import X.C1005610cAO;
import X.C1007440cDL;
import X.C1011280cJX;
import X.C1011330cJc;
import X.C2401111IsM;
import X.InterfaceC1005790cAg;
import X.InterfaceC1011300cJZ;
import X.InterfaceC1011310cJa;
import X.InterfaceC1659530tB6;
import Y.ACallableS53S0101000_23;
import Y.ACallableS9S1000000_23;
import android.os.Bundle;
import android.text.TextUtils;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbySyncData;
import com.ss.android.ugc.aweme.feed.model.poi.FeedShopCardStruct;
import com.ss.android.ugc.aweme.feed.model.poi.FeedShopCardStructKt;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.struct.FeedShopPoiMessageStruct;
import com.ss.android.ugc.aweme.feed.struct.LifeNoticeStruct;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.poi.dcard.DCardServiceImpl;
import com.ss.android.ugc.aweme.poi.dcard.poi.shopcard.cardcache.PoiCardCacheManager;
import com.ss.android.ugc.aweme.poi.dcard.poi.shopcard.component.PoiCardCommonInterceptor;
import com.ss.android.ugc.aweme.poi.service.IPoiDCardService;
import com.ss.android.ugc.aweme.poi.service.LifeServiceCardLinkType;
import com.ss.android.ugc.aweme.poi.service.LifeServiceCardStatus;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.PoiDcardStruct;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS101S0400000_23;
import kotlin.jvm.internal.ALambdaS496S0200000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class FeedShopCardComponent extends AbsFeedComponent implements InterfaceC1005790cAg<FeedShopPoiMessageStruct>, InterfaceC1011300cJZ {
    public static final /* synthetic */ int n = 0;
    public volatile Aweme j;
    public volatile Aweme k;
    public final CopyOnWriteArrayList<Aweme> l;

    /* renamed from: m, reason: collision with root package name */
    public final PoiCardCacheManager f11693m;

    @Override // X.InterfaceC1005790cAg
    public final String getTag() {
        return "feed_shop";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FeedShopCardComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        C2401111IsM.LIZIZ.LLJJJ(this);
        Lazy lazy = ConflictCardManager.LIZ;
        Intrinsics.checkNotNullParameter(this, "listener");
        ((CopyOnWriteArrayList) ConflictCardManager.LIZ.getValue()).remove(this);
        CrashlyticsWrapper.log(4, "FeedShopCardComponent", "unregister bytesync listener");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedShopCardComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.l = new CopyOnWriteArrayList<>();
        this.f11693m = new PoiCardCacheManager(2);
    }

    @Override // X.InterfaceC1011300cJZ
    public final void LJJIIZI(int i) {
        Integer cacheSource;
        FeedShopCardStruct feedShopCardStruct;
        if (i != 2) {
            Aweme aweme = this.j;
            Aweme aweme2 = this.j;
            if (aweme2 != null && (feedShopCardStruct = aweme2.getFeedShopCardStruct()) != null) {
                cacheSource = feedShopCardStruct.getCacheSource();
            } else {
                cacheSource = null;
            }
            LJL(aweme, 2, cacheSource);
        }
    }

    public final String LJJZ(Aweme aweme) {
        FeedShopCardStruct feedShopCardStruct;
        SimplePoiInfoStruct poiInfoStruct;
        if (aweme != null && (feedShopCardStruct = aweme.getFeedShopCardStruct()) != null && (poiInfoStruct = feedShopCardStruct.getPoiInfoStruct()) != null) {
            return poiInfoStruct.getPoiId();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        super.onPageSelected(i);
        PoiCardCacheManager poiCardCacheManager = this.f11693m;
        poiCardCacheManager.getClass();
        Task.call(new ACallableS53S0101000_23(i, poiCardCacheManager, 2), Task.BACKGROUND_EXECUTOR);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C2401111IsM.LIZIZ.LLILZLL(this);
        Lazy lazy = ConflictCardManager.LIZ;
        Lazy lazy2 = ConflictCardManager.LIZ;
        if (!((CopyOnWriteArrayList) lazy2.getValue()).contains(this)) {
            ((CopyOnWriteArrayList) lazy2.getValue()).add(this);
        }
        CrashlyticsWrapper.log(4, "FeedShopCardComponent", "register bytesync listener");
    }

    public final void LJL(Aweme aweme, int i, Integer num) {
        String aid;
        String aid2;
        String str;
        NearbySyncData syncData;
        NearbySyncData syncData2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("leave shop aweme: ");
        sb.append(aweme);
        CrashlyticsWrapper.log(4, "FeedShopCardComponent", StringBuilderCache.release(sb));
        Aweme aweme2 = this.k;
        if (aweme2 != null) {
            this.l.add(aweme2);
        }
        if (aweme != null && (aid = aweme.getAid()) != null) {
            C2401111IsM c2401111IsM = C2401111IsM.LIZIZ;
            if (!c2401111IsM.LLILZIL(130, aid)) {
                Aweme currentItem = this.a.feedDataContext().getCurrentItem();
                if (currentItem != null) {
                    aid2 = currentItem.getAid();
                } else {
                    aid2 = null;
                }
                if (!Intrinsics.areEqual(aid2, aid)) {
                    this.a.feedDataContext().LJIIJ(aid, "none");
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    str = null;
                                } else {
                                    str = "rcvd_leave_shop";
                                }
                            } else {
                                str = "card_timeout";
                            }
                        } else {
                            str = "replace_by_other_kind";
                        }
                    } else {
                        str = "replace_by_new_card";
                    }
                    String strLJJZ = LJJZ(aweme);
                    FeedShopCardStruct feedShopCardStruct = aweme.getFeedShopCardStruct();
                    if (feedShopCardStruct != null) {
                        syncData = feedShopCardStruct.getSyncData();
                    } else {
                        syncData = null;
                    }
                    c2401111IsM.LJLL(new C1005610cAO("poi_shop_card_show_result", 0, str, syncData, num, strLJJZ, null, 64));
                    this.f11693m.LIZJ();
                    String strLJJZ2 = LJJZ(aweme);
                    FeedShopCardStruct feedShopCardStruct2 = aweme.getFeedShopCardStruct();
                    if (feedShopCardStruct2 != null) {
                        syncData2 = feedShopCardStruct2.getSyncData();
                    } else {
                        syncData2 = null;
                    }
                    c2401111IsM.LLLLLLLZIL(str, strLJJZ2, syncData2);
                }
            }
        }
        this.j = null;
    }

    @Override // X.InterfaceC1005790cAg
    public final void LJLIIL(int i, int i2, FeedShopPoiMessageStruct feedShopPoiMessageStruct, final NearbySyncData syncData, final LifeNoticeStruct lifeNoticeStruct) {
        String aid;
        String aid2;
        String aid3;
        String str;
        LifeServiceCardLinkType lifeServiceCardLinkType;
        String strIntercept;
        String str2;
        LifeServiceCardLinkType lifeServiceCardLinkType2;
        UrlModel music;
        List<String> urlList;
        String str3;
        int cacheSource;
        int cacheSource2;
        Integer cacheSource3;
        Integer cacheSource4;
        Integer cacheSource5;
        Integer cacheSource6;
        FeedShopPoiMessageStruct struct = feedShopPoiMessageStruct;
        Intrinsics.checkNotNullParameter(struct, "struct");
        Intrinsics.checkNotNullParameter(syncData, "syncData");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handle msg state=[");
        sb.append(i);
        sb.append(" --> ");
        sb.append(i2);
        sb.append("] for ");
        Aweme feedShopCardAweme = struct.getFeedShopCardAweme();
        if (feedShopCardAweme != null) {
            aid = feedShopCardAweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        CrashlyticsWrapper.log(4, "FeedShopCardComponent", StringBuilderCache.release(sb));
        int i3 = 1;
        if (i2 != 1 && i2 != 2) {
            if (i2 != 3) {
                if (i2 == 4) {
                    if (struct.getFeedShopCardAweme() == null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("feedShopCardAweme message body is null state is ");
                        sb2.append(i2);
                        CrashlyticsWrapper.log(4, "FeedShopCardComponent", StringBuilderCache.release(sb2));
                        return;
                    }
                    Aweme aweme = this.j;
                    if (lifeNoticeStruct != null) {
                        cacheSource6 = lifeNoticeStruct.getCacheSource();
                    } else {
                        cacheSource6 = null;
                    }
                    LJL(aweme, 3, cacheSource6);
                    return;
                }
                return;
            }
            Aweme aweme2 = this.j;
            if (lifeNoticeStruct != null) {
                cacheSource5 = lifeNoticeStruct.getCacheSource();
            } else {
                cacheSource5 = null;
            }
            LJL(aweme2, 4, cacheSource5);
            return;
        }
        if (struct.getFeedShopCardAweme() == null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("card body is null state is ");
            sb3.append(i2);
            CrashlyticsWrapper.log(4, "FeedShopCardComponent", StringBuilderCache.release(sb3));
            return;
        }
        Aweme feedShopCardAweme2 = struct.getFeedShopCardAweme();
        if (feedShopCardAweme2 != null) {
            aid2 = feedShopCardAweme2.getAid();
        } else {
            aid2 = null;
        }
        Aweme aweme3 = this.j;
        if (aweme3 != null) {
            aid3 = aweme3.getAid();
        } else {
            aid3 = null;
        }
        if (!TextUtils.equals(aid2, aid3)) {
            Aweme aweme4 = this.j;
            if (lifeNoticeStruct != null) {
                cacheSource4 = lifeNoticeStruct.getCacheSource();
            } else {
                cacheSource4 = null;
            }
            LJL(aweme4, 1, cacheSource4);
        }
        if (feedShopCardAweme2 == null) {
            return;
        }
        if (feedShopCardAweme2.getAwemeType() == 145) {
            String aid4 = feedShopCardAweme2.getAid();
            if (aid4 == null) {
                return;
            }
            EventBusWrapper.post(new C1007440cDL(aid4));
            return;
        }
        int iLIZ = FeedShopCardStructKt.LIZ(feedShopCardAweme2.getFeedShopCardStruct());
        if (iLIZ != 1 && iLIZ != 2) {
            if (iLIZ != 3) {
                str = "nearby_resource_feeds_shop_card";
            } else {
                str = "poi_shop_card_immersive";
            }
        } else {
            str = "poi_shop_card";
        }
        Task.call(new ACallableS9S1000000_23(str, 4), Task.BACKGROUND_EXECUTOR);
        String linkType = syncData.getLinkType();
        if (Intrinsics.areEqual(linkType, "pull")) {
            lifeServiceCardLinkType = LifeServiceCardLinkType.FROM_MSG_PULL;
        } else if (Intrinsics.areEqual(linkType, "byte_sync")) {
            lifeServiceCardLinkType = LifeServiceCardLinkType.FROM_BYTE_SYNC;
        } else {
            lifeServiceCardLinkType = LifeServiceCardLinkType.FROM_FEED;
        }
        DCardServiceImpl.LJIJ().LJII(LifeServiceCardStatus.RECEIVE_CARD, feedShopCardAweme2, getEventType(), lifeServiceCardLinkType, null);
        PoiCardCommonInterceptor.Builder builder = new PoiCardCommonInterceptor.Builder();
        int[] iArr = {1, 2, 3};
        int i4 = 0;
        do {
            int i5 = iArr[i4];
            if (i5 != i3) {
                if (i5 != 2) {
                    if (i5 == 3) {
                        builder.LIZ().add(new InterfaceC1011310cJa() { // from class: X.0cJT
                            @Override // X.InterfaceC1011310cJa
                            public final String intercept() {
                                if (PadCommonServiceImpl.LIZJ().isPad()) {
                                    return "is_pad";
                                }
                                return null;
                            }
                        });
                    }
                } else {
                    builder.LIZ().add(new InterfaceC1011310cJa() { // from class: X.0cJW
                        @Override // X.InterfaceC1011310cJa
                        public final String intercept() {
                            if (!SimpleLocationHelper.Companion.isLocationEnabled()) {
                                return "no_location_permission";
                            }
                            return null;
                        }
                    });
                }
            } else {
                builder.LIZ().add(new InterfaceC1011310cJa() { // from class: X.0cJU
                    @Override // X.InterfaceC1011310cJa
                    public final String intercept() {
                        if (!ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
                            return "personal_recommend_off";
                        }
                        return null;
                    }
                });
            }
            i4++;
            i3 = 1;
        } while (i4 < 3);
        builder.LIZ().add(new InterfaceC1011310cJa() { // from class: X.0cJS
            @Override // X.InterfaceC1011310cJa
            public final String intercept() {
                if (this.LIZ.a.feedDataContext().getItemCount() == 0) {
                    InterfaceC1005780cAf interfaceC1005780cAfLIZIZ = this.LIZ.f11693m.LIZIZ();
                    if (interfaceC1005780cAfLIZIZ != null && interfaceC1005780cAfLIZIZ.LJ()) {
                        this.LIZ.f11693m.LIZ(lifeNoticeStruct, syncData, 3);
                        return "empty_card_list";
                    }
                    return "empty_card_list";
                }
                return null;
            }
        });
        builder.LIZ().add(new InterfaceC1011310cJa() { // from class: X.0cJV
            @Override // X.InterfaceC1011310cJa
            public final String intercept() {
                if (!C01BN.LIZ() && !C1011320cJb.LIZ) {
                    return null;
                }
                return "reverse_exp";
            }
        });
        List<InterfaceC1011310cJa> listLIZ = builder.LIZ();
        if (listLIZ != null && !listLIZ.isEmpty()) {
            Iterator<InterfaceC1011310cJa> it = builder.LIZ().iterator();
            while (it.hasNext()) {
                strIntercept = it.next().intercept();
                if (strIntercept != null && strIntercept.length() != 0) {
                    break;
                }
            }
            strIntercept = null;
        } else {
            strIntercept = null;
        }
        String strLJJZ = LJJZ(feedShopCardAweme2);
        if (strIntercept != null && strIntercept.length() != 0) {
            if (lifeNoticeStruct != null) {
                cacheSource3 = lifeNoticeStruct.getCacheSource();
            } else {
                cacheSource3 = null;
            }
            C2401111IsM c2401111IsM = C2401111IsM.LIZIZ;
            c2401111IsM.LJLL(new C1005610cAO("poi_shop_card_show_result", 0, strIntercept, syncData, cacheSource3, strLJJZ, null, 64));
            C1011280cJX.LIZ(strLJJZ, 0, cacheSource3, null, strIntercept, 2);
            c2401111IsM.LJJJI(strIntercept, strLJJZ, syncData);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("precondition check failed as ");
            sb4.append(strIntercept);
            CrashlyticsWrapper.log(4, "FeedShopCardComponent", StringBuilderCache.release(sb4));
            return;
        }
        FeedShopCardStruct feedShopCardStruct = feedShopCardAweme2.getFeedShopCardStruct();
        if (feedShopCardStruct != null) {
            feedShopCardStruct.setSyncData(syncData);
        }
        FeedShopCardStruct feedShopCardStruct2 = feedShopCardAweme2.getFeedShopCardStruct();
        if (feedShopCardStruct2 != null) {
            if (lifeNoticeStruct == null || (cacheSource2 = lifeNoticeStruct.getCacheSource()) == null) {
                cacheSource2 = 0;
            }
            feedShopCardStruct2.setCacheSource(cacheSource2);
        }
        try {
            Gson gson = GsonUtil.getGson();
            PoiDcardStruct poiDcardStruct = feedShopCardAweme2.poiDcardStruct;
            if (poiDcardStruct != null) {
                str3 = poiDcardStruct.commonBizData;
            } else {
                str3 = null;
            }
            Object objFromJson = gson.fromJson(str3, FeedShopCardStruct.class);
            FeedShopCardStruct feedShopCardStruct3 = (FeedShopCardStruct) objFromJson;
            feedShopCardStruct3.setSyncData(syncData);
            if (lifeNoticeStruct == null || (cacheSource = lifeNoticeStruct.getCacheSource()) == null) {
                cacheSource = 0;
            }
            feedShopCardStruct3.setCacheSource(cacheSource);
            feedShopCardAweme2.setFeedShopCardStruct((FeedShopCardStruct) objFromJson);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.dc.p.sho23.com3.fee304", "oarr3sho1", "java/lang/Throwable", ProfileManager.VERSION);
            CrashlyticsWrapper.log(6, "FeedShopCardComponent", "failed to parse feed shop card struct from common biz data");
        }
        C2401111IsM.LIZIZ.LLLII(feedShopCardAweme2, "shop", LJJZ(feedShopCardAweme2));
        this.k = feedShopCardAweme2;
        IPoiDCardService iPoiDCardServiceLJIJ = DCardServiceImpl.LJIJ();
        FeedShopCardStruct feedShopCardStruct4 = feedShopCardAweme2.getFeedShopCardStruct();
        if (feedShopCardStruct4 != null && (music = feedShopCardStruct4.getMusic()) != null && (urlList = music.getUrlList()) != null) {
            str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
        } else {
            str2 = null;
        }
        Music music2 = new Music();
        UrlModel urlModel = new UrlModel();
        urlModel.setUri(str2);
        urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(str2));
        music2.setPlayUrl(urlModel);
        feedShopCardAweme2.setMusic(music2);
        C1011330cJc c1011330cJc = new C1011330cJc(feedShopCardAweme2, new ALambdaS101S0400000_23(this, feedShopCardAweme2, lifeNoticeStruct, syncData, 15));
        c1011330cJc.LIZJ = new ALambdaS496S0200000_23(this, c1011330cJc, 63);
        String linkType2 = syncData.getLinkType();
        if (Intrinsics.areEqual(linkType2, "pull")) {
            lifeServiceCardLinkType2 = LifeServiceCardLinkType.FROM_MSG_PULL;
        } else if (Intrinsics.areEqual(linkType2, "byte_sync")) {
            lifeServiceCardLinkType2 = LifeServiceCardLinkType.FROM_BYTE_SYNC;
        } else {
            lifeServiceCardLinkType2 = LifeServiceCardLinkType.FROM_FEED;
        }
        Intrinsics.checkNotNullParameter(lifeServiceCardLinkType2, "<set-?>");
        c1011330cJc.LIZLLL = lifeServiceCardLinkType2;
        iPoiDCardServiceLJIJ.LJFF(c1011330cJc);
    }
}
