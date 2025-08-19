package com.bytedance.kmp.aweme;

import X.C0EMT;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

@Serializable
/* loaded from: classes54.dex */
public final class FreqControlRulesStructV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJI = {null, new ArrayListSerializer(StringSerializer.INSTANCE), null, null, null, null};
    public final String LIZ;
    public final List<String> LIZIZ;
    public final SelectRangeStructV2 LIZJ;
    public final Integer LIZLLL;
    public final Long LJ;
    public final Long LJFF;

    public static final class Companion {
        public final KSerializer<FreqControlRulesStructV2> serializer() {
            return C0EMT.LIZ;
        }
    }

    public FreqControlRulesStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
    }

    public FreqControlRulesStructV2(int i, String str, List list, SelectRangeStructV2 selectRangeStructV2, Integer num, Long l, Long l2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EMT.LIZIZ);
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
            this.LIZJ = selectRangeStructV2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = num;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = l;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = l2;
        }
    }
}
