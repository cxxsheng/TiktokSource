package com.bytedance.kmp.aweme;

import X.C0E83;
import X.C363970E8q;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class RewardStatisticsStruct {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJI = {null, null, null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(C0E83.LIZLLL), new KSerializer[0]), null, null};
    public final Integer LIZ;
    public final Long LIZIZ;
    public final String LIZJ;
    public final UrlModel LIZLLL;
    public final String LJ;
    public final String LJFF;

    public static final class Companion {
        public final KSerializer<RewardStatisticsStruct> serializer() {
            return C363970E8q.LIZ;
        }
    }

    public RewardStatisticsStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
    }

    public RewardStatisticsStruct(int i, UrlModel urlModel, Integer num, Long l, String str, String str2, String str3) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C363970E8q.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = l;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = urlModel;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = str2;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = str3;
        }
    }
}
