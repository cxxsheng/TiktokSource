package com.ss.android.ugc.bytex.async.stack.transmitter;

import java.io.Serializable;

/* loaded from: classes21.dex */
public abstract class AsyncContext implements Serializable {
    public String key;
    public AsyncContext otherThreadPreNode;
    public int size;
    public AsyncContext thisThreadPreNode;

    public void addData(String str, Object obj) {
    }

    public int compressTailCount() {
        return -1;
    }

    public abstract AsyncContext copy();

    public Object getData(String str) {
        return null;
    }

    public void remove(String str) {
    }

    public final String getKey() {
        return this.key;
    }

    public final AsyncContext getOtherThreadPreNode() {
        return this.otherThreadPreNode;
    }

    public final int getSize() {
        return this.size;
    }

    public final AsyncContext getThisThreadPreNode() {
        return this.thisThreadPreNode;
    }

    public AsyncContext() {
        this.key = "";
    }

    public AsyncContext findPreContext() {
        AsyncContext asyncContext = this.otherThreadPreNode;
        if (asyncContext == null) {
            return this.thisThreadPreNode;
        }
        return asyncContext;
    }

    public final void setKey(String str) {
        this.key = str;
    }

    public final void setOtherThreadPreNode(AsyncContext asyncContext) {
        this.otherThreadPreNode = asyncContext;
    }

    public final void setSize(int i) {
        this.size = i;
    }

    public final void setThisThreadPreNode(AsyncContext asyncContext) {
        this.thisThreadPreNode = asyncContext;
    }

    public AsyncContext(String str) {
        this.key = str;
    }
}
