package com.ss.android.ugc.aweme.ml.video.channel.ui;

import X.C1701900uHR;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes6.dex */
public /* synthetic */ class MLVideoChannelListViewKt$MLVideoChannelListView$1$1 extends FunctionReferenceImpl implements Function1<Integer, Float> {
    public static final MLVideoChannelListViewKt$MLVideoChannelListView$1$1 INSTANCE = new MLVideoChannelListViewKt$MLVideoChannelListView$1$1();

    public MLVideoChannelListViewKt$MLVideoChannelListView$1$1() {
        super(1, C1701900uHR.class, "rationSquare", "rationSquare(I)F", 1);
    }

    public final Float invoke(int i) {
        return Float.valueOf(0.75f);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Float invoke(Integer num) {
        return invoke(num.intValue());
    }
}
