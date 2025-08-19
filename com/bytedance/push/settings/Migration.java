package com.bytedance.push.settings;

/* loaded from: classes3.dex */
public interface Migration {
    boolean contains(String str);

    boolean getBoolean(String str);

    int getInt(String str);

    long getLong(String str);

    String getString(String str);
}
