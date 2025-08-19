package com.ss.android.ugc.aweme.pad_impl.device_connect.ble;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.ui.GifImageSpanUtilsKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS567S0200000_42;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.pad_impl.device_connect.ble.BleScannerManager$connectDevice$1", f = "BleScannerManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes38.dex */
public final class BleScannerManager$connectDevice$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ BleScannerManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BleScannerManager$connectDevice$1(BleScannerManager bleScannerManager, Continuation<? super BleScannerManager$connectDevice$1> continuation) {
        super(2, continuation);
        this.this$0 = bleScannerManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BleScannerManager$connectDevice$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws InterruptedException {
        BluetoothDevice remoteDevice;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("connectDevice waitConnectQueue=");
            sb.append(this.this$0.LIZJ.size());
            ALog.i("BleScannerManager", StringBuilderCache.release(sb));
            if (this.this$0.LIZJ.isEmpty()) {
                Function2<? super Boolean, ? super String, Unit> function2 = this.this$0.LIZ;
                if (function2 != null) {
                    function2.invoke(Boxing.boxBoolean(false), null);
                }
                return Unit.INSTANCE;
            }
            String strTake = this.this$0.LIZJ.take();
            ALog.i("BleScannerManager", "connectDevice connectGatt");
            BluetoothAdapter bluetoothAdapter = this.this$0.LIZLLL;
            if (bluetoothAdapter != null && (remoteDevice = bluetoothAdapter.getRemoteDevice(strTake)) != null) {
                GifImageSpanUtilsKt.tryCatch(new ALambdaS567S0200000_42(remoteDevice, this.this$0, 35), AFLambdaS353S0000000_1.get$arr$(280));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
