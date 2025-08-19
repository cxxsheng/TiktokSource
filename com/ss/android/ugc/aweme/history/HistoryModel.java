package com.ss.android.ugc.aweme.history;

import X.AbstractC1023460cdB;
import X.C2414751JYg;
import X.C888750Yn0;
import Y.ACallableS107S0200000_9;
import Y.ACallableS396S0100000_9;
import bolts.Task;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.detail.model.BatchDetailList;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public final class HistoryModel extends AbstractC1023460cdB<Aweme, BatchDetailList> {
    public List<C2414751JYg> a;
    public final Map<String, Long> b = new LinkedHashMap();
    public int c = 1;

    public interface API {
        @GET("/aweme/v1/multi/aweme/detail/")
        Task<BatchDetailList> getAwemeDetail(@Query("aweme_ids") String str, @Query("location_permission") int i);
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return true;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        List<C2414751JYg> list = this.a;
        if (list != null) {
            Intrinsics.checkNotNull(list);
            if (list.size() > this.c * 20) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        T t2 = this.mData;
        if (t2 == 0) {
            return new ArrayList();
        }
        ((BatchDetailList) t2).getRequestId();
        List<Aweme> items = ((BatchDetailList) this.mData).getItems();
        if (items == null) {
            items = new ArrayList<>();
        }
        return new ArrayList(items);
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Task.call(new ACallableS396S0100000_9(this, 10), Task.BACKGROUND_EXECUTOR);
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Task.call(new ACallableS107S0200000_9(this, params, 2), Task.BACKGROUND_EXECUTOR);
    }

    public final void LJIILIIL(String ids) {
        IRetrofit iRetrofitCreate;
        API api;
        Task<BatchDetailList> awemeDetail;
        Intrinsics.checkNotNullParameter(ids, "ids");
        boolean zIsLocationEnabled = SimpleLocationHelper.Companion.isLocationEnabled();
        IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
        if (iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin != null && (iRetrofitCreate = iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.create(Api.LIZIZ)) != null && (api = (API) iRetrofitCreate.create(API.class)) != null && (awemeDetail = api.getAwemeDetail(ids, zIsLocationEnabled ? 1 : 0)) != null) {
            awemeDetail.continueWith(new C888750Yn0(this.mHandler, 0));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [T, com.ss.android.ugc.aweme.detail.model.BatchDetailList] */
    @Override // X.C0G80
    public final void handleData(Object obj) {
        List<Aweme> items;
        ?? r3 = (BatchDetailList) obj;
        int i = this.mListQueryType;
        if (i != 1) {
            if (i == 4) {
                if (this.mData == 0) {
                    this.mData = r3;
                    return;
                }
                this.c++;
                if (r3 == 0 || r3.getItems() == null || (items = ((BatchDetailList) this.mData).getItems()) == null) {
                    return;
                }
                List<Aweme> items2 = r3.getItems();
                Intrinsics.checkNotNull(items2);
                items.addAll(items2);
                return;
            }
            return;
        }
        this.mData = r3;
    }

    @Override // X.AbstractC1023460cdB, X.C0G80
    public final boolean sendRequest(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.mIsLoading = true;
        Object obj = params[0];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) obj).intValue();
        this.mListQueryType = iIntValue;
        if (iIntValue != 1) {
            if (iIntValue == 4) {
                loadMoreList(params);
            }
            return true;
        }
        refreshList(params[1]);
        return true;
    }

    public final String LJIIJJI(int i) {
        List<C2414751JYg> list = this.a;
        if (list == null) {
            return "";
        }
        int size = i * 20;
        Intrinsics.checkNotNull(list);
        if (size > list.size()) {
            List<C2414751JYg> list2 = this.a;
            Intrinsics.checkNotNull(list2);
            size = list2.size();
        }
        List<C2414751JYg> list3 = this.a;
        Intrinsics.checkNotNull(list3);
        List<C2414751JYg> listSubList = list3.subList((i - 1) * 20, size);
        StringBuilder sb = new StringBuilder("[");
        Iterator<C2414751JYg> it = listSubList.iterator();
        while (it.hasNext()) {
            it.next().getClass();
            sb.append("null,");
        }
        sb.append("]");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
