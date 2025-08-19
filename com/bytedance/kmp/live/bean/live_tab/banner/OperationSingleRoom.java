package com.bytedance.kmp.live.bean.live_tab.banner;

import X.C373900EeX;
import com.bytedance.kmp.live.bean.Room;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class OperationSingleRoom {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final Room LIZIZ;
    public final String LIZJ;

    public static final class Companion {
        public final KSerializer<OperationSingleRoom> serializer() {
            return C373900EeX.LIZ;
        }
    }

    public OperationSingleRoom() {
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public OperationSingleRoom(int i, String str, Room room, String str2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C373900EeX.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = room;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str2;
        }
    }
}
