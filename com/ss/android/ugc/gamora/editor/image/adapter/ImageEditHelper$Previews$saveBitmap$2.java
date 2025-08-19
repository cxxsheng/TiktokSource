package com.ss.android.ugc.gamora.editor.image.adapter;

import X.C0SDR;
import X.C721710SCo;
import android.graphics.Bitmap;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper;
import com.tt.miniapphost.AppbrandHostConstants;
import java.io.File;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS16S1200100_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper$Previews$saveBitmap$2", f = "ImageEditHelper.kt", i = {0, 0, 0}, l = {901}, m = "invokeSuspend", n = {AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "$this$withLock_u24default$iv", "start"}, s = {"L$0", "L$1", "J$0"})
/* loaded from: classes6.dex */
public final class ImageEditHelper$Previews$saveBitmap$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Bitmap $bitmap;
    public final /* synthetic */ ImageEditHelper.Previews.Preview $preview;
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public int label;
    public final /* synthetic */ ImageEditHelper this$0;
    public final /* synthetic */ ImageEditHelper.Previews this$1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageEditHelper$Previews$saveBitmap$2(ImageEditHelper.Previews.Preview preview, ImageEditHelper imageEditHelper, ImageEditHelper.Previews previews, Bitmap bitmap, Continuation<? super ImageEditHelper$Previews$saveBitmap$2> continuation) {
        super(2, continuation);
        this.$preview = preview;
        this.this$0 = imageEditHelper;
        this.this$1 = previews;
        this.$bitmap = bitmap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImageEditHelper$Previews$saveBitmap$2(this.$preview, this.this$0, this.this$1, this.$bitmap, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long jCurrentTimeMillis;
        String absolutePath;
        Mutex mutex;
        Bitmap bitmap;
        ImageEditHelper.Previews.Preview preview;
        ImageEditHelper imageEditHelper;
        Object obj2;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                jCurrentTimeMillis = this.J$0;
                imageEditHelper = (ImageEditHelper) this.L$5;
                preview = (ImageEditHelper.Previews.Preview) this.L$4;
                bitmap = (Bitmap) this.L$3;
                Object obj3 = this.L$2;
                mutex = (Mutex) this.L$1;
                absolutePath = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
                obj2 = obj3;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            jCurrentTimeMillis = System.currentTimeMillis();
            ImageEditHelper.Previews.Preview preview2 = this.$preview;
            absolutePath = preview2.b;
            if (absolutePath == null) {
                ImageEditHelper imageEditHelper2 = this.this$0;
                ImageEditBean imageEditBean = preview2.a;
                imageEditHelper2.getClass();
                String originFilePathBeforeCheck = imageEditBean.getOriginalImageInfo().getOriginFilePathBeforeCheck();
                C0SDR c0sdr = C0SDR.LIZ;
                absolutePath = C0SDR.LIZLLL(imageEditHelper2.a.getEditContextModel().getCreationId(), FilesKt__UtilsKt.getNameWithoutExtension(new File(originFilePathBeforeCheck)), originFilePathBeforeCheck, "jpg").getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            }
            ImageEditHelper.Previews previews = this.this$1;
            mutex = previews.LIZJ;
            bitmap = this.$bitmap;
            preview = this.$preview;
            imageEditHelper = this.this$0;
            this.L$0 = absolutePath;
            this.L$1 = mutex;
            this.L$2 = previews;
            this.L$3 = bitmap;
            this.L$4 = preview;
            this.L$5 = imageEditHelper;
            this.J$0 = jCurrentTimeMillis;
            this.label = 1;
            obj2 = previews;
            if (mutex.lock(null, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        try {
            obj2.getClass();
            if (ImageEditHelper.Previews.LIZJ(absolutePath, bitmap)) {
                preview.b = absolutePath;
                new ALambdaS16S1200100_13(imageEditHelper, preview, jCurrentTimeMillis, absolutePath, 1);
                imageEditHelper.getClass();
                int i2 = C721710SCo.LIZJ;
            } else {
                new ALambdaS16S1200100_13(imageEditHelper, preview, jCurrentTimeMillis, absolutePath, 2);
                imageEditHelper.getClass();
                int i3 = C721710SCo.LIZJ;
            }
            mutex.unlock(null);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            mutex.unlock(null);
            throw th;
        }
    }
}
