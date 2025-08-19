package com.bytedance.kmp.aweme;

import X.C366940EKb;
import X.C367030EKk;
import X.C368190EOw;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class ComponentNormative {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZJ = {new ArrayListSerializer(C367030EKk.LIZ), new ArrayListSerializer(C368190EOw.LIZ)};
    public final List<ProfileTabStruct> LIZ;
    public final List<CardEntryStruct> LIZIZ;

    public static final class Companion {
        public final KSerializer<ComponentNormative> serializer() {
            return C366940EKb.LIZ;
        }
    }

    public ComponentNormative() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public ComponentNormative(int i, List list, List list2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C366940EKb.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = list;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = list2;
        }
    }
}
