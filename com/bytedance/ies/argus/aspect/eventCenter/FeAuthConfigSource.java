package com.bytedance.ies.argus.aspect.eventCenter;

/* loaded from: classes26.dex */
public enum FeAuthConfigSource {
    CONTENT_V2_FROM_LYNX_UN_FOUND(-3),
    LOGIC_ERROR(-2),
    NOT_FOUND(-1),
    UN_KNOWN(0),
    CONTENT_V2_FROM_CACHE(1),
    CONTENT_V2_FROM_CALL(2),
    CONTENT_V2_FROM_AUTO_MATCH(3),
    CONTENT_V1_FROM_MATCH(4),
    PRIVATE_DOMAINS(5),
    CONTENT_V1_FROM_CACHE(6),
    CONTENT_V2_FROM_LYNX(7);

    public final int code;

    public final int getCode() {
        return this.code;
    }

    FeAuthConfigSource(int i) {
        this.code = i;
    }
}
