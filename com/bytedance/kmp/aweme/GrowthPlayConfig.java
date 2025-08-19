package com.bytedance.kmp.aweme;

import X.C367370ELs;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class GrowthPlayConfig {
    public static final Companion Companion = new Companion();
    public final Long LIZ;
    public final Integer LIZIZ;
    public final Boolean LIZJ;
    public final RawMapStruct LIZLLL;
    public final String LJ;

    public static final class Companion {
        public final KSerializer<GrowthPlayConfig> serializer() {
            return C367370ELs.LIZ;
        }
    }

    public GrowthPlayConfig() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
    }

    public GrowthPlayConfig(int i, Long l, Integer num, Boolean bool, RawMapStruct rawMapStruct, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C367370ELs.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = l;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = num;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = bool;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = rawMapStruct;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = str;
        }
    }
}
