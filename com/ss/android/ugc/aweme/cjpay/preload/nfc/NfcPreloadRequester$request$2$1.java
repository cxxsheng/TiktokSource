package com.ss.android.ugc.aweme.cjpay.preload.nfc;

import X.C0LRD;
import X.C0LRF;
import X.C0LRG;
import X.C0LRH;
import androidx.core.view.MotionEventCompat;
import com.bytedance.caijing.sdk.infra.base.api.ttnet.TTNetService;
import com.bytedance.ies.abmock.SettingsManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.cjpay.preload.nfc.NfcPreloadRequester$request$2$1", f = "NfcPreloadRequester.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_11}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class NfcPreloadRequester$request$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0LRD $callback;
    public int label;
    public final /* synthetic */ NfcPreloadRequester this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NfcPreloadRequester$request$2$1(NfcPreloadRequester nfcPreloadRequester, C0LRD c0lrd, Continuation<? super NfcPreloadRequester$request$2$1> continuation) {
        super(2, continuation);
        this.this$0 = nfcPreloadRequester;
        this.$callback = c0lrd;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NfcPreloadRequester$request$2$1(this.this$0, this.$callback, continuation);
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
            NfcPreloadRequester nfcPreloadRequester = this.this$0;
            this.label = 1;
            obj = nfcPreloadRequester.LIZ(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C0LRF c0lrf = (C0LRF) obj;
        SettingsManager settingsManager = SettingsManager.getInstance();
        C0LRG c0lrg = C0LRH.LIZ;
        C0LRG c0lrg2 = (C0LRG) settingsManager.getValueSafely("cj_nfc_config", C0LRG.class, c0lrg);
        if (c0lrg2 != null) {
            c0lrg = c0lrg2;
        }
        if (c0lrg.LIZJ()) {
            NfcPreloadRequester nfcPreloadRequester2 = this.this$0;
            ((TTNetService) nfcPreloadRequester2.LIZJ.getValue()).postJsonTTNetHighPriority(c0lrf.LIZ, c0lrf.LIZIZ, c0lrf.LIZJ, c0lrf.LIZLLL, 5242880, this.$callback);
        } else {
            NfcPreloadRequester nfcPreloadRequester3 = this.this$0;
            ((TTNetService) nfcPreloadRequester3.LIZJ.getValue()).postJsonTTNet(c0lrf.LIZ, c0lrf.LIZIZ, c0lrf.LIZJ, c0lrf.LIZLLL, 5242880, this.$callback);
        }
        return Unit.INSTANCE;
    }
}
