package com.bytedance.kmp.aweme;

import X.C0EL4;
import X.C367030EKk;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class ProfileTabInfo {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJ = {new ArrayListSerializer(IntSerializer.INSTANCE), null, new ArrayListSerializer(C367030EKk.LIZ), null};
    public final List<Integer> LIZ;
    public final Integer LIZIZ;
    public final List<ProfileTabStruct> LIZJ;
    public final LandingSwitchEditInfo LIZLLL;

    public static final class Companion {
        public final KSerializer<ProfileTabInfo> serializer() {
            return C0EL4.LIZ;
        }
    }

    public ProfileTabInfo() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
    }

    public ProfileTabInfo(int i, List list, Integer num, List list2, LandingSwitchEditInfo landingSwitchEditInfo) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EL4.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = list;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = num;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = list2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = landingSwitchEditInfo;
        }
    }
}
