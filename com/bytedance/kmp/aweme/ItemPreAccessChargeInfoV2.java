package com.bytedance.kmp.aweme;

import X.C0E98;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

@Serializable
/* loaded from: classes54.dex */
public final class ItemPreAccessChargeInfoV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJII;
    public final Boolean LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Long LIZLLL;
    public final Long LJ;
    public final List<String> LJFF;
    public final List<String> LJI;

    public static final class Companion {
        public final KSerializer<ItemPreAccessChargeInfoV2> serializer() {
            return C0E98.LIZ;
        }
    }

    public ItemPreAccessChargeInfoV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
    }

    static {
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        LJII = new KSerializer[]{null, null, null, null, null, new ArrayListSerializer(stringSerializer), new ArrayListSerializer(stringSerializer)};
    }

    public ItemPreAccessChargeInfoV2(int i, Boolean bool, String str, String str2, Long l, Long l2, List list, List list2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0E98.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = bool;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = l;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = l2;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = list;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = list2;
        }
    }
}
