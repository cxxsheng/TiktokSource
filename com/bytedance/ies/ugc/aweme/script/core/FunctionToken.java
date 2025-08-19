package com.bytedance.ies.ugc.aweme.script.core;

import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.script.core.exception.ScriptException;
import com.bytedance.ies.ugc.aweme.script.core.log.LogMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public class FunctionToken {
    public LogMonitor logMonitor;
    public long nativePtr;
    public long scriptContext;
    public String source;

    private native Object call(long j, List<Object> list);

    private native void release(long j);

    public long getNativePtr() {
        return this.nativePtr;
    }

    public boolean isValid() {
        if (this.nativePtr != 0) {
            return true;
        }
        return false;
    }

    public void finalize() throws Throwable {
        super.finalize();
        long j = this.nativePtr;
        if (j == 0) {
            return;
        }
        release(j);
        this.nativePtr = 0L;
    }

    public Object invoke(List<Object> list) {
        return invokeInScriptThread(list);
    }

    public Object invoke(Object... objArr) {
        ArrayList arrayList = new ArrayList();
        if (objArr != null) {
            Collections.addAll(arrayList, objArr);
        }
        return invokeInScriptThread(arrayList);
    }

    private Object invokeInScriptThread(List<Object> list) {
        String message = "no message";
        try {
            return call(this.scriptContext, list);
        } catch (ScriptException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.scr8.co.FunctionToken", "invokeInScriptThread", "com/bytedance/ies/ugc/aweme/script/core/exception/ScriptException", ProfileManager.VERSION);
            if (this.logMonitor != null && e.isShouldReport()) {
                StringBuilder sb = new StringBuilder();
                if (list != null) {
                    Iterator<Object> it = list.iterator();
                    while (it.hasNext()) {
                        sb.append(it.next());
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    }
                }
                LogMonitor logMonitor = this.logMonitor;
                int iCode = e.code();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("callback fail:");
                if (e.getMessage() != null) {
                    message = e.getMessage();
                }
                sb2.append(message);
                logMonitor.logExpressionWarn(iCode, StringBuilderCache.release(sb2), new Pair<>("source", this.source), new Pair<>("function", "callback"), new Pair<>("context", sb.toString()), new Pair<>(MiPushCommandMessage.KEY_REASON, e.getMessage()), new Pair<>("location", e.getLocation()));
                return null;
            }
            return null;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.scr8.co.FunctionToken", "invokeInScriptThread", "java/lang/Exception", ProfileManager.VERSION);
            if (this.logMonitor != null) {
                StringBuilder sb3 = new StringBuilder();
                if (list != null) {
                    Iterator<Object> it2 = list.iterator();
                    while (it2.hasNext()) {
                        sb3.append(it2.next());
                        sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    }
                }
                LogMonitor logMonitor2 = this.logMonitor;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("callback fail:");
                if (e2.getMessage() != null) {
                    message = e2.getMessage();
                }
                sb4.append(message);
                logMonitor2.logExpressionWarn(-30000, StringBuilderCache.release(sb4), new Pair<>("source", this.source), new Pair<>("context", sb3.toString()), new Pair<>(MiPushCommandMessage.KEY_REASON, e2.getMessage()));
                return null;
            }
            return null;
        }
    }
}
