package com.larus.business.markdown.impl;

import X.C2300121Etr;
import X.InterfaceC2299871EtS;
import android.app.Application;
import com.larus.business.markdown.api.extplugin.latex.ILatexPluginKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.larus.business.markdown.impl.MarkdownServiceImpl$init$1$1", f = "MarkdownServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes46.dex */
public final class MarkdownServiceImpl$init$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Application $context;
    public int label;
    public final /* synthetic */ MarkdownServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MarkdownServiceImpl$init$1$1(Application application, MarkdownServiceImpl markdownServiceImpl, Continuation<? super MarkdownServiceImpl$init$1$1> continuation) {
        super(2, continuation);
        this.$context = application;
        this.this$0 = markdownServiceImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MarkdownServiceImpl$init$1$1(this.$context, this.this$0, continuation);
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
            InterfaceC2299871EtS interfaceC2299871EtS = (InterfaceC2299871EtS) ILatexPluginKt.LIZ.getValue();
            if (interfaceC2299871EtS != null) {
                interfaceC2299871EtS.init(this.$context);
            }
            if (this.this$0.getMarkdownConfigManager().LIZIZ().enablePreheatMarkdown()) {
                C2300121Etr.LJII(this.this$0.getMarkdownConfigManager(), "");
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
