package com.ss.android.ecom.pigeon;

import X.InterfaceC1099990ecc;
import com.ss.android.ecom.pigeon.conv.PigeonChannelService;
import com.ss.android.ecom.pigeon.conv.channel.AbsPigeonChannel;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ecom.pigeon.BasePigeonSDKClient$runLogin$2$taskGroup$3", f = "BasePigeonSDKClient.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class BasePigeonSDKClient$runLogin$2$taskGroup$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ BasePigeonSDKClient this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasePigeonSDKClient$runLogin$2$taskGroup$3(BasePigeonSDKClient basePigeonSDKClient, Continuation<? super BasePigeonSDKClient$runLogin$2$taskGroup$3> continuation) {
        super(2, continuation);
        this.this$0 = basePigeonSDKClient;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BasePigeonSDKClient$runLogin$2$taskGroup$3(this.this$0, continuation);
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
            PigeonChannelService channelService = this.this$0.getChannelService();
            synchronized (channelService) {
                channelService.LJI = true;
                Iterator it = ((LinkedHashMap) channelService.LJFF).entrySet().iterator();
                while (it.hasNext()) {
                    ((AbsPigeonChannel) ((Map.Entry) it.next()).getValue()).onStart();
                }
            }
            ((InterfaceC1099990ecc) channelService.LJII.getValue()).start();
            ((InterfaceC1099990ecc) channelService.LJIIIIZZ.getValue()).start();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
