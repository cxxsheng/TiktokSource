package com.lynx.react.bridge.mapbuffer;

import X.InterfaceC2292051Egq;

/* loaded from: classes46.dex */
public interface MapBuffer extends Iterable<InterfaceC2292051Egq> {

    public enum DataType {
        NULL,
        BOOL,
        INT,
        LONG,
        DOUBLE,
        STRING,
        ARRAY
    }

    ReadableMapBuffer LJIILL(int i);

    boolean contains(int i);

    int count();

    boolean getBoolean(int i);

    double getDouble(int i);

    int getInt(int i);

    long getLong(int i);

    String getString(int i);

    DataType getType(int i);
}
