package com.bytedance.kmp.live.bean.live_tab;

import X.C373890EeW;
import X.C374950EgE;
import com.bytedance.kmp.live.bean.live_tab.skylight.LiveTabComponent;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class LiveTabData {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZLLL = {new ArrayListSerializer(C373890EeW.LIZ), null, null};
    public final List<LiveTabComponent> LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;

    public static final class Companion {
        public final KSerializer<LiveTabData> serializer() {
            return C374950EgE.LIZ;
        }
    }

    public LiveTabData() {
        this.LIZIZ = -1;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public LiveTabData(int i, List list, int i2, boolean z) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C374950EgE.LIZIZ);
        }
        this.LIZ = (i & 1) == 0 ? null : list;
        if ((i & 2) == 0) {
            this.LIZIZ = -1;
        } else {
            this.LIZIZ = i2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = false;
        } else {
            this.LIZJ = z;
        }
    }
}
