package com.bytedance.timonbase.sensitive.detect.cacher;

import X.C959170axU;
import java.util.List;
import kotlin.Deprecated;

/* loaded from: classes21.dex */
public interface ISensitiveContentCache {

    @Deprecated(message = "please using string")
    public enum Type {
        DEFAULT,
        CLIPBOARD,
        LOCATION,
        STORAGE,
        STORAGE_B,
        STORAGE_KB,
        STORAGE_MB,
        STORAGE_FREE_B,
        STORAGE_FREE_KB,
        STORAGE_FREE_MB,
        APPLIST,
        FIRST_INSTALL_TIME,
        LAST_UPDATE_TIME
    }

    List<C959170axU> LIZ();

    void LIZIZ(Object obj);

    void LIZJ(C959170axU c959170axU);

    boolean LIZLLL();

    List<Object> LJ();
}
