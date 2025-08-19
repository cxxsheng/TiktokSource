package io.github.alexzhirkevich.compottie;

import X.AnonymousClass0973;
import X.C385960Exz;
import X.C388910F6o;
import Y.AObjectS490S0100000_8;
import androidx.compose.runtime.DerivedSnapshotState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* loaded from: classes54.dex */
public final class LottieCompositionResultImpl implements AnonymousClass0973 {
    public final CompletableDeferred<LottieComposition> a = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
    public final ParcelableSnapshotMutableState b;
    public final ParcelableSnapshotMutableState c;
    public final DerivedSnapshotState d;
    public final Mutex e;

    /* JADX WARN: Type inference failed for: r0v1, types: [io.github.alexzhirkevich.compottie.LottieComposition, java.lang.Object] */
    @Override // X.C0EV9
    public final LottieComposition getValue() {
        return this.b.getValue();
    }

    public LottieCompositionResultImpl() {
        C388910F6o.LJIILIIL();
        this.b = C388910F6o.LJ(null, C385960Exz.LIZ);
        C388910F6o.LJIILIIL();
        this.c = C388910F6o.LJ(null, C385960Exz.LIZ);
        C388910F6o.LIZJ(new AObjectS490S0100000_8(this, 40));
        this.d = C388910F6o.LIZJ(new AObjectS490S0100000_8(this, 41));
        C388910F6o.LIZJ(new AObjectS490S0100000_8(this, 42));
        C388910F6o.LIZJ(new AObjectS490S0100000_8(this, 43));
        this.e = MutexKt.Mutex$default(false, 1, null);
    }

    @Override // X.AnonymousClass0973
    public final Object await(Continuation<? super LottieComposition> continuation) {
        return this.a.await(continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJI(io.github.alexzhirkevich.compottie.LottieComposition r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof io.github.alexzhirkevich.compottie.LottieCompositionResultImpl$complete$1
            if (r0 == 0) goto L2e
            r6 = r9
            io.github.alexzhirkevich.compottie.LottieCompositionResultImpl$complete$1 r6 = (io.github.alexzhirkevich.compottie.LottieCompositionResultImpl$complete$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L2e
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r5 = r6.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r3 = 0
            r0 = 1
            if (r1 == 0) goto L3c
            if (r1 != r0) goto L34
            java.lang.Object r2 = r6.L$2
            kotlinx.coroutines.sync.Mutex r2 = (kotlinx.coroutines.sync.Mutex) r2
            java.lang.Object r8 = r6.L$1
            java.lang.Object r1 = r6.L$0
            io.github.alexzhirkevich.compottie.LottieCompositionResultImpl r1 = (io.github.alexzhirkevich.compottie.LottieCompositionResultImpl) r1
            kotlin.ResultKt.throwOnFailure(r5)
            goto L51
        L2e:
            io.github.alexzhirkevich.compottie.LottieCompositionResultImpl$complete$1 r6 = new io.github.alexzhirkevich.compottie.LottieCompositionResultImpl$complete$1
            r6.<init>(r7, r9)
            goto L12
        L34:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L3c:
            kotlin.ResultKt.throwOnFailure(r5)
            kotlinx.coroutines.sync.Mutex r2 = r7.e
            r6.L$0 = r7
            r6.L$1 = r8
            r6.L$2 = r2
            r6.label = r0
            java.lang.Object r0 = r2.lock(r3, r6)
            if (r0 != r4) goto L50
            return r4
        L50:
            r1 = r7
        L51:
            androidx.compose.runtime.DerivedSnapshotState r0 = r1.d     // Catch: java.lang.Throwable -> L6f
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L6f
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Throwable -> L6f
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Throwable -> L6f
            if (r0 != 0) goto L69
            androidx.compose.runtime.ParcelableSnapshotMutableState r0 = r1.b     // Catch: java.lang.Throwable -> L6f
            r0.setValue(r8)     // Catch: java.lang.Throwable -> L6f
            kotlinx.coroutines.CompletableDeferred<io.github.alexzhirkevich.compottie.LottieComposition> r0 = r1.a     // Catch: java.lang.Throwable -> L6f
            r0.complete(r8)     // Catch: java.lang.Throwable -> L6f
        L69:
            r2.unlock(r3)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L6f:
            r0 = move-exception
            r2.unlock(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.github.alexzhirkevich.compottie.LottieCompositionResultImpl.LJI(io.github.alexzhirkevich.compottie.LottieComposition, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIILJJIL(java.lang.Throwable r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof io.github.alexzhirkevich.compottie.LottieCompositionResultImpl$completeExceptionally$1
            if (r0 == 0) goto L30
            r6 = r9
            io.github.alexzhirkevich.compottie.LottieCompositionResultImpl$completeExceptionally$1 r6 = (io.github.alexzhirkevich.compottie.LottieCompositionResultImpl$completeExceptionally$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L30
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r5 = r6.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r3 = 0
            r0 = 1
            if (r1 == 0) goto L3e
            if (r1 != r0) goto L36
            java.lang.Object r2 = r6.L$2
            kotlinx.coroutines.sync.Mutex r2 = (kotlinx.coroutines.sync.Mutex) r2
            java.lang.Object r8 = r6.L$1
            java.lang.Throwable r8 = (java.lang.Throwable) r8
            java.lang.Object r1 = r6.L$0
            io.github.alexzhirkevich.compottie.LottieCompositionResultImpl r1 = (io.github.alexzhirkevich.compottie.LottieCompositionResultImpl) r1
            kotlin.ResultKt.throwOnFailure(r5)
            goto L53
        L30:
            io.github.alexzhirkevich.compottie.LottieCompositionResultImpl$completeExceptionally$1 r6 = new io.github.alexzhirkevich.compottie.LottieCompositionResultImpl$completeExceptionally$1
            r6.<init>(r7, r9)
            goto L12
        L36:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L3e:
            kotlin.ResultKt.throwOnFailure(r5)
            kotlinx.coroutines.sync.Mutex r2 = r7.e
            r6.L$0 = r7
            r6.L$1 = r8
            r6.L$2 = r2
            r6.label = r0
            java.lang.Object r0 = r2.lock(r3, r6)
            if (r0 != r4) goto L52
            return r4
        L52:
            r1 = r7
        L53:
            androidx.compose.runtime.DerivedSnapshotState r0 = r1.d     // Catch: java.lang.Throwable -> L71
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L71
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Throwable -> L71
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Throwable -> L71
            if (r0 != 0) goto L6b
            androidx.compose.runtime.ParcelableSnapshotMutableState r0 = r1.c     // Catch: java.lang.Throwable -> L71
            r0.setValue(r8)     // Catch: java.lang.Throwable -> L71
            kotlinx.coroutines.CompletableDeferred<io.github.alexzhirkevich.compottie.LottieComposition> r0 = r1.a     // Catch: java.lang.Throwable -> L71
            r0.completeExceptionally(r8)     // Catch: java.lang.Throwable -> L71
        L6b:
            r2.unlock(r3)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L71:
            r0 = move-exception
            r2.unlock(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.github.alexzhirkevich.compottie.LottieCompositionResultImpl.LJIILJJIL(java.lang.Throwable, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
