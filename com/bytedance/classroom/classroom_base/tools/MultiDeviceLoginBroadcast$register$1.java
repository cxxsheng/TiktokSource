package com.bytedance.classroom.classroom_base.tools;

import androidx.core.view.MotionEventCompat;
import com.xiaomi.mipush.sdk.MiPushClient;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.classroom.classroom_base.tools.MultiDeviceLoginBroadcast", f = "MultiDeviceLoginBroadcast.kt", i = {}, l = {MotionEventCompat.AXIS_TILT}, m = MiPushClient.COMMAND_REGISTER, n = {}, s = {})
/* loaded from: classes45.dex */
public final class MultiDeviceLoginBroadcast$register$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MultiDeviceLoginBroadcast this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiDeviceLoginBroadcast$register$1(MultiDeviceLoginBroadcast multiDeviceLoginBroadcast, Continuation<? super MultiDeviceLoginBroadcast$register$1> continuation) {
        super(continuation);
        this.this$0 = multiDeviceLoginBroadcast;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, this);
    }
}
