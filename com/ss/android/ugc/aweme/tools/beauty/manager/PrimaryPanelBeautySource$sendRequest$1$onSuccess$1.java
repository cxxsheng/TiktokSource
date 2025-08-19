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

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.beauty.manager.PrimaryPanelBeautySource$sendRequest$1$onSuccess$1", f = "PrimaryPanelBeautySource.kt", i = {0}, l = {839}, m = "invokeSuspend", n = {"categories"}, s = {"L$2"})
/* loaded from: classes24.dex */
public final class PrimaryPanelBeautySource$sendRequest$1$onSuccess$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC1392940mF7 $listener;
    public final /* synthetic */ String $panel;
    public final /* synthetic */ EffectChannelResponse $response;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public final /* synthetic */ PrimaryPanelBeautySource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrimaryPanelBeautySource$sendRequest$1$onSuccess$1(EffectChannelResponse effectChannelResponse, String str, InterfaceC1392940mF7 interfaceC1392940mF7, PrimaryPanelBeautySource primaryPanelBeautySource, Continuation<? super PrimaryPanelBeautySource$sendRequest$1$onSuccess$1> continuation) {
        super(2, continuation);
        this.$response = effectChannelResponse;
        this.$panel = str;
        this.$listener = interfaceC1392940mF7;
        this.this$0 = primaryPanelBeautySource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PrimaryPanelBeautySource$sendRequest$1$onSuccess$1(this.$response, this.$panel, this.$listener, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:91:0x03b2  */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.util.List] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r101) {
        /*
            Method dump skipped, instructions count: 1032
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.beauty.manager.PrimaryPanelBeautySource$sendRequest$1$onSuccess$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
