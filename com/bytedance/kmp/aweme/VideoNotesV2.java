package com.bytedance.kmp.aweme;

import X.C0EHD;
import X.C0ELL;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class VideoNotesV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJI = {null, new ArrayListSerializer(C0EHD.LIZ), null, null, null, null};
    public final String LIZ;
    public final List<VideoNoteItem> LIZIZ;
    public final BasicPrefixStruct LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;

    public static final class Companion {
        public final KSerializer<VideoNotesV2> serializer() {
            return C0ELL.LIZ;
        }
    }

    public VideoNotesV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
    }

    public VideoNotesV2(int i, String str, List list, BasicPrefixStruct basicPrefixStruct, String str2, String str3, String str4) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0ELL.LIZIZ);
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
            this.LIZJ = basicPrefixStruct;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = str2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = str3;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = str4;
        }
    }
}
