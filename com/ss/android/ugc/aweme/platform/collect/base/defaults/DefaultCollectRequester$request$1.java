package com.ss.android.ugc.aweme.platform.collect.base.defaults;

import X.InterfaceC1340790kt0;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final /* synthetic */ class DefaultCollectRequester$request$1 extends FunctionReferenceImpl implements Function2<Boolean, Object, Unit> {
    public final /* synthetic */ InterfaceC1340790kt0 $collectData;
    public final /* synthetic */ String $enterFrom;
    public final /* synthetic */ DefaultCollectRequester<InterfaceC1340790kt0, Object> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultCollectRequester$request$1(DefaultCollectRequester<InterfaceC1340790kt0, Object> defaultCollectRequester, InterfaceC1340790kt0 interfaceC1340790kt0, String str) {
        super(2, Intrinsics.Kotlin.class, "onRequestSuccess", "request$onRequestSuccess(Lcom/ss/android/ugc/aweme/platform/collect/base/defaults/DefaultCollectRequester;Lcom/ss/android/ugc/aweme/platform/collect/base/ICollectData;Ljava/lang/String;ZLjava/lang/Object;)V", 0);
        this.this$0 = defaultCollectRequester;
        this.$collectData = interfaceC1340790kt0;
        this.$enterFrom = str;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Object obj) {
        invoke(bool.booleanValue(), obj);
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z, Object obj) {
        DefaultCollectRequester<InterfaceC1340790kt0, Object> defaultCollectRequester = this.this$0;
        InterfaceC1340790kt0 interfaceC1340790kt0 = this.$collectData;
        String str = this.$enterFrom;
        Boolean bool = defaultCollectRequester.LIZIZ;
        if (bool != null && !Intrinsics.areEqual(bool, defaultCollectRequester.LIZJ)) {
            defaultCollectRequester.LIZJ = null;
            Boolean bool2 = defaultCollectRequester.LIZIZ;
            if (bool2 != null) {
                boolean zBooleanValue = bool2.booleanValue();
                defaultCollectRequester.LIZIZ = null;
                defaultCollectRequester.LIZIZ(interfaceC1340790kt0, str, zBooleanValue);
            }
        } else {
            defaultCollectRequester.LIZJ = null;
        }
        Function2<? super Boolean, ? super Object, Unit> function2 = defaultCollectRequester.LIZLLL;
        if (function2 != null) {
            function2.invoke(Boolean.valueOf(z), obj);
        }
    }
}
