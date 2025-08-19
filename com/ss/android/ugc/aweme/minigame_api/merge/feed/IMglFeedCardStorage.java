package com.ss.android.ugc.aweme.minigame_api.merge.feed;

/* loaded from: classes52.dex */
public interface IMglFeedCardStorage {

    public static final class DefaultImpls {
    }

    void clear();

    boolean getBoolean(String str, boolean z);

    float getFloat(String str, float f);

    int getInt(String str, int i);

    long getLong(String str, long j);

    String getString(String str, String str2);

    <T> void put(String str, T t2);

    void remove(String str);

    <T> void update(String str, T t2);
}
