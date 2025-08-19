package com.bytedance.gamecp.cloudgame_impl.desktop;

import android.graphics.Bitmap;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.common.executors.UiThreadImmediateExecutorService;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.request.ImageRequest;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class SingleIconShortcutHolder {
    public static final /* synthetic */ int LJFF = 0;
    public final String LIZ;
    public final float LIZIZ;
    public volatile Bitmap LIZJ;
    public volatile boolean LIZLLL;
    public final MutableLiveData<Bitmap> LJ;

    public final void LIZ() {
        if (this.LIZLLL) {
            return;
        }
        String str = this.LIZ;
        if (str.length() > 0 && 1 != 0) {
            this.LIZLLL = true;
            final ALambdaS923S0100000_39 aLambdaS923S0100000_39 = new ALambdaS923S0100000_39(this, 381);
            final ALambdaS870S0100000_39 aLambdaS870S0100000_39 = new ALambdaS870S0100000_39(this, 191);
            Fresco.getImagePipeline().fetchDecodedImage(ImageRequest.fromUri(str), null).subscribe(new BaseBitmapDataSubscriber() { // from class: X.0L3v
                @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
                public final void onNewResultImpl(Bitmap bitmap) {
                    if (bitmap != null) {
                        Function1<Bitmap, Unit> function1 = aLambdaS923S0100000_39;
                        if (function1 != null) {
                            function1.invoke(bitmap);
                            return;
                        }
                        return;
                    }
                    Function0<Unit> function0 = aLambdaS870S0100000_39;
                    if (function0 == null) {
                        return;
                    }
                    function0.invoke();
                }

                @Override // com.facebook.datasource.BaseDataSubscriber
                public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                    String message;
                    Intrinsics.checkNotNullParameter(dataSource, "dataSource");
                    Function0<Unit> function0 = aLambdaS870S0100000_39;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("loadGameIcon error, msg = ");
                    Throwable failureCause = dataSource.getFailureCause();
                    if (failureCause != null) {
                        message = failureCause.getMessage();
                    } else {
                        message = null;
                    }
                    sb.append(message);
                    C1EWE.LIZIZ(6, "DesktopUtil", StringBuilderCache.release(sb));
                }
            }, UiThreadImmediateExecutorService.getInstance());
        }
    }

    public SingleIconShortcutHolder(String gameIconUrl) {
        Intrinsics.checkNotNullParameter(gameIconUrl, "gameIconUrl");
        this.LIZ = gameIconUrl;
        this.LIZIZ = UtilityKotlinExtentionsKt.LIZIZ(13);
        this.LJ = new MutableLiveData<>();
        LIZ();
    }
}
