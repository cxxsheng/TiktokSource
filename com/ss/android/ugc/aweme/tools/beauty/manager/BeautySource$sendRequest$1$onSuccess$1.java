package com.ss.android.ugc.aweme.tools.beauty.manager;

import X.InterfaceC1392940mF7;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.beauty.manager.BeautySource$sendRequest$1$onSuccess$1", f = "BeautySource.kt", i = {0}, l = {637}, m = "invokeSuspend", n = {"categories"}, s = {"L$2"})
/* loaded from: classes24.dex */
public final class BeautySource$sendRequest$1$onSuccess$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC1392940mF7 $listener;
    public final /* synthetic */ String $panel;
    public final /* synthetic */ EffectChannelResponse $response;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public final /* synthetic */ BeautySource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BeautySource$sendRequest$1$onSuccess$1(EffectChannelResponse effectChannelResponse, String str, InterfaceC1392940mF7 interfaceC1392940mF7, BeautySource beautySource, Continuation<? super BeautySource$sendRequest$1$onSuccess$1> continuation) {
        super(2, continuation);
        this.$response = effectChannelResponse;
        this.$panel = str;
        this.$listener = interfaceC1392940mF7;
        this.this$0 = beautySource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BeautySource$sendRequest$1$onSuccess$1(this.$response, this.$panel, this.$listener, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:126:0x0407, code lost:
    
        if (r7.LIZIZ(r1, r3) == false) goto L127;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v28, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v11, types: [java.util.List] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r104) {
        /*
            Method dump skipped, instructions count: 1363
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.beauty.manager.BeautySource$sendRequest$1$onSuccess$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
