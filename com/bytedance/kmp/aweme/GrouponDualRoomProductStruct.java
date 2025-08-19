package com.bytedance.kmp.aweme;

import X.C0E83;
import X.C0EA0;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class GrouponDualRoomProductStruct {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJFF = {null, null, null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(C0E83.LIZLLL), new KSerializer[0]), null};
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final UrlModel LIZLLL;
    public final Long LJ;

    public static final class Companion {
        public final KSerializer<GrouponDualRoomProductStruct> serializer() {
            return C0EA0.LIZ;
        }
    }

    public GrouponDualRoomProductStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
    }

    public GrouponDualRoomProductStruct(int i, UrlModel urlModel, Long l, String str, String str2, String str3) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EA0.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str3;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = urlModel;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = l;
        }
    }
}
