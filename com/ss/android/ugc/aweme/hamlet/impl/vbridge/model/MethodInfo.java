package com.ss.android.ugc.aweme.hamlet.impl.vbridge.model;

import java.lang.reflect.Method;
import java.util.List;

/* loaded from: classes35.dex */
public class MethodInfo {
    public String callName;
    public Method method;
    public Object obj;
    public List<ParamInfo> params;
    public boolean threading;

    public String getCallName() {
        return this.callName;
    }

    public Method getMethod() {
        return this.method;
    }

    public Object getObj() {
        return this.obj;
    }

    public List<ParamInfo> getParams() {
        return this.params;
    }

    public boolean isThreading() {
        return this.threading;
    }

    public void setCallName(String str) {
        this.callName = str;
    }

    public void setMethod(Method method) {
        this.method = method;
    }

    public void setObj(Object obj) {
        this.obj = obj;
    }

    public void setParams(List<ParamInfo> list) {
        this.params = list;
    }

    public void setThreading(boolean z) {
        this.threading = z;
    }
}
