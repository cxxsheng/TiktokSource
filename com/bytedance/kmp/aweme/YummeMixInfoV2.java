package com.bytedance.kmp.aweme;

import X.C0E83;
import X.C0E8D;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class YummeMixInfoV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIIJJI = {null, null, null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(C0E83.LIZLLL), new KSerializer[0]), null, null, null, null, null, null, null};
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final UrlModel LIZLLL;
    public final YummeMixStatusV2 LJ;
    public final YummeMixStatsV2 LJFF;
    public final UserStructV2 LJI;
    public final Integer LJII;
    public final Long LJIIIIZZ;
    public final Long LJIIIZ;
    public final YummeMixCompilationTagV2 LJIIJ;

    public static final class Companion {
        public final KSerializer<YummeMixInfoV2> serializer() {
            return C0E8D.LIZ;
        }
    }

    public YummeMixInfoV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = null;
        this.LJIIIZ = null;
        this.LJIIJ = null;
    }

    public YummeMixInfoV2(int i, String str, String str2, String str3, UrlModel urlModel, YummeMixStatusV2 yummeMixStatusV2, YummeMixStatsV2 yummeMixStatsV2, UserStructV2 userStructV2, Integer num, Long l, Long l2, YummeMixCompilationTagV2 yummeMixCompilationTagV2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0E8D.LIZIZ);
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
            this.LJ = yummeMixStatusV2;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = yummeMixStatsV2;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = userStructV2;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = num;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = l;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = l2;
        }
        if ((i & 1024) == 0) {
            this.LJIIJ = null;
        } else {
            this.LJIIJ = yummeMixCompilationTagV2;
        }
    }
}
