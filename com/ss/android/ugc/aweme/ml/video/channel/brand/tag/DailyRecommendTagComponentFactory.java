package com.ss.android.ugc.aweme.ml.video.channel.brand.tag;

import X.C14FR;
import com.ss.android.ugc.aweme.feed.tag.component.ICommonTagBusinessComponentFactory;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

/* loaded from: classes12.dex */
public final class DailyRecommendTagComponentFactory implements ICommonTagBusinessComponentFactory {
    public static volatile DailyRecommendTagComponentFactory LIZIZ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(709));

    public static DailyRecommendTagComponentFactory LIZLLL() {
        if (LIZIZ == null) {
            synchronized (DailyRecommendTagComponentFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new DailyRecommendTagComponentFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.tag.component.ICommonTagBusinessComponentFactory
    public final String LIZ() {
        return "daily_recommend";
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
