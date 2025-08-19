package com.bytedance.ies.ugc.aweme.photos.interceptor;

import X.C03A8;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesStartContext;
import com.bytedance.ies.ugc.aweme.photos.service.IPhotosDetailInterceptor;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosDetailInterceptorPriority;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AutoPlayPhotosDetailInterceptor implements IPhotosDetailInterceptor {
    public static volatile AutoPlayPhotosDetailInterceptor LIZJ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(55));

    public static AutoPlayPhotosDetailInterceptor LIZJ() {
        if (LIZJ == null) {
            synchronized (AutoPlayPhotosDetailInterceptor.class) {
                if (LIZJ == null) {
                    LIZJ = new AutoPlayPhotosDetailInterceptor();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosDetailInterceptor
    public final PhotosDetailInterceptorPriority priority() {
        PhotosDetailInterceptorPriority photosDetailInterceptorPriorityPriority;
        C03A8 c03a8 = (C03A8) this.LIZIZ.getValue();
        if (c03a8 == null || (photosDetailInterceptorPriorityPriority = c03a8.priority()) == null) {
            return PhotosDetailInterceptorPriority.None;
        }
        return photosDetailInterceptorPriorityPriority;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosDetailInterceptor
    public final boolean LIZ(SlidesStartContext startContext) {
        Intrinsics.checkNotNullParameter(startContext, "startContext");
        C03A8 c03a8 = (C03A8) this.LIZIZ.getValue();
        if (c03a8 != null) {
            c03a8.LIZ(startContext);
            return false;
        }
        return false;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosDetailInterceptor
    public final boolean LIZIZ(SlidesStartContext startContext) {
        Intrinsics.checkNotNullParameter(startContext, "startContext");
        C03A8 c03a8 = (C03A8) this.LIZIZ.getValue();
        if (c03a8 != null) {
            return c03a8.LIZIZ(startContext);
        }
        return false;
    }
}
