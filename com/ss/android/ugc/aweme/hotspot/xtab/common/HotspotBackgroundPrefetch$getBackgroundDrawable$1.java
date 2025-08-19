package com.ss.android.ugc.aweme.hotspot.xtab.common;

import X.InterfaceC547840LTv;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.hotspot.utils.HotSpotChannelBackgroundUtil;
import com.ss.android.ugc.aweme.hotspot.xtab.common.HotspotBackgroundPrefetch;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.hotspot.xtab.common.HotspotBackgroundPrefetch$getBackgroundDrawable$1", f = "HotspotBackgroundPrefetch.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class HotspotBackgroundPrefetch$getBackgroundDrawable$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC547840LTv $backgroundDrawableListener;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotspotBackgroundPrefetch$getBackgroundDrawable$1(InterfaceC547840LTv interfaceC547840LTv, Continuation<? super HotspotBackgroundPrefetch$getBackgroundDrawable$1> continuation) {
        super(2, continuation);
        this.$backgroundDrawableListener = interfaceC547840LTv;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HotspotBackgroundPrefetch$getBackgroundDrawable$1(this.$backgroundDrawableListener, continuation);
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
            synchronized (Reflection.getOrCreateKotlinClass(HotspotBackgroundPrefetch.class)) {
                if (HotspotBackgroundPrefetch.LIZIZ == null) {
                    HotspotBackgroundPrefetch hotspotBackgroundPrefetch = HotspotBackgroundPrefetch.LIZ;
                    Keva keva = HotSpotChannelBackgroundUtil.LIZ;
                    HotspotBackgroundPrefetch.LIZIZ = HotSpotChannelBackgroundUtil.LIZJ(AppContextManager.INSTANCE.getApplicationContext());
                }
            }
            final InterfaceC547840LTv interfaceC547840LTv = this.$backgroundDrawableListener;
            if (interfaceC547840LTv != null) {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "HotspotBackgroundPrefetch$getBackgroundDrawable$1_invokeSuspend");
                Boxing.boxBoolean(transmitHandler.post(new Runnable() { // from class: X.0LTu
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        interfaceC547840LTv.LIZ(HotspotBackgroundPrefetch.LIZIZ);
                    }
                }));
            }
            ALog.i("HotspotBackgroundPrefetch", "getBackgroundDrawable runBlocking");
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
