package com.bytedance.im.core.db.wrapper;

/* loaded from: classes37.dex */
public interface ICursor {
    void close();

    byte[] getBlob(int i);

    int getColumnIndex(String str);

    int getCount();

    int getInt(int i);

    long getLong(int i);

    String getString(int i);

    boolean moveToFirst();

    boolean moveToNext();
}
