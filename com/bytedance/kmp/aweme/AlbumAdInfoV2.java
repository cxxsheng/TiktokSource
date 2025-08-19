package com.bytedance.kmp.aweme;

import X.C368020EOf;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class AlbumAdInfoV2 {
    public static final Companion Companion = new Companion();
    public final AlbumAdSceneV2 LIZ;
    public final AlbumAdSceneV2 LIZIZ;
    public final AlbumAdSceneV2 LIZJ;
    public final AlbumAdSceneV2 LIZLLL;

    public static final class Companion {
        public final KSerializer<AlbumAdInfoV2> serializer() {
            return C368020EOf.LIZ;
        }
    }

    public AlbumAdInfoV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
    }

    public AlbumAdInfoV2(int i, AlbumAdSceneV2 albumAdSceneV2, AlbumAdSceneV2 albumAdSceneV22, AlbumAdSceneV2 albumAdSceneV23, AlbumAdSceneV2 albumAdSceneV24) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C368020EOf.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = albumAdSceneV2;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = albumAdSceneV22;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = albumAdSceneV23;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = albumAdSceneV24;
        }
    }
}
