package io.github.alexzhirkevich.compottie;

import X.C0EV9;
import androidx.core.view.MotionEventCompat;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "io.github.alexzhirkevich.compottie.ResourcesAssetsManagerKt$rememberResourcesAssetsManager$1$1", f = "ResourcesAssetsManager.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_8}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class ResourcesAssetsManagerKt$rememberResourcesAssetsManager$1$1 extends SuspendLambda implements Function2<String, Continuation<? super byte[]>, Object> {
    public final /* synthetic */ C0EV9<Function2<String, Continuation<? super byte[]>, Object>> $updatedReadBytes$delegate;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ResourcesAssetsManagerKt$rememberResourcesAssetsManager$1$1(C0EV9<? extends Function2<? super String, ? super Continuation<? super byte[]>, ? extends Object>> c0ev9, Continuation<? super ResourcesAssetsManagerKt$rememberResourcesAssetsManager$1$1> continuation) {
        super(2, continuation);
        this.$updatedReadBytes$delegate = c0ev9;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ResourcesAssetsManagerKt$rememberResourcesAssetsManager$1$1 resourcesAssetsManagerKt$rememberResourcesAssetsManager$1$1 = new ResourcesAssetsManagerKt$rememberResourcesAssetsManager$1$1(this.$updatedReadBytes$delegate, continuation);
        resourcesAssetsManagerKt$rememberResourcesAssetsManager$1$1.L$0 = obj;
        return resourcesAssetsManagerKt$rememberResourcesAssetsManager$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(String str, Continuation<? super byte[]> continuation) {
        return ((BaseContinuationImpl) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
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
            Object obj2 = this.L$0;
            Function2 value = this.$updatedReadBytes$delegate.getValue();
            this.label = 1;
            obj = value.invoke(obj2, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
