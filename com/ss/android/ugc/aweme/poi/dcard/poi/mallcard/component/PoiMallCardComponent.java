package com.ss.android.ugc.aweme.poi.dcard.poi.mallcard.component;

import X.C01BN;
import X.C1005610cAO;
import X.C1007440cDL;
import X.C1011280cJX;
import X.C1011320cJb;
import X.C1011330cJc;
import X.C1690660tzJ;
import X.C2401111IsM;
import X.InterfaceC1005780cAf;
import X.InterfaceC1005790cAg;
import X.InterfaceC1011300cJZ;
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
import com.ss.android.ugc.aweme.feed.model.poi.PoiMallCardStruct;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.struct.LifeMallMessageStruct;
import com.ss.android.ugc.aweme.feed.struct.LifeNoticeStruct;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.poi.dcard.DCardServiceImpl;
import com.ss.android.ugc.aweme.poi.dcard.poi.shopcard.cardcache.PoiCardCacheManager;
import com.ss.android.ugc.aweme.poi.dcard.poi.shopcard.component.ConflictCardManager;
import com.ss.android.ugc.aweme.poi.service.IPoiDCardService;
import com.ss.android.ugc.aweme.poi.service.LifeServiceCardLinkType;
import com.ss.android.ugc.aweme.poi.service.LifeServiceCardStatus;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.PoiDcardStruct;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS101S0400000_23;
import kotlin.jvm.internal.ALambdaS496S0200000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class PoiMallCardComponent extends AbsFeedComponent implements InterfaceC1005790cAg<LifeMallMessageStruct>, InterfaceC1011300cJZ {
    public volatile Aweme j;
    public volatile Aweme k;
    public final PoiCardCacheManager l;

    /* renamed from: m, reason: collision with root package name */
    public final CopyOnWriteArrayList<Aweme> f11692m;

    @Override // X.InterfaceC1005790cAg
    public final String getTag() {
        return "mall_card";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "PoiMallCardComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        C2401111IsM.LIZIZ.LLIZLLLIL(this);
        Lazy lazy = ConflictCardManager.LIZ;
        Intrinsics.checkNotNullParameter(this, "listener");
        ((CopyOnWriteArrayList) ConflictCardManager.LIZ.getValue()).remove(this);
    }

    @Override // X.InterfaceC1011300cJZ
    public final void LJJIIZI(int i) {
        if (i != 1) {
            LJLIL(3, this.j);
        }
    }

    public final String LJJZ(Aweme aweme) {
        PoiMallCardStruct poiMallCardStruct;
        if (aweme != null && (poiMallCardStruct = aweme.getPoiMallCardStruct()) != null) {
            return poiMallCardStruct.getMainPoiId();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiMallCardComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.l = new PoiCardCacheManager(1);
        this.f11692m = new CopyOnWriteArrayList<>();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        super.onPageSelected(i);
        PoiCardCacheManager poiCardCacheManager = this.l;
        poiCardCacheManager.getClass();
        Task.call(new ACallableS53S0101000_23(i, poiCardCacheManager, 2), Task.BACKGROUND_EXECUTOR);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C2401111IsM.LIZIZ.LLL(this);
        Lazy lazy = ConflictCardManager.LIZ;
        Lazy lazy2 = ConflictCardManager.LIZ;
        if (!((CopyOnWriteArrayList) lazy2.getValue()).contains(this)) {
            ((CopyOnWriteArrayList) lazy2.getValue()).add(this);
        }
        CrashlyticsWrapper.log(4, "PoiMallCardComponent", "register bytesync listener");
    }

    public final void LJLIL(int i, Aweme aweme) {
        String aid;
        String aid2;
        String str;
        NearbySyncData syncData;
        Integer cacheSource;
        NearbySyncData syncData2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("leave poi ");
        sb.append(aweme);
        CrashlyticsWrapper.log(4, "PoiMallCardComponent", StringBuilderCache.release(sb));
        Aweme aweme2 = this.k;
        if (aweme2 != null) {
            this.f11692m.add(aweme2);
        }
        if (aweme != null && (aid = aweme.getAid()) != null) {
            C2401111IsM c2401111IsM = C2401111IsM.LIZIZ;
            if (!c2401111IsM.LLILZIL(123, aid)) {
                Aweme currentItem = this.a.feedDataContext().getCurrentItem();
                if (currentItem != null) {
                    aid2 = currentItem.getAid();
                } else {
                    aid2 = null;
                }
                if (!Intrinsics.areEqual(aid2, aid)) {
                    this.a.feedDataContext().LJIIJ(aid, "none");
                    if (i != 0) {
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    str = "";
                                } else {
                                    str = "other_type_card_insert";
                                }
                            } else {
                                str = "card_timeout";
                            }
                        } else {
                            str = "rcvd_leave_mall";
                        }
                    } else {
                        str = "replace_by_another_card";
                    }
                    PoiMallCardStruct poiMallCardStruct = aweme.getPoiMallCardStruct();
                    if (poiMallCardStruct != null) {
                        syncData = poiMallCardStruct.getSyncData();
                    } else {
                        syncData = null;
                    }
                    PoiMallCardStruct poiMallCardStruct2 = aweme.getPoiMallCardStruct();
                    if (poiMallCardStruct2 != null) {
                        cacheSource = poiMallCardStruct2.getCacheSource();
                    } else {
                        cacheSource = null;
                    }
                    c2401111IsM.LLIIIL(new C1005610cAO("poi_mall_client_card_show_result", 0, str, syncData, cacheSource, LJJZ(aweme), null, 64));
                    this.l.LIZJ();
                    PoiMallCardStruct poiMallCardStruct3 = aweme.getPoiMallCardStruct();
                    if (poiMallCardStruct3 != null) {
                        syncData2 = poiMallCardStruct3.getSyncData();
                    } else {
                        syncData2 = null;
                    }
                    c2401111IsM.LJJLIIIJL(syncData2, str);
                }
            }
        }
        this.j = null;
    }

    public final void LJL(NearbySyncData nearbySyncData, Integer num, String str, String str2) {
        C2401111IsM.LIZIZ.LLIIIL(new C1005610cAO("poi_mall_client_card_show_result", 0, str2, nearbySyncData, num, str, null, 64));
        C1011280cJX.LIZ(str, 0, num, null, str2, 1);
    }

    @Override // X.InterfaceC1005790cAg
    public final void LJLIIL(int i, int i2, LifeMallMessageStruct lifeMallMessageStruct, NearbySyncData syncData, LifeNoticeStruct lifeNoticeStruct) {
        String aid;
        LifeServiceCardLinkType lifeServiceCardLinkType;
        LifeServiceCardLinkType lifeServiceCardLinkType2;
        UrlModel music;
        List<String> urlList;
        String str;
        Integer cacheSource;
        Integer cacheSource2;
        Integer numValueOf;
        String str2;
        LifeMallMessageStruct struct = lifeMallMessageStruct;
        Intrinsics.checkNotNullParameter(struct, "struct");
        Intrinsics.checkNotNullParameter(syncData, "syncData");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("new message state=[");
        sb.append(i);
        sb.append("->");
        sb.append(i2);
        sb.append("] for ");
        sb.append(struct.getPoiId());
        CrashlyticsWrapper.log(4, "PoiMallCardComponent", StringBuilderCache.release(sb));
        if (i2 != 0 && i2 != 1 && i2 != 2) {
            if (i2 != 3) {
                if (i2 == 4) {
                    if (struct.getFeedMallCardAweme() == null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("feedMallCardAweme message body is null state is ");
                        sb2.append(i2);
                        CrashlyticsWrapper.log(4, "PoiMallCardComponent", StringBuilderCache.release(sb2));
                        return;
                    }
                    LJLIL(2, this.j);
                    return;
                }
                return;
            }
            LJLIL(1, this.j);
            return;
        }
        Aweme feedMallCardAweme = struct.getFeedMallCardAweme();
        if (feedMallCardAweme == null) {
            if (!TextUtils.equals(LJJZ(this.j), struct.getPoiId())) {
                LJLIL(1, this.j);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("feedMallCardAweme message body is null state is ");
            sb3.append(i2);
            CrashlyticsWrapper.log(4, "PoiMallCardComponent", StringBuilderCache.release(sb3));
            return;
        }
        Aweme aweme = this.j;
        Integer cacheSource3 = null;
        Integer cacheSource4 = null;
        Integer cacheSource5 = null;
        Integer cacheSource6 = null;
        Integer cacheSource7 = null;
        str = null;
        str = null;
        String str3 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (!TextUtils.equals(aid, feedMallCardAweme.getAid())) {
            PoiMallCardStruct poiMallCardStruct = feedMallCardAweme.getPoiMallCardStruct();
            if (poiMallCardStruct != null && (numValueOf = Integer.valueOf(poiMallCardStruct.getStyle())) != null) {
                if (numValueOf.intValue() == 0) {
                    str2 = "nearby_resource_mall_card";
                } else if (numValueOf.intValue() == 1) {
                    str2 = "nearby_resource_feeds_shop_card";
                } else if (numValueOf.intValue() == 2 || numValueOf.intValue() == 3) {
                    str2 = "poi_mall_card";
                }
                Task.call(new ACallableS9S1000000_23(str2, 3), Task.BACKGROUND_EXECUTOR);
            }
            LJLIL(0, this.j);
        }
        if (feedMallCardAweme.getAwemeType() == 145) {
            String aid2 = feedMallCardAweme.getAid();
            if (aid2 == null) {
                return;
            }
            EventBusWrapper.post(new C1007440cDL(aid2));
            return;
        }
        String linkType = syncData.getLinkType();
        if (Intrinsics.areEqual(linkType, "pull")) {
            lifeServiceCardLinkType = LifeServiceCardLinkType.FROM_MSG_PULL;
        } else if (Intrinsics.areEqual(linkType, "byte_sync")) {
            lifeServiceCardLinkType = LifeServiceCardLinkType.FROM_BYTE_SYNC;
        } else {
            lifeServiceCardLinkType = LifeServiceCardLinkType.FROM_FEED;
        }
        DCardServiceImpl.LJIJ().LJII(LifeServiceCardStatus.RECEIVE_CARD, feedMallCardAweme, getEventType(), lifeServiceCardLinkType, null);
        String strLJJZ = LJJZ(feedMallCardAweme);
        Integer num = 0;
        if (!ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
            CrashlyticsWrapper.log(4, "PoiMallCardComponent", "isPersonalRecommendOn off");
            if (lifeNoticeStruct != null) {
                cacheSource4 = lifeNoticeStruct.getCacheSource();
            }
            LJL(syncData, cacheSource4, strLJJZ, "personal_recommend_off");
            C2401111IsM.LIZIZ.LLD(syncData, "personal_recommend_off");
            return;
        }
        if (!SimpleLocationHelper.Companion.isLocationEnabled()) {
            CrashlyticsWrapper.log(4, "PoiMallCardComponent", "isLocationEnabled off");
            if (lifeNoticeStruct != null) {
                cacheSource5 = lifeNoticeStruct.getCacheSource();
            }
            LJL(syncData, cacheSource5, strLJJZ, "no_location_permission");
            C2401111IsM.LIZIZ.LLD(syncData, "no_location_permission");
            return;
        }
        if (PadCommonServiceImpl.LIZJ().isPad()) {
            CrashlyticsWrapper.log(4, "PoiMallCardComponent", "is pad, off");
            if (lifeNoticeStruct != null) {
                cacheSource6 = lifeNoticeStruct.getCacheSource();
            }
            LJL(syncData, cacheSource6, strLJJZ, "is_pad");
            C2401111IsM.LIZIZ.LLD(syncData, "is_pad");
            return;
        }
        if (!C01BN.LIZ() && !C1011320cJb.LIZ) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("try insert poi mall card ");
            sb4.append(feedMallCardAweme);
            CrashlyticsWrapper.log(4, "PoiMallCardComponent", StringBuilderCache.release(sb4));
            if (this.a.feedDataContext().getItemCount() <= 0) {
                if (lifeNoticeStruct != null) {
                    cacheSource7 = lifeNoticeStruct.getCacheSource();
                }
                LJL(syncData, cacheSource7, strLJJZ, "feed_empty");
                InterfaceC1005780cAf interfaceC1005780cAfLIZIZ = this.l.LIZIZ();
                if (interfaceC1005780cAfLIZIZ == null || !interfaceC1005780cAfLIZIZ.LJ()) {
                    return;
                }
                this.l.LIZ(lifeNoticeStruct, syncData, 3);
                return;
            }
            PoiMallCardStruct poiMallCardStruct2 = feedMallCardAweme.getPoiMallCardStruct();
            if (poiMallCardStruct2 != null) {
                poiMallCardStruct2.setSyncData(syncData);
            }
            PoiMallCardStruct poiMallCardStruct3 = feedMallCardAweme.getPoiMallCardStruct();
            if (poiMallCardStruct3 != null) {
                if (lifeNoticeStruct == null || (cacheSource2 = lifeNoticeStruct.getCacheSource()) == null) {
                    cacheSource2 = num;
                }
                poiMallCardStruct3.setCacheSource(cacheSource2);
            }
            try {
                Gson gson = GsonUtil.getGson();
                PoiDcardStruct poiDcardStruct = feedMallCardAweme.poiDcardStruct;
                if (poiDcardStruct != null) {
                    str = poiDcardStruct.commonBizData;
                } else {
                    str = null;
                }
                Object objFromJson = gson.fromJson(str, PoiMallCardStruct.class);
                PoiMallCardStruct poiMallCardStruct4 = (PoiMallCardStruct) objFromJson;
                poiMallCardStruct4.setSyncData(syncData);
                if (lifeNoticeStruct != null && (cacheSource = lifeNoticeStruct.getCacheSource()) != null) {
                    num = cacheSource;
                }
                poiMallCardStruct4.setCacheSource(num);
                feedMallCardAweme.setPoiMallCardStruct((PoiMallCardStruct) objFromJson);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.dc.p.mal21.com3.poi120", "oarr4poimal", "java/lang/Throwable", ProfileManager.VERSION);
                CrashlyticsWrapper.log(6, "PoiMallCardComponent", "failed to parse mall card struct from common biz data");
            }
            C2401111IsM.LIZIZ.LLLII(feedMallCardAweme, "mall", LJJZ(feedMallCardAweme));
            this.k = feedMallCardAweme;
            IPoiDCardService iPoiDCardServiceLJIJ = DCardServiceImpl.LJIJ();
            PoiMallCardStruct poiMallCardStruct5 = feedMallCardAweme.getPoiMallCardStruct();
            if (poiMallCardStruct5 != null && (music = poiMallCardStruct5.getMusic()) != null && (urlList = music.getUrlList()) != null) {
                str3 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
            }
            Music music2 = new Music();
            UrlModel urlModel = new UrlModel();
            urlModel.setUri(str3);
            urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(str3));
            music2.setPlayUrl(urlModel);
            feedMallCardAweme.setMusic(music2);
            C1011330cJc c1011330cJc = new C1011330cJc(feedMallCardAweme, new ALambdaS101S0400000_23(this, feedMallCardAweme, lifeNoticeStruct, syncData, 14));
            c1011330cJc.LIZJ = new ALambdaS496S0200000_23(this, c1011330cJc, 62);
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
            return;
        }
        if (lifeNoticeStruct != null) {
            cacheSource3 = lifeNoticeStruct.getCacheSource();
        }
        LJL(syncData, cacheSource3, strLJJZ, "reverse_exp");
        C2401111IsM.LIZIZ.LLD(syncData, "reverse_exp");
    }
}
