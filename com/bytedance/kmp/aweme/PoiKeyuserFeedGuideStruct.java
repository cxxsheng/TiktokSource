package com.bytedance.kmp.aweme;

import X.C0E83;
import X.C366770EJk;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class PoiKeyuserFeedGuideStruct {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJII = {null, null, null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(C0E83.LIZLLL), new KSerializer[0]), null, null, null};
    public final Long LIZ;
    public final String LIZIZ;
    public final PoiKeyuserGuidTextConf LIZJ;
    public final UrlModel LIZLLL;
    public final String LJ;
    public final PoiKeyuserGuidTextConf LJFF;
    public final String LJI;

    public static final class Companion {
        public final KSerializer<PoiKeyuserFeedGuideStruct> serializer() {
            return C366770EJk.LIZ;
        }
    }

    public PoiKeyuserFeedGuideStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
    }

    public PoiKeyuserFeedGuideStruct(int i, Long l, String str, PoiKeyuserGuidTextConf poiKeyuserGuidTextConf, UrlModel urlModel, String str2, PoiKeyuserGuidTextConf poiKeyuserGuidTextConf2, String str3) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C366770EJk.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = l;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = poiKeyuserGuidTextConf;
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
            this.LJFF = poiKeyuserGuidTextConf2;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = str3;
        }
    }
}
