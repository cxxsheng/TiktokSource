package com.bytedance.kmp.aweme;

import X.C367260ELh;
import X.C367280ELj;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class EntertainmentUIConfigV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIIJJI;
    public final List<EntertainmentButtonInfoV2> LIZ;
    public final List<EntertainmentButtonInfoV2> LIZIZ;
    public final EntertainmentItemLabelV2 LIZJ;
    public final PreviewConfigV2 LIZLLL;
    public final String LJ;
    public final EntertainmentItemLabelV2 LJFF;
    public final List<EntertainmentButtonInfoV2> LJI;
    public final List<EntertainmentButtonInfoV2> LJII;
    public final EntertainmentBlockCardInfoV2 LJIIIIZZ;
    public final String LJIIIZ;
    public final List<EntertainmentButtonInfoV2> LJIIJ;

    public static final class Companion {
        public final KSerializer<EntertainmentUIConfigV2> serializer() {
            return C367260ELh.LIZ;
        }
    }

    public EntertainmentUIConfigV2() {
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
    }

    static {
        C367280ELj c367280ELj = C367280ELj.LIZ;
        LJIIJJI = new KSerializer[]{new ArrayListSerializer(c367280ELj), new ArrayListSerializer(c367280ELj), null, null, null, null, new ArrayListSerializer(c367280ELj), new ArrayListSerializer(c367280ELj), null, null, new ArrayListSerializer(c367280ELj)};
    }

    public EntertainmentUIConfigV2(int i, List list, List list2, EntertainmentItemLabelV2 entertainmentItemLabelV2, PreviewConfigV2 previewConfigV2, String str, EntertainmentItemLabelV2 entertainmentItemLabelV22, List list3, List list4, EntertainmentBlockCardInfoV2 entertainmentBlockCardInfoV2, String str2, List list5) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C367260ELh.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = list;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = list2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = entertainmentItemLabelV2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = previewConfigV2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = str;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = entertainmentItemLabelV22;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = list3;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = list4;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = entertainmentBlockCardInfoV2;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = str2;
        }
        if ((i & 1024) == 0) {
            this.LJIIJ = null;
        } else {
            this.LJIIJ = list5;
        }
    }
}
