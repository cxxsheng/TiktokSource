package com.ss.android.ugc.aweme.feedliveshare.screen.model;

import X.C0G64;
import X.C414110G5m;
import X.C928380a9p;
import X.InterfaceC410620Fwf;
import Y.AConsumerS97S0100000_9;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feedliveshare.screen.api.IFeedLiveShareProfileApi;
import com.ss.android.ugc.aweme.feedliveshare.screen.bean.FlsMediaMixInfo;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class FlsMediaDetailListModel extends C0G64<Aweme, FlsMediaMixInfo> {
    public final String d;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        if (((FlsMediaMixInfo) this.mData).b == 1) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        List<Aweme> list;
        List<Aweme> mutableList;
        FlsMediaMixInfo flsMediaMixInfo = (FlsMediaMixInfo) this.mData;
        if (flsMediaMixInfo == null || (list = flsMediaMixInfo.c) == null || (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list)) == null) {
            return new ArrayList();
        }
        return mutableList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIZILJ() {
        long j;
        FlsMediaMixInfo flsMediaMixInfo;
        if (this.mListQueryType != 1 && (flsMediaMixInfo = (FlsMediaMixInfo) this.mData) != null) {
            j = flsMediaMixInfo.a;
        } else {
            j = 0;
        }
        IFeedLiveShareProfileApi iFeedLiveShareProfileApi = C414110G5m.LIZ;
        String mixId = this.d;
        Intrinsics.checkNotNullParameter(mixId, "mixId");
        this.a.add(C414110G5m.LIZ.getMediaMixAweme(mixId, j, 20, 2, 0L, 1).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 189), 23), new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, BuildConfig.VERSION_CODE), 23)));
    }

    public FlsMediaDetailListModel(String mixId) {
        Intrinsics.checkNotNullParameter(mixId, "mixId");
        this.d = mixId;
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length == 1) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LJIIZILJ();
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LJIIZILJ();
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
        int iIntValue = ((Integer) obj).intValue();
        this.mListQueryType = iIntValue;
        if (iIntValue != 1) {
            if (iIntValue == 4) {
                LJIIZILJ();
            }
            return true;
        }
        LJIIZILJ();
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0G80
    /* renamed from: LJIJJ, reason: merged with bridge method [inline-methods] */
    public final void handleData(FlsMediaMixInfo flsMediaMixInfo) {
        List<Aweme> list;
        boolean z;
        long j;
        List<Aweme> list2;
        List<Aweme> listEmptyList;
        FlsMediaMixInfo flsMediaMixInfo2;
        String str;
        List<Aweme> list3;
        List<Aweme> list4 = null;
        if (flsMediaMixInfo != 0) {
            list = flsMediaMixInfo.c;
        } else {
            list = null;
        }
        C928380a9p.LIZ(list);
        int i = 0;
        if (flsMediaMixInfo != 0 && (list3 = flsMediaMixInfo.c) != null && !list3.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        this.mIsNewDataEmpty = z;
        if (z) {
            int i2 = this.mListQueryType;
            if (i2 == 1) {
                this.mData = null;
                return;
            } else {
                if (i2 != 4) {
                    return;
                }
                ((FlsMediaMixInfo) this.mData).b = 0;
                return;
            }
        }
        if (flsMediaMixInfo != 0) {
            List<Aweme> items = getItems();
            BaseResponse.ServerTimeExtra serverTimeExtra = flsMediaMixInfo.extra;
            if (serverTimeExtra != null) {
                str = serverTimeExtra.logid;
            } else {
                str = null;
            }
            setItems(C0G64.LJIILL(this, items, str));
        }
        int i3 = this.mListQueryType;
        if (i3 != 1) {
            if (i3 != 4) {
                return;
            }
            FlsMediaMixInfo flsMediaMixInfo3 = (FlsMediaMixInfo) this.mData;
            if (flsMediaMixInfo != 0) {
                j = flsMediaMixInfo.a;
            } else {
                j = 0;
            }
            flsMediaMixInfo3.a = j;
            if (flsMediaMixInfo != 0 && Long.valueOf(flsMediaMixInfo.d) != null && (flsMediaMixInfo2 = (FlsMediaMixInfo) this.mData) != null) {
                long j2 = flsMediaMixInfo2.d;
                Math.max(flsMediaMixInfo.d, j2);
                flsMediaMixInfo2.d = j2;
            }
            FlsMediaMixInfo flsMediaMixInfo4 = (FlsMediaMixInfo) this.mData;
            if (flsMediaMixInfo4 != null && (list2 = flsMediaMixInfo4.c) != null) {
                if (flsMediaMixInfo == 0 || (listEmptyList = flsMediaMixInfo.c) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                list2.addAll(listEmptyList);
            }
            FlsMediaMixInfo flsMediaMixInfo5 = (FlsMediaMixInfo) this.mData;
            if (flsMediaMixInfo5 != null) {
                if (flsMediaMixInfo != 0) {
                    i = flsMediaMixInfo.b;
                }
                flsMediaMixInfo5.b = i;
            }
            if (flsMediaMixInfo != 0) {
                list4 = flsMediaMixInfo.c;
            }
            LJIIJJI(Boolean.FALSE, list4);
            return;
        }
        this.mData = flsMediaMixInfo;
        if (flsMediaMixInfo != 0) {
            list4 = flsMediaMixInfo.c;
        }
        LJIIJJI(Boolean.FALSE, list4);
    }

    @Override // X.AbstractC1023460cdB
    public final boolean insertItem(Object obj, int i) {
        List<Aweme> list;
        boolean zInsertItem = super.insertItem(obj, i);
        this.mListQueryType = 1;
        List<InterfaceC410620Fwf> list2 = this.mNotifyListeners;
        if (list2 != null) {
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                ((InterfaceC410620Fwf) it.next()).onSuccess();
            }
        }
        FlsMediaMixInfo data = getData();
        if (data != null) {
            list = data.c;
        } else {
            list = null;
        }
        LJIIJJI(Boolean.FALSE, list);
        return zInsertItem;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean insertItemList(List<Aweme> list, int i) {
        List<Aweme> list2;
        boolean zInsertItemList = super.insertItemList(list, i);
        this.mListQueryType = 1;
        List<InterfaceC410620Fwf> list3 = this.mNotifyListeners;
        if (list3 != null) {
            Iterator<T> it = list3.iterator();
            while (it.hasNext()) {
                ((InterfaceC410620Fwf) it.next()).onSuccess();
            }
        }
        FlsMediaMixInfo data = getData();
        if (data != null) {
            list2 = data.c;
        } else {
            list2 = null;
        }
        LJIIJJI(Boolean.FALSE, list2);
        return zInsertItemList;
    }

    @Override // X.C0G64
    public final void LJIILIIL(int i, Aweme newData) {
        List<Aweme> arrayList;
        List<Aweme> list;
        Intrinsics.checkNotNullParameter(newData, "newData");
        FlsMediaMixInfo data = getData();
        if (data == null || (arrayList = data.c) == null) {
            arrayList = new ArrayList<>();
        }
        if (arrayList.size() > i - 1) {
            arrayList.set(i, newData);
        } else {
            arrayList.add(newData);
        }
        FlsMediaMixInfo data2 = getData();
        if (data2 != null) {
            data2.c = arrayList;
        }
        this.mListQueryType = 6;
        List<InterfaceC410620Fwf> list2 = this.mNotifyListeners;
        if (list2 != null) {
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                ((InterfaceC410620Fwf) it.next()).onSuccess();
            }
        }
        FlsMediaMixInfo data3 = getData();
        if (data3 != null) {
            list = data3.c;
        } else {
            list = null;
        }
        LJIIJJI(Boolean.FALSE, list);
    }
}
