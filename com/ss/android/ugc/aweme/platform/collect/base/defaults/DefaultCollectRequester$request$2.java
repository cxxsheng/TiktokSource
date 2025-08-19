package com.ss.android.ugc.aweme.platform.collect.base.defaults;

import X.InterfaceC1340790kt0;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final /* synthetic */ class DefaultCollectRequester$request$2 extends FunctionReferenceImpl implements Function2<Boolean, Exception, Unit> {
    public final /* synthetic */ DefaultCollectRequester<InterfaceC1340790kt0, Object> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultCollectRequester$request$2(DefaultCollectRequester<InterfaceC1340790kt0, Object> defaultCollectRequester) {
        super(2, Intrinsics.Kotlin.class, "onRequestFail", "request$onRequestFail(Lcom/ss/android/ugc/aweme/platform/collect/base/defaults/DefaultCollectRequester;ZLjava/lang/Exception;)V", 0);
        this.this$0 = defaultCollectRequester;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Exception exc) {
        invoke(bool.booleanValue(), exc);
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z, Exception p1) {
        Intrinsics.checkNotNullParameter(p1, "p1");
        DefaultCollectRequester<InterfaceC1340790kt0, Object> defaultCollectRequester = this.this$0;
        Boolean bool = defaultCollectRequester.LIZJ;
        if (bool != null) {
            bool.booleanValue();
            Function2<? super Boolean, ? super Exception, Unit> function2 = defaultCollectRequester.LJ;
            if (function2 != null) {
                function2.invoke(Boolean.valueOf(z), p1);
            }
        }
        defaultCollectRequester.LIZJ = null;
        defaultCollectRequester.LIZIZ = null;
    }
}
