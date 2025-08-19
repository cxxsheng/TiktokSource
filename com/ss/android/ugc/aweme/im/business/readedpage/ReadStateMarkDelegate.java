package com.ss.android.ugc.aweme.im.business.readedpage;

import X.AbstractHandlerC1711030uWA;
import android.os.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatMarkReadDelayExp;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ReadStateMarkDelegate extends AbstractHandlerC1711030uWA {
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f10550t;
    public final Lazy u;

    @Override // X.AbstractHandlerC1711030uWA, X.InterfaceC282500AvV
    public final void onStop() {
        LJI();
        this.f10550t = false;
    }

    @Override // X.AbstractHandlerC1711030uWA, X.InterfaceC282500AvV
    public final void onResume() {
        this.f10550t = true;
        if (!ImEnterChatMarkReadDelayExp.LIZ()) {
            LJI();
        }
    }

    @Override // X.AbstractHandlerC1711030uWA, X.InterfaceC282500AvV
    public final void onPause() {
        if (((Boolean) ImEnterChatMarkReadDelayExp.LIZLLL.getValue()).booleanValue()) {
            QmiHandler.removeCallbacks2(this, (Runnable) this.u.getValue());
        }
        LJI();
        this.f10550t = false;
    }

    public final void LJI() {
        if (!this.f10550t) {
            return;
        }
        this.r.getClass();
        this.r.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startMarkReadReal conversation not prepared: ");
        sb.append((Object) null);
        sb.append(", ");
        sb.append((Object) null);
        StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReadStateMarkDelegate(DataCenter dataCenter) {
        super(dataCenter);
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.f10550t = true;
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 704));
    }

    @Override // android.os.Handler
    public final void handleMessage(Message msg) {
        try {
            StackCarrier.replay(msg);
            Intrinsics.checkNotNullParameter(msg, "msg");
            if (msg.what == 1001) {
                QmiHandler.removeMessages2(this, 1001);
                if (this.s) {
                    LJI();
                }
                this.s = false;
            }
        } finally {
            StackCarrier.restore();
        }
    }
}
