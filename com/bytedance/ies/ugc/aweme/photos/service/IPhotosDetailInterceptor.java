package com.bytedance.ies.ugc.aweme.photos.service;

import com.bytedance.ies.ugc.aweme.photos.model.SlidesStartContext;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

/* loaded from: classes12.dex */
public interface IPhotosDetailInterceptor {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<List<IPhotosDetailInterceptor>> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(57));
    }

    boolean LIZ(SlidesStartContext slidesStartContext);

    boolean LIZIZ(SlidesStartContext slidesStartContext);

    PhotosDetailInterceptorPriority priority();
}
