package com.ss.android.ugc.aweme.cjpay.preload.nfc;

import X.C0LR1;
import com.bytedance.ttcjpaysdk.code.common.nfc.NfcPreloadState;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.cjpay.preload.nfc.NfcPreloadHelper$observePreloadState$1", f = "NfcPreloadHelper.kt", i = {}, l = {77}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class NfcPreloadHelper$observePreloadState$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;

    public NfcPreloadHelper$observePreloadState$1(Continuation<? super NfcPreloadHelper$observePreloadState$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NfcPreloadHelper$observePreloadState$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableSharedFlow<NfcPreloadState> mutableSharedFlow;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            C0LR1 c0lr1 = NfcPreloadHelper.LIZ;
            if (c0lr1 != null && (mutableSharedFlow = c0lr1.LIZIZ) != null) {
                FlowCollector<? super NfcPreloadState> flowCollector = AnonymousClass1.a;
                this.label = 1;
                if (mutableSharedFlow.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                return Unit.INSTANCE;
            }
        }
        throw new KotlinNothingValueException();
    }

    /* renamed from: com.ss.android.ugc.aweme.cjpay.preload.nfc.NfcPreloadHelper$observePreloadState$1$1, reason: invalid class name */
    public static final class AnonymousClass1<T> implements FlowCollector {
        public static final AnonymousClass1<T> a = new AnonymousClass1<>();

        /* JADX WARN: Removed duplicated region for block: B:21:0x005d  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(com.bytedance.ttcjpaysdk.code.common.nfc.NfcPreloadState r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof com.ss.android.ugc.aweme.cjpay.preload.nfc.NfcPreloadHelper$observePreloadState$1$1$emit$1
                if (r0 == 0) goto L5d
                r4 = r7
                com.ss.android.ugc.aweme.cjpay.preload.nfc.NfcPreloadHelper$observePreloadState$1$1$emit$1 r4 = (com.ss.android.ugc.aweme.cjpay.preload.nfc.NfcPreloadHelper$observePreloadState$1$1$emit$1) r4
                int r2 = r4.label
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                r0 = r2 & r1
                if (r0 == 0) goto L5d
                int r2 = r2 - r1
                r4.label = r2
            L12:
                java.lang.Object r1 = r4.result
                java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r4.label
                r2 = 1
                if (r0 == 0) goto L32
                if (r0 != r2) goto L63
                kotlin.ResultKt.throwOnFailure(r1)
            L22:
                java.lang.String r0 = "reset"
                com.ss.android.ugc.aweme.cjpay.preload.nfc.NfcPreloadHelper.LIZ(r0)
                r1 = 0
                com.ss.android.ugc.aweme.cjpay.preload.nfc.NfcPreloadHelper.LIZ = r1
                kotlinx.coroutines.CoroutineScope r0 = com.ss.android.ugc.aweme.cjpay.preload.nfc.NfcPreloadHelper.LIZIZ
                kotlinx.coroutines.CoroutineScopeKt.cancel$default(r0, r1, r2, r1)
            L2f:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L32:
                kotlin.ResultKt.throwOnFailure(r1)
                X.0LR1 r0 = com.ss.android.ugc.aweme.cjpay.preload.nfc.NfcPreloadHelper.LIZ
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = "observePreloadState: state="
                r1.append(r0)
                r1.append(r6)
                java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                com.ss.android.ugc.aweme.cjpay.preload.nfc.NfcPreloadHelper.LIZ(r0)
                boolean r0 = r6 instanceof com.bytedance.ttcjpaysdk.code.common.nfc.NfcPreloadState.PreLoadFail
                if (r0 != 0) goto L52
                boolean r0 = r6 instanceof com.bytedance.ttcjpaysdk.code.common.nfc.NfcPreloadState.PreLoadFinish
                if (r0 == 0) goto L2f
            L52:
                r4.label = r2
                r0 = 5000(0x1388, double:2.4703E-320)
                java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r4)
                if (r0 != r3) goto L22
                return r3
            L5d:
                com.ss.android.ugc.aweme.cjpay.preload.nfc.NfcPreloadHelper$observePreloadState$1$1$emit$1 r4 = new com.ss.android.ugc.aweme.cjpay.preload.nfc.NfcPreloadHelper$observePreloadState$1$1$emit$1
                r4.<init>(r5, r7)
                goto L12
            L63:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.cjpay.preload.nfc.NfcPreloadHelper$observePreloadState$1.AnonymousClass1.emit(com.bytedance.ttcjpaysdk.code.common.nfc.NfcPreloadState, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }
}
