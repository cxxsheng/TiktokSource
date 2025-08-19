package com.bytedance.vmsdk.jsbridge;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes46.dex */
public class ParamWrapper {
    public Class<? extends JSModule> moduleClass;
    public String name;
    public Object param;

    public Class<? extends JSModule> getModuleClass() {
        return this.moduleClass;
    }

    public String getName() {
        return this.name;
    }

    public Object getParam() {
        return this.param;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[");
        sb.append(this.moduleClass.getSimpleName());
        sb.append(" - ");
        sb.append(this.name);
        sb.append("]");
        return StringBuilderCache.release(sb);
    }

    public void setModuleClass(Class<? extends JSModule> cls) {
        this.moduleClass = cls;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setParam(Object obj) {
        this.param = obj;
    }
}
