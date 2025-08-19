package com.ss.android.ugc.aweme.tools.beauty.manager;

import X.C1389700m9t;
import X.InterfaceC1392940mF7;
import com.ss.android.ugc.aweme.tools.beauty.BeautyCategory;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.beauty.manager.PrimaryPanelBeautySource$sendRequest$1$onSuccess$1$1$1", f = "PrimaryPanelBeautySource.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes24.dex */
public final class PrimaryPanelBeautySource$sendRequest$1$onSuccess$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<BeautyCategory> $categories;
    public final /* synthetic */ InterfaceC1392940mF7 $listener;
    public final /* synthetic */ String $panel;
    public int label;
    public final /* synthetic */ PrimaryPanelBeautySource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrimaryPanelBeautySource$sendRequest$1$onSuccess$1$1$1(PrimaryPanelBeautySource primaryPanelBeautySource, List<BeautyCategory> list, String str, InterfaceC1392940mF7 interfaceC1392940mF7, Continuation<? super PrimaryPanelBeautySource$sendRequest$1$onSuccess$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = primaryPanelBeautySource;
        this.$categories = list;
        this.$panel = str;
        this.$listener = interfaceC1392940mF7;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PrimaryPanelBeautySource$sendRequest$1$onSuccess$1$1$1(this.this$0, this.$categories, this.$panel, this.$listener, continuation);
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
            PrimaryPanelBeautySource primaryPanelBeautySource = this.this$0;
            primaryPanelBeautySource.LJIJJ = false;
            primaryPanelBeautySource.LJJLL(this.$categories);
            C1389700m9t.LIZIZ(0, this.$panel, "success");
            InterfaceC1392940mF7 interfaceC1392940mF7 = this.$listener;
            if (interfaceC1392940mF7 != null) {
                interfaceC1392940mF7.onSuccess(this.$categories);
                return Unit.INSTANCE;
            }
            return null;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
