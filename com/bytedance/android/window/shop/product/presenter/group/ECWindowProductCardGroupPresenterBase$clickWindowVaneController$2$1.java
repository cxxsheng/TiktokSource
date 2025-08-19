package com.bytedance.android.window.shop.product.presenter.group;

import com.bytedance.android.window.shop.home.tab.WindowHybridTabViewModel;
import com.bytedance.android.window.shop.repository.dto.WindowHybridTabDataListResponseDTO;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class ECWindowProductCardGroupPresenterBase$clickWindowVaneController$2$1 extends FunctionReferenceImpl implements Function1<WindowHybridTabDataListResponseDTO, Unit> {
    public ECWindowProductCardGroupPresenterBase$clickWindowVaneController$2$1(Object obj) {
        super(1, obj, WindowHybridTabViewModel.class, "insertVaneCard", "insertVaneCard(Lcom/bytedance/android/window/shop/repository/dto/WindowHybridTabDataListResponseDTO;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(WindowHybridTabDataListResponseDTO windowHybridTabDataListResponseDTO) {
        invoke2(windowHybridTabDataListResponseDTO);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(WindowHybridTabDataListResponseDTO p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((WindowHybridTabViewModel) this.receiver).gl1(p0);
    }
}
