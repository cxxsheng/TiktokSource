package com.bytedance.kmp.live.ug.livetab.skylight.tabs.model;

import X.C384310EvK;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class KMPTabUIInfo {
    public static final Companion Companion = new Companion();
    public int LIZ;
    public String LIZIZ;
    public int LIZJ;
    public String LIZLLL;
    public String LJ;
    public final MutableStateFlow<Boolean> LJFF;

    public static final class Companion {
        public final KSerializer<KMPTabUIInfo> serializer() {
            return C384310EvK.LIZ;
        }
    }

    public KMPTabUIInfo() {
        this.LIZIZ = "";
        this.LIZLLL = "";
        this.LJ = "";
        this.LJFF = StateFlowKt.MutableStateFlow(Boolean.FALSE);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("value is ");
        sb.append(this.LIZ);
        sb.append(", ");
        sb.append(this.LIZIZ);
        sb.append(", ");
        sb.append(this.LIZJ);
        sb.append(", ");
        sb.append(this.LIZLLL);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof KMPTabUIInfo) {
            KMPTabUIInfo kMPTabUIInfo = (KMPTabUIInfo) obj;
            if (this.LIZ == kMPTabUIInfo.LIZ && Intrinsics.areEqual(this.LIZIZ, kMPTabUIInfo.LIZIZ) && this.LIZJ == kMPTabUIInfo.LIZJ && Intrinsics.areEqual(this.LIZLLL, kMPTabUIInfo.LIZLLL)) {
                return true;
            }
            return false;
        }
        return super.equals(obj);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public KMPTabUIInfo(int i, int i2, int i3, String str, String str2, String str3) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C384310EvK.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = 0;
        } else {
            this.LIZ = i2;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = "";
        } else {
            this.LIZIZ = str;
        }
        if ((i & 4) == 0) {
            this.LIZJ = 0;
        } else {
            this.LIZJ = i3;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = "";
        } else {
            this.LIZLLL = str2;
        }
        if ((i & 16) == 0) {
            this.LJ = "";
        } else {
            this.LJ = str3;
        }
        this.LJFF = StateFlowKt.MutableStateFlow(Boolean.FALSE);
    }
}
