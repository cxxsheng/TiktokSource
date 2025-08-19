package com.bytedance.android.xr.ringtone.ui.viewmodel;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.music.model.Music;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.xr.ringtone.ui.viewmodel.XrRingToneMediatorViewModel$collectMusic$1", f = "XrRingToneMediatorViewModel.kt", i = {}, l = {79}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class XrRingToneMediatorViewModel$collectMusic$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $collect;
    public final /* synthetic */ Music $music;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XrRingToneMediatorViewModel$collectMusic$1(Music music, boolean z, Continuation<? super XrRingToneMediatorViewModel$collectMusic$1> continuation) {
        super(2, continuation);
        this.$music = music;
        this.$collect = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new XrRingToneMediatorViewModel$collectMusic$1(this.$music, this.$collect, continuation);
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
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            XrRingToneMediatorViewModel$collectMusic$1$result$1 xrRingToneMediatorViewModel$collectMusic$1$result$1 = new XrRingToneMediatorViewModel$collectMusic$1$result$1(this.$music, this.$collect, null);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, xrRingToneMediatorViewModel$collectMusic$1$result$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        obj.getClass();
        return Unit.INSTANCE;
    }
}
