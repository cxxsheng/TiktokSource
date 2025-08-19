package com.bytedance.sync.v4.process.flag;

import X.C0HKM;
import X.InterfaceC20315814Un;
import X.InterfaceC20335214ap;
import android.content.Context;
import android.os.Handler;
import android.os.Message;
import com.bytedance.sync.v4.protocal.Flag;
import com.bytedance.sync.v4.protocal.Reason;
import com.ss.android.ug.bus.IUgBusService;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class DataMsgHandlerV4 extends AbsDataMsgHandlerV4 implements InterfaceC20335214ap<Flag>, Handler.Callback {
    public final String e;
    public int f;
    public final int g;
    public final Lazy h;

    @Override // X.InterfaceC20335214ap
    public final boolean LIZ(Flag obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        if (obj == Flag.Data) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataMsgHandlerV4(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = "[DataMsgHandlerV4] ";
        this.g = 1;
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 119));
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message msg) {
        try {
            StackCarrier.replay(msg);
            Intrinsics.checkNotNullParameter(msg, "msg");
            if (msg.what == this.g) {
                IUgBusService iUgBusServiceLIZ = C0HKM.LIZ(InterfaceC20315814Un.class);
                Intrinsics.checkNotNullExpressionValue(iUgBusServiceLIZ, "getService(ISyncMsgSenderV4::class.java)");
                ((InterfaceC20315814Un) iUgBusServiceLIZ).LJJJJLL(Reason.DataAck.getValue(), false);
                this.f = 0;
            }
            return true;
        } finally {
            StackCarrier.restore();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x046a  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0317 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x033f  */
    @Override // X.InterfaceC20335214ap
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(int r40, com.bytedance.sync.v4.protocal.BsyncHeader r41, java.util.List<com.bytedance.sync.v4.protocal.BsyncTopic> r42) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1558
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sync.v4.process.flag.DataMsgHandlerV4.LIZIZ(int, com.bytedance.sync.v4.protocal.BsyncHeader, java.util.List):void");
    }
}
