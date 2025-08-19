package com.bytedance.kmp.network;

import X.C1A74;

/* loaded from: classes41.dex */
public enum Protocol {
    UNKNOWN("unknown"),
    HTTP_0_9("http/0.9"),
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    HTTP_2("http/2"),
    QUIC("quic");

    public static final C1A74 Companion = new Object() { // from class: X.1A74
    };
    public final String protocol;

    Protocol(String str) {
        this.protocol = str;
    }
}
