package com.ss.android.ugc.aweme.choosemusic.fragment;

import X.C532600Knv;
import com.GlobalProxyLancet;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicFragment$adapter$2$1$onLocalClickDelete$2$1", f = "ChooseMusicFragment.kt", i = {}, l = {769}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class ChooseMusicFragment$adapter$2$1$onLocalClickDelete$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C532600Knv $localAudioItemBean;
    public int label;
    public final /* synthetic */ ChooseMusicFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChooseMusicFragment$adapter$2$1$onLocalClickDelete$2$1(ChooseMusicFragment chooseMusicFragment, C532600Knv c532600Knv, Continuation<? super ChooseMusicFragment$adapter$2$1$onLocalClickDelete$2$1> continuation) {
        super(2, continuation);
        this.this$0 = chooseMusicFragment;
        this.$localAudioItemBean = c532600Knv;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChooseMusicFragment$adapter$2$1$onLocalClickDelete$2$1(this.this$0, this.$localAudioItemBean, continuation);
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
            ChooseMusicFragment$adapter$2$1$onLocalClickDelete$2$1$result$1 chooseMusicFragment$adapter$2$1$onLocalClickDelete$2$1$result$1 = new ChooseMusicFragment$adapter$2$1$onLocalClickDelete$2$1$result$1(this.$localAudioItemBean, null);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, chooseMusicFragment$adapter$2$1$onLocalClickDelete$2$1$result$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (((Boolean) obj).booleanValue()) {
            List<C532600Knv> list = this.this$0.KV().p.LIZJ;
            if (list != null) {
                Boxing.boxBoolean(list.remove(this.$localAudioItemBean));
            }
            this.this$0.KV().ll1(false);
        }
        return Unit.INSTANCE;
    }
}
