package com.ss.android.ugc.aweme.poi.model;

import X.C0LMX;
import X.C0Z3G;
import X.C1006140cBF;
import X.C166T;
import X.C16CH;
import X.C888750Yn0;
import X.InterfaceC410620Fwf;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.api.PoiFeedApi;
import com.ss.android.ugc.aweme.poi.bean.PoiAwemeFeedExtraParams;
import com.ss.android.ugc.aweme.poi.bean.PoiFeedAwemeReqStruct;
import com.ss.android.ugc.aweme.poi.model.feed.PoiAwemeFeedResponse;
import com.ss.android.ugc.aweme.poi.model.feed.PoiDetailPageFeedsUIType;
import com.ss.android.ugc.aweme.poi.model.feed.PoiFeedAwemeResStruct;
import com.ss.android.ugc.aweme.poi.model.feed.PoiUgcFeedItem;
import com.ss.android.ugc.aweme.poi.model.feed.TagRateSurveySourceType;
import com.ss.android.ugc.aweme.poi.model.helper.IAwemeListProviderExtensionKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes38.dex */
public final class PoiPureAwemeFeedModel extends C0Z3G<Aweme, PoiAwemeFeedResponse> implements C0LMX {
    public List<NearbyPoiLynxCardStruct> h;
    public final String j;
    public final int k;
    public C166T l;

