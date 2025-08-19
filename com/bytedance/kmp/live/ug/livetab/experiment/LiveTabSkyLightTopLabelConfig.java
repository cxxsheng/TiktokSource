package com.bytedance.kmp.live.ug.livetab.experiment;

import X.C384690Evw;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class LiveTabSkyLightTopLabelConfig {
    public static final Companion Companion = new Companion();
    public final boolean LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public static final class Companion {
        public final KSerializer<LiveTabSkyLightTopLabelConfig> serializer() {
            return C384690Evw.LIZ;
        }
    }

    public LiveTabSkyLightTopLabelConfig() {
        this.LIZIZ = "常看主播";
        this.LIZJ = "精彩直播";
        this.LIZLLL = "暂无常看主播";
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public LiveTabSkyLightTopLabelConfig(int i, boolean z, String str, String str2, String str3) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C384690Evw.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = false;
        } else {
            this.LIZ = z;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = "常看主播";
        } else {
            this.LIZIZ = str;
        }
        if ((i & 4) == 0) {
            this.LIZJ = "精彩直播";
        } else {
            this.LIZJ = str2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = "暂无常看主播";
        } else {
            this.LIZLLL = str3;
        }
    }
}
