package com.bytedance.kmp.live.bean.live_tab.skylight;

import X.C373860EeT;
import com.bytedance.kmp.live.bean.Room;
import com.bytedance.kmp.live.bean.base.ImageModel;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class LiveTabOperationModuleData {
    public static final Companion Companion = new Companion();
    public final LiveTabOperationLabel LIZ;
    public final Room LIZIZ;
    public final String LIZJ;
    public final ImageModel LIZLLL;
    public final String LJ;
    public final boolean LJFF;

    public static final class Companion {
        public final KSerializer<LiveTabOperationModuleData> serializer() {
            return C373860EeT.LIZ;
        }
    }

    public LiveTabOperationModuleData() {
        this.LIZJ = "";
        this.LJ = "";
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public LiveTabOperationModuleData(int i, LiveTabOperationLabel liveTabOperationLabel, Room room, String str, ImageModel imageModel, String str2, boolean z) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C373860EeT.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = liveTabOperationLabel;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = room;
        }
        if ((i & 4) == 0) {
            this.LIZJ = "";
        } else {
            this.LIZJ = str;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = imageModel;
        }
        if ((i & 16) == 0) {
            this.LJ = "";
        } else {
            this.LJ = str2;
        }
        if ((i & 32) == 0) {
            this.LJFF = false;
        } else {
            this.LJFF = z;
        }
    }
}
