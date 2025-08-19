package com.bytedance.caijing.sdk.biz.googleiap.api.bean;

import java.util.Map;

/* loaded from: classes43.dex */
public final class CJIAPContext {
    public static final Companion LIZIZ = new Companion(0);
    public final Map<String, Object> LIZ;

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    public CJIAPContext(Map map) {
        this.LIZ = map;
    }
}
