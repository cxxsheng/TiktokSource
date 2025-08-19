package com.bytedance.kmp.aweme;

import X.C0EAO;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class GuideSceneInfoV2 {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;
    public final FeedOriginGidInfoV2 LIZIZ;
    public final DiamondExposeInfoV2 LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public static final class Companion {
        public final KSerializer<GuideSceneInfoV2> serializer() {
            return C0EAO.LIZ;
        }
    }

    public GuideSceneInfoV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
    }

    public GuideSceneInfoV2(int i, Integer num, FeedOriginGidInfoV2 feedOriginGidInfoV2, DiamondExposeInfoV2 diamondExposeInfoV2, String str, String str2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EAO.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = feedOriginGidInfoV2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = diamondExposeInfoV2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = str;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = str2;
        }
    }
}
