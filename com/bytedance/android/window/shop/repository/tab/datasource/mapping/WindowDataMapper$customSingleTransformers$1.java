package com.bytedance.android.window.shop.repository.tab.datasource.mapping;

import X.C607190Nkw;
import X.C607200Nkx;
import X.C607360NlD;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class WindowDataMapper$customSingleTransformers$1 extends FunctionReferenceImpl implements Function1<C607200Nkx, C607190Nkw> {
    public WindowDataMapper$customSingleTransformers$1(Object obj) {
        super(1, obj, C607360NlD.class, "create", "create(Lcom/bytedance/android/window/shop/repository/tab/entity/WindowSyncBannerNoticeDTO;)Lcom/bytedance/android/window/shop/repository/tab/entity/WindowSyncNoticeBannerVO;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final C607190Nkw invoke(C607200Nkx p0) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        String strLIZ = p0.LIZ();
        if (strLIZ == null) {
            strLIZ = "";
        }
        Integer numLIZIZ = p0.LIZIZ();
        if (numLIZIZ != null) {
            iIntValue = numLIZIZ.intValue();
        } else {
            iIntValue = 0;
        }
        return new C607190Nkw(strLIZ, iIntValue, p0.LIZJ());
    }
}
