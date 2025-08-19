package com.bytedance.kmp.aweme;

import X.C0EO5;
import X.C0EO6;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class FeedCardLynxConfig {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIIL = {null, null, null, null, null, null, null, null, null, null, null, new ArrayListSerializer(C0EO6.LIZ)};
    public final String LIZ;
    public final FeedCardBackgroundInfo LIZIZ;
    public final FeedCardActionButtonInfo LIZJ;
    public final FeedCardDislikeButtonInfo LIZLLL;
    public final Integer LJ;
    public final Integer LJFF;
    public final Integer LJI;
    public final String LJII;
    public final Integer LJIIIIZZ;
    public final String LJIIIZ;
    public final FeedCardSwiperBackground LJIIJ;
    public final List<FeedCardSwiperButtonConfig> LJIIJJI;

    public static final class Companion {
        public final KSerializer<FeedCardLynxConfig> serializer() {
            return C0EO5.LIZ;
        }
    }

    public FeedCardLynxConfig() {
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
    }

    public FeedCardLynxConfig(int i, String str, FeedCardBackgroundInfo feedCardBackgroundInfo, FeedCardActionButtonInfo feedCardActionButtonInfo, FeedCardDislikeButtonInfo feedCardDislikeButtonInfo, Integer num, Integer num2, Integer num3, String str2, Integer num4, String str3, FeedCardSwiperBackground feedCardSwiperBackground, List list) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EO5.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = feedCardBackgroundInfo;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = feedCardActionButtonInfo;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = feedCardDislikeButtonInfo;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = num;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = num2;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = num3;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = str2;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = num4;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = str3;
        }
        if ((i & 1024) == 0) {
            this.LJIIJ = null;
        } else {
            this.LJIIJ = feedCardSwiperBackground;
        }
        if ((i & 2048) == 0) {
            this.LJIIJJI = null;
        } else {
            this.LJIIJJI = list;
        }
    }
}
