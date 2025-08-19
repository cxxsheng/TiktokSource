package com.bytedance.android.xr.business.newlivecore;

import X.C1814100xCP;
import android.bluetooth.BluetoothProfile;
import android.media.AudioDeviceInfo;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

@DebugMetadata(c = "com.bytedance.android.xr.business.newlivecore.XrOutputOperator$getBluetoothHeadset$1", f = "XrOutputOperator.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes31.dex */
public final class XrOutputOperator$getBluetoothHeadset$1 extends SuspendLambda implements Function3<BluetoothProfile, List<? extends AudioDeviceInfo>, Continuation<? super C1814100xCP>, Object> {
    public /* synthetic */ Object L$0;
    public /* synthetic */ Object L$1;
    public int label;

    public XrOutputOperator$getBluetoothHeadset$1(Continuation<? super XrOutputOperator$getBluetoothHeadset$1> continuation) {
        super(3, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(BluetoothProfile bluetoothProfile, List<AudioDeviceInfo> list, Continuation<? super C1814100xCP> continuation) {
        XrOutputOperator$getBluetoothHeadset$1 xrOutputOperator$getBluetoothHeadset$1 = new XrOutputOperator$getBluetoothHeadset$1(continuation);
        xrOutputOperator$getBluetoothHeadset$1.L$0 = bluetoothProfile;
        xrOutputOperator$getBluetoothHeadset$1.L$1 = list;
        return xrOutputOperator$getBluetoothHeadset$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(BluetoothProfile bluetoothProfile, List<? extends AudioDeviceInfo> list, Continuation<? super C1814100xCP> continuation) {
        return invoke2(bluetoothProfile, (List<AudioDeviceInfo>) list, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00bc  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r14.label
            if (r0 != 0) goto Lda
            kotlin.ResultKt.throwOnFailure(r15)
            java.lang.Object r7 = r14.L$0
            android.bluetooth.BluetoothProfile r7 = (android.bluetooth.BluetoothProfile) r7
            java.lang.Object r0 = r14.L$1
            java.util.List r0 = (java.util.List) r0
            java.util.Iterator r3 = r0.iterator()
        L16:
            boolean r1 = r3.hasNext()
            r4 = 0
            r0 = 0
            if (r1 == 0) goto Lae
            java.lang.Object r6 = r3.next()
            r1 = r6
            android.media.AudioDeviceInfo r1 = (android.media.AudioDeviceInfo) r1
            int r2 = r1.getType()
            r1 = 7
            if (r2 == r1) goto L31
            r1 = 8
            if (r2 == r1) goto L31
            goto L16
        L31:
            if (r6 == 0) goto Lae
            java.lang.String r1 = "蓝牙"
            java.lang.String r5 = "getBluetoothHeadset :"
            java.lang.String r3 = "XrOutputOperator"
            if (r7 == 0) goto Lc1
            java.util.List r0 = r7.getConnectedDevices()
            if (r0 == 0) goto Lc1
            java.lang.Object r9 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            android.bluetooth.BluetoothDevice r9 = (android.bluetooth.BluetoothDevice) r9
            if (r9 == 0) goto Lc1
            com.bytedance.android.xr.log.XrRtcLogger r2 = com.bytedance.android.xr.log.XrRtcLogger.LIZ
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r5)
            r0.append(r9)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            r2.LJI(r3, r0)
            X.0xCP r0 = new X.0xCP
            r3 = 104140(0x196cc, float:1.45931E-40)
            boolean r2 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r9)
            if (r2 != 0) goto Lbc
            java.lang.Object[] r10 = new java.lang.Object[r4]
            boolean r2 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r9, r10)
            if (r2 != 0) goto Lbc
            com.bytedance.helios.statichook.api.HeliosApiHook r5 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r5.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r12 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r2 = "()Ljava/lang/String;"
            r12.<init>(r4, r2)
            r2 = 1710890439(0x65fa1dc7, float:1.4764261E23)
            r12.setHashTokenValue(r2)
            r12.psm = r4
            r6 = 104140(0x196cc, float:1.45931E-40)
            java.lang.String r7 = "android/bluetooth/BluetoothDevice"
            java.lang.String r8 = "getName"
            java.lang.String r11 = "java.lang.String"
            com.bytedance.helios.statichook.api.Result r3 = r5.preInvoke(r6, r7, r8, r9, r10, r11, r12)
            boolean r2 = r3.isIntercept()
            if (r2 == 0) goto Laf
            java.lang.String r7 = "android/bluetooth/BluetoothDevice"
            java.lang.String r8 = "getName"
            java.lang.Object r11 = r3.getReturnValue()
            r13 = 0
            r5.postInvoke(r6, r7, r8, r9, r10, r11, r12, r13)
            java.lang.Object r11 = r3.getReturnValue()
            java.lang.String r11 = (java.lang.String) r11
        La8:
            if (r11 == 0) goto Lab
            r1 = r11
        Lab:
            r0.<init>(r1)
        Lae:
            return r0
        Laf:
            java.lang.String r11 = r9.getName()
            java.lang.String r7 = "android/bluetooth/BluetoothDevice"
            java.lang.String r8 = "getName"
            r13 = 1
            r5.postInvoke(r6, r7, r8, r9, r10, r11, r12, r13)
            goto La8
        Lbc:
            java.lang.String r11 = r9.getName()
            goto La8
        Lc1:
            com.bytedance.android.xr.log.XrRtcLogger r2 = com.bytedance.android.xr.log.XrRtcLogger.LIZ
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r5)
            r0.append(r6)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            r2.LJI(r3, r0)
            X.0xCP r0 = new X.0xCP
            r0.<init>(r1)
            return r0
        Lda:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.business.newlivecore.XrOutputOperator$getBluetoothHeadset$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
