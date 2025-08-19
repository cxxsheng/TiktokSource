package com.ss.android.ugc.gamora.editor.image.adapter;

import com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper$Previews$Preview$loadBitmap$1", f = "ImageEditHelper.kt", i = {0, 0, 1, 1, 2, 2}, l = {524, 527, 531}, m = "invokeSuspend", n = {"$this$launch", "bitmap", "$this$launch", "bitmap", "$this$launch", "bitmap"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1"})
/* loaded from: classes6.dex */
public final class ImageEditHelper$Previews$Preview$loadBitmap$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public final /* synthetic */ ImageEditHelper this$0;
    public final /* synthetic */ ImageEditHelper.Previews.Preview this$1;
    public final /* synthetic */ ImageEditHelper.Previews this$2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageEditHelper$Previews$Preview$loadBitmap$1(ImageEditHelper imageEditHelper, ImageEditHelper.Previews.Preview preview, ImageEditHelper.Previews previews, Continuation<? super ImageEditHelper$Previews$Preview$loadBitmap$1> continuation) {
        super(2, continuation);
        this.this$0 = imageEditHelper;
        this.this$1 = preview;
        this.this$2 = previews;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ImageEditHelper$Previews$Preview$loadBitmap$1 imageEditHelper$Previews$Preview$loadBitmap$1 = new ImageEditHelper$Previews$Preview$loadBitmap$1(this.this$0, this.this$1, this.this$2, continuation);
        imageEditHelper$Previews$Preview$loadBitmap$1.L$0 = obj;
        return imageEditHelper$Previews$Preview$loadBitmap$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x014b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x014c  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 343
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper$Previews$Preview$loadBitmap$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
