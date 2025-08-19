package com.ss.android.ugc.aweme.discover.ui.live;

import X.AbstractC897200Z1n;
import X.AbstractCallableC897150Z1i;
import X.C0LMX;
import X.C0Z2L;
import X.C1008460cEz;
import X.C1184950gpe;
import X.C1184960gpf;
import X.C861680XkR;
import X.C875860YHl;
import X.C895930Yya;
import android.os.Message;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.commercialize.utils.SearchAdDataUtils;
import com.ss.android.ugc.aweme.discover.api.SearchApi;
import com.ss.android.ugc.aweme.discover.model.SearchApiResult;
import com.ss.android.ugc.aweme.discover.model.SearchLiveList;
import com.ss.android.ugc.aweme.discover.model.SearchLiveStruct;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.search.SearchMergedLogData;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;

/* loaded from: classes15.dex */
public class SearchLiveModel extends AbstractC897200Z1n<SearchLiveStruct, SearchLiveList> implements C0LMX {
    public String a;
    public final boolean b;
    public boolean c;

    @Override // X.AbstractC897200Z1n
    public final int LJJJJJ() {
        return 9;
    }

    @Override // X.AbstractC897200Z1n, X.C0G80
    public final boolean checkParams(Object... objArr) {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC897200Z1n, X.AbstractC1023460cdB
    public List<SearchLiveStruct> getItems() {
        T t2 = this.mData;
        if (t2 == 0) {
            return null;
        }
        return ((SearchLiveList) t2).LJJLL();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public boolean isHasMore() {
        T t2 = this.mData;
        if (t2 != 0 && ((SearchLiveList) t2).hasMore()) {
            return true;
        }
        return false;
    }

    public SearchLiveModel() {
        this.b = ABManager.getInstance().getBooleanValue(true, "search_live_recommend", 31744, false);
        this.c = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public List<Aweme> getAwemeList() {
        AwemeRawAd awemeRawAdLIZIZ;
        if (getItems() != null) {
            ArrayList arrayList = new ArrayList();
            for (SearchLiveStruct searchLiveStruct : ((SearchLiveList) this.mData).LJJLL()) {
                if (searchLiveStruct != null) {
                    if (searchLiveStruct.getLiveAweme() != null) {
                        Aweme liveAweme = searchLiveStruct.getLiveAweme();
                        if (liveAweme.isAd() && C861680XkR.LIZ() && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(liveAweme)) != null && awemeRawAdLIZIZ.getLogExtra() != null && awemeRawAdLIZIZ.getCreativeIdStr() != null) {
                            SearchMergedLogData searchMergedLogData = new SearchMergedLogData();
                            searchMergedLogData.LJ("pipeline_version", ProfileManager.VERSION);
                            searchMergedLogData.LJ("search_result_id", awemeRawAdLIZIZ.getCreativeIdStr());
                            searchMergedLogData.LJ("value", awemeRawAdLIZIZ.getCreativeIdStr());
                            searchMergedLogData.LJ("is_ad", "true");
                            searchMergedLogData.LJ("search_enter_from_merge", "search_result_live");
                            liveAweme.setSearchLogData(searchMergedLogData);
                        }
                        arrayList.add(liveAweme);
                    } else if (searchLiveStruct.getReplayAweme() != null) {
                        arrayList.add(searchLiveStruct.getReplayAweme());
                    }
                }
            }
            return arrayList;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0G80, com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        T t2;
        if ((message.obj instanceof Exception) && this.mListQueryType == 4 && (t2 = this.mData) != 0 && ((SearchLiveList) t2).a && ((SearchLiveList) t2).getCursor() == 0) {
            LJJLL(true);
            message.obj = new FirstPageRecommendLiveLoadException((Throwable) message.obj);
        }
        super.handleMsg(message);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public void loadMoreList(Object... objArr) throws JSONException {
        long cursor;
        this.c = false;
        String strLJJII = LJJII(objArr);
        if (isDataEmpty()) {
            cursor = 0;
        } else {
            cursor = ((SearchLiveList) this.mData).getCursor();
        }
        LJJZZIII(cursor, strLJJII, LJJJIL(), LJJJJ());
        C1184950gpe.LIZJ(9, LJJJJI(), LJJII(objArr), isDataEmpty(), false);
        C0Z2L.LJ();
    }

    @Override // X.AbstractC1023460cdB
    public void refreshList(Object... objArr) throws JSONException {
        this.c = true;
        LJJZZIII(0L, LJJII(objArr), LJJJIL(), "");
        C1184950gpe.LIZJ(9, LJJJJI(), LJJII(objArr), true, false);
        C0Z2L.LJFF();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJLL(boolean z) {
        List<SearchLiveStruct> listLJJLL;
        T t2 = this.mData;
        if (t2 != 0 && ((SearchLiveList) t2).a && ((SearchLiveList) t2).getCursor() == 0 && (listLJJLL = ((SearchLiveList) this.mData).LJJLL()) != null) {
            Iterator<SearchLiveStruct> it = listLJJLL.iterator();
            while (it.hasNext()) {
                SearchLiveStruct next = it.next();
                if (!z) {
                    if (next.getType() != 1) {
                        it.remove();
                    }
                } else if (next.getType() != 1 && next.getType() != 4) {
                    it.remove();
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC897200Z1n, X.C0G80
    /* renamed from: LJJZZI, reason: merged with bridge method [inline-methods] */
    public void handleData(SearchLiveList searchLiveList) throws JSONException {
        List<SearchLiveStruct> listLJJLL;
        List<SearchLiveStruct> listLJJLL2;
        super.handleData(searchLiveList);
        int i = this.mListQueryType;
        boolean z = true;
        if (i != 1) {
            if (i == 4) {
                if (this.mData == 0) {
                    return;
                }
                if (searchLiveList != 0 && !CollectionUtils.isEmpty(searchLiveList.LJJLL())) {
                    z = false;
                }
                this.mIsNewDataEmpty = z;
                if (z) {
                    LJJLL(false);
                    ((SearchLiveList) this.mData).setHasMore(false);
                    C895930Yya.LIZ();
                } else {
                    C895930Yya.LIZIZ();
                    LJJZ(searchLiveList, (SearchLiveList) this.mData, LJJJ());
                    C875860YHl.LJFF(searchLiveList);
                }
            }
        } else {
            C0Z2L.LIZLLL();
            this.mData = searchLiveList;
            if (searchLiveList != 0 && !CollectionUtils.isEmpty(searchLiveList.LJJLL())) {
                C895930Yya.LIZIZ();
            } else {
                C895930Yya.LIZ();
            }
            SearchLiveList searchLiveList2 = (SearchLiveList) this.mData;
            if (this.b && (searchLiveList2 == null || ((searchLiveList2.getSearchNilInfo() == null || !searchLiveList2.getSearchNilInfo().isHitDirtWords()) && ((listLJJLL = searchLiveList2.LJJLL()) == null || listLJJLL.isEmpty() || listLJJLL.size() <= 4)))) {
                SearchLiveList searchLiveList3 = (SearchLiveList) this.mData;
                searchLiveList3.a = true;
                searchLiveList3.setCursor(0L);
                ((SearchLiveList) this.mData).setHasMore(true);
            }
            T t2 = this.mData;
            if (t2 != 0 && ((SearchLiveList) t2).LJJLL() != null) {
                Iterator<SearchLiveStruct> it = ((SearchLiveList) this.mData).LJJLL().iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    SearchLiveStruct next = it.next();
                    if (next != null) {
                        if (!next.isSearchLiveCrad()) {
                            it.remove();
                        } else {
                            if (next.getLiveAweme() != null) {
                                next.getLiveAweme().setRequestId(LJJJ());
                                next.setLogPbBean(((SearchApiResult) this.mData).getLogPb());
                            }
                            if (next.getReplayAweme() != null) {
                                next.getReplayAweme().setRequestId(LJJJ());
                                next.setLogPbBean(((SearchApiResult) this.mData).getLogPb());
                            }
                            if (next.getSearchLiveUserStruct() != null) {
                                next.setLogPbBean(((SearchApiResult) this.mData).getLogPb());
                            }
                            next.rank = i2;
                        }
                    }
                    i2++;
                }
            }
            T t3 = this.mData;
            if (t3 != 0) {
                SearchLiveList searchLiveList4 = (SearchLiveList) t3;
                if (searchLiveList4.a) {
                    List<SearchLiveStruct> listLJJLL3 = searchLiveList4.LJJLL();
                    if (listLJJLL3 != null && !listLJJLL3.isEmpty()) {
                        if (listLJJLL3.size() <= 4) {
                            int i3 = listLJJLL3.get(listLJJLL3.size() - 1).rank;
                            SearchLiveStruct searchLiveStruct = new SearchLiveStruct();
                            searchLiveStruct.setType(4);
                            searchLiveStruct.rank = i3;
                            listLJJLL3.add(searchLiveStruct);
                        }
                    } else {
                        ArrayList arrayList = new ArrayList();
                        SearchLiveStruct searchLiveStruct2 = new SearchLiveStruct();
                        searchLiveStruct2.setType(3);
                        arrayList.add(searchLiveStruct2);
                        ((SearchLiveList) this.mData).LJJZ(arrayList);
                    }
                }
            }
            C875860YHl.LJFF((SearchLiveList) this.mData);
        }
        if (searchLiveList != 0 && (listLJJLL2 = searchLiveList.LJJLL()) != null) {
            SearchAdDataUtils.handleLiveTabReceived(listLJJLL2);
            C1184960gpf c1184960gpfLIZIZ = C1184950gpe.LIZIZ(LJJJJI());
            c1184960gpfLIZIZ.LIZJ(listLJJLL2.size());
            c1184960gpfLIZIZ.LIZ();
        }
        if (getItems() != null) {
            new ArrayList();
            for (SearchLiveStruct searchLiveStruct3 : ((SearchLiveList) this.mData).LJJLL()) {
                if (searchLiveStruct3 != null && searchLiveStruct3.getLiveAweme() != null) {
                    AwemeService.LJIJI().LLIIIZ(searchLiveStruct3.getLiveAweme());
                }
            }
        }
    }

    public class FirstPageRecommendLiveLoadException extends RuntimeException {
        public FirstPageRecommendLiveLoadException(Throwable th) {
            super(th);
        }
    }

    public static void LJJZ(SearchLiveList searchLiveList, SearchLiveList searchLiveList2, String str) {
        SearchLiveStruct searchLiveStruct;
        ArrayList arrayList = new ArrayList();
        if (searchLiveList != null) {
            if (searchLiveList.LJJLL() != null) {
                List<SearchLiveStruct> listLJJLL = searchLiveList2.LJJLL();
                int i = 0;
                if (listLJJLL != null && ((!searchLiveList2.a || searchLiveList2.getCursor() != 0) && (searchLiveStruct = listLJJLL.get(listLJJLL.size() - 1)) != null && searchLiveStruct.getType() == 1)) {
                    i = searchLiveStruct.rank + 1;
                }
                for (SearchLiveStruct searchLiveStruct2 : searchLiveList.LJJLL()) {
                    if (searchLiveStruct2 != null) {
                        if (searchLiveStruct2.isSearchLiveCrad()) {
                            if (searchLiveStruct2.getLiveAweme() != null) {
                                searchLiveStruct2.getLiveAweme().setRequestId(str);
                            }
                            if (searchLiveStruct2.getReplayAweme() != null) {
                                searchLiveStruct2.getReplayAweme().setRequestId(str);
                            }
                            searchLiveStruct2.setLogPbBean(searchLiveList.getLogPb());
                            searchLiveStruct2.rank = i;
                        }
                    }
                    arrayList.add(searchLiveStruct2);
                    i++;
                }
            }
            if (searchLiveList2.a && searchLiveList2.getCursor() == 0) {
                SearchLiveStruct searchLiveStruct3 = new SearchLiveStruct();
                searchLiveStruct3.setType(2);
                searchLiveList2.LJJLL().add(searchLiveStruct3);
            }
        }
        searchLiveList2.LJJLL().addAll(arrayList);
        searchLiveList2.setHasMore(searchLiveList.hasMore());
        searchLiveList2.setCursor(searchLiveList.getCursor());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJZZIII(final long j, final String str, final String str2, final String str3) {
        T t2;
        if (!this.c && (t2 = this.mData) != 0 && ((SearchLiveList) t2).a) {
            if (this.a == null) {
                this.a = (String) LiveOuterService.LLLLLLIL().getLive().getLiveSettingValue("search_live_feed_url", "");
            }
            if (this.a != null) {
                AbstractCallableC897150Z1i abstractCallableC897150Z1i = new AbstractCallableC897150Z1i() { // from class: X.0YyV
                    @Override // X.AbstractCallableC897150Z1i
                    public final Object LIZJ() {
                        String str4;
                        SearchApi.RealApi realApiLIZIZ = SearchApi.LIZIZ();
                        String str5 = this.d.a;
                        long j2 = j;
                        if (j2 == 0) {
                            str4 = "live_search_refresh";
                        } else {
                            str4 = "live_search_loadmore";
                        }
                        return realApiLIZIZ.searchRecommendLiveList(str5, j2, str4).get().LIZ();
                    }
                };
                abstractCallableC897150Z1i.b = LJJJJI();
                C1008460cEz.LIZIZ().LIZ(this.mHandler, abstractCallableC897150Z1i, 0);
                return;
            }
            return;
        }
        AbstractCallableC897150Z1i abstractCallableC897150Z1i2 = new AbstractCallableC897150Z1i() { // from class: X.0Yyf
            public final /* synthetic */ int f = 20;

            /* JADX WARN: Removed duplicated region for block: B:13:0x0047  */
            /* JADX WARN: Removed duplicated region for block: B:16:0x0080  */
            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            /* JADX WARN: Removed duplicated region for block: B:25:0x00a3  */
            @Override // X.AbstractCallableC897150Z1i
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object LIZJ() {
                /*
                    r10 = this;
                    X.0ZDW r2 = X.C888640Ymp.LIZIZ()
                    r9 = 0
                    if (r2 == 0) goto L9c
                    java.lang.String r8 = r2.f
                    java.lang.String r7 = r2.d
                    java.lang.String r6 = r2.e
                    long r0 = r3
                    r4 = 0
                    int r3 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
                    if (r3 != 0) goto L99
                    java.lang.String r5 = r2.g
                    com.ss.android.ugc.aweme.discover.ui.live.SearchLiveModel r0 = r10.h
                    java.lang.String r1 = r0.LJJJJIZL()
                    java.lang.String r0 = "switch_tab"
                    boolean r0 = android.text.TextUtils.equals(r0, r1)
                    if (r0 == 0) goto L96
                    java.lang.String r0 = r2.a
                    boolean r0 = android.text.TextUtils.isEmpty(r0)
                    if (r0 != 0) goto L96
                    java.lang.String r4 = r2.a
                    java.lang.String r3 = r2.c
                L31:
                    com.ss.android.ugc.aweme.discover.model.request.SearchLiveListRequest r2 = new com.ss.android.ugc.aweme.discover.model.request.SearchLiveListRequest
                    java.lang.String r0 = r5
                    r2.<init>(r0)
                    java.lang.String r1 = r6
                    java.lang.String r0 = "enterFrom"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                    java.lang.String r0 = "search_order_center_ecom_live_channel"
                    boolean r0 = android.text.TextUtils.equals(r0, r1)
                    if (r0 == 0) goto L49
                    java.lang.String r9 = "ecom_live_mingle"
                L49:
                    r2.LJJIIZ(r9)
                    long r0 = r3
                    r2.LJJIL(r0)
                    int r0 = r10.f
                    r2.LJIILL(r0)
                    com.ss.android.ugc.aweme.discover.ui.live.SearchLiveModel r0 = r10.h
                    java.lang.String r0 = r0.LJJJJIZL()
                    r2.LJJIJIIJI(r0)
                    java.lang.String r0 = r6
                    r2.LJIJ(r0)
                    java.lang.String r0 = r7
                    r2.LJJIIZI(r0)
                    java.lang.String r0 = ""
                    r2.LJJIZ(r0)
                    r2.LJJIIJ(r3)
                    r2.LJJIJIIJIL(r4)
                    r2.LJJIII(r5)
                    r2.LJIJJLI(r8)
                    boolean r0 = android.text.TextUtils.isEmpty(r6)
                    if (r0 != 0) goto L86
                    r2.LJJ(r7)
                    r2.LJIL(r6)
                L86:
                    com.ss.android.ugc.aweme.discover.ui.live.SearchLiveModel r0 = r10.h
                    java.lang.Object r0 = r0.LJJJJL(r2)
                    com.ss.android.ugc.aweme.discover.model.SearchLiveList r0 = (com.ss.android.ugc.aweme.discover.model.SearchLiveList) r0
                    if (r0 != 0) goto La3
                    com.ss.android.ugc.aweme.discover.model.SearchLiveList r0 = new com.ss.android.ugc.aweme.discover.model.SearchLiveList
                    r0.<init>()
                    return r0
                L96:
                    r3 = r9
                    r4 = r9
                    goto L31
                L99:
                    r3 = r9
                    r5 = r9
                    goto La1
                L9c:
                    r3 = r9
                    r8 = r9
                    r7 = r9
                    r6 = r9
                    r5 = r9
                La1:
                    r4 = r9
                    goto L31
                La3:
                    r0.LJJLJLI()
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C895980Yyf.LIZJ():java.lang.Object");
            }
        };
        LJJJJZI(abstractCallableC897150Z1i2);
        abstractCallableC897150Z1i2.b = LJJJJI();
        C1008460cEz.LIZIZ().LIZ(this.mHandler, abstractCallableC897150Z1i2, 0);
    }
}
