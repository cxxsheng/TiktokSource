package com.bytedance.kmp.aweme;

import X.C0EJA;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class SearchPoiComponentStruct {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final List<SearchPoiComponentStruct> LIZIZ;
    public final Long LIZJ;
    public final String LIZLLL;
    public final RawInterfaceStruct LJ;

    public static final class Companion {
        public final KSerializer<SearchPoiComponentStruct> serializer() {
            return C0EJA.LIZ;
        }
    }

    public SearchPoiComponentStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
    }

    public SearchPoiComponentStruct(int i, String str, List list, Long l, String str2, RawInterfaceStruct rawInterfaceStruct) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EJA.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = list;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = l;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = str2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = rawInterfaceStruct;
        }
    }
}
