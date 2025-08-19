package com.bytedance.ies.argus.plugin;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.ies.argus.plugin.PluginManager$setupPlugin$1", f = "PluginManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class PluginManager$setupPlugin$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ ISecurePlugin<?> $plugin;
    public int label;
    public final /* synthetic */ PluginManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PluginManager$setupPlugin$1(ISecurePlugin<?> iSecurePlugin, PluginManager pluginManager, Continuation<? super PluginManager$setupPlugin$1> continuation) {
        super(2, continuation);
        this.$plugin = iSecurePlugin;
        this.this$0 = pluginManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PluginManager$setupPlugin$1(this.$plugin, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$plugin.LIZJ()) {
                PluginManager pluginManager = this.this$0;
                ISecurePlugin<?> iSecurePlugin = this.$plugin;
                pluginManager.LIZJ.put(iSecurePlugin.LIZIZ(), iSecurePlugin);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
