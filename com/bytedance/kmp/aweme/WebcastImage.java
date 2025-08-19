package com.bytedance.kmp.aweme;

import X.C0ELU;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

@Serializable
/* loaded from: classes54.dex */
public final class WebcastImage {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIIIZ = {new ArrayListSerializer(StringSerializer.INSTANCE), null, null, null, null, null, null, null, null};
    public final List<String> LIZ;
    public final String LIZIZ;
    public final Long LIZJ;
    public final Long LIZLLL;
    public final String LJ;
    public final Integer LJFF;
    public final String LJI;
    public final WebcastImageContent LJII;
    public final Boolean LJIIIIZZ;

    public static final class Companion {
        public final KSerializer<WebcastImage> serializer() {
            return C0ELU.LIZ;
        }
    }

    public WebcastImage() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = null;
    }

    public WebcastImage(int i, List list, String str, Long l, Long l2, String str2, Integer num, String str3, WebcastImageContent webcastImageContent, Boolean bool) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0ELU.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = list;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = l;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = l2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = str2;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = num;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = str3;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = webcastImageContent;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = bool;
        }
    }
}
