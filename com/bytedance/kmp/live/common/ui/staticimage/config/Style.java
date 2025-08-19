package com.bytedance.kmp.live.common.ui.staticimage.config;

import X.C369050ESe;
import X.C369060ESf;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class Style {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZIZ = {new ArrayListSerializer(C369060ESf.LIZ)};
    public final List<StyleBiz> LIZ;

    public static final class Companion {
        public final KSerializer<Style> serializer() {
            return C369050ESe.LIZ;
        }
    }

    public Style() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new StyleBiz(0));
        this.LIZ = arrayList;
    }

    public Style(int i, List list) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C369050ESe.LIZIZ);
        }
        if ((i & 1) == 0) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new StyleBiz(0));
            this.LIZ = arrayList;
            return;
        }
        this.LIZ = list;
    }
}
