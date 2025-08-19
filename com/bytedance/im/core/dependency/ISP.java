package com.bytedance.im.core.dependency;

/* loaded from: classes37.dex */
public interface ISP {
    void clearAll();

    boolean contains(String str);

    boolean getBoolean(String str, boolean z);

    byte[] getBytes(String str, byte[] bArr);

    Float getFloat(String str, Float f);

    int getInt(String str, int i);

    long getLong(String str, Long l);

    String getString(String str, String str2);

    void putBoolean(String str, boolean z);

    void putBytes(String str, byte[] bArr);

    void putFloat(String str, Float f);

    void putInt(String str, int i);

    void putLong(String str, Long l);

    void putString(String str, String str2);

    void remove(String str);
}
