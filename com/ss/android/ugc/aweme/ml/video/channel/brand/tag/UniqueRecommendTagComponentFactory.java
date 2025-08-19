package com.ss.android.ugc.aweme.ml.video.channel.brand.tag;

import X.C14FR;
import com.ss.android.ugc.aweme.feed.tag.component.ICommonTagBusinessComponentFactory;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

/* loaded from: classes12.dex */
public final class UniqueRecommendTagComponentFactory implements ICommonTagBusinessComponentFactory {
    public static volatile UniqueRecommendTagComponentFactory LIZIZ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(710));

    public static UniqueRecommendTagComponentFactory LIZLLL() {
        if (LIZIZ == null) {
            synchronized (UniqueRecommendTagComponentFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new UniqueRecommendTagComponentFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.tag.component.ICommonTagBusinessComponentFactory
    public final String LIZ() {
        return "select_contract_unique_video";
    }

    @Override // com.ss.android.ugc.aweme.feed.tag.component.ICommonTagBusinessComponentFactory
    public final String LIZJ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.tag.component.ICommonTagBusinessComponentFactory
    public final C14FR LIZIZ() {
        return (C14FR) this.LIZ.getValue();
    }
}
