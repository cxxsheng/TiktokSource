package com.bytedance.kmp.aweme;

import X.C0EO6;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

@Serializable
/* loaded from: classes54.dex */
public final class FeedCardSwiperButtonConfig {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIIIIZZ = {null, null, null, null, new ArrayListSerializer(StringSerializer.INSTANCE), null, null, null};
    public final Integer LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final List<String> LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;

    public static final class Companion {
        public final KSerializer<FeedCardSwiperButtonConfig> serializer() {
            return C0EO6.LIZ;
        }
    }

    public FeedCardSwiperButtonConfig() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
    }

    public FeedCardSwiperButtonConfig(int i, Integer num, String str, String str2, String str3, List list, String str4, String str5, String str6) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EO6.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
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
            this.LIZLLL = str3;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = list;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = str4;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = str5;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = str6;
        }
    }
}
