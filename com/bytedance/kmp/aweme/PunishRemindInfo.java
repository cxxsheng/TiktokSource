package com.bytedance.kmp.aweme;

import X.C0E83;
import X.C367530EMi;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class PunishRemindInfo {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJII;
    public final Boolean LIZ;
    public final Integer LIZIZ;
    public final PunishLinkContent LIZJ;
    public final String LIZLLL;
    public final UrlModel LJ;
    public final UrlModel LJFF;
    public final PunishLinkContent LJI;

    public static final class Companion {
        public final KSerializer<PunishRemindInfo> serializer() {
            return C367530EMi.LIZ;
        }
    }

    public PunishRemindInfo() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
    }

    static {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(UrlModel.class);
        C0E83 c0e83 = C0E83.LIZLLL;
        LJII = new KSerializer[]{null, null, null, null, new ContextualSerializer(orCreateKotlinClass, BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), null};
    }

    public PunishRemindInfo(int i, Boolean bool, Integer num, PunishLinkContent punishLinkContent, String str, UrlModel urlModel, UrlModel urlModel2, PunishLinkContent punishLinkContent2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C367530EMi.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = bool;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = num;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = punishLinkContent;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = str;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = urlModel;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = urlModel2;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = punishLinkContent2;
        }
    }
}
