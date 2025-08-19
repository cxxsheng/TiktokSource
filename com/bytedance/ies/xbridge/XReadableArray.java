package com.bytedance.ies.xbridge;

import java.util.List;

/* loaded from: classes19.dex */
public interface XReadableArray {
    XDynamic get(int i);

    XReadableArray getArray(int i);

    boolean getBoolean(int i);

    double getDouble(int i);

    int getInt(int i);

    XReadableMap getMap(int i);

    String getString(int i);

    XReadableType getType(int i);

    boolean isNull(int i);

    int size();

    List<Object> toList();
}
