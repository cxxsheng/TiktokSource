package com.ss.android.ugc.aweme.lego.common;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public class LegoHandler extends TransmitHandler {
    public LegoHandler() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LegoHandler(Handler.Callback callback) {
        super(callback);
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LegoHandler(Looper looper, Handler.Callback callback) {
        super(looper, callback);
        Intrinsics.checkNotNullParameter(looper, "looper");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    public final void sendMsg(int i, boolean z) {
        sendMsg$default(this, i, 0L, false, 4, null);
    }

    public final void sendMsg(int i, long j, boolean z) {
        sendMsg$default(this, i, j, null, false, 8, null);
    }

    public final void sendMsg(int i, long j, Object obj, boolean z) {
        Message messageObtainMessage = obtainMessage();
        Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
        messageObtainMessage.what = i;
        messageObtainMessage.obj = obj;
        if (z) {
            QmiHandler.removeMessages2(this, i);
        }
        sendMessageDelayed(messageObtainMessage, j);
    }

    public static /* synthetic */ void sendMsg$default(LegoHandler legoHandler, int i, boolean z, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 2) != 0) {
                z = true;
            }
            legoHandler.sendMsg(i, z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendMsg");
    }

    public static /* synthetic */ void sendMsg$default(LegoHandler legoHandler, int i, long j, boolean z, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 4) != 0) {
                z = true;
            }
            legoHandler.sendMsg(i, j, z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendMsg");
    }

    public static /* synthetic */ void sendMsg$default(LegoHandler legoHandler, int i, long j, Object obj, boolean z, int i2, Object obj2) {
        if (obj2 == null) {
            if ((i2 & 8) != 0) {
                z = true;
            }
            legoHandler.sendMsg(i, j, obj, z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendMsg");
    }
}
