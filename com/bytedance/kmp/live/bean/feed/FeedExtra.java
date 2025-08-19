package com.bytedance.kmp.live.bean.feed;

import X.C372330Ec0;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class FeedExtra extends Extra {
    public static final Companion Companion = new Companion();
    public final long LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final LogPb LJFF;

    public static final class Companion {
        public final KSerializer<FeedExtra> serializer() {
            return C372330Ec0.LIZ;
        }
    }

    public FeedExtra() {
        this.LIZIZ = -1L;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public FeedExtra(int i, boolean z, long j, String str, String str2, String str3, LogPb logPb) {
        super(i, z);
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C372330Ec0.LIZIZ);
        }
        if ((i & 2) == 0) {
            this.LIZIZ = -1L;
        } else {
            this.LIZIZ = j;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = str2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = str3;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = logPb;
        }
    }
}
