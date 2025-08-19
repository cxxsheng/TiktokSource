package com.bytedance.ies.lynx.lynx_adapter.wrapper;

import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes47.dex */
public final class LynxInitDataWrapper {
    public static final Companion Companion = new Companion();
    public Map<String, Object> LIZ = new LinkedHashMap();
    public String LIZIZ;
    public boolean readOnly;

    public final boolean LIZ() {
        return this.readOnly;
    }

    public final Map<String, Object> getDataProxy() {
        return this.LIZ;
    }

    public final void setInitData(String str) {
        this.LIZIZ = str;
    }

    public final void setReadOnly(boolean z) {
        this.readOnly = z;
    }

    public static final class Companion {
        public static LynxInitDataWrapper LIZ(Map map) {
            LynxInitDataWrapper lynxInitDataWrapper = new LynxInitDataWrapper();
            lynxInitDataWrapper.LIZ = map;
            return lynxInitDataWrapper;
        }

        public final LynxInitDataWrapper fromString(String str) {
            LynxInitDataWrapper lynxInitDataWrapper = new LynxInitDataWrapper();
            lynxInitDataWrapper.setInitData(str);
            return lynxInitDataWrapper;
        }
    }

    public final void put(String str, Object obj) {
        if (obj != null) {
            this.LIZ.put(str, obj);
        }
    }
}
