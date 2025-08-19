package com.bytedance.kmp.aweme;

import X.C0E81;
import X.C0EQ6;
import X.C2401021IsD;
import X.C365960EGh;
import X.C366320EHr;
import androidx.core.view.ViewCompat;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

@Serializable
/* loaded from: classes54.dex */
public final class TaskDetailLiteStruct {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJJIFFI;
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final List<AwemeBaseStruct> LIZLLL;
    public final List<String> LJ;
    public final List<String> LJFF;
    public final List<String> LJI;
    public final List<String> LJII;
    public final List<String> LJIIIIZZ;
    public final List<TaskMentionedUser> LJIIIZ;
    public final CreateTaskAnchorStruct LJIIJ;
    public final List<AwemeBaseStruct> LJIIJJI;
    public final List<MusicBaseStruct> LJIIL;
    public final Long LJIILIIL;
    public final List<Integer> LJIILJJIL;
    public final List<TaskElasticLayer> LJIILL;
    public final String LJIILLIIL;
    public final Integer LJIIZILJ;
    public final TaskInfoCardStruct LJIJ;
    public final TaskButtonStruct LJIJI;
    public final String LJIJJ;
    public final String LJIJJLI;
    public final String LJIL;
    public final String LJJ;
    public final String LJJI;

    public static final class Companion {
        public final KSerializer<TaskDetailLiteStruct> serializer() {
            return C0EQ6.LIZ;
        }
    }

    public TaskDetailLiteStruct() {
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
        this.LJIIZILJ = null;
        this.LJIJ = null;
        this.LJIJI = null;
        this.LJIJJ = null;
        this.LJIJJLI = null;
        this.LJIL = null;
        this.LJJ = null;
        this.LJJI = null;
    }

    static {
        C0E81 c0e81 = C0E81.LIZ;
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        LJJIFFI = new KSerializer[]{null, null, null, new ArrayListSerializer(c0e81), new ArrayListSerializer(stringSerializer), new ArrayListSerializer(stringSerializer), new ArrayListSerializer(stringSerializer), new ArrayListSerializer(stringSerializer), new ArrayListSerializer(stringSerializer), new ArrayListSerializer(C366320EHr.LIZ), null, new ArrayListSerializer(c0e81), new ArrayListSerializer(C2401021IsD.LIZ), null, new ArrayListSerializer(IntSerializer.INSTANCE), new ArrayListSerializer(C365960EGh.LIZ), null, null, null, null, null, null, null, null, null};
    }

    public TaskDetailLiteStruct(int i, String str, String str2, String str3, List list, List list2, List list3, List list4, List list5, List list6, List list7, CreateTaskAnchorStruct createTaskAnchorStruct, List list8, List list9, Long l, List list10, List list11, String str4, Integer num, TaskInfoCardStruct taskInfoCardStruct, TaskButtonStruct taskButtonStruct, String str5, String str6, String str7, String str8, String str9) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EQ6.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str3;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = list;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = list2;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = list3;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = list4;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = list5;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = list6;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = list7;
        }
        if ((i & 1024) == 0) {
            this.LJIIJ = null;
        } else {
            this.LJIIJ = createTaskAnchorStruct;
        }
        if ((i & 2048) == 0) {
            this.LJIIJJI = null;
        } else {
            this.LJIIJJI = list8;
        }
        if ((i & 4096) == 0) {
            this.LJIIL = null;
        } else {
            this.LJIIL = list9;
        }
        if ((i & 8192) == 0) {
            this.LJIILIIL = null;
        } else {
            this.LJIILIIL = l;
        }
        if ((i & 16384) == 0) {
            this.LJIILJJIL = null;
        } else {
            this.LJIILJJIL = list10;
        }
        if ((32768 & i) == 0) {
            this.LJIILL = null;
        } else {
            this.LJIILL = list11;
        }
        if ((65536 & i) == 0) {
            this.LJIILLIIL = null;
        } else {
            this.LJIILLIIL = str4;
        }
        if ((131072 & i) == 0) {
            this.LJIIZILJ = null;
        } else {
            this.LJIIZILJ = num;
        }
        if ((262144 & i) == 0) {
            this.LJIJ = null;
        } else {
            this.LJIJ = taskInfoCardStruct;
        }
        if ((524288 & i) == 0) {
            this.LJIJI = null;
        } else {
            this.LJIJI = taskButtonStruct;
        }
        if ((1048576 & i) == 0) {
            this.LJIJJ = null;
        } else {
            this.LJIJJ = str5;
        }
        if ((2097152 & i) == 0) {
            this.LJIJJLI = null;
        } else {
            this.LJIJJLI = str6;
        }
        if ((4194304 & i) == 0) {
            this.LJIL = null;
        } else {
            this.LJIL = str7;
        }
        if ((8388608 & i) == 0) {
            this.LJJ = null;
        } else {
            this.LJJ = str8;
        }
        if ((i & ViewCompat.MEASURED_STATE_TOO_SMALL) == 0) {
            this.LJJI = null;
        } else {
            this.LJJI = str9;
        }
    }
}
