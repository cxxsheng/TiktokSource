package com.ss.android.ugc.aweme.pad_impl.device_connect;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.pad_impl.device_connect.DeviceScannerHelper$beginScan$1", f = "DeviceScannerHelper.kt", i = {0, 1}, l = {79, 124}, m = "invokeSuspend", n = {"$this$launch", "$this$launch"}, s = {"L$0", "L$0"})
/* loaded from: classes38.dex */
public final class DeviceScannerHelper$beginScan$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;

    public DeviceScannerHelper$beginScan$1(Continuation<? super DeviceScannerHelper$beginScan$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DeviceScannerHelper$beginScan$1 deviceScannerHelper$beginScan$1 = new DeviceScannerHelper$beginScan$1(continuation);
        deviceScannerHelper$beginScan$1.L$0 = obj;
        return deviceScannerHelper$beginScan$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Path cross not found for [B:11:0x0025, B:18:0x004d], limit reached: 37 */
    /* JADX WARN: Path cross not found for [B:22:0x005e, B:28:0x007e], limit reached: 37 */
    /* JADX WARN: Path cross not found for [B:28:0x007e, B:22:0x005e], limit reached: 37 */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0092  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x007b -> B:7:0x0015). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r12.label
            r4 = 2
            r3 = 1
            if (r0 == 0) goto L95
            if (r0 == r3) goto L4f
            if (r0 != r4) goto Lb0
            java.lang.Object r0 = r12.L$0
            kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
            kotlin.ResultKt.throwOnFailure(r13)
        L15:
            boolean r1 = com.ss.android.ugc.aweme.pad_impl.device_connect.DeviceScannerHelper.LIZLLL
            if (r1 == 0) goto Lad
            int r2 = com.ss.android.ugc.aweme.pad_impl.device_connect.DeviceScannerHelper.LJ
            int r1 = r2 + 1
            com.ss.android.ugc.aweme.pad_impl.device_connect.DeviceScannerHelper.LJ = r1
            boolean r1 = com.ss.android.ugc.aweme.pad_api.experiment.ContinuedBroadcastGuideExperiment.LIZJ()
            if (r1 != 0) goto L4d
            com.ss.android.ugc.aweme.pad_api.experiment.PadDeviceScanExperiment r1 = com.ss.android.ugc.aweme.pad_api.experiment.PadDeviceScanExperiment.LIZ
            r1.getClass()
            kotlin.Lazy r1 = com.ss.android.ugc.aweme.pad_api.experiment.PadDeviceScanExperiment.LIZJ
            java.lang.Object r1 = r1.getValue()
            X.15Xa r1 = (X.C20577115Xa) r1
            if (r1 == 0) goto L4d
            int r1 = r1.LIZLLL()
        L38:
            if (r2 >= r1) goto Lad
            X.15Xb r6 = X.C20577215Xb.LIZ
            Y.AObjectS751S0100000_42 r2 = new Y.AObjectS751S0100000_42
            r1 = 0
            r2.<init>(r0, r1)
            r12.L$0 = r0
            r12.label = r3
            java.lang.Object r1 = r6.LIZ(r2, r12)
            if (r1 != r5) goto L56
            return r5
        L4d:
            r1 = 3
            goto L38
        L4f:
            java.lang.Object r0 = r12.L$0
            kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
            kotlin.ResultKt.throwOnFailure(r13)
        L56:
            boolean r1 = com.ss.android.ugc.aweme.pad_impl.device_connect.DeviceScannerHelper.LIZ
            boolean r1 = com.ss.android.ugc.aweme.pad_api.experiment.ContinuedBroadcastGuideExperiment.LIZJ()
            if (r1 == 0) goto L7e
            com.ss.android.ugc.aweme.pad_api.experiment.ContinuedBroadcastGuideExperiment r1 = com.ss.android.ugc.aweme.pad_api.experiment.ContinuedBroadcastGuideExperiment.LIZ
            r1.getClass()
            X.15XZ r1 = com.ss.android.ugc.aweme.pad_api.experiment.ContinuedBroadcastGuideExperiment.LIZ()
            if (r1 == 0) goto L92
            int r1 = r1.LJ()
        L6d:
            int r1 = r1 * 60
            long r1 = (long) r1
            r6 = 1000(0x3e8, double:4.94E-321)
            long r1 = r1 * r6
            r12.L$0 = r0
            r12.label = r4
            java.lang.Object r1 = kotlinx.coroutines.DelayKt.delay(r1, r12)
            if (r1 != r5) goto L15
            return r5
        L7e:
            com.ss.android.ugc.aweme.pad_api.experiment.PadDeviceScanExperiment r1 = com.ss.android.ugc.aweme.pad_api.experiment.PadDeviceScanExperiment.LIZ
            r1.getClass()
            kotlin.Lazy r1 = com.ss.android.ugc.aweme.pad_api.experiment.PadDeviceScanExperiment.LIZJ
            java.lang.Object r1 = r1.getValue()
            X.15Xa r1 = (X.C20577115Xa) r1
            if (r1 == 0) goto L92
            int r1 = r1.LIZJ()
            goto L6d
        L92:
            r1 = 10
            goto L6d
        L95:
            kotlin.ResultKt.throwOnFailure(r13)
            java.lang.Object r0 = r12.L$0
            kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
            java.lang.String r6 = "dev_pad_device_discovery_user"
            java.lang.String r7 = "com.ss.android.ugc.aweme.pad_impl.device_connect.DeviceScannerHelper"
            java.lang.String r8 = "com.ss.android.ugc.aweme.pad_impl.device_connect.DeviceScannerHelper$beginScan$1"
            java.lang.String r9 = "invokeSuspend"
            java.lang.String r10 = "(Ljava/lang/Object;)Ljava/lang/Object;"
            java.lang.String r11 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.LIZLLL(r6, r7, r8, r9, r10, r11)
            goto L15
        Lad:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lb0:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pad_impl.device_connect.DeviceScannerHelper$beginScan$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
