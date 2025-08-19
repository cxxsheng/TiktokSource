package com.bytedance.bdp.appbase.base.bdptask;

import X.C1296070jis;
import X.C2270171Dme;
import Y.ACallableS122S0200000_27;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public class BdpHandler extends TransmitHandler {
    public static final C1296070jis Companion = new Object() { // from class: X.0jis
    };
    public String name;

    @Override // com.ss.android.ugc.bytex.async.stack.TransmitHandler, com.bytedance.qmi.handler.base.QmiHandler, android.os.Handler
    public void dispatchMessage(Message message) {
        try {
            StackCarrier.replay(message);
            com_bytedance_bdp_appbase_base_bdptask_BdpHandler_fork_by_async_dispatchMessage(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public BdpHandler() {
    }

    public BdpHandler(Handler.Callback callback) {
        super(callback);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BdpHandler(Looper looper) {
        super(looper);
        Intrinsics.checkNotNullParameter(looper, "looper");
    }

    public void com_bytedance_bdp_appbase_base_bdptask_BdpHandler_fork_by_async_dispatchMessage(Message msg) throws Exception {
        Bundle bundle;
        String string;
        String strRelease;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (BdpTrace.ENABLE) {
            Bundle bundlePeekData = msg.peekData();
            LinkedList linkedList = null;
            if (bundlePeekData != null) {
                bundle = bundlePeekData.getBundle("__origin_bdp_handler_data__");
                string = bundlePeekData.getString("__trace_point_event_name__", null);
                ArrayList parcelableArrayList = bundlePeekData.getParcelableArrayList("__pre_trace_point_list__");
                if (parcelableArrayList != null) {
                    linkedList = new LinkedList(parcelableArrayList);
                }
            } else {
                bundle = null;
                string = null;
            }
            msg.setData(bundle);
            String str = this.name;
            if (str != null && str.length() != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("HdMsg_");
                sb.append(this.name);
                strRelease = StringBuilderCache.release(sb);
            } else {
                strRelease = "HdMsg";
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(':');
            sb2.append(string);
            BdpPool.directRun(StringBuilderCache.release(sb2), linkedList, new ACallableS122S0200000_27(msg, this, 0));
            return;
        }
        super.dispatchMessage(msg);
    }

    private final String msgToString(Message message) {
        StringBuilder sb = new StringBuilder();
        if (message.getTarget() != null) {
            if (message.getCallback() != null) {
                sb.append(" callback=");
                sb.append(message.getCallback().getClass().getName());
            } else {
                sb.append(" what=");
                sb.append(message.what);
            }
            if (message.arg1 != 0) {
                sb.append(" arg1=");
                sb.append(message.arg1);
            }
            if (message.arg2 != 0) {
                sb.append(" arg2=");
                sb.append(message.arg2);
            }
            if (message.obj != null) {
                sb.append(" obj=");
                sb.append(message.obj);
            }
            sb.append(" target=");
            sb.append(message.getTarget().getClass().getName());
        } else {
            sb.append(" barrier=");
            sb.append(message.arg1);
        }
        sb.append(" }");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "b.toString()");
        return string;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BdpHandler(Looper looper, Handler.Callback callback) {
        super(looper, callback);
        Intrinsics.checkNotNullParameter(looper, "looper");
    }

    public final boolean post(String str, Runnable r) {
        Intrinsics.checkNotNullParameter(r, "r");
        if (BdpTrace.ENABLE) {
            if (str == null) {
                return post(r);
            }
            Message messageObtain = Message.obtain(this, r);
            Bundle data = messageObtain.getData();
            if (data != null) {
                data.putString("__trace_point_event_name__", str);
            }
            return sendMessage(messageObtain);
        }
        return post(r);
    }

    @Override // com.ss.android.ugc.bytex.async.stack.TransmitHandler, com.bytedance.qmi.handler.base.QmiHandler, android.os.Handler
    public boolean sendMessageAtTime(Message msg, long j) {
        String strMsgToString;
        String strRelease;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (BdpTrace.ENABLE) {
            LinkedList linkedList = new LinkedList();
            LinkedList<TracePoint> traceList$bdp_infrastructure_release = BdpTrace.getTraceList$bdp_infrastructure_release();
            if (traceList$bdp_infrastructure_release != null) {
                linkedList.addAll(traceList$bdp_infrastructure_release);
            }
            Bundle bundle = new Bundle();
            Bundle bundlePeekData = msg.peekData();
            if (bundlePeekData != null) {
                bundle.putBundle("__origin_bdp_handler_data__", bundlePeekData);
            }
            if (bundlePeekData == null || (strMsgToString = bundlePeekData.getString("__trace_point_event_name__", null)) == null) {
                strMsgToString = msgToString(msg);
            }
            bundle.putString("__trace_point_event_name__", strMsgToString);
            String str = this.name;
            if (str != null && str.length() != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SdMsg_");
                sb.append(this.name);
                strRelease = StringBuilderCache.release(sb);
            } else {
                strRelease = "SdMsg";
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(':');
            sb2.append(strMsgToString);
            C2270171Dme.LIZIZ(linkedList, new TracePoint(StringBuilderCache.release(sb2), "", 3));
            bundle.putParcelableArrayList("__pre_trace_point_list__", new ArrayList<>(linkedList));
            msg.setData(bundle);
        }
        return super.sendMessageAtTime(msg, j);
    }

    public final boolean postAtTime(String str, Runnable r, long j) {
        Intrinsics.checkNotNullParameter(r, "r");
        if (!BdpTrace.ENABLE) {
            return postAtTime(r, j);
        }
        if (str == null) {
            return postAtTime(r, j);
        }
        Message messageObtain = Message.obtain(this, r);
        Bundle data = messageObtain.getData();
        if (data != null) {
            data.putString("__trace_point_event_name__", str);
        }
        return sendMessageAtTime(messageObtain, j);
    }
}
