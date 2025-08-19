package com.ss.android.ugc.aweme.pad_impl.device_connect.ble;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.pad_impl.device_connect.ble.BleScannerManager$doScanTwice$1", f = "BleScannerManager.kt", i = {0, 1}, l = {248, 254}, m = "invokeSuspend", n = {"scanCallback", "scanCallback1"}, s = {"L$0", "L$0"})
/* loaded from: classes38.dex */
public final class BleScannerManager$doScanTwice$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public Object L$0;
    public int label;
    public final /* synthetic */ BleScannerManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BleScannerManager$doScanTwice$1(BleScannerManager bleScannerManager, Continuation<? super BleScannerManager$doScanTwice$1> continuation) {
        super(2, continuation);
        this.this$0 = bleScannerManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BleScannerManager$doScanTwice$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0095 A[Catch: Error -> 0x009e, Exception -> 0x00ac, TryCatch #2 {Error -> 0x009e, Exception -> 0x00ac, blocks: (B:21:0x008c, B:22:0x008f, B:24:0x0095, B:25:0x0098, B:14:0x0057, B:15:0x005a, B:17:0x0060, B:18:0x0063, B:11:0x002d), top: B:32:0x0012 }] */
    /* JADX WARN: Type inference failed for: r6v0, types: [X.15bQ, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v2, types: [X.15bQ, java.lang.Object] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r12.label
            r10 = 1000(0x3e8, double:4.94E-321)
            java.lang.String r3 = "BleScannerManager"
            java.lang.String r5 = "1"
            java.lang.String r4 = "invokeSuspend"
            java.lang.String r2 = "c.s.a.u.aw.pad.dev5.ble8.BleScannerManager$doScanTwice$1"
            r8 = 2
            r9 = 1
            if (r0 == 0) goto L2a
            if (r0 == r9) goto L25
            if (r0 != r8) goto L1d
            java.lang.Object r6 = r12.L$0
            android.bluetooth.le.ScanCallback r6 = (android.bluetooth.le.ScanCallback) r6
            goto L8c
        L1d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L25:
            java.lang.Object r6 = r12.L$0
            android.bluetooth.le.ScanCallback r6 = (android.bluetooth.le.ScanCallback) r6
            goto L57
        L2a:
            kotlin.ResultKt.throwOnFailure(r13)
            com.ss.android.ugc.aweme.pad_impl.device_connect.ble.BleScannerManager r0 = r12.this$0     // Catch: java.lang.Error -> L9e java.lang.Exception -> Lac
            java.util.HashMap<java.lang.String, java.lang.Integer> r0 = r0.LJFF     // Catch: java.lang.Error -> L9e java.lang.Exception -> Lac
            r0.clear()     // Catch: java.lang.Error -> L9e java.lang.Exception -> Lac
            X.15bQ r6 = new X.15bQ     // Catch: java.lang.Error -> L9e java.lang.Exception -> Lac
            com.ss.android.ugc.aweme.pad_impl.device_connect.ble.BleScannerManager r0 = r12.this$0     // Catch: java.lang.Error -> L9e java.lang.Exception -> Lac
            r6.<init>(r9)     // Catch: java.lang.Error -> L9e java.lang.Exception -> Lac
            com.ss.android.ugc.aweme.pad_impl.device_connect.ble.BleScannerManager r1 = r12.this$0     // Catch: java.lang.Error -> L9e java.lang.Exception -> Lac
            r0 = 0
            r1.LIZ(r6, r0)     // Catch: java.lang.Error -> L9e java.lang.Exception -> Lac
            com.ss.android.ugc.aweme.pad_impl.device_connect.ble.BleScannerManager r0 = r12.this$0     // Catch: java.lang.Error -> L9e java.lang.Exception -> Lac
            r0.getClass()     // Catch: java.lang.Error -> L9e java.lang.Exception -> Lac
            int r0 = com.ss.android.ugc.aweme.pad_impl.device_connect.ble.BleScannerManager.LJ()     // Catch: java.lang.Error -> L9e java.lang.Exception -> Lac
            long r0 = (long) r0     // Catch: java.lang.Error -> L9e java.lang.Exception -> Lac
            long r0 = r0 * r10
            r12.L$0 = r6     // Catch: java.lang.Error -> L9e java.lang.Exception -> Lac
            r12.label = r9     // Catch: java.lang.Error -> L9e java.lang.Exception -> Lac
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r12)     // Catch: java.lang.Error -> L9e java.lang.Exception -> Lac
            if (r0 != r7) goto L5a
            return r7
        L57:
            kotlin.ResultKt.throwOnFailure(r13)     // Catch: java.lang.Error -> L9e java.lang.Exception -> Lac
        L5a:
            com.ss.android.ugc.aweme.pad_impl.device_connect.ble.BleScannerManager r0 = r12.this$0     // Catch: java.lang.Error -> L9e java.lang.Exception -> Lac
            android.bluetooth.le.BluetoothLeScanner r0 = r0.LJ     // Catch: java.lang.Error -> L9e java.lang.Exception -> Lac
            if (r0 == 0) goto L63
            r0.stopScan(r6)     // Catch: java.lang.Error -> L9e java.lang.Exception -> Lac
        L63:
            X.15bQ r6 = new X.15bQ     // Catch: java.lang.Error -> L9e java.lang.Exception -> Lac
            com.ss.android.ugc.aweme.pad_impl.device_connect.ble.BleScannerManager r1 = r12.this$0     // Catch: java.lang.Error -> L9e java.lang.Exception -> Lac
            r0 = 0
            r6.<init>(r0)     // Catch: java.lang.Error -> L9e java.lang.Exception -> Lac
            com.ss.android.ugc.aweme.pad_impl.device_connect.ble.BleScannerManager r1 = r12.this$0     // Catch: java.lang.Error -> L9e java.lang.Exception -> Lac
            java.lang.String r0 = "00003331-0000-1000-8000-008123456789"
            android.os.ParcelUuid r0 = android.os.ParcelUuid.fromString(r0)     // Catch: java.lang.Error -> L9e java.lang.Exception -> Lac
            r1.LIZ(r6, r0)     // Catch: java.lang.Error -> L9e java.lang.Exception -> Lac
            com.ss.android.ugc.aweme.pad_impl.device_connect.ble.BleScannerManager r0 = r12.this$0     // Catch: java.lang.Error -> L9e java.lang.Exception -> Lac
            r0.getClass()     // Catch: java.lang.Error -> L9e java.lang.Exception -> Lac
            int r0 = com.ss.android.ugc.aweme.pad_impl.device_connect.ble.BleScannerManager.LJ()     // Catch: java.lang.Error -> L9e java.lang.Exception -> Lac
            long r0 = (long) r0     // Catch: java.lang.Error -> L9e java.lang.Exception -> Lac
            long r0 = r0 * r10
            r12.L$0 = r6     // Catch: java.lang.Error -> L9e java.lang.Exception -> Lac
            r12.label = r8     // Catch: java.lang.Error -> L9e java.lang.Exception -> Lac
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r12)     // Catch: java.lang.Error -> L9e java.lang.Exception -> Lac
            if (r0 != r7) goto L8f
            return r7
        L8c:
            kotlin.ResultKt.throwOnFailure(r13)     // Catch: java.lang.Error -> L9e java.lang.Exception -> Lac
        L8f:
            com.ss.android.ugc.aweme.pad_impl.device_connect.ble.BleScannerManager r0 = r12.this$0     // Catch: java.lang.Error -> L9e java.lang.Exception -> Lac
            android.bluetooth.le.BluetoothLeScanner r0 = r0.LJ     // Catch: java.lang.Error -> L9e java.lang.Exception -> Lac
            if (r0 == 0) goto L98
            r0.stopScan(r6)     // Catch: java.lang.Error -> L9e java.lang.Exception -> Lac
        L98:
            com.ss.android.ugc.aweme.pad_impl.device_connect.ble.BleScannerManager r0 = r12.this$0     // Catch: java.lang.Error -> L9e java.lang.Exception -> Lac
            r0.LIZJ()     // Catch: java.lang.Error -> L9e java.lang.Exception -> Lac
            goto Lb9
        L9e:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Error"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r4, r0, r5)
            java.lang.String r0 = r1.getMessage()
            com.ss.android.agilelogger.ALog.e(r3, r0, r1)
            goto Lb9
        Lac:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r4, r0, r5)
            java.lang.String r0 = r1.getMessage()
            com.ss.android.agilelogger.ALog.e(r3, r0, r1)
        Lb9:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pad_impl.device_connect.ble.BleScannerManager$doScanTwice$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
