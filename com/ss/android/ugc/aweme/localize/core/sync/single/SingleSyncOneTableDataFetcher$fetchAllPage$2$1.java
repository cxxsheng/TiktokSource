package com.ss.android.ugc.aweme.localize.core.sync.single;

import X.C377080Ejf;
import X.C377100Ejh;
import X.C377120Ejj;
import X.C377190Ejq;
import com.mp4parser.iso14496.part15.SyncSampleEntry;
import com.ss.android.ugc.aweme.localize.core.sync.network.LocalizeNetRepo;
import com.ss.android.ugc.aweme.localize.data.network.model.LocalizeSingleSyncResponse;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.localize.core.sync.single.SingleSyncOneTableDataFetcher$fetchAllPage$2$1", f = "SingleSyncOneTableDataFetcher.kt", i = {}, l = {134}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class SingleSyncOneTableDataFetcher$fetchAllPage$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LocalizeSingleSyncResponse>, Object> {
    public final /* synthetic */ C377190Ejq $param;
    public final /* synthetic */ String $targetUid;
    public int label;
    public final /* synthetic */ SingleSyncOneTableDataFetcher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleSyncOneTableDataFetcher$fetchAllPage$2$1(C377190Ejq c377190Ejq, SingleSyncOneTableDataFetcher singleSyncOneTableDataFetcher, String str, Continuation<? super SingleSyncOneTableDataFetcher$fetchAllPage$2$1> continuation) {
        super(2, continuation);
        this.$param = c377190Ejq;
        this.this$0 = singleSyncOneTableDataFetcher;
        this.$targetUid = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SingleSyncOneTableDataFetcher$fetchAllPage$2$1(this.$param, this.this$0, this.$targetUid, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super LocalizeSingleSyncResponse> continuation) {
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
            LocalizeNetRepo localizeNetRepo = LocalizeNetRepo.LIZ;
            C377190Ejq c377190Ejq = this.$param;
            String str = this.this$0.LIZ;
            this.label = 1;
            obj = localizeNetRepo.LJ(str, c377190Ejq, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C377100Ejh.LIZ((C377120Ejj) obj, new C377080Ejf(SyncSampleEntry.TYPE, this.$targetUid));
        return obj;
    }
}
