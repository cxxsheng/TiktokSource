package com.bytedance.kmp.aweme;

import X.C0E83;
import X.C0E9F;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class PoiDouLandlordUserTouchStruct {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJFF = {new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(C0E83.LIZLLL), new KSerializer[0]), null, null, null, null};
    public final UrlModel LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final AwemeStructV2 LIZLLL;
    public final Integer LJ;

    public static final class Companion {
        public final KSerializer<PoiDouLandlordUserTouchStruct> serializer() {
            return C0E9F.LIZ;
        }
    }

    public PoiDouLandlordUserTouchStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
    }

    public PoiDouLandlordUserTouchStruct(int i, UrlModel urlModel, String str, String str2, AwemeStructV2 awemeStructV2, Integer num) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0E9F.LIZIZ);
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
            this.LIZJ = str2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = awemeStructV2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = num;
        }
    }
}
