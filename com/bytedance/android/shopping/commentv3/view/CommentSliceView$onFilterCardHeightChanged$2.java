package com.bytedance.android.shopping.commentv3.view;

import X.C15SV;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes38.dex */
public final /* synthetic */ class CommentSliceView$onFilterCardHeightChanged$2 extends FunctionReferenceImpl implements Function1<Integer, Integer> {
    public CommentSliceView$onFilterCardHeightChanged$2(Object obj) {
        super(1, obj, C15SV.class, "slcDp2Px", "slcDp2Px(I)I", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
        return invoke(num.intValue());
    }

    public final Integer invoke(int i) {
        return Integer.valueOf(((C15SV) this.receiver).LIZJ(i));
    }
}
