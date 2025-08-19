package com.ss.android.ugc.aweme.shortvideo.util.performance;

import X.AbstractC702740Raf;
import android.net.Uri;
import bolts.Task;
import com.bytedance.keva.Keva;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.aweme.property.EnableRecordEffectIconOpti;
import com.ss.android.ugc.aweme.shortvideo.util.performance.EffectIconPrefetchTask;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class EffectIconPrefetchTask extends AbstractC702740Raf {
    public static final Lazy<Keva> LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(639));

    @Override // X.AbstractC702740Raf
    public final int LIZ() {
        return 1;
    }

    public EffectIconPrefetchTask() {
        super(true);
    }

    @Override // X.AbstractC702740Raf
    public final void LIZIZ(int i) {
        Lazy lazy = EnableRecordEffectIconOpti.LIZ;
        if (!EnableRecordEffectIconOpti.LJI) {
            return;
        }
        Task.callInBackground(new Callable() { // from class: X.0Qdf
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Lazy<Keva> lazy2 = EffectIconPrefetchTask.LIZJ;
                String string = C678570Qcm.LIZJ().getString("ICON_URL_KEY", null);
                if (string != null) {
                    Uri uri = Uri.parse(string);
                    Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                    ImageRequest imageRequestLIZIZ = C678570Qcm.LIZIZ(uri);
                    if (!Fresco.getImagePipeline().isInBitmapMemoryCache(imageRequestLIZIZ)) {
                        Fresco.getImagePipeline().prefetchToBitmapCache(imageRequestLIZIZ, null);
                    }
                }
                return Unit.INSTANCE;
            }
        });
    }
}
