package com.bytedance.ies.xbridge;

/* loaded from: classes5.dex */
public interface XDynamic {
    XReadableArray asArray();

    boolean asBoolean();

    double asDouble();

    int asInt();

    XReadableMap asMap();

    String asString();

    XReadableType getType();

    boolean isNull();

    void recycle();
}
