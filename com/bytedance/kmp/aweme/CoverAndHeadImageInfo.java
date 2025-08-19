package com.bytedance.kmp.aweme;

import X.C0E83;
import X.C0ECN;
import X.C0EEB;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.List;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class CoverAndHeadImageInfo {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZJ = {new ArrayListSerializer(new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), C0E83.LIZLLL, new KSerializer[0])), new ArrayListSerializer(C0ECN.LIZ)};
    public final List<UrlModel> LIZ;
    public final List<ProfileUrlStruct> LIZIZ;

    public static final class Companion {
        public final KSerializer<CoverAndHeadImageInfo> serializer() {
            return C0EEB.LIZ;
        }
    }

    public CoverAndHeadImageInfo() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public CoverAndHeadImageInfo(int i, List list, List list2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EEB.LIZIZ);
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
