package com.bytedance.oscar.channel;

import Y.AObjectS737S0100000_12;
import android.graphics.Bitmap;
import android.util.Base64;
import com.bytedance.oscar.channel.model.BDRRUITouch;
import java.io.ByteArrayOutputStream;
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

@DebugMetadata(c = "com.bytedance.oscar.channel.CmdManager$onViewTouchDownAfter$1$invoke$1", f = "CmdManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class CmdManager$onViewTouchDownAfter$1$invoke$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Bitmap $bitmap;
    public int label;
    public CoroutineScope p$;
    public final /* synthetic */ AObjectS737S0100000_12 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CmdManager$onViewTouchDownAfter$1$invoke$1(AObjectS737S0100000_12 aObjectS737S0100000_12, Bitmap bitmap, Continuation continuation) {
        super(2, continuation);
        this.this$0 = aObjectS737S0100000_12;
        this.$bitmap = bitmap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CmdManager$onViewTouchDownAfter$1$invoke$1 cmdManager$onViewTouchDownAfter$1$invoke$1 = new CmdManager$onViewTouchDownAfter$1$invoke$1(this.this$0, this.$bitmap, continuation);
        cmdManager$onViewTouchDownAfter$1$invoke$1.p$ = (CoroutineScope) obj;
        return cmdManager$onViewTouchDownAfter$1$invoke$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            this.$bitmap.compress(Bitmap.CompressFormat.WEBP, 20, byteArrayOutputStream);
            this.$bitmap.recycle();
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            BDRRUITouch bDRRUITouch = (BDRRUITouch) this.this$0.l0;
            String strEncodeToString = Base64.encodeToString(byteArray, 0);
            Intrinsics.checkExpressionValueIsNotNull(strEncodeToString, "Base64.encodeToString(byteArray, Base64.DEFAULT)");
            bDRRUITouch.setWindowSnapShot(strEncodeToString);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
