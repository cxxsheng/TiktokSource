package com.ss.android.ugc.aweme.feedliveshare.screen.model;

import X.C0G64;
import X.C0G6V;
import X.C410390FwI;
import X.C414110G5m;
import X.C414120G5n;
import X.C414230G5y;
import X.C928380a9p;
import X.InterfaceC410620Fwf;
import Y.AConsumerS97S0100000_9;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Extra;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feedliveshare.api.IFeedLiveShareApi;
import com.ss.android.ugc.aweme.feedliveshare.api.model.AwemeListPanelParams;
import com.ss.android.ugc.aweme.feedliveshare.api.model.FeedShareAwemeSimpleInfo;
import com.ss.android.ugc.aweme.feedliveshare.screen.api.IFeedLiveShareProfileApi;
import com.ss.android.ugc.aweme.feedliveshare.screen.bean.LiveRequestScene;
import com.ss.android.ugc.aweme.feedliveshare.screen.data.ActivityFeedItemList;
import com.ss.android.ugc.aweme.feedliveshare.screen.data.TogetherFeedEvent;
import com.ss.android.ugc.aweme.feedliveshare.screen.fragment.FlsFragmentTab;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS232S0300000_9;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class FlsAwemeModel extends C0G64<Aweme, FeedItemList> {
    public final FlsFragmentTab d;
    public final AwemeListPanelParams e;
    public int f;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class FlsAwemeModelRequestType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ FlsAwemeModelRequestType[] $VALUES;
        public static final FlsAwemeModelRequestType LOAD_MORE;
        public static final FlsAwemeModelRequestType REFRESH;
        public final int value;

        public static EnumEntries<FlsAwemeModelRequestType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static FlsAwemeModelRequestType[] values() {
            return (FlsAwemeModelRequestType[]) $VALUES.clone();
        }

        static {
            FlsAwemeModelRequestType flsAwemeModelRequestType = new FlsAwemeModelRequestType("REFRESH", 0, 1);
            REFRESH = flsAwemeModelRequestType;
            FlsAwemeModelRequestType flsAwemeModelRequestType2 = new FlsAwemeModelRequestType("LOAD_MORE", 1, 2);
            LOAD_MORE = flsAwemeModelRequestType2;
            FlsAwemeModelRequestType[] flsAwemeModelRequestTypeArr = {flsAwemeModelRequestType, flsAwemeModelRequestType2};
            $VALUES = flsAwemeModelRequestTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(flsAwemeModelRequestTypeArr);
        }

        public static FlsAwemeModelRequestType valueOf(String str) {
            return (FlsAwemeModelRequestType) Enum.valueOf(FlsAwemeModelRequestType.class, str);
        }

        public FlsAwemeModelRequestType(String str, int i, int i2) {
            this.value = i2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        List<Aweme> items;
        FeedItemList feedItemList = (FeedItemList) this.mData;
        if (feedItemList == null || (items = feedItemList.getItems()) == null) {
            return new ArrayList();
        }
        return items;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        FeedItemList feedItemList;
        if (this.d == FlsFragmentTab.Live || ((feedItemList = (FeedItemList) this.mData) != null && feedItemList.getHasMore() == 1)) {
            return true;
        }
        return false;
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length == 1 || params.length == 2) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LJIJJ(FlsAwemeModelRequestType.LOAD_MORE.getValue());
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LJIJJ(FlsAwemeModelRequestType.REFRESH.getValue());
    }

    @Override // X.AbstractC1023460cdB, X.C0G80
    public final boolean sendRequest(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!checkParams(params)) {
            return false;
        }
        this.mIsLoading = true;
        Object obj = params[0];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
        this.mListQueryType = ((Integer) obj).intValue();
        try {
            Object obj2 = params[1];
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
            this.f = ((Integer) obj2).intValue();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fee4.scr1.mo.fls", "senre", "java/lang/Exception", ProfileManager.VERSION);
        }
        int i = this.mListQueryType;
        if (i != 1) {
            if (i == 4) {
                loadMoreList(params);
            }
            return true;
        }
        refreshList(params);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIJJ(final int i) {
        long maxCursor;
        Single<FeedItemList> publishAwemeList;
        FeedItemList feedItemList;
        FeedItemList feedItemList2;
        String uid = this.e.LIZ.getUid();
        long minCursor = 0;
        if (this.mListQueryType != 1 && (feedItemList2 = (FeedItemList) this.mData) != null) {
            maxCursor = feedItemList2.getMaxCursor();
        } else {
            maxCursor = 0;
        }
        if (this.mListQueryType != 1 && (feedItemList = (FeedItemList) this.mData) != null) {
            minCursor = feedItemList.getMinCursor();
        }
        int i2 = C0G6V.LIZ[this.d.ordinal()];
        String str = "";
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (uid != null) {
                        str = uid;
                    }
                    C410390FwI c410390FwI = new C410390FwI(str, maxCursor, minCursor, this.e.LIZJ);
                    IFeedLiveShareProfileApi iFeedLiveShareProfileApi = C414110G5m.LIZ;
                    publishAwemeList = C414110G5m.LIZ.getFavoriteAwemeList(c410390FwI.LIZ, c410390FwI.LIZIZ, c410390FwI.LIZLLL, c410390FwI.LJ, 1);
                } else {
                    final Long l = this.e.LIZJ;
                    final int i3 = this.f;
                    new Object(l, i, i3) { // from class: X.07yp
                        public final int LIZ;
                        public final int LIZIZ;
                        public final Long LIZJ;

                        public final boolean equals(Object obj) {
                            if (this == obj) {
                                return true;
                            }
                            if (!(obj instanceof C2081207yp)) {
                                return false;
                            }
                            C2081207yp c2081207yp = (C2081207yp) obj;
                            return this.LIZ == c2081207yp.LIZ && this.LIZIZ == c2081207yp.LIZIZ && Intrinsics.areEqual(this.LIZJ, c2081207yp.LIZJ);
                        }

                        public final int hashCode() {
                            int i4 = ((this.LIZ * 31) + this.LIZIZ) * 31;
                            Long l2 = this.LIZJ;
                            return i4 + (l2 == null ? 0 : l2.hashCode());
                        }

                        public final String toString() {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("FlsAwemeLiveListRequestParams(type=");
                            sb.append(this.LIZ);
                            sb.append(", scene=");
                            sb.append(this.LIZIZ);
                            sb.append(", targetRoomId=");
                            sb.append(this.LIZJ);
                            sb.append(')');
                            return StringBuilderCache.release(sb);
                        }

                        {
                            this.LIZ = i;
                            this.LIZIZ = i3;
                            this.LIZJ = l;
                        }
                    };
                    IFeedLiveShareProfileApi iFeedLiveShareProfileApi2 = C414110G5m.LIZ;
                    publishAwemeList = C414110G5m.LIZ.getLiveAwemeList(l, i3, i);
                }
            } else {
                if (uid != null) {
                    str = uid;
                }
                C410390FwI c410390FwI2 = new C410390FwI(str, maxCursor, minCursor, this.e.LIZJ);
                IFeedLiveShareProfileApi iFeedLiveShareProfileApi3 = C414110G5m.LIZ;
                publishAwemeList = C414110G5m.LIZ.getFavoriteAwemeList(c410390FwI2.LIZ, c410390FwI2.LIZIZ, c410390FwI2.LIZLLL, c410390FwI2.LJ, 1);
            }
        } else {
            if (uid != null) {
                str = uid;
            }
            C410390FwI c410390FwI3 = new C410390FwI(str, maxCursor, minCursor, this.e.LIZJ);
            IFeedLiveShareProfileApi iFeedLiveShareProfileApi4 = C414110G5m.LIZ;
            publishAwemeList = C414110G5m.LIZ.getPublishAwemeList(c410390FwI3.LIZ, c410390FwI3.LIZIZ, c410390FwI3.LIZLLL, c410390FwI3.LJ, 1);
        }
        this.a.add(publishAwemeList.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 185), 21), new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 186), 21)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0G80
    /* renamed from: LJIL, reason: merged with bridge method [inline-methods] */
    public final void handleData(FeedItemList feedItemList) {
        List<Aweme> items;
        boolean z;
        List<TogetherFeedEvent> event;
        long cursor;
        int hasMore;
        List<Aweme> items2;
        List<Aweme> listEmptyList;
        FeedItemList feedItemList2;
        long maxCursor;
        String strLIZIZ;
        FeedItemList feedItemList3;
        List<Aweme> items3;
        List<Aweme> items4 = null;
        if (feedItemList != 0) {
            items = feedItemList.getItems();
        } else {
            items = null;
        }
        C928380a9p.LIZ(items);
        int pitayaType = 0;
        if (feedItemList != 0 && (items3 = feedItemList.getItems()) != null && !items3.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        this.mIsNewDataEmpty = z;
        if (z) {
            int i = this.mListQueryType;
            if (i == 1) {
                this.mData = null;
                return;
            } else {
                if (i != 4 || (feedItemList3 = (FeedItemList) this.mData) == null) {
                    return;
                }
                feedItemList3.setHasMore(0);
                return;
            }
        }
        if (feedItemList != 0) {
            List<Aweme> items5 = feedItemList.getItems();
            Extra extra = feedItemList.getExtra();
            if (extra != null) {
                strLIZIZ = extra.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            feedItemList.setItems(C0G64.LJIILL(this, items5, strLIZIZ));
        }
        int i2 = this.mListQueryType;
        if (i2 != 1) {
            if (i2 != 4) {
                return;
            }
            FeedItemList feedItemList4 = (FeedItemList) this.mData;
            long maxCursor2 = 0;
            if (feedItemList != 0) {
                cursor = feedItemList.getCursor();
            } else {
                cursor = 0;
            }
            feedItemList4.setCursor(cursor);
            if (feedItemList != 0) {
                if (Long.valueOf(feedItemList.getMaxCursor()) != null) {
                    FeedItemList feedItemList5 = (FeedItemList) this.mData;
                    if (feedItemList5 != null) {
                        maxCursor = feedItemList5.getMaxCursor();
                        Math.min(feedItemList.getMaxCursor(), maxCursor);
                    } else {
                        maxCursor = 0;
                    }
                    feedItemList5.setMaxCursor(maxCursor);
                }
                if (feedItemList != 0 && Long.valueOf(feedItemList.getMinCursor()) != null && (feedItemList2 = (FeedItemList) this.mData) != null) {
                    long minCursor = feedItemList2.getMinCursor();
                    Math.max(feedItemList.getMinCursor(), minCursor);
                    feedItemList2.setMinCursor(minCursor);
                }
            }
            FeedItemList feedItemList6 = (FeedItemList) this.mData;
            if (feedItemList6 != null && (items2 = feedItemList6.getItems()) != null) {
                if (feedItemList == 0 || (listEmptyList = feedItemList.getItems()) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                items2.addAll(listEmptyList);
            }
            FeedItemList feedItemList7 = (FeedItemList) this.mData;
            if (feedItemList != 0) {
                maxCursor2 = feedItemList.getMaxCursor();
            }
            feedItemList7.setMaxCursor(maxCursor2);
            FeedItemList feedItemList8 = (FeedItemList) this.mData;
            if (feedItemList != 0) {
                hasMore = feedItemList.getHasMore();
            } else {
                hasMore = 0;
            }
            feedItemList8.setHasMore(hasMore);
            FeedItemList feedItemList9 = (FeedItemList) this.mData;
            if (feedItemList != 0) {
                pitayaType = feedItemList.getPitayaType();
            }
            feedItemList9.setPitayaType(pitayaType);
            if (feedItemList != 0) {
                items4 = feedItemList.getItems();
            }
            LJIIJJI(Boolean.FALSE, items4);
            return;
        }
        if ((feedItemList instanceof ActivityFeedItemList) && (event = ((ActivityFeedItemList) feedItemList).getEvent()) != null) {
            C414120G5n c414120G5n = C414120G5n.LIZ;
            synchronized (c414120G5n) {
                C414120G5n.LIZIZ.clear();
            }
            c414120G5n.LIZ(event);
        }
        this.mData = feedItemList;
        if (feedItemList != 0) {
            items4 = feedItemList.getItems();
        }
        LJIIJJI(Boolean.FALSE, items4);
    }

    public FlsAwemeModel(AwemeListPanelParams params, FlsFragmentTab fragmentTab) {
        Intrinsics.checkNotNullParameter(fragmentTab, "fragmentTab");
        Intrinsics.checkNotNullParameter(params, "params");
        this.d = fragmentTab;
        this.e = params;
        this.f = LiveRequestScene.PANEL.getValue();
    }

    @Override // X.AbstractC1023460cdB
    public final boolean insertItem(Object obj, int i) {
        List<Aweme> items;
        boolean zInsertItem = super.insertItem(obj, i);
        this.mListQueryType = 1;
        List<InterfaceC410620Fwf> list = this.mNotifyListeners;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC410620Fwf) it.next()).onSuccess();
            }
        }
        FeedItemList data = getData();
        if (data != null) {
            items = data.getItems();
        } else {
            items = null;
        }
        LJIIJJI(Boolean.FALSE, items);
        return zInsertItem;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean insertItemList(List<Aweme> list, int i) {
        List<Aweme> items;
        boolean zInsertItemList = super.insertItemList(list, i);
        this.mListQueryType = 1;
        List<InterfaceC410620Fwf> list2 = this.mNotifyListeners;
        if (list2 != null) {
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                ((InterfaceC410620Fwf) it.next()).onSuccess();
            }
        }
        FeedItemList data = getData();
        if (data != null) {
            items = data.getItems();
        } else {
            items = null;
        }
        LJIIJJI(Boolean.FALSE, items);
        return zInsertItemList;
    }

    @Override // X.C0G64
    public final void LJIILIIL(int i, Aweme newData) {
        List<Aweme> arrayList;
        List<Aweme> items;
        Intrinsics.checkNotNullParameter(newData, "newData");
        FeedItemList data = getData();
        if (data == null || (arrayList = data.getItems()) == null) {
            arrayList = new ArrayList<>();
        }
        if (arrayList.size() > i - 1) {
            arrayList.set(i, newData);
        } else {
            arrayList.add(newData);
        }
        FeedItemList data2 = getData();
        if (data2 != null) {
            data2.setItems(arrayList);
        }
        this.mListQueryType = 6;
        List<InterfaceC410620Fwf> list = this.mNotifyListeners;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC410620Fwf) it.next()).onSuccess();
            }
        }
        FeedItemList data3 = getData();
        if (data3 != null) {
            items = data3.getItems();
        } else {
            items = null;
        }
        LJIIJJI(Boolean.FALSE, items);
    }

    public final void LJIIZILJ(FeedShareAwemeSimpleInfo feedShareAwemeSimpleInfo, String str, Function0<Unit> function0) {
        if (feedShareAwemeSimpleInfo == null) {
            function0.invoke();
            return;
        }
        Long aweme_id = feedShareAwemeSimpleInfo.getAweme_id();
        String json = GsonUtil.toJson(CollectionsKt__CollectionsKt.arrayListOf(feedShareAwemeSimpleInfo));
        IFeedLiveShareApi iFeedLiveShareApi = C414230G5y.LIZ;
        json.toString();
        this.a.add(C414230G5y.LIZ(json, str, "Fls:fetchAwemeDetailBatch").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS232S0300000_9((Function0) function0, (Function0<Unit>) aweme_id, (Long) this, (FlsAwemeModel) 3), 21), new AConsumerS97S0100000_9((Function1) new ALambdaS888S0100000_4(function0, (Function0<Unit>) 237), 21)));
    }
}
