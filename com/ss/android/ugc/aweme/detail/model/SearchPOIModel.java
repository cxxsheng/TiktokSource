package com.ss.android.ugc.aweme.detail.model;

import X.AbstractC888680Ymt;
import X.C0YW7;
import X.C0YWB;
import com.ss.android.ugc.aweme.discover.api.SearchApi;
import com.ss.android.ugc.aweme.discover.api.SearchPOIApi;
import com.ss.android.ugc.aweme.discover.model.AwemeList;
import com.ss.android.ugc.aweme.discover.model.SearchPOIAwemeList;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchPOIModel extends AbstractC888680Ymt<SearchPOIAwemeList> {
    public static final Companion Companion = new Companion();
    public final SearchPOIApi mApi;
    public final Lazy param$delegate;

    public static final class Companion {
    }

    public final C0YW7 LJJ() {
        return (C0YW7) this.param$delegate.getValue();
    }

    public SearchPOIModel() {
        SearchPOIApi.LIZ.getClass();
        this.mApi = (SearchPOIApi) SearchApi.LIZJ(C0YWB.LIZIZ).create(SearchPOIApi.class);
        this.param$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(55));
    }

    @Override // X.AbstractC888680Ymt
    public final Observable<SearchPOIAwemeList> LJIJJ() {
        return this.mApi.getMixListAweme(LJJ().LIZ, LJJ().LIZIZ, LJJ().LIZJ, LJJ().LIZLLL, LJJ().LJ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC888680Ymt, X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) throws Throwable {
        long cursor;
        Intrinsics.checkNotNullParameter(params, "params");
        C0YW7 c0yw7LJJ = LJJ();
        AwemeList awemeList = (AwemeList) this.mData;
        if (awemeList != null) {
            cursor = awemeList.getCursor();
        } else {
            cursor = 0;
        }
        c0yw7LJJ.LJ = cursor;
        LJIIZILJ();
    }
}
