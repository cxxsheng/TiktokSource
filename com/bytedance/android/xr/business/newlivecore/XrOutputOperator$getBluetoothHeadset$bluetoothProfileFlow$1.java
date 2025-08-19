package com.bytedance.android.xr.business.newlivecore;

import android.content.Context;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS529S0200000_4;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;

@DebugMetadata(c = "com.bytedance.android.xr.business.newlivecore.XrOutputOperator$getBluetoothHeadset$bluetoothProfileFlow$1", f = "XrOutputOperator.kt", i = {}, l = {475}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes31.dex */
public final class XrOutputOperator$getBluetoothHeadset$bluetoothProfileFlow$1 extends SuspendLambda implements Function2<ProducerScope<? super Boolean>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Context $context;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ XrOutputOperator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XrOutputOperator$getBluetoothHeadset$bluetoothProfileFlow$1(XrOutputOperator xrOutputOperator, Context context, Continuation<? super XrOutputOperator$getBluetoothHeadset$bluetoothProfileFlow$1> continuation) {
        super(2, continuation);
        this.this$0 = xrOutputOperator;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        XrOutputOperator$getBluetoothHeadset$bluetoothProfileFlow$1 xrOutputOperator$getBluetoothHeadset$bluetoothProfileFlow$1 = new XrOutputOperator$getBluetoothHeadset$bluetoothProfileFlow$1(this.this$0, this.$context, continuation);
        xrOutputOperator$getBluetoothHeadset$bluetoothProfileFlow$1.L$0 = obj;
        return xrOutputOperator$getBluetoothHeadset$bluetoothProfileFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProducerScope<? super Boolean> producerScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
            ProducerScope producerScope = (ProducerScope) this.L$0;
            invokeSuspend$sendHasPermission(producerScope, this.$context);
            XrOutputOperator xrOutputOperator = this.this$0;
            ALambdaS561S0200000_36 aLambdaS561S0200000_36 = new ALambdaS561S0200000_36(producerScope, (ProducerScope<? super Boolean>) this.$context, (Context) 28);
            xrOutputOperator.getClass();
            ALambdaS529S0200000_4 aLambdaS529S0200000_4 = new ALambdaS529S0200000_4(this.this$0, XrOutputOperator.LIZJ(aLambdaS561S0200000_36), 10);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, aLambdaS529S0200000_4, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void invokeSuspend$sendHasPermission(kotlinx.coroutines.channels.ProducerScope<? super java.lang.Boolean> r14, android.content.Context r15) {
        /*
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 31
            r2 = 1
            if (r1 < r0) goto L5e
            r1 = 102608(0x190d0, float:1.43784E-40)
            r10 = r15
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r10)
            r5 = 0
            java.lang.String r3 = "android.permission.BLUETOOTH_CONNECT"
            if (r0 != 0) goto L66
            java.lang.Object[] r11 = new java.lang.Object[r2]
            r11[r5] = r3
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r10, r11)
            if (r0 != 0) goto L66
            com.bytedance.helios.statichook.api.HeliosApiHook r6 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r6.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r13 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Ljava/lang/String;)I"
            r13.<init>(r5, r0)
            r4 = -338053727(0xffffffffebd9b5a1, float:-5.2638924E26)
            java.lang.String r1 = java.lang.String.valueOf(r4)
            java.lang.String r0 = "auto_cert_"
            java.lang.String r0 = r0.concat(r1)
            r13.proxyCallerToken = r0
            r13.setHashTokenValue(r4)
            r13.psm = r5
            r7 = 102608(0x190d0, float:1.43784E-40)
            java.lang.String r8 = "android/content/Context"
            java.lang.String r9 = "checkSelfPermission"
            java.lang.String r12 = "int"
            com.bytedance.helios.statichook.api.Result r1 = r6.preInvoke(r7, r8, r9, r10, r11, r12, r13)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L66
            java.lang.Object r0 = r1.getReturnValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
        L5b:
            if (r0 == 0) goto L5e
            r2 = 0
        L5e:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            r14.mo3514trySendJP2dKIU(r0)
            return
        L66:
            int r0 = r10.checkSelfPermission(r3)
            goto L5b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.business.newlivecore.XrOutputOperator$getBluetoothHeadset$bluetoothProfileFlow$1.invokeSuspend$sendHasPermission(kotlinx.coroutines.channels.ProducerScope, android.content.Context):void");
    }
}
