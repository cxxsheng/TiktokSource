package com.bytedance.kmp.aweme;

import X.C366420EIb;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class SearchLifeServiceCoverConfig {
    public static final Companion Companion = new Companion();
    public final Long LIZ;
    public final Long LIZIZ;
    public final Boolean LIZJ;
    public final Boolean LIZLLL;

    public static final class Companion {
        public final KSerializer<SearchLifeServiceCoverConfig> serializer() {
            return C366420EIb.LIZ;
        }
    }

    public SearchLifeServiceCoverConfig() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
    }

    public SearchLifeServiceCoverConfig(int i, Long l, Long l2, Boolean bool, Boolean bool2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C366420EIb.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = l;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = l2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = bool;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = bool2;
        }
    }
}
