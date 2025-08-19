package com.bytedance.vmsdk.inspector_new.server.http;

import java.util.ArrayList;

/* loaded from: classes40.dex */
public class HandlerRegistry {
    public final ArrayList<PathMatcher> mPathMatchers = new ArrayList<>();
    public final ArrayList<HttpHandler> mHttpHandlers = new ArrayList<>();

    public synchronized HttpHandler lookup(String str) {
        int size = this.mPathMatchers.size();
        for (int i = 0; i < size; i++) {
            if (this.mPathMatchers.get(i).match(str)) {
                return this.mHttpHandlers.get(i);
            }
        }
        return null;
    }

    public synchronized void register(PathMatcher pathMatcher, HttpHandler httpHandler) {
        this.mPathMatchers.add(pathMatcher);
        this.mHttpHandlers.add(httpHandler);
    }

    public synchronized boolean unregister(PathMatcher pathMatcher, HttpHandler httpHandler) {
        int iIndexOf = this.mPathMatchers.indexOf(pathMatcher);
        if (iIndexOf >= 0 && httpHandler == this.mHttpHandlers.get(iIndexOf)) {
            this.mPathMatchers.remove(iIndexOf);
            this.mHttpHandlers.remove(iIndexOf);
            return true;
        }
        return false;
    }
}
