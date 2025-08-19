package com.bytedance.kmp.aweme;

import X.C0E83;
import X.C958060avh;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes17.dex */
public final class HomepageBottomToastStruct {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIIIZ = {null, null, null, null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(C0E83.LIZLLL), new KSerializer[0]), null, null, null, null};
    public final Integer LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final UrlModel LJ;
    public final Integer LJFF;
    public final Long LJI;
    public final Integer LJII;
    public final Integer LJIIIIZZ;

    public static final class Companion {
        public final KSerializer<HomepageBottomToastStruct> serializer() {
            return C958060avh.LIZ;
        }
    }

    public HomepageBottomToastStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = null;
    }

    public HomepageBottomToastStruct(int i, Integer num, String str, String str2, String str3, UrlModel urlModel, Integer num2, Long l, Integer num3, Integer num4) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C958060avh.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = str3;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = urlModel;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = num2;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = l;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = num3;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = num4;
        }
    }
}
