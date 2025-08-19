package com.ss.android.ugc.aweme.lvideo.theater.method;

import X.C523320KXn;
import X.InterfaceC523340KXp;
import android.graphics.Bitmap;
import androidx.core.view.ViewCompat;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.lvideo.theater.utils.ColorHelper;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.method.CalculateColorMethod$handle$1$1$1$onSuccess$1", f = "CalculateColorMethod.kt", i = {}, l = {57}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class CalculateColorMethod$handle$1$1$1$onSuccess$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Bitmap $bitmap;
    public final /* synthetic */ CompletionBlock<InterfaceC523340KXp> $callback;
    public final /* synthetic */ UrlModel $imageModel;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CalculateColorMethod$handle$1$1$1$onSuccess$1(Bitmap bitmap, UrlModel urlModel, CompletionBlock<InterfaceC523340KXp> completionBlock, Continuation<? super CalculateColorMethod$handle$1$1$1$onSuccess$1> continuation) {
        super(2, continuation);
        this.$bitmap = bitmap;
        this.$imageModel = urlModel;
        this.$callback = completionBlock;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CalculateColorMethod$handle$1$1$1$onSuccess$1(this.$bitmap, this.$imageModel, this.$callback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            Bitmap bitmap = this.$bitmap;
            this.label = 1;
            obj = ColorHelper.LIZ(bitmap, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        int iIntValue = ((Number) obj).intValue();
        HashMap<String, Integer> map = C523320KXn.LIZ;
        String uri = this.$imageModel.getUri();
        if (uri == null) {
            uri = "";
        }
        map.put(uri, Boxing.boxInt(iIntValue));
        InterfaceC523340KXp interfaceC523340KXp = (InterfaceC523340KXp) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC523340KXp.class));
        String str = String.format("#%06X", Arrays.copyOf(new Object[]{Boxing.boxInt(iIntValue & ViewCompat.MEASURED_SIZE_MASK)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        interfaceC523340KXp.setColorStr(str);
        CompletionBlock.DefaultImpls.onSuccess$default(this.$callback, interfaceC523340KXp, null, 2, null);
        return Unit.INSTANCE;
    }
}
