package com.bytedance.kmp.aweme;

import X.C965650b7w;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

@Serializable
/* loaded from: classes17.dex */
public final class TemplateExtraInfo {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIIZILJ;
    public final String LIZ;
    public final Integer LIZIZ;
    public final String LIZJ;
    public final RawMapStruct LIZLLL;
    public final RawMapStruct LJ;
    public final long[] LJFF;
    public final List<String> LJI;
    public final RawMapStruct LJII;
    public final String LJIIIIZZ;
    public final RawMapStruct LJIIIZ;
    public final TemplateAuthorV2 LJIIJ;
    public final Integer LJIIJJI;
    public final String LJIIL;
    public final List<String> LJIILIIL;
    public final Integer LJIILJJIL;
    public final Integer LJIILL;
    public final String LJIILLIIL;

    /* loaded from: classes54.dex */
    public static final class Companion {
        public final KSerializer<TemplateExtraInfo> serializer() {
            return C965650b7w.LIZ;
        }
    }

    public TemplateExtraInfo() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = null;
        this.LJIIIZ = null;
        this.LJIIJ = null;
        this.LJIIJJI = null;
        this.LJIIL = null;
        this.LJIILIIL = null;
        this.LJIILJJIL = null;
        this.LJIILL = null;
        this.LJIILLIIL = null;
    }

    static {
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        LJIIZILJ = new KSerializer[]{null, null, null, null, null, null, new ArrayListSerializer(stringSerializer), null, null, null, null, null, null, new ArrayListSerializer(stringSerializer), null, null, null};
    }

    public TemplateExtraInfo(int i, String str, Integer num, String str2, RawMapStruct rawMapStruct, RawMapStruct rawMapStruct2, long[] jArr, List list, RawMapStruct rawMapStruct3, String str3, RawMapStruct rawMapStruct4, TemplateAuthorV2 templateAuthorV2, Integer num2, String str4, List list2, Integer num3, Integer num4, String str5) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C965650b7w.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = num;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = rawMapStruct;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = rawMapStruct2;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = jArr;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = list;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = rawMapStruct3;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = str3;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = rawMapStruct4;
        }
        if ((i & 1024) == 0) {
            this.LJIIJ = null;
        } else {
            this.LJIIJ = templateAuthorV2;
        }
        if ((i & 2048) == 0) {
            this.LJIIJJI = null;
        } else {
            this.LJIIJJI = num2;
        }
        if ((i & 4096) == 0) {
            this.LJIIL = null;
        } else {
            this.LJIIL = str4;
        }
        if ((i & 8192) == 0) {
            this.LJIILIIL = null;
        } else {
            this.LJIILIIL = list2;
        }
        if ((i & 16384) == 0) {
            this.LJIILJJIL = null;
        } else {
            this.LJIILJJIL = num3;
        }
        if ((32768 & i) == 0) {
            this.LJIILL = null;
        } else {
            this.LJIILL = num4;
        }
        if ((i & LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP) == 0) {
            this.LJIILLIIL = null;
        } else {
            this.LJIILLIIL = str5;
        }
    }
}
