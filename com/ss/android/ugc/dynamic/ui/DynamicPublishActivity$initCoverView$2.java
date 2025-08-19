package com.ss.android.ugc.dynamic.ui;

import X.C427970GjY;
import android.graphics.Bitmap;
import com.facebook.drawee.view.DraweeView;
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

@DebugMetadata(c = "com.ss.android.ugc.dynamic.ui.DynamicPublishActivity$initCoverView$2", f = "DynamicPublishActivity.kt", i = {0}, l = {362, 363}, m = "invokeSuspend", n = {"videoPath"}, s = {"L$1"})
/* loaded from: classes2.dex */
public final class DynamicPublishActivity$initCoverView$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public final /* synthetic */ DynamicPublishActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicPublishActivity$initCoverView$2(DynamicPublishActivity dynamicPublishActivity, Continuation<? super DynamicPublishActivity$initCoverView$2> continuation) {
        super(2, continuation);
        this.this$0 = dynamicPublishActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DynamicPublishActivity$initCoverView$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        DynamicPublishActivity dynamicPublishActivity;
        String str;
        DraweeView draweeView;
        DraweeView draweeView2;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    draweeView2 = (DraweeView) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    draweeView2.setImageBitmap((Bitmap) obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            draweeView = (DraweeView) this.L$2;
            str = (String) this.L$1;
            dynamicPublishActivity = (DynamicPublishActivity) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            dynamicPublishActivity = this.this$0;
            str = dynamicPublishActivity.f13799t;
            if (str != null) {
                Object value = dynamicPublishActivity.i.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                draweeView = (DraweeView) value;
                this.L$0 = dynamicPublishActivity;
                this.L$1 = str;
                this.L$2 = draweeView;
                this.label = 1;
                obj = C427970GjY.LIZ(str, Bitmap.Config.ARGB_8888, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        draweeView.setImageBitmap((Bitmap) obj);
        Object value2 = dynamicPublishActivity.j.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        draweeView2 = (DraweeView) value2;
        this.L$0 = draweeView2;
        this.L$1 = null;
        this.L$2 = null;
        this.label = 2;
        obj = C427970GjY.LIZ(str, Bitmap.Config.ARGB_8888, this);
        if (obj == coroutine_suspended) {
            return coroutine_suspended;
        }
        draweeView2.setImageBitmap((Bitmap) obj);
        return Unit.INSTANCE;
    }
}
