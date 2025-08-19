package com.bytedance.kmp.live.common.ui.staticimage.config;

import X.C0ERB;
import X.C0ES5;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class Config {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZIZ = {new ArrayListSerializer(C0ERB.LIZ)};
    public final List<BizConfig> LIZ;

    public static final class Companion {
        public final KSerializer<Config> serializer() {
            return C0ES5.LIZ;
        }
    }

    public Config() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BizConfig(0));
        this.LIZ = arrayList;
    }

    public Config(int i, List list) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0ES5.LIZIZ);
        }
        if ((i & 1) == 0) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new BizConfig(0));
            this.LIZ = arrayList;
            return;
        }
        this.LIZ = list;
    }
}
