package com.bytedance.kmp.aweme;

import X.C0EO9;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class LVideoBriefStructV2 {
    public static final Companion Companion = new Companion();
    public final AlbumInfoStructV2 LIZ;
    public final EpisodeInfoStructNewV2 LIZIZ;
    public final XiguaGuideV2 LIZJ;
    public final LVideoHighLightV2 LIZLLL;
    public final LVideoPreviewConfigV2 LJ;
    public final Integer LJFF;
    public final Long LJI;
    public final String LJII;
    public final Boolean LJIIIIZZ;

    public static final class Companion {
        public final KSerializer<LVideoBriefStructV2> serializer() {
            return C0EO9.LIZ;
        }
    }

    public LVideoBriefStructV2() {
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

    public LVideoBriefStructV2(int i, AlbumInfoStructV2 albumInfoStructV2, EpisodeInfoStructNewV2 episodeInfoStructNewV2, XiguaGuideV2 xiguaGuideV2, LVideoHighLightV2 lVideoHighLightV2, LVideoPreviewConfigV2 lVideoPreviewConfigV2, Integer num, Long l, String str, Boolean bool) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EO9.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = albumInfoStructV2;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = episodeInfoStructNewV2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = xiguaGuideV2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = lVideoHighLightV2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = lVideoPreviewConfigV2;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = num;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = l;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = str;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = bool;
        }
    }
}
