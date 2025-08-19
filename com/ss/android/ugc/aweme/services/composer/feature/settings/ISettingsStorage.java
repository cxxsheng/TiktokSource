package com.ss.android.ugc.aweme.services.composer.feature.settings;

/* loaded from: classes47.dex */
public interface ISettingsStorage {
    boolean readBoolean(String str, boolean z);

    double readDouble(String str, double d);

    float readFloat(String str, float f);

    int readInt(String str, int i);

    long readLong(String str, long j);

    String readString(String str, String str2);

    void saveBoolean(String str, boolean z);

    void saveDouble(String str, double d);

    void saveFloat(String str, float f);

    void saveInt(String str, int i);

    void saveLong(String str, long j);

    void saveString(String str, String str2);
}
