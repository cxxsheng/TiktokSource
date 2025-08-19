package com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend;

import android.view.ViewGroup;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchHangingWordContainer {
    public final ViewGroup LIZ;
    public final RecommendListener LIZIZ;
    public final Lazy LIZJ;

    public final HangingWordsContainerLayout LIZIZ() {
        Object value = this.LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (HangingWordsContainerLayout) value;
    }

    public SearchHangingWordContainer(ViewGroup container, RecommendListener listener) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = container;
        this.LIZIZ = listener;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 270));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0255  */
    /* JADX WARN: Type inference failed for: r13v0, types: [android.view.View, android.view.ViewGroup, com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.HangingWordsContainerLayout, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v2, types: [android.view.View, com.bytedance.lighten.loader.SmartImageView, com.facebook.drawee.view.SimpleDraweeView] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity r23, java.lang.Integer r24) {
        /*
            Method dump skipped, instructions count: 863
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.SearchHangingWordContainer.LIZ(com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity, java.lang.Integer):void");
    }
}
