package com.bytedance.android.window.shop.repository.tab.entity;

import X.C613200Nud;
import com.bytedance.android.ec.model.ECUrlModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ProductVideoVO extends C613200Nud {
    public static final /* synthetic */ int i = 0;
    public final double f;
    public final Long g;
    public final Lazy h;

    @Override // X.C613200Nud, com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductVideoVO(ECUrlModel eCUrlModel, ECUrlModel cover, long j, String str, double d, Long l) {
        super(eCUrlModel, cover, j, str);
        Intrinsics.checkNotNullParameter(cover, "cover");
        this.f = d;
        this.g = l;
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 6));
    }
}
