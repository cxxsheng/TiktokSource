package com.ss.android.ugc.aweme.homepage.dot.utils;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.dot.utils.BadgeStyleColorUtil$getActivityBitmap$2$2", f = "BadgeStyleColorUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class BadgeStyleColorUtil$getActivityBitmap$2$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
    public final /* synthetic */ Bitmap $bitmap;
    public final /* synthetic */ View $decorView;
    public final /* synthetic */ Rect $rect;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BadgeStyleColorUtil$getActivityBitmap$2$2(Bitmap bitmap, Rect rect, View view, Continuation<? super BadgeStyleColorUtil$getActivityBitmap$2$2> continuation) {
        super(2, continuation);
        this.$bitmap = bitmap;
        this.$rect = rect;
        this.$decorView = view;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BadgeStyleColorUtil$getActivityBitmap$2$2(this.$bitmap, this.$rect, this.$decorView, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Canvas canvas = new Canvas(this.$bitmap);
            Rect rect = this.$rect;
            canvas.translate(-rect.left, -rect.top);
            this.$decorView.draw(canvas);
            return this.$bitmap;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
