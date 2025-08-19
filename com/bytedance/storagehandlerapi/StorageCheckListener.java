package com.bytedance.storagehandlerapi;

/* loaded from: classes21.dex */
public interface StorageCheckListener {

    public enum Operate {
        OPEN,
        NATIVE_OPEN,
        MKDIR,
        NATIVE_MKDIR,
        DELETE,
        NATIVE_DELETE,
        RENAME,
        LINK,
        MKFIFO
    }

    void LIZ(String str, String str2, Operate operate, boolean z);

    void LIZIZ();

    boolean LIZJ(String str);

    boolean LIZLLL(String str, String str2);

    void LJ();

    void LJFF();

    void LJI();

    void LJII();

    void LJIIIIZZ();

    void onOpen();
}
