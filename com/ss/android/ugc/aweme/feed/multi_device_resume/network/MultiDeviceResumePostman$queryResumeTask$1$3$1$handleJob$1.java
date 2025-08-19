package com.ss.android.ugc.aweme.feed.multi_device_resume.network;

import X.C1679440thD;
import X.InterfaceC1679430thC;
import com.ss.android.ugc.aweme.feed.multi_device_resume.ab.MultiDeviceResumeNewExperiment;
import com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeUtils;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.multi_device_resume.network.MultiDeviceResumePostman$queryResumeTask$1$3$1$handleJob$1", f = "MultiDeviceResumePostman.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes28.dex */
public final class MultiDeviceResumePostman$queryResumeTask$1$3$1$handleJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    public final /* synthetic */ C1679440thD $info;
    public final /* synthetic */ InterfaceC1679430thC $receiver;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiDeviceResumePostman$queryResumeTask$1$3$1$handleJob$1(InterfaceC1679430thC interfaceC1679430thC, C1679440thD c1679440thD, Continuation<? super MultiDeviceResumePostman$queryResumeTask$1$3$1$handleJob$1> continuation) {
        super(2, continuation);
        this.$receiver = interfaceC1679430thC;
        this.$info = c1679440thD;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MultiDeviceResumePostman$queryResumeTask$1$3$1$handleJob$1(this.$receiver, this.$info, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            MultiDeviceResumeUtils.LJII("查询到长连接消息，插入视频并继续播放");
            InterfaceC1679430thC interfaceC1679430thC = this.$receiver;
            C1679440thD c1679440thD = this.$info;
            if (MultiDeviceResumeNewExperiment.LIZJ() && MultiDeviceResumeNewExperiment.LIZ()) {
                z = true;
            } else {
                z = false;
            }
            return Boxing.boxBoolean(interfaceC1679430thC.LIZIZ(c1679440thD, z));
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
