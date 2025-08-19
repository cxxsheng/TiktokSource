package com.ss.android.ugc.aweme.feed.vr.detail.quick;

import X.C0LZ8;
import X.C0Y59;
import X.C872460Y4j;
import X.InterfaceC1684230tow;
import com.ss.android.ugc.aweme.feed.vr.detail.view.VRDetailHeadPoseView;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.vr.detail.quick.VRDetailPlayerPresenter$doAfterSurfaceAvailable$2", f = "VRDetailPlayerPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class VRDetailPlayerPresenter$doAfterSurfaceAvailable$2 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
    public /* synthetic */ boolean Z$0;
    public int label;
    public final /* synthetic */ C0Y59 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VRDetailPlayerPresenter$doAfterSurfaceAvailable$2(C0Y59 c0y59, Continuation<? super VRDetailPlayerPresenter$doAfterSurfaceAvailable$2> continuation) {
        super(2, continuation);
        this.this$0 = c0y59;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VRDetailPlayerPresenter$doAfterSurfaceAvailable$2 vRDetailPlayerPresenter$doAfterSurfaceAvailable$2 = new VRDetailPlayerPresenter$doAfterSurfaceAvailable$2(this.this$0, continuation);
        vRDetailPlayerPresenter$doAfterSurfaceAvailable$2.Z$0 = ((Boolean) obj).booleanValue();
        return vRDetailPlayerPresenter$doAfterSurfaceAvailable$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
        return invoke(bool.booleanValue(), continuation);
    }

    public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C0LZ8 c0lz8LJI;
        VRDetailHeadPoseView.HeadPoseState headPoseState;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            boolean z = this.Z$0;
            VRDetailHeadPoseView vRDetailHeadPoseView = this.this$0.b.o;
            if (vRDetailHeadPoseView != null) {
                if (z) {
                    headPoseState = VRDetailHeadPoseView.HeadPoseState.FREE;
                } else {
                    headPoseState = VRDetailHeadPoseView.HeadPoseState.FIXED;
                }
                vRDetailHeadPoseView.setState(headPoseState);
            }
            InterfaceC1684230tow interfaceC1684230towLIZ = C872460Y4j.LIZ(this.this$0.getQContext());
            if (interfaceC1684230towLIZ != null && (c0lz8LJI = interfaceC1684230towLIZ.LJI()) != null) {
                c0lz8LJI.LJJJLL(!z);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
