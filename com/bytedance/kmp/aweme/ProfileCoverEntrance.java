package com.bytedance.kmp.aweme;

import X.C0EF9;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class ProfileCoverEntrance {
    public static final Companion Companion = new Companion();
    public final ProfileUrlStruct LIZ;
    public final String LIZIZ;

    public static final class Companion {
        public final KSerializer<ProfileCoverEntrance> serializer() {
            return C0EF9.LIZ;
        }
    }

    public ProfileCoverEntrance() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public ProfileCoverEntrance(int i, ProfileUrlStruct profileUrlStruct, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EF9.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = profileUrlStruct;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str;
        }
    }
}
