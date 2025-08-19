package com.bytedance.kmp.aweme;

import X.C364690EBk;
import X.C365250EDo;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class EnterpriseStruct {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZJ = {new ArrayListSerializer(C364690EBk.LIZ), null};
    public final List<EnterpriseTagStruct> LIZ;
    public final EnterpriseToastStruct LIZIZ;

    public static final class Companion {
        public final KSerializer<EnterpriseStruct> serializer() {
            return C365250EDo.LIZ;
        }
    }

    public EnterpriseStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public EnterpriseStruct(int i, List list, EnterpriseToastStruct enterpriseToastStruct) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C365250EDo.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = list;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = enterpriseToastStruct;
        }
    }
}
