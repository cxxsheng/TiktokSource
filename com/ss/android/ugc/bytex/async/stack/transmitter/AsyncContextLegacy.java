package com.ss.android.ugc.bytex.async.stack.transmitter;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;

/* loaded from: classes21.dex */
public final class AsyncContextLegacy extends AsyncContext {
    public Map<String, Object> map;
    public volatile AsyncContextLegacy otherThreadPreContext;
    public volatile AsyncContextLegacy preContext;

    public final AsyncContextLegacy getOtherThreadPreContext() {
        return this.otherThreadPreContext;
    }

    public final AsyncContextLegacy getPreContext() {
        return this.preContext;
    }

    @Override // com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext
    public AsyncContext findPreContext() {
        AsyncContextLegacy asyncContextLegacy = this.otherThreadPreContext;
        if (asyncContextLegacy == null) {
            return this.preContext;
        }
        return asyncContextLegacy;
    }

    @Override // com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext
    public AsyncContextLegacy copy() {
        Map<String, Object> mutableMap;
        AsyncContextLegacy asyncContextLegacy = new AsyncContextLegacy();
        Map<String, Object> map = this.map;
        if (map != null) {
            mutableMap = MapsKt__MapsKt.toMutableMap(map);
        } else {
            mutableMap = null;
        }
        asyncContextLegacy.map = mutableMap;
        asyncContextLegacy.preContext = this.preContext;
        asyncContextLegacy.otherThreadPreContext = this.otherThreadPreContext;
        return asyncContextLegacy;
    }

    public final void setOtherThreadPreContext(AsyncContextLegacy asyncContextLegacy) {
        this.otherThreadPreContext = asyncContextLegacy;
    }

    public final void setPreContext(AsyncContextLegacy asyncContextLegacy) {
        this.preContext = asyncContextLegacy;
    }

    @Override // com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext
    public void remove(String str) {
        Map<String, Object> map = this.map;
        if (map != null) {
            map.remove(str);
        }
    }

    @Override // com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext
    public Object getData(String str) {
        Map<String, Object> map = this.map;
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    @Override // com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext
    public void addData(String str, Object obj) {
        if (this.map == null) {
            this.map = new LinkedHashMap();
        }
        Map<String, Object> map = this.map;
        if (map != null) {
            map.put(str, obj);
        }
    }
}
