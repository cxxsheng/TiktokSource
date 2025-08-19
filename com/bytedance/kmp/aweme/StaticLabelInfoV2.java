package com.bytedance.kmp.aweme;

import X.C0EH4;
import X.C0EH5;
import X.C0EH6;
import X.C0EH7;
import X.C0EH9;
import X.C0EHA;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class StaticLabelInfoV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJII = {null, new ArrayListSerializer(C0EHA.LIZ), new ArrayListSerializer(C0EH9.LIZ), new ArrayListSerializer(C0EH6.LIZ), null, new ArrayListSerializer(C0EH5.LIZ), new ArrayListSerializer(C0EH7.LIZ)};
    public final StaticLabelStyleV2 LIZ;
    public final List<LabelContainerV2> LIZIZ;
    public final List<LabelActionV2> LIZJ;
    public final List<LabelDataV2> LIZLLL;
    public final String LJ;
    public final List<LabelDataMapV2> LJFF;
    public final List<LabelExternalEventV2> LJI;

    public static final class Companion {
        public final KSerializer<StaticLabelInfoV2> serializer() {
            return C0EH4.LIZ;
        }
    }

    public StaticLabelInfoV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
    }

    public StaticLabelInfoV2(int i, StaticLabelStyleV2 staticLabelStyleV2, List list, List list2, List list3, String str, List list4, List list5) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EH4.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = staticLabelStyleV2;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = list;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = list2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = list3;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = str;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = list4;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = list5;
        }
    }
}
