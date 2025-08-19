package com.ss.android.ugc.aweme.o.c2feed.core.utils;

import X.C1B7U;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes12.dex */
public /* synthetic */ class C2FeedConfig$skeletonStrategy$1 extends FunctionReferenceImpl implements Function1<Integer, Float> {
    public C2FeedConfig$skeletonStrategy$1(Object obj) {
        super(1, obj, C1B7U.class, "getSkeletonCoverRatio", "getSkeletonCoverRatio(I)F", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Float invoke(Integer num) {
        return invoke(num.intValue());
    }

    public final Float invoke(int i) {
        float f;
        this.receiver.getClass();
        if (i != 1 && i != 4) {
            if (i != 5) {
                f = 1.3333334f;
            } else {
                f = 1.0f;
            }
        } else {
            f = 0.75f;
        }
        return Float.valueOf(f);
    }
}
