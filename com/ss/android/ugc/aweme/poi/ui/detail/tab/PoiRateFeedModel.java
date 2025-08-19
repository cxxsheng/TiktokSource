package com.ss.android.ugc.aweme.poi.ui.detail.tab;

import X.C034M;
import X.C0LMX;
import X.C16CH;
import X.C20778216Cj;
import X.C20778316Ck;
import X.C20778516Cm;
import bolts.Task;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.api.PoiFeedApi;
import com.ss.android.ugc.aweme.poi.rate.api.PoiRateAwemeResponse;
import java.util.List;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiRateFeedModel extends C20778216Cj implements C0LMX {
    public static final /* synthetic */ int e = 0;
    public boolean d;

    @Override // X.C20778216Cj, X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return true;
    }

    @Override // X.C0LMX
    public final List<Aweme> getAwemeList() {
        return C034M.LIZ(getItems());
    }

    @Override // X.C20778216Cj, X.AbstractC1023460cdB
    public final boolean isHasMore() {
        C20778316Ck data = getData();
        if (data == null || data.LIZLLL != 1) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C20778216Cj
    public final void LJIJJ(C20778316Ck data) {
        Intrinsics.checkNotNullParameter(data, "data");
        T t2 = this.mData;
        ((C20778316Ck) t2).LIZJ = data.LIZJ;
        ((C20778316Ck) t2).LIZIZ = data.LIZIZ;
        ((C20778316Ck) t2).LJ = data.LJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C20778216Cj, X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        long j;
        Intrinsics.checkNotNullParameter(params, "params");
        this.a = String.valueOf(System.currentTimeMillis());
        Object obj = params[1];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.poi.PoiParams");
        PoiFeedApi poiFeedApi = PoiFeedApi.LIZ;
        String str = ((C16CH) obj).LIZ;
        if (CollectionUtils.isEmpty(getItems())) {
            j = 0;
        } else {
            j = ((C20778316Ck) this.mData).LIZJ;
        }
        Task<PoiRateAwemeResponse> rateAwemeList = poiFeedApi.getRateAwemeList(str, 20, j, ((C20778316Ck) this.mData).LJ);
        WeakHandler mHandler = this.mHandler;
        Intrinsics.checkNotNullExpressionValue(mHandler, "mHandler");
        String mCurrentAwemeRequestKey = this.a;
        Intrinsics.checkNotNullExpressionValue(mCurrentAwemeRequestKey, "mCurrentAwemeRequestKey");
        rateAwemeList.continueWith(new C20778516Cm(mHandler, mCurrentAwemeRequestKey, this.d, new ALambdaS873S0100000_42(this, 496)), Task.UI_THREAD_EXECUTOR);
    }

    @Override // X.C20778216Cj, X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.a = String.valueOf(System.currentTimeMillis());
        Object obj = params[1];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.poi.PoiParams");
        Task<PoiRateAwemeResponse> rateAwemeList = PoiFeedApi.LIZ.getRateAwemeList(((C16CH) obj).LIZ, 20, 0L, 1);
        WeakHandler mHandler = this.mHandler;
        Intrinsics.checkNotNullExpressionValue(mHandler, "mHandler");
        String mCurrentAwemeRequestKey = this.a;
        Intrinsics.checkNotNullExpressionValue(mCurrentAwemeRequestKey, "mCurrentAwemeRequestKey");
        rateAwemeList.continueWith(new C20778516Cm(mHandler, mCurrentAwemeRequestKey, this.d, new ALambdaS873S0100000_42(this, 497)), Task.UI_THREAD_EXECUTOR);
    }
}
