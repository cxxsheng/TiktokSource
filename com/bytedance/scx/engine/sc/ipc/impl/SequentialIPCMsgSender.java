package com.bytedance.scx.engine.sc.ipc.impl;

import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scx.utils.SCXMonitor;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class SequentialIPCMsgSender {
    public final String LIZ;
    public final Function2<JSONObject, IpcBaseCallback<String>, Unit> LIZIZ;
    public final Queue<JSONObject> LIZJ;
    public volatile boolean LIZLLL;
    public final SequentialIPCMsgSender$ipcCallback$1 LJ;

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ() {
        Object objPoll = ((LinkedBlockingQueue) this.LIZJ).poll();
        if (objPoll == null) {
            this.LIZLLL = false;
            return;
        }
        this.LIZLLL = true;
        Function2<JSONObject, IpcBaseCallback<String>, Unit> function2 = this.LIZIZ;
        if (function2 != 0) {
            function2.invoke(objPoll, this.LJ);
        }
    }

    public final void LIZIZ(JSONObject jSONObject) {
        boolean z;
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null) {
            return;
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("param");
        if (jSONObjectOptJSONObject2 != null) {
            if (jSONObjectOptJSONObject2.has("__VB_PARAM_HF__")) {
                z = true;
            } else {
                z = false;
            }
            if (z || (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("param")) != null && jSONObjectOptJSONObject.has("__VB_PARAM_HF__"))) {
                Function2<JSONObject, IpcBaseCallback<String>, Unit> function2 = this.LIZIZ;
                if (function2 != null) {
                    function2.invoke(jSONObject, null);
                    return;
                }
                return;
            }
        }
        if (!((LinkedBlockingQueue) this.LIZJ).offer(jSONObject)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZ);
            sb.append("_sendMsg");
            SCXMonitor.LIZ(StringBuilderCache.release(sb), "msgQueue full");
            return;
        }
        if (!this.LIZLLL) {
            LIZ();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.bytedance.scx.engine.sc.ipc.impl.SequentialIPCMsgSender$ipcCallback$1] */
    public SequentialIPCMsgSender(String tag, Function2<? super JSONObject, ? super IpcBaseCallback<String>, Unit> function2) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ = tag;
        this.LIZIZ = function2;
        this.LIZJ = new LinkedBlockingQueue();
        this.LJ = new IpcBaseCallback<String>() { // from class: com.bytedance.scx.engine.sc.ipc.impl.SequentialIPCMsgSender$ipcCallback$1
            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
            public void onResponse(int i, String str, String str2) {
                this.LIZ.LIZ();
            }
        };
    }
}
