package com.bytedance.ies.ugc.aweme.script.core;

import com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethodContext;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public class ScriptContext {
    public Object buildInData;
    public WeakReference<Object> data;
    public WeakReference<IScriptMethodContext> methodContext;

    public Object getData() {
        return this.data.get();
    }

    public IScriptMethodContext getMethodContext() {
        return this.methodContext.get();
    }

    public String toString() {
        Object obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ScriptContext{data=");
        WeakReference<Object> weakReference = this.data;
        if (weakReference != null) {
            obj = weakReference.get();
        } else {
            obj = null;
        }
        sb.append(obj);
        sb.append(", buildInData=");
        sb.append(this.buildInData);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public ScriptContext(IScriptMethodContext iScriptMethodContext) {
        this.methodContext = new WeakReference<>(iScriptMethodContext);
    }

    public ScriptContext(Object obj, Object obj2, IScriptMethodContext iScriptMethodContext) {
        this.data = new WeakReference<>(obj);
        this.buildInData = obj2;
        this.methodContext = new WeakReference<>(iScriptMethodContext);
    }
}
