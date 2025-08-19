package com.ss.android.ugc.aweme.tools.infini.aienhance.apply;

import X.C1G59;
import X.C765390TtW;
import android.graphics.Bitmap;
import android.graphics.Rect;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.aienhance.apply.AiEnhanceApplyComponent$prepareSwipeAnimation$previewBitmap$1", f = "AiEnhanceApplyComponent.kt", i = {}, l = {324, 326}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class AiEnhanceApplyComponent$prepareSwipeAnimation$previewBitmap$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
    public final /* synthetic */ Rect $surfaceRect;
    public int label;
    public final /* synthetic */ AiEnhanceApplyComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiEnhanceApplyComponent$prepareSwipeAnimation$previewBitmap$1(AiEnhanceApplyComponent aiEnhanceApplyComponent, Rect rect, Continuation<? super AiEnhanceApplyComponent$prepareSwipeAnimation$previewBitmap$1> continuation) {
        super(2, continuation);
        this.this$0 = aiEnhanceApplyComponent;
        this.$surfaceRect = rect;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AiEnhanceApplyComponent$prepareSwipeAnimation$previewBitmap$1(this.this$0, this.$surfaceRect, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                return obj;
            }
        } else {
            ResultKt.throwOnFailure(obj);
            if (Intrinsics.areEqual(this.this$0.j.getStyle(), "adjust_bar")) {
                AiEnhanceApplyComponent aiEnhanceApplyComponent = this.this$0;
                Rect rect = this.$surfaceRect;
                this.label = 1;
                obj = aiEnhanceApplyComponent.u0(rect, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                AiEnhanceApplyComponent aiEnhanceApplyComponent2 = this.this$0;
                Rect rect2 = this.$surfaceRect;
                this.label = 2;
                obj = aiEnhanceApplyComponent2.t0().r5().getEditor().LJIJJ.invoke().LJ().LJJIFFI(rect2.width());
                if (obj == null) {
                    C1G59.LJI(C765390TtW.LIZIZ, "[getEditorCurrentFrame] error currDisplayImage is null");
                    obj = null;
                }
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return obj;
    }
}
