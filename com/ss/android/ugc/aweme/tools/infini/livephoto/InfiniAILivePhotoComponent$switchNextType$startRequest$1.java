package com.ss.android.ugc.aweme.tools.infini.livephoto;

import X.InterfaceC741680SwN;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcLivePhotoInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniAILivePhotoComponent$switchNextType$startRequest$1", f = "InfiniAILivePhotoComponent.kt", i = {}, l = {438}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class InfiniAILivePhotoComponent$switchNextType$startRequest$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $nextType;
    public final /* synthetic */ InterfaceC741680SwN $pack;
    public int label;
    public final /* synthetic */ InfiniAILivePhotoComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniAILivePhotoComponent$switchNextType$startRequest$1(InfiniAILivePhotoComponent infiniAILivePhotoComponent, int i, InterfaceC741680SwN interfaceC741680SwN, Continuation<? super InfiniAILivePhotoComponent$switchNextType$startRequest$1> continuation) {
        super(2, continuation);
        this.this$0 = infiniAILivePhotoComponent;
        this.$nextType = i;
        this.$pack = interfaceC741680SwN;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniAILivePhotoComponent$switchNextType$startRequest$1(this.this$0, this.$nextType, this.$pack, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AigcLivePhotoInfo aigcLivePhotoInfoLJJIIJ;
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
            AigcLivePhotoInfo aigcLivePhotoInfoLJJIIJ2 = CreationReviewerExtKt.LJJIIJ(this.this$0.getCreationData());
            if (aigcLivePhotoInfoLJJIIJ2 != null && aigcLivePhotoInfoLJJIIJ2.getTaskId() != null && (aigcLivePhotoInfoLJJIIJ = CreationReviewerExtKt.LJJIIJ(this.this$0.getCreationData())) != null && aigcLivePhotoInfoLJJIIJ.taskIsError() && this.this$0.getCreationData().realFromDraft()) {
                InfiniAILivePhotoComponent infiniAILivePhotoComponent = this.this$0;
                this.label = 1;
                if (infiniAILivePhotoComponent.s0(true, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        AigcLivePhotoInfo aigcLivePhotoInfoLJJIIJ3 = CreationReviewerExtKt.LJJIIJ(this.this$0.getCreationData());
        if (aigcLivePhotoInfoLJJIIJ3 != null) {
            aigcLivePhotoInfoLJJIIJ3.setMode(this.$nextType);
        }
        InfiniAILivePhotoComponent infiniAILivePhotoComponent2 = this.this$0;
        InterfaceC741680SwN interfaceC741680SwN = this.$pack;
        infiniAILivePhotoComponent2.getClass();
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new InfiniAILivePhotoComponent$sendAigcProcessRequest$1(infiniAILivePhotoComponent2, interfaceC741680SwN, null), 3, null);
        return Unit.INSTANCE;
    }
}
