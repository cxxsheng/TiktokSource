package com.bytedance.android.window.shop.repository.tab.datasource.impl;

import X.C607100Nkn;
import com.bytedance.android.window.shop.repository.ShopRepository;
import com.bytedance.android.window.shop.repository.api.WindowProductTabRequestParam;
import com.bytedance.android.window.shop.repository.dto.WindowHybridTabDataListResponseDTO;
import io.reactivex.Observable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class WindowTabHybridDataSource$currentFetcher$1 extends FunctionReferenceImpl implements Function1<WindowProductTabRequestParam, Observable<WindowHybridTabDataListResponseDTO>> {
    public WindowTabHybridDataSource$currentFetcher$1(Object obj) {
        super(1, obj, ShopRepository.class, "getTabBffData", "getTabBffData(Lcom/bytedance/android/window/shop/repository/api/reqparam/BasicReqParamsProvider;)Lio/reactivex/Observable;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Observable<WindowHybridTabDataListResponseDTO> invoke(WindowProductTabRequestParam p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        return C607100Nkn.LIZIZ(p0);
    }
}
