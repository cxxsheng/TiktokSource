package com.ss.android.ugc.aweme.fe.method.feeds;

import X.AbstractC1023460cdB;
import X.C0G0D;
import X.C1215970hdg;
import X.InterfaceC1215940hdd;
import Y.AConsumerS113S0100000_26;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.fe.method.feeds.api.IDynamicApi;
import com.ss.android.ugc.aweme.fe.method.feeds.pojo.FeedsResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class FeedsFEBridgeModel extends AbstractC1023460cdB<Aweme, FeedsResponse> {
    public static final /* synthetic */ int g = 0;
    public final String a;
    public final InterfaceC1215940hdd b;
    public final CompositeDisposable c;
    public String d;
    public int e;
    public int f;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        return C0G0D.LIZIZ(((FeedsResponse) this.mData).getList());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        T t2 = this.mData;
        if (t2 != 0 && ((FeedsResponse) t2).getHasMore()) {
            return true;
        }
        return false;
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
        LJIILL(false);
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LJIILL(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0G80
    /* renamed from: LJIILIIL, reason: merged with bridge method [inline-methods] */
    public final void handleData(FeedsResponse feedsResponse) {
        this.e++;
        if (feedsResponse != null) {
            this.mIsNewDataEmpty = C0G0D.LIZIZ(feedsResponse.getList()).isEmpty();
            ((FeedsResponse) this.mData).setHasMore(feedsResponse.getHasMore());
            List<Aweme> list = ((FeedsResponse) this.mData).getList();
            if (list != null) {
                list.addAll(C0G0D.LIZIZ(feedsResponse.getList()));
            }
        }
    }

    public final void LJIILL(boolean z) {
        this.mIsLoading = true;
        CompositeDisposable compositeDisposable = this.c;
        C1215970hdg c1215970hdg = IDynamicApi.LIZ;
        String baseUrl = this.d;
        String str = null;
        if (baseUrl == null) {
            Intrinsics.throwUninitializedPropertyAccessException("requestUrl");
            baseUrl = null;
        }
        c1215970hdg.getClass();
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        int i = 0;
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(baseUrl).create(IDynamicApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        IDynamicApi iDynamicApi = (IDynamicApi) objCreate;
        String str2 = this.d;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("requestUrl");
        } else {
            str = str2;
        }
        HashMap map = new HashMap();
        if (!z) {
            i = this.e;
        }
        map.put("page", String.valueOf(i));
        map.put("size", String.valueOf(this.f));
        compositeDisposable.add(iDynamicApi.loadVideos(str, map).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS113S0100000_26(new ALambdaS910S0100000_26(this, 114), 14), new AConsumerS113S0100000_26(new ALambdaS893S0100000_9(this, 177), 14)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FeedsFEBridgeModel(FeedsResponse feedsResponse, String str, InterfaceC1215940hdd interfaceC1215940hdd) {
        this.a = str;
        this.b = interfaceC1215940hdd;
        this.mData = feedsResponse;
        this.c = new CompositeDisposable();
        this.f = 20;
    }

    public final void LJIIJJI(int i, int i2, String baseUrl) {
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        this.d = baseUrl;
        this.e = i;
        this.f = i2;
        CompositeDisposable compositeDisposable = this.c;
        IDynamicApi.LIZ.getClass();
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(baseUrl).create(IDynamicApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        HashMap map = new HashMap();
        map.put("page", String.valueOf(i));
        map.put("size", String.valueOf(i2));
        compositeDisposable.add(((IDynamicApi) objCreate).loadVideos(baseUrl, map).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS113S0100000_26(new ALambdaS910S0100000_26(this, 113), 14), new AConsumerS113S0100000_26(new ALambdaS893S0100000_9(this, 176), 14)));
    }
}
