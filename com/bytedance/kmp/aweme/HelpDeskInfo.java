package com.bytedance.kmp.aweme;

import X.C0EMU;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class HelpDeskInfo {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public static final class Companion {
        public final KSerializer<HelpDeskInfo> serializer() {
            return C0EMU.LIZ;
        }
    }

    public HelpDeskInfo() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public HelpDeskInfo(int i, String str, String str2, String str3) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EMU.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str3;
        }
    }
}
