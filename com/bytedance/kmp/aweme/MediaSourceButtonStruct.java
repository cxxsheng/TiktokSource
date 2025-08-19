package com.bytedance.kmp.aweme;

import X.C0E83;
import X.C0ERK;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class MediaSourceButtonStruct {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJII = {new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(C0E83.LIZLLL), new KSerializer[0]), null, null, null, null, null, null};
    public final UrlModel LIZ;
    public final String LIZIZ;
    public final Integer LIZJ;
    public final String LIZLLL;
    public final Long LJ;
    public final Long LJFF;
    public final Boolean LJI;

    public static final class Companion {
        public final KSerializer<MediaSourceButtonStruct> serializer() {
            return C0ERK.LIZ;
        }
    }

    public MediaSourceButtonStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
    }

    public MediaSourceButtonStruct(int i, UrlModel urlModel, String str, Integer num, String str2, Long l, Long l2, Boolean bool) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0ERK.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = urlModel;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = num;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = str2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = l;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = l2;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = bool;
        }
    }
}
