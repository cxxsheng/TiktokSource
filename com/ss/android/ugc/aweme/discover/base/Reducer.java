package com.ss.android.ugc.aweme.discover.base;

import X.AbstractCallableC888490Yma;
import X.AbstractCallableC888500Ymb;
import X.C0YOR;
import X.C1972707hK;
import X.C1975207hj;
import X.C2397141Ilx;
import X.C865110Xpy;
import X.C887790YlS;
import X.C898510Z6o;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.commercialize.search.service.SearchAdDataService;
import com.ss.android.ugc.aweme.commercialize.setting.SearchSoftAdNewEnableSettings;
import com.ss.android.ugc.aweme.commercialize.utils.SearchAdDataUtils;
import com.ss.android.ugc.aweme.discover.absettings.SearchSyncDataProcess;
import com.ss.android.ugc.aweme.discover.base.Reducer;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeedList;
import com.ss.android.ugc.aweme.discover.model.SearchUser;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.android.ugc.aweme.search.model.card.ISearchData;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class Reducer {
    public static final IAwemeService LIZ = AwemeService.LJIJI();
    public static final IRequestIdService LIZIZ = RequestIdService.LJ();

    public static boolean LIZJ(SearchMixFeed searchMixFeed) {
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ;
        Aweme aweme2 = searchMixFeed.getAweme();
        if (aweme2 != null && aweme2.isAd() && (aweme = searchMixFeed.getAweme()) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getAdStyleType() == 10) {
            return true;
        }
        return false;
    }

    public static boolean LIZLLL(SearchMixFeed searchMixFeed) {
        Aweme awemeLIZLLL;
        C0YOR adModuleInfo;
        Aweme awemeLIZLLL2;
        AwemeRawAd awemeRawAdLIZIZ;
        C0YOR adModuleInfo2 = searchMixFeed.getAdModuleInfo();
        if (adModuleInfo2 != null && (awemeLIZLLL = adModuleInfo2.LIZLLL()) != null && awemeLIZLLL.isAd() && (adModuleInfo = searchMixFeed.getAdModuleInfo()) != null && (awemeLIZLLL2 = adModuleInfo.LIZLLL()) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLIZLLL2)) != null && awemeRawAdLIZIZ.getAdStyleType() == 8) {
            return true;
        }
        return false;
    }

    public static void LIZIZ(List list) {
        int iIntValue;
        Object data;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                FeedStructModel feedStructModel = (FeedStructModel) it.next();
                Integer indexInFlatList = feedStructModel.getIndexInFlatList();
                if (indexInFlatList != null) {
                    iIntValue = indexInFlatList.intValue();
                } else {
                    iIntValue = 0;
                }
                BusinessDataItem businessDataItem = feedStructModel.getBusinessDataItem();
                if (businessDataItem != null) {
                    data = businessDataItem.getData();
                } else {
                    data = null;
                }
                if (data instanceof SearchMixFeed) {
                    SearchMixFeed searchMixFeed = (SearchMixFeed) data;
                    searchMixFeed.rank = iIntValue;
                    int feedType = searchMixFeed.getFeedType();
                    if (feedType != 4) {
                        if (feedType == 65280 && searchMixFeed.getAweme() != null) {
                            Aweme aweme = searchMixFeed.getAweme();
                            Intrinsics.checkNotNull(aweme);
                            aweme.setAwemePosition(iIntValue);
                        }
                    } else {
                        List<SearchUser> users = searchMixFeed.getUsers();
                        if (users != null) {
                            Iterator<T> it2 = users.iterator();
                            while (it2.hasNext()) {
                                ((SearchUser) it2.next()).rank = iIntValue;
                            }
                        }
                    }
                } else if (data instanceof DynamicCardData) {
                    ((DynamicCardData) data).setRank(iIntValue);
                }
            }
        }
    }

    public static List LJ(SearchMixFeed searchMixFeed, String str, int i) {
        Aweme forwardItem;
        Aweme aweme = searchMixFeed.getAweme();
        if (LIZLLL(searchMixFeed)) {
            C0YOR adModuleInfo = searchMixFeed.getAdModuleInfo();
            if (adModuleInfo != null) {
                aweme = adModuleInfo.LIZLLL();
            } else {
                aweme = null;
            }
        }
        ArrayList arrayList = new ArrayList();
        if (C2397141Ilx.LIZIZ.LJJJJLI(aweme) || LIZJ(searchMixFeed) || LIZLLL(searchMixFeed)) {
            arrayList.add(aweme);
            IRequestIdService iRequestIdService = LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            Intrinsics.checkNotNull(aweme);
            sb.append(aweme.getAid());
            sb.append('9');
            iRequestIdService.LIZJ(i, StringBuilderCache.release(sb), str);
            searchMixFeed.setAweme(aweme);
            aweme.setRequestId(str);
            if (aweme.getAwemeType() == 13 && (forwardItem = aweme.getForwardItem()) != null) {
                forwardItem.setRepostFromGroupId(aweme.getAid());
                forwardItem.setRepostFromUserId(aweme.getAuthorUid());
                arrayList.add(forwardItem);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(forwardItem.getAid());
                sb2.append('1');
                iRequestIdService.LIZJ(i, StringBuilderCache.release(sb2), str);
                forwardItem.setRequestId(str);
            }
        }
        return arrayList;
    }

    public static void LIZ(C898510Z6o data, String searchSource, int i, ItemMobParam itemMobParam) {
        int size;
        Object data2;
        C887790YlS searchCardInfo;
        C865110Xpy c865110XpyLJIILJJIL;
        Aweme awemeLIZ;
        Aweme awemeLIZLLL;
        ISearchData iSearchData;
        BusinessDataItem businessDataItem;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(searchSource, "searchSource");
        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
        CopyOnWriteArrayList<BusinessDataItem> businessData = data.getBusinessData();
        if (businessData != null) {
            size = businessData.size();
        } else {
            size = 0;
        }
        final ArrayList arrayList = new ArrayList();
        final ArrayList arrayList2 = new ArrayList();
        C1972707hK.LIZ.LIZIZ(data.a);
        for (final int i2 = 0; i2 < size; i2++) {
            CopyOnWriteArrayList<BusinessDataItem> businessData2 = data.getBusinessData();
            String strLIZ = null;
            if (businessData2 != null && (businessDataItem = businessData2.get(i2)) != null) {
                data2 = businessDataItem.getData();
            } else {
                data2 = null;
            }
            if ((data2 instanceof ISearchData) && (iSearchData = (ISearchData) data2) != null) {
                iSearchData.setLogPbBean(data.getLogPb());
            }
            if (data2 instanceof SearchMixFeed) {
                SearchMixFeed searchMixFeed = (SearchMixFeed) data2;
                int feedType = searchMixFeed.getFeedType();
                if (feedType != 70) {
                    if (feedType != 998) {
                        if (feedType != 65280) {
                            if (feedType == 65469 && LIZLLL(searchMixFeed)) {
                                C0YOR adModuleInfo = searchMixFeed.getAdModuleInfo();
                                if (adModuleInfo != null && (awemeLIZLLL = adModuleInfo.LIZLLL()) != null) {
                                    awemeLIZLLL.setRequestId(data.a);
                                }
                                arrayList2.addAll(LJ(searchMixFeed, data.a, i2));
                            }
                        } else {
                            arrayList2.addAll(LJ(searchMixFeed, data.a, i2));
                            String str = data.a;
                            if (str == null) {
                                str = "";
                            }
                            if (!C1975207hj.LIZ(searchMixFeed.getAweme())) {
                                searchMixFeed.setSearchSource(searchSource);
                                searchMixFeed.setAdInfoList(null);
                                itemMobParam.LJJIJIIJI = null;
                                itemMobParam.LJJIJIIJIL = searchSource;
                                itemMobParam.LJIIL = str;
                                itemMobParam.LJIIZILJ = i + i2;
                                Aweme aweme = searchMixFeed.getAweme();
                                if (aweme != null) {
                                    strLIZ = aweme.getAid();
                                }
                                SearchAdDataService.LJI().LJ(strLIZ, SearchAdDataUtils.getAdExtraData(itemMobParam, strLIZ));
                            }
                        }
                    } else {
                        C887790YlS searchCardInfo2 = searchMixFeed.getSearchCardInfo();
                        if (searchCardInfo2 != null) {
                            strLIZ = searchCardInfo2.LIZ();
                        }
                        if (Intrinsics.areEqual(strLIZ, "video_deepqa") && (searchCardInfo = searchMixFeed.getSearchCardInfo()) != null && (c865110XpyLJIILJJIL = searchCardInfo.LJIILJJIL()) != null && (awemeLIZ = c865110XpyLJIILJJIL.LIZ()) != null) {
                            arrayList2.add(awemeLIZ);
                        }
                    }
                } else {
                    Aweme aweme2 = searchMixFeed.getAweme();
                    if (aweme2 != null) {
                        aweme2.setRequestId(data.a);
                    }
                }
            } else if (data2 instanceof DynamicCardData) {
                final DynamicCardData mixFeed = (DynamicCardData) data2;
                Intrinsics.checkNotNullParameter(mixFeed, "mixFeed");
                final ALambdaS885S0100000_1 aLambdaS885S0100000_1 = new ALambdaS885S0100000_1(arrayList2, (List<Long>) 97);
                AbstractCallableC888490Yma abstractCallableC888490Yma = new AbstractCallableC888490Yma(aLambdaS885S0100000_1, i2) { // from class: X.0YmX
                    public final /* synthetic */ Function1<List<Aweme>, Unit> c;
                    public final /* synthetic */ int d;

                    @Override // java.util.concurrent.Callable
                    public final Unit call() {
                        List<Aweme> awemeList;
                        String imprId;
                        String imprId2;
                        C0YOK c0yok = new C0YOK();
                        DynamicCardData dynamicCardData = this.b;
                        Intrinsics.checkNotNullParameter(dynamicCardData, "dynamicCardData");
                        if (c0yok.LIZJ != dynamicCardData.getAdStyleType()) {
                            Iterator it = ((ArrayList) c0yok.LIZ).iterator();
                            while (it.hasNext()) {
                                C0YOF c0yof = (C0YOF) it.next();
                                SearchMixFeed searchMixFeed2 = new SearchMixFeed();
                                searchMixFeed2.setDynamicPatch(dynamicCardData.getDynamicPatch());
                                c0yof.LIZIZ(searchMixFeed2, c0yok.LIZIZ);
                            }
                        }
                        dynamicCardData.getAdStyleType();
                        SearchDynamicPatch dynamicPatch = this.a.getDynamicPatch();
                        if (dynamicPatch != null && (awemeList = dynamicPatch.getAwemeList()) != null) {
                            SearchDynamicPatch dynamicPatch2 = this.a.getDynamicPatch();
                            if (dynamicPatch2 != null) {
                                dynamicPatch2.getAwemeListRaw();
                            }
                            int i3 = this.d;
                            for (Aweme aweme3 : awemeList) {
                                IRequestIdService iRequestIdService = Reducer.LIZIZ;
                                StringBuilder sb = StringBuilderCache.get();
                                Intrinsics.checkNotNull(aweme3);
                                sb.append(aweme3.getAid());
                                sb.append('9');
                                String strRelease = StringBuilderCache.release(sb);
                                LogPbBean logPbBean = this.a.getLogPbBean();
                                String imprId3 = null;
                                if (logPbBean != null) {
                                    imprId = logPbBean.getImprId();
                                } else {
                                    imprId = null;
                                }
                                iRequestIdService.LIZJ(i3, strRelease, imprId);
                                if (C2397141Ilx.LIZIZ.LJJJJLI(aweme3)) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(aweme3.getAid());
                                    sb2.append('9');
                                    String strRelease2 = StringBuilderCache.release(sb2);
                                    LogPbBean logPbBean2 = this.a.getLogPbBean();
                                    if (logPbBean2 != null) {
                                        imprId2 = logPbBean2.getImprId();
                                    } else {
                                        imprId2 = null;
                                    }
                                    iRequestIdService.LIZJ(i3, strRelease2, imprId2);
                                    LogPbBean logPbBean3 = this.a.getLogPbBean();
                                    if (logPbBean3 != null) {
                                        imprId3 = logPbBean3.getImprId();
                                    }
                                    aweme3.setRequestId(imprId3);
                                }
                                if (SearchSoftAdNewEnableSettings.LIZ() && aweme3.isAd()) {
                                    AwemeService.LJIJI().updateAweme(aweme3, 2);
                                } else {
                                    AwemeService.LJIJI().LLIIIZ(aweme3);
                                }
                            }
                            this.c.invoke(awemeList);
                        }
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(this.b);
                        this.c = aLambdaS885S0100000_1;
                        this.d = i2;
                    }
                };
                if (((Boolean) SearchSyncDataProcess.LIZ.getValue()).booleanValue()) {
                    Task.call(abstractCallableC888490Yma, Task.BACKGROUND_EXECUTOR);
                } else {
                    abstractCallableC888490Yma.call();
                }
            }
        }
        ThreadPoolHelper.getSerialExecutor().submit(new Runnable() { // from class: X.0YmZ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Iterator<Aweme> it = arrayList.iterator();
                while (it.hasNext()) {
                    Reducer.LIZ.LLIIIZ(it.next());
                }
                Iterator<Aweme> it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    Reducer.LIZ.updateAweme(it2.next(), 2);
                }
            }
        });
    }

    public static void LJFF(final SearchMixFeed mixFeed, SearchMixFeedList itemData, final List list, final int i, List updateAwemeList) {
        Intrinsics.checkNotNullParameter(mixFeed, "mixFeed");
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        Intrinsics.checkNotNullParameter(updateAwemeList, "updateAwemeList");
        final ALambdaS885S0100000_1 aLambdaS885S0100000_1 = new ALambdaS885S0100000_1(updateAwemeList, (List<Long>) 96);
        AbstractCallableC888500Ymb abstractCallableC888500Ymb = new AbstractCallableC888500Ymb(aLambdaS885S0100000_1, i, list) { // from class: X.0YmY
            public final /* synthetic */ Function1<List<Aweme>, Unit> c;
            public final /* synthetic */ int d;
            public final /* synthetic */ List<SearchMixFeed> e;

            @Override // java.util.concurrent.Callable
            public final Unit call() {
                List<Aweme> awemeList;
                Aweme forwardItem;
                new C0YOK().LIZ(this.a);
                SearchDynamicPatch dynamicPatch = this.a.getDynamicPatch();
                if (dynamicPatch != null && (awemeList = dynamicPatch.getAwemeList()) != null) {
                    SearchDynamicPatch dynamicPatch2 = this.a.getDynamicPatch();
                    if (dynamicPatch2 != null) {
                        dynamicPatch2.getAwemeListRaw();
                    }
                    SearchMixFeed searchMixFeed = this.b;
                    int i2 = this.d;
                    List<SearchMixFeed> list2 = this.e;
                    for (Aweme aweme : awemeList) {
                        if (C2397141Ilx.LIZIZ.LJJJJLI(aweme) || Reducer.LIZJ(searchMixFeed) || Reducer.LIZLLL(searchMixFeed)) {
                            IRequestIdService iRequestIdService = Reducer.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            Intrinsics.checkNotNull(aweme);
                            sb.append(aweme.getAid());
                            sb.append('9');
                            iRequestIdService.LIZJ(i2, StringBuilderCache.release(sb), this.a.getRequestId());
                            this.a.setAweme(aweme);
                            if (list2 != null) {
                                list2.set(i2, this.a);
                            }
                            aweme.setRequestId(this.a.getRequestId());
                            if (aweme.getAwemeType() == 13 && (forwardItem = aweme.getForwardItem()) != null) {
                                forwardItem.setRepostFromGroupId(aweme.getAid());
                                forwardItem.setRepostFromUserId(aweme.getAuthorUid());
                                awemeList.add(forwardItem);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(forwardItem.getAid());
                                sb2.append('1');
                                iRequestIdService.LIZJ(i2, StringBuilderCache.release(sb2), this.a.getRequestId());
                                forwardItem.setRequestId(this.a.getRequestId());
                            }
                        }
                        AwemeService.LJIJI().LLIIIZ(aweme);
                    }
                    this.c.invoke(awemeList);
                }
                return Unit.INSTANCE;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(this.b);
                this.c = aLambdaS885S0100000_1;
                this.d = i;
                this.e = list;
            }
        };
        if (((Boolean) SearchSyncDataProcess.LIZ.getValue()).booleanValue()) {
            Task.call(abstractCallableC888500Ymb, Task.BACKGROUND_EXECUTOR);
        } else {
            abstractCallableC888500Ymb.call();
        }
    }
}
