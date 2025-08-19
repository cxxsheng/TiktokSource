package com.ss.android.ugc.aweme.cjpay.preload.nfc;

import X.C0LQS;
import X.C0LR1;
import X.C558630Loo;
import android.content.Intent;
import androidx.core.view.MotionEventCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ttcjpaysdk.code.common.nfc.NfcAction;
import com.bytedance.ttcjpaysdk.code.common.nfc.NfcRouteData;
import com.ss.android.ugc.aweme.cjpay.preload.nfc.pay.NfcPayPreloadProcessor;
import com.ss.android.ugc.aweme.cjpay.preload.nfc.processor.AbsNfcPreloadProcessor;
import com.ss.android.ugc.aweme.cjpay.preload.nfc.rdt.NfcRdtPreloadProcessor;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.SharedFlowKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.cjpay.preload.nfc.NfcPreloadHelper$preload$1", f = "NfcPreloadHelper.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_16}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class NfcPreloadHelper$preload$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Intent $intent;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NfcPreloadHelper$preload$1(Intent intent, Continuation<? super NfcPreloadHelper$preload$1> continuation) {
        super(2, continuation);
        this.$intent = intent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NfcPreloadHelper$preload$1(this.$intent, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        NfcAction next;
        AbsNfcPreloadProcessor nfcPayPreloadProcessor;
        Object objLJIIIIZZ;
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
            C0LR1 c0lr1 = NfcPreloadHelper.LIZ;
            Intent intent = this.$intent;
            this.label = 1;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preload: intent=");
            sb.append(intent);
            String strRelease = StringBuilderCache.release(sb);
            CoroutineScope coroutineScope = NfcPreloadHelper.LIZIZ;
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new NfcPreloadHelper$logIAsync$1(strRelease, null), 3, null);
            C558630Loo.LIZ.getClass();
            NfcRouteData nfcRouteDataLIZIZ = C558630Loo.LIZIZ(intent);
            if (nfcRouteDataLIZIZ == null) {
                NfcPreloadHelper.LIZ("preload fail: nfcRouteData is null");
                objLJIIIIZZ = Unit.INSTANCE;
            } else {
                Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
                NfcAction.Companion companion = NfcAction.Companion;
                String action = nfcRouteDataLIZIZ.getAction();
                companion.getClass();
                Intrinsics.checkNotNullParameter(action, "action");
                Iterator<NfcAction> it = NfcAction.getEntries().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(next.getAction(), action)) {
                            break;
                        }
                    } else {
                        next = NfcAction.UNKNOWN;
                        break;
                    }
                }
                int i2 = C0LQS.LIZ[next.ordinal()];
                if (i2 != 1) {
                    if (i2 != 2) {
                        NfcPreloadHelper.LIZ("preload fail: processor is null");
                        objLJIIIIZZ = Unit.INSTANCE;
                    } else {
                        nfcPayPreloadProcessor = new NfcRdtPreloadProcessor(nfcRouteDataLIZIZ, coroutineScope);
                    }
                } else {
                    nfcPayPreloadProcessor = new NfcPayPreloadProcessor(nfcRouteDataLIZIZ, coroutineScope);
                }
                String strLJ = nfcPayPreloadProcessor.LJ();
                if (strLJ == null) {
                    strLJ = "";
                }
                NfcPreloadHelper.LIZ = new C0LR1(strLJ, SharedFlowKt.MutableSharedFlow$default(4, 0, null, 6, null));
                BuildersKt__Builders_commonKt.launch$default(NfcPreloadHelper.LIZIZ, null, null, new NfcPreloadHelper$observePreloadState$1(null), 3, null);
                objLJIIIIZZ = AbsNfcPreloadProcessor.LJIIIIZZ(nfcPayPreloadProcessor, new NfcPreloadHelper$realPreload$2(null), this);
                if (objLJIIIIZZ != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objLJIIIIZZ = Unit.INSTANCE;
                }
            }
            if (objLJIIIIZZ == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