    /* renamed from: m, reason: collision with root package name */
    public int f11701m;
    public String a = "";
    public String b = "";
    public String c = "";
    public final int d = TagRateSurveySourceType.TAG_RATE_SURVEY_SOURCE_TYPE_COMMENT_LIST.getValue();
    public final String e = "";
    public final String f = "";
    public final String g = "";
    public final Lazy i = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(781));

    @Override // X.C0G80
    public final boolean checkParams(Object... p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return true;
    }

    @Override // X.C0LMX
    public final List<Aweme> getAwemeList() {
        return getItems();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        PoiAwemeFeedResponse poiAwemeFeedResponse = (PoiAwemeFeedResponse) this.mData;
        if (poiAwemeFeedResponse == null || 1 != poiAwemeFeedResponse.getHasMore()) {
            return false;
        }
        return true;
    }

    public final void LJIIZILJ() {
        resetLoadingStatus(null);
        List<InterfaceC410620Fwf> list = this.mNotifyListeners;
        if (list != null && this.l != null) {
            Iterator<InterfaceC410620Fwf> it = list.iterator();
            while (it.hasNext()) {
                it.next().onSuccess();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isDataEmpty() {
        List<PoiUgcFeedItem> items;
        PoiAwemeFeedResponse poiAwemeFeedResponse = (PoiAwemeFeedResponse) this.mData;
        if (poiAwemeFeedResponse != null && poiAwemeFeedResponse.LJJZZIII() == PoiDetailPageFeedsUIType.AWEME_TAG_RATE_MIXED.getValue()) {
            PoiAwemeFeedResponse poiAwemeFeedResponse2 = (PoiAwemeFeedResponse) this.mData;
            if (poiAwemeFeedResponse2 != null && (items = poiAwemeFeedResponse2.getItems()) != null && items.isEmpty()) {
                return true;
            }
            return false;
        }
        return super.isDataEmpty();
    }

    public PoiPureAwemeFeedModel() {
        String strLIZJ = C1006140cBF.LIZJ();
        Intrinsics.checkNotNullExpressionValue(strLIZJ, "getCurrentCityCode(...)");
        this.j = strLIZJ;
        this.k = ABManager.getInstance().getIntValue(true, "poi_feed_request_count", 31744, 10);
        this.f11701m = -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        List<PoiUgcFeedItem> items;
        Aweme awemeInfo;
        PoiAwemeFeedResponse poiAwemeFeedResponse = (PoiAwemeFeedResponse) this.mData;
        if (poiAwemeFeedResponse != null && poiAwemeFeedResponse.LJJZZIII() == PoiDetailPageFeedsUIType.AWEME_TAG_RATE_MIXED.getValue()) {
            ArrayList arrayList = new ArrayList();
            PoiAwemeFeedResponse poiAwemeFeedResponse2 = (PoiAwemeFeedResponse) this.mData;
            if (poiAwemeFeedResponse2 != null && (items = poiAwemeFeedResponse2.getItems()) != null) {
                for (PoiUgcFeedItem poiUgcFeedItem : items) {
                    if (poiUgcFeedItem.getAwemeInfo() != null && ((awemeInfo = poiUgcFeedItem.getAwemeInfo()) == null || awemeInfo.getAwemeType() != 68)) {
                        if (poiUgcFeedItem.getImages() == null || !(!r0.isEmpty())) {
                            Aweme awemeInfo2 = poiUgcFeedItem.getAwemeInfo();
                            Intrinsics.checkNotNull(awemeInfo2);
                            arrayList.add(awemeInfo2);
                        }
                    }
                }
                return arrayList;
            }
            return arrayList;
        }
        PoiAwemeFeedResponse poiAwemeFeedResponse3 = (PoiAwemeFeedResponse) this.mData;
        if (poiAwemeFeedResponse3 != null) {
            return poiAwemeFeedResponse3.getAwemes();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [T, com.ss.android.ugc.aweme.poi.model.feed.PoiAwemeFeedResponse] */
    @Override // X.AbstractC1023460cdB
    public final void setItems(List<? extends Aweme> list) {
        List<Aweme> arrayList;
        if (this.mData == 0) {
            this.mData = new PoiAwemeFeedResponse(null, new ArrayList(), 0, 0, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null);
        }
        PoiAwemeFeedResponse poiAwemeFeedResponse = (PoiAwemeFeedResponse) this.mData;
        if (list == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) list)) == null) {
            arrayList = new ArrayList<>();
        }
        poiAwemeFeedResponse.LJLIIL(arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        long jLongValue;
        int iIntValue;
        int nextCursor;
        long j;
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(params, "params");
        C166T c166t = this.l;
        if (c166t != null) {
            Intrinsics.checkNotNull(c166t);
            c166t.loadMore();
            return;
        }
        Object obj = params[1];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.poi.PoiParams");
        C16CH c16ch = (C16CH) obj;
        String str = c16ch.LIZ;
        int i = c16ch.LIZLLL;
        String str2 = c16ch.LIZIZ;
        Long l = c16ch.LJFF;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        String str3 = c16ch.LIZJ;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(c16ch.LJII);
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.disableHtmlEscaping();
        Gson gsonCreate = gsonBuilder.create();
        boolean zIsLocationEnabled = SimpleLocationHelper.Companion.isLocationEnabled();
        String str4 = this.j;
        if (str2 == null) {
            str2 = "";
        }
        int i2 = (int) jLongValue;
        if (str3 != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str3)) != null) {
            iIntValue = intOrNull.intValue();
        } else {
            iIntValue = 0;
        }
        String json = GsonProtectorUtils.toJson(gsonCreate, new PoiAwemeFeedExtraParams(zIsLocationEnabled, 0, str4, null, null, new PoiFeedAwemeReqStruct(str2, i2, iIntValue), "", null, "", 0, this.d, 0));
        PoiAwemeFeedResponse poiAwemeFeedResponse = (PoiAwemeFeedResponse) this.mData;
        if (poiAwemeFeedResponse != null && poiAwemeFeedResponse.LJJZZIII() == PoiDetailPageFeedsUIType.AWEME_TAG_RATE_MIXED.getValue()) {
            PoiAwemeFeedResponse poiAwemeFeedResponse2 = (PoiAwemeFeedResponse) this.mData;
            if (poiAwemeFeedResponse2 != null) {
                nextCursor = poiAwemeFeedResponse2.getNextCursor();
                j = nextCursor;
            }
            j = 0;
        } else {
            List<Aweme> items = getItems();
            if (items != null && !items.isEmpty()) {
                nextCursor = ((PoiAwemeFeedResponse) this.mData).getNextCursor();
                j = nextCursor;
            }
            j = 0;
        }
        PoiFeedApi.LIZ.getPoiAwemeFeed(i, j, 20, str, json, this.a, "", this.c, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, this.e, this.f, this.g, "").continueWith(new C888750Yn0(this.mHandler, 65282), Task.UI_THREAD_EXECUTOR);
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        long jLongValue;
        int iIntValue;
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params[1];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.poi.PoiParams");
        C16CH c16ch = (C16CH) obj;
        String str = c16ch.LIZ;
        int i = c16ch.LIZLLL;
        String str2 = c16ch.LIZIZ;
        Long l = c16ch.LJFF;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        String str3 = c16ch.LJI;
        String str4 = c16ch.LIZJ;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(c16ch.LJII);
        int i2 = c16ch.LJIIIIZZ;
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.disableHtmlEscaping();
        Gson gsonCreate = gsonBuilder.create();
        boolean zIsLocationEnabled = SimpleLocationHelper.Companion.isLocationEnabled();
        String str5 = this.j;
        if (str2 == null) {
            str2 = "";
        }
        int i3 = (int) jLongValue;
        if (str4 != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str4)) != null) {
            iIntValue = intOrNull.intValue();
        } else {
            iIntValue = 0;
        }
        String json = GsonProtectorUtils.toJson(gsonCreate, new PoiAwemeFeedExtraParams(zIsLocationEnabled, 0, str5, null, null, new PoiFeedAwemeReqStruct(str2, i3, iIntValue), "", null, "", i2, this.d, 0));
        int i4 = this.k;
        int i5 = this.f11701m;
        if (i5 > 0) {
            i4 += i5;
            this.f11701m = -1;
        }
        PoiFeedApi.LIZ.getPoiAwemeFeed(i, 0L, Integer.valueOf(i4), str, json, this.a, str3, this.c, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, this.e, this.f, this.g, "").continueWith(new C888750Yn0(this.mHandler, 65281), Task.UI_THREAD_EXECUTOR);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v1, types: [T, com.ss.android.ugc.aweme.base.api.BaseResponse, com.ss.android.ugc.aweme.poi.model.feed.PoiAwemeFeedResponse] */
    @Override // X.C0G80
    public final void handleData(Object obj) {
        PoiAwemeFeedResponse poiAwemeFeedResponse;
        String str;
        Aweme awemeLLIIIZ;
        String str2;
        String str3;
        List<PoiUgcFeedItem> items;
        List<PoiUgcFeedItem> items2;
        ?? r14 = (PoiAwemeFeedResponse) obj;
        if (r14 != 0) {
            int i = 0;
            if (r14.LJJZZIII() == PoiDetailPageFeedsUIType.AWEME_TAG_RATE_MIXED.getValue()) {
                int i2 = this.mListQueryType;
                if (i2 != 1) {
                    if (i2 == 4) {
                        PoiAwemeFeedResponse poiAwemeFeedResponse2 = (PoiAwemeFeedResponse) this.mData;
                        if (poiAwemeFeedResponse2 != null) {
                            poiAwemeFeedResponse2.setHasMore(r14.getHasMore());
                        }
                        PoiAwemeFeedResponse poiAwemeFeedResponse3 = (PoiAwemeFeedResponse) this.mData;
                        if (poiAwemeFeedResponse3 != null) {
                            poiAwemeFeedResponse3.setNextCursor(r14.getNextCursor());
                        }
                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                        PoiAwemeFeedResponse poiAwemeFeedResponse4 = (PoiAwemeFeedResponse) this.mData;
                        if (poiAwemeFeedResponse4 != null && (items2 = poiAwemeFeedResponse4.getItems()) != null) {
                            Iterator<T> it = items2.iterator();
                            while (it.hasNext()) {
                                Aweme awemeInfo = ((PoiUgcFeedItem) it.next()).getAwemeInfo();
                                if (awemeInfo != null) {
                                    String aid = awemeInfo.getAid();
                                    if (aid == null) {
                                        aid = "";
                                    }
                                    linkedHashSet.add(aid);
                                }
                            }
                        }
                        List<PoiUgcFeedItem> items3 = r14.getItems();
                        if (items3 != null) {
                            for (Object obj2 : items3) {
                                PoiAwemeFeedResponse poiAwemeFeedResponse5 = (PoiAwemeFeedResponse) this.mData;
                                if (poiAwemeFeedResponse5 != null && (items = poiAwemeFeedResponse5.getItems()) != 0) {
                                    items.add(obj2);
                                }
                            }
                        }
                    }
                } else {
                    this.mData = r14;
                    List<PoiUgcFeedItem> items4 = r14.getItems();
                    if (items4 != null) {
                        items4.size();
                    }
                }
                List<PoiUgcFeedItem> items5 = ((PoiAwemeFeedResponse) this.mData).getItems();
                if (items5 != null) {
                    for (PoiUgcFeedItem poiUgcFeedItem : items5) {
                        if (poiUgcFeedItem.getAwemeInfo() != null) {
                            poiUgcFeedItem.setAwemeIndex(i);
                            i++;
                        }
                    }
                    return;
                }
                return;
            }
            PoiFeedAwemeResStruct poiFeedAwemeResStructLJJLIIIJLJLI = r14.LJJLIIIJLJLI();
            if (poiFeedAwemeResStructLJJLIIIJLJLI != null) {
                poiFeedAwemeResStructLJJLIIIJLJLI.getNoVideoDesc();
            }
            String strLJJZ = r14.LJJZ();
            if (strLJJZ == null) {
                strLJJZ = "";
            }
            this.a = strLJJZ;
            String strLJJZZI = r14.LJJZZI();
            if (strLJJZZI == null) {
                strLJJZZI = "";
            }
            this.b = strLJJZZI;
            boolean zIsEmpty = r14.getAwemes().isEmpty();
            this.mIsNewDataEmpty = zIsEmpty;
            List<NearbyPoiLynxCardStruct> mutableList = null;
            if (!zIsEmpty) {
                if (this.mListQueryType == 2 && !isDataEmpty()) {
                    ((PoiAwemeFeedResponse) this.mData).getAwemes().clear();
                }
                int i3 = 0;
                for (Object obj3 : r14.getAwemes()) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    Aweme aweme = (Aweme) obj3;
                    BaseResponse.ServerTimeExtra serverTimeExtra = r14.extra;
                    if (serverTimeExtra != null) {
                        str = serverTimeExtra.logid;
                    } else {
                        str = null;
                    }
                    aweme.appendMobParam("tt_log_id", str);
                    aweme.appendMobParam("page_poi_id", null);
                    aweme.appendMobParam("page_poi_city", null);
                    aweme.appendMobParam("page_poi_device_samecity", null);
                    aweme.appendMobParam("page_poi_backend_type", null);
                    if (((Boolean) this.i.getValue()).booleanValue()) {
                        IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(aweme.getAid());
                        sb.append("10");
                        String strRelease = StringBuilderCache.release(sb);
                        BaseResponse.ServerTimeExtra serverTimeExtra2 = r14.extra;
                        if (serverTimeExtra2 != null) {
                            str3 = serverTimeExtra2.logid;
                        } else {
                            str3 = null;
                        }
                        iRequestIdServiceLJ.LIZJ(i3, strRelease, str3);
                    } else {
                        Lazy lazy = IAwemeListProviderExtensionKt.LIZ;
                        IAwemeService iAwemeService = (IAwemeService) IAwemeListProviderExtensionKt.LIZ.getValue();
                        if (iAwemeService != null && (awemeLLIIIZ = iAwemeService.LLIIIZ(aweme)) != null) {
                            IRequestIdService iRequestIdServiceLJ2 = RequestIdService.LJ();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(awemeLLIIIZ.getAid());
                            sb2.append("10");
                            String strRelease2 = StringBuilderCache.release(sb2);
                            BaseResponse.ServerTimeExtra serverTimeExtra3 = r14.extra;
                            if (serverTimeExtra3 != null) {
                                str2 = serverTimeExtra3.logid;
                            } else {
                                str2 = null;
                            }
                            iRequestIdServiceLJ2.LIZJ(i3, strRelease2, str2);
                            r14.getAwemes().set(i3, awemeLLIIIZ);
                        }
                    }
                    i3 = i4;
                }
                if (this.mListQueryType != 1) {
                    Iterator<Aweme> it2 = r14.getAwemes().iterator();
                    while (it2.hasNext()) {
                        Aweme next = it2.next();
                        if (!isDataEmpty() && ((PoiAwemeFeedResponse) this.mData).getAwemes().indexOf(next) >= 0) {
                            it2.remove();
                        }
                    }
                }
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                List<Aweme> awemes = r14.getAwemes();
                int size = awemes.size() - 1;
                if (size >= 0) {
                    while (true) {
                        int i5 = size - 1;
                        if (CollectionsKt___CollectionsKt.contains(linkedHashSet2, awemes.get(size).getAid())) {
                            awemes.remove(size);
                        }
                        if (i5 < 0) {
                            break;
                        } else {
                            size = i5;
                        }
                    }
                }
                int i6 = this.mListQueryType;
                if (i6 != 1) {
                    if (i6 != 2) {
                        if (i6 == 4 || i6 == 5) {
                            ((PoiAwemeFeedResponse) this.mData).getAwemes().addAll(r14.getAwemes());
                            PoiAwemeFeedResponse poiAwemeFeedResponse6 = (PoiAwemeFeedResponse) this.mData;
                            poiAwemeFeedResponse6.setHasMore(poiAwemeFeedResponse6.getHasMore() & r14.getHasMore());
                        }
                    } else {
                        List<Aweme> items6 = getItems();
                        if (items6 != null) {
                            r14.getAwemes().addAll(items6);
                            ((PoiAwemeFeedResponse) this.mData).LJLIIL(r14.getAwemes());
                        }
                    }
                } else {
                    this.mData = r14;
                }
                if (((PoiAwemeFeedResponse) this.mData).getNextCursor() > 0) {
                    PoiAwemeFeedResponse poiAwemeFeedResponse7 = (PoiAwemeFeedResponse) this.mData;
                    poiAwemeFeedResponse7.setNextCursor(Math.max(poiAwemeFeedResponse7.getNextCursor(), r14.getNextCursor()));
                }
                int size2 = ((PoiAwemeFeedResponse) this.mData).getAwemes().size();
                for (int i7 = 0; i7 < size2; i7++) {
                    ((PoiAwemeFeedResponse) this.mData).getAwemes().get(i7).setAwemePosition(i7);
                }
            } else {
                int i8 = this.mListQueryType;
                if (i8 == 1) {
                    this.mData = r14;
                }
                T t2 = this.mData;
                if (t2 != 0 && i8 != 2) {
                    ((PoiAwemeFeedResponse) t2).setHasMore(0);
                }
            }
            if (this.mListQueryType == 1) {
                List<NearbyPoiLynxCardStruct> listLJJLJ = ((PoiAwemeFeedResponse) this.mData).LJJLJ();
                if (listLJJLJ != null) {
                    mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listLJJLJ);
                }
                this.h = mutableList;
            }
            List<NearbyPoiLynxCardStruct> list = this.h;
            if (list != null && !list.isEmpty()) {
                Iterator<NearbyPoiLynxCardStruct> it3 = list.iterator();
                while (it3.hasNext()) {
                    NearbyPoiLynxCardStruct next2 = it3.next();
                    int cardType = next2.getCardType();
                    long locationIndex = next2.getLocationIndex();
                    PoiLynxStruct lynxData = next2.getLynxData();
                    if (locationIndex <= ((PoiAwemeFeedResponse) this.mData).getAwemes().size() || (poiAwemeFeedResponse = (PoiAwemeFeedResponse) this.mData) == null || poiAwemeFeedResponse.getHasMore() != 1) {
                        Aweme aweme2 = new Aweme();
                        aweme2.setAid("");
                        aweme2.setAwemeType(105);
                        if (lynxData != null) {
                            lynxData.setCardType(cardType);
                        }
                        PoiBizStruct poiBizStruct = new PoiBizStruct();
                        poiBizStruct.setPoiLynxStruct(lynxData);
                        aweme2.setPoiBizStruct(poiBizStruct);
                        if (locationIndex <= ((PoiAwemeFeedResponse) this.mData).getAwemes().size()) {
                            ((PoiAwemeFeedResponse) this.mData).getAwemes().add((int) locationIndex, aweme2);
                        } else {
                            ((PoiAwemeFeedResponse) this.mData).getAwemes().add(aweme2);
                        }
                        it3.remove();
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [T, com.ss.android.ugc.aweme.poi.model.feed.PoiAwemeFeedResponse] */
    public final void LJIJJ(List<? extends Aweme> list, boolean z) {
        List<Aweme> arrayList;
        if (this.mData == 0) {
            this.mData = new PoiAwemeFeedResponse(null, new ArrayList(), 0, 0, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null);
        }
        PoiAwemeFeedResponse poiAwemeFeedResponse = (PoiAwemeFeedResponse) this.mData;
        if (list == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) list)) == null) {
            arrayList = new ArrayList<>();
        }
        poiAwemeFeedResponse.LJLIIL(arrayList);
        ((PoiAwemeFeedResponse) this.mData).setHasMore(z ? 1 : 0);
    }
}
