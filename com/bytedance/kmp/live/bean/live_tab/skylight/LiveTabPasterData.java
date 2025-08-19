package com.bytedance.kmp.live.bean.live_tab.skylight;

import X.C371870EbG;
import com.bytedance.kmp.live.bean.base.ImageModel;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class LiveTabPasterData {
    public static final Companion Companion = new Companion();
    public final int LIZ;
    public final String LIZIZ;
    public final ImageModel LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final boolean LJFF;

    public static final class Companion {
        public final KSerializer<LiveTabPasterData> serializer() {
            return C371870EbG.LIZ;
        }
    }

    public LiveTabPasterData() {
        this.LIZIZ = "";
        this.LIZLLL = "";
        this.LJ = "";
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public LiveTabPasterData(int i, int i2, String str, ImageModel imageModel, String str2, String str3, boolean z) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C371870EbG.LIZIZ);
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
            this.LIZJ = null;
        } else {
            this.LIZJ = imageModel;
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
        if ((i & 32) == 0) {
            this.LJFF = false;
        } else {
            this.LJFF = z;
        }
    }
}
