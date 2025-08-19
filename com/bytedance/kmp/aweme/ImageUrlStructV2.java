package com.bytedance.kmp.aweme;

import X.AbstractC971980bI9;
import X.C0E89;
import X.C962070b2A;
import com.ss.ugc.aweme.CompressedUrlList;
import java.util.List;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

@Serializable
/* loaded from: classes54.dex */
public final class ImageUrlStructV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIJ;
    public final String LIZ;
    public final List<String> LIZIZ;
    public final List<String> LIZJ;
    public final Integer LIZLLL;
    public final Integer LJ;
    public final List<String> LJFF;
    public final VideoStructV2 LJI;
    public final Integer LJII;
    public final Integer LJIIIIZZ;
    public final Integer LJIIIZ;
    public final List<InteractionStickerStructV2> LJIIJ;
    public final ImageExtraStructV2 LJIIJJI;
    public final Boolean LJIIL;
    public final String LJIILIIL;
    public final String LJIILJJIL;
    public final Integer LJIILL;
    public final CompressedUrlList LJIILLIIL;
    public final Integer LJIIZILJ;

    public static final class Companion {
        public final KSerializer<ImageUrlStructV2> serializer() {
            return C0E89.LIZ;
        }
    }

    public ImageUrlStructV2() {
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
    }

    static {
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        LJIJ = new KSerializer[]{null, new ArrayListSerializer(stringSerializer), new ArrayListSerializer(stringSerializer), null, null, new ArrayListSerializer(stringSerializer), null, null, null, null, new ArrayListSerializer(C962070b2A.LIZ), null, null, null, null, null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(CompressedUrlList.class), BuiltinSerializersKt.getNullable(new AbstractC971980bI9<CompressedUrlList>() { // from class: X.0E82
            {
                Reflection.getOrCreateKotlinClass(CompressedUrlList.class);
            }
        }), new KSerializer[0]), null};
    }

    public ImageUrlStructV2(int i, String str, List list, List list2, Integer num, Integer num2, List list3, VideoStructV2 videoStructV2, Integer num3, Integer num4, Integer num5, List list4, ImageExtraStructV2 imageExtraStructV2, Boolean bool, String str2, String str3, Integer num6, CompressedUrlList compressedUrlList, Integer num7) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0E89.LIZIZ);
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
            this.LIZJ = list2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = num;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = num2;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = list3;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = videoStructV2;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = num3;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = num4;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = num5;
        }
        if ((i & 1024) == 0) {
            this.LJIIJ = null;
        } else {
            this.LJIIJ = list4;
        }
        if ((i & 2048) == 0) {
            this.LJIIJJI = null;
        } else {
            this.LJIIJJI = imageExtraStructV2;
        }
        if ((i & 4096) == 0) {
            this.LJIIL = null;
        } else {
            this.LJIIL = bool;
        }
        if ((i & 8192) == 0) {
            this.LJIILIIL = null;
        } else {
            this.LJIILIIL = str2;
        }
        if ((i & 16384) == 0) {
            this.LJIILJJIL = null;
        } else {
            this.LJIILJJIL = str3;
        }
        if ((32768 & i) == 0) {
            this.LJIILL = null;
        } else {
            this.LJIILL = num6;
        }
        if ((65536 & i) == 0) {
            this.LJIILLIIL = null;
        } else {
            this.LJIILLIIL = compressedUrlList;
        }
        if ((i & 131072) == 0) {
            this.LJIIZILJ = null;
        } else {
            this.LJIIZILJ = num7;
        }
    }
}
