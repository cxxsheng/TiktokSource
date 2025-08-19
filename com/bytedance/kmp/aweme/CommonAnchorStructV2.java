package com.bytedance.kmp.aweme;

import X.C364050E8y;
import X.C364870ECc;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class CommonAnchorStructV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZLLL = {null, new ArrayListSerializer(C364050E8y.LIZ), null};
    public final CommonAnchorBasicInfoStructV2 LIZ;
    public final List<AnchorSceneInfoV2> LIZIZ;
    public final Boolean LIZJ;

    public static final class Companion {
        public final KSerializer<CommonAnchorStructV2> serializer() {
            return C364870ECc.LIZ;
        }
    }

    public CommonAnchorStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public CommonAnchorStructV2(int i, CommonAnchorBasicInfoStructV2 commonAnchorBasicInfoStructV2, List list, Boolean bool) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C364870ECc.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = commonAnchorBasicInfoStructV2;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = list;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = bool;
        }
    }
}
