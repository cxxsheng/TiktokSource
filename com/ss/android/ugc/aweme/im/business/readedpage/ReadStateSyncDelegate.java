package com.ss.android.ugc.aweme.im.business.readedpage;

import X.AbstractHandlerC1711030uWA;
import X.C1706820uPN;
import android.os.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ReadStateSyncDelegate extends AbstractHandlerC1711030uWA {
    public static final Integer[] w = {1, 1001, 1002, 1010};
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f10551t;
    public boolean u;
    public final Function1<? super List<? extends IMMember>, Unit> v;

    @Override // X.AbstractHandlerC1711030uWA, X.InterfaceC282500AvV
    public final void onPause() {
        this.s = false;
    }

    @Override // X.AbstractHandlerC1711030uWA, X.InterfaceC282500AvV
    public final void onStop() {
        this.s = false;
    }

    @Override // X.AbstractHandlerC1711030uWA, X.InterfaceC282500AvV
    public final void onResume() {
        this.s = true;
        LJIIIIZZ(true);
    }

    public final void LJI() {
        IMLog2.LJIIJ(IMModuleTag.READ_STATE, "sync A", null);
        C1706820uPN value = this.r.LIZ().getValue();
        if (value != null && value.LIZLLL(true)) {
            sendEmptyMessageDelayed(0, 2000L);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReadStateSyncDelegate(DataCenter dataCenter) {
        super(dataCenter);
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.f10551t = true;
        this.v = new ALambdaS918S0100000_34(this, 698);
    }

    public final void LJII(boolean z) {
        IMLog2.LJIIJ(IMModuleTag.READ_STATE, "sync B", null);
        C1706820uPN value = this.r.LIZ().getValue();
        if (value != null && value.LIZLLL(false)) {
            if (z) {
                sendEmptyMessageDelayed(1, 200L);
            } else {
                LJIIIIZZ(false);
            }
        }
    }

    public final void LJIIIIZZ(boolean z) {
        IMModuleTag iMModuleTag = IMModuleTag.READ_STATE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startSyncReadReal ");
        sb.append(this.s);
        sb.append(", ");
        sb.append(z);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        this.r.getClass();
        this.r.getClass();
        this.r.getClass();
        IMLog2.LIZ(iMModuleTag, "has leave group chat", null);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message msg) {
        try {
            StackCarrier.replay(msg);
            Intrinsics.checkNotNullParameter(msg, "msg");
            int i = msg.what;
            if (i != 0) {
                if (i == 1) {
                    IMLog2.LJIIJ(IMModuleTag.READ_STATE, "rsd handle msg sync B", null);
                    QmiHandler.removeMessages2(this, 1);
                    LJIIIIZZ(false);
                }
            } else {
                IMLog2.LJIIJ(IMModuleTag.READ_STATE, "rsd handle msg sync A", null);
                QmiHandler.removeMessages2(this, 0);
                LJIIIIZZ(true);
            }
        } finally {
            StackCarrier.restore();
        }
    }
}
