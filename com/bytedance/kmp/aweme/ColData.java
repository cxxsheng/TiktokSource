package com.bytedance.kmp.aweme;

import X.C367790ENi;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class ColData {
    public static final Companion Companion = new Companion();
    public final EffectReturn LIZ;
    public final MusicReturn LIZIZ;
    public final TrendsReturn LIZJ;
    public final TempleteReturn LIZLLL;
    public final UlikeTempleteReturn LJ;
    public final BackReturn LJFF;

    public static final class Companion {
        public final KSerializer<ColData> serializer() {
            return C367790ENi.LIZ;
        }
    }

    public ColData() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
    }

    public ColData(int i, EffectReturn effectReturn, MusicReturn musicReturn, TrendsReturn trendsReturn, TempleteReturn templeteReturn, UlikeTempleteReturn ulikeTempleteReturn, BackReturn backReturn) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C367790ENi.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = effectReturn;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = musicReturn;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = trendsReturn;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = templeteReturn;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = ulikeTempleteReturn;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = backReturn;
        }
    }
}
