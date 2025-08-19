package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.synccommand;

import com.bytedance.sync.SyncBiz;
import com.bytedance.sync.SyncSDK;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.synccommand.SearchAiByteSyncCommandModule$onAllModulesAttached$1", f = "SearchAiByteSyncCommandModule.kt", i = {}, l = {66}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class SearchAiByteSyncCommandModule$onAllModulesAttached$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ SyncBiz $receiveSearchStreamData;
    public int label;
    public final /* synthetic */ SearchAiByteSyncCommandModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAiByteSyncCommandModule$onAllModulesAttached$1(SearchAiByteSyncCommandModule searchAiByteSyncCommandModule, SyncBiz syncBiz, Continuation<? super SearchAiByteSyncCommandModule$onAllModulesAttached$1> continuation) {
        super(2, continuation);
        this.this$0 = searchAiByteSyncCommandModule;
        this.$receiveSearchStreamData = syncBiz;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SearchAiByteSyncCommandModule$onAllModulesAttached$1(this.this$0, this.$receiveSearchStreamData, continuation);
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
            this.label = 1;
            if (DelayKt.delay(100L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        this.this$0.f = SyncSDK.registerBusiness(this.$receiveSearchStreamData);
        return Unit.INSTANCE;
    }
}
