package com.bytedance.kmp.aweme;

import X.C0E83;
import X.C0EPR;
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
public final class PublishGuideTip {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIJJ;
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final UrlModel LJ;
    public final UrlModel LJFF;
    public final Long LJI;
    public final String LJII;
    public final Integer LJIIIIZZ;
    public final UrlModel LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final Integer LJIIL;
    public final HalfScreenPopupInfo LJIILIIL;
    public final String LJIILJJIL;
    public final TipsTaskInfo LJIILL;
    public final String LJIILLIIL;
    public final String LJIIZILJ;
    public final ClientControl LJIJ;
    public final String LJIJI;

    public static final class Companion {
        public final KSerializer<PublishGuideTip> serializer() {
            return C0EPR.LIZ;
        }
    }

    public PublishGuideTip() {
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
        this.LJIIJJI = null;
        this.LJIIL = null;
        this.LJIILIIL = null;
        this.LJIILJJIL = null;
        this.LJIILL = null;
        this.LJIILLIIL = null;
        this.LJIIZILJ = null;
        this.LJIJ = null;
        this.LJIJI = null;
    }

    static {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(UrlModel.class);
        C0E83 c0e83 = C0E83.LIZLLL;
        LJIJJ = new KSerializer[]{null, null, null, null, new ContextualSerializer(orCreateKotlinClass, BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), null, null, null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), null, null, null, null, null, null, null, null, null, null};
    }

    public PublishGuideTip(int i, String str, String str2, String str3, String str4, UrlModel urlModel, UrlModel urlModel2, Long l, String str5, Integer num, UrlModel urlModel3, String str6, String str7, Integer num2, HalfScreenPopupInfo halfScreenPopupInfo, String str8, TipsTaskInfo tipsTaskInfo, String str9, String str10, ClientControl clientControl, String str11) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EPR.LIZIZ);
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
            this.LIZLLL = str4;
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
            this.LJI = l;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = str5;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = num;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = urlModel3;
        }
        if ((i & 1024) == 0) {
            this.LJIIJ = null;
        } else {
            this.LJIIJ = str6;
        }
        if ((i & 2048) == 0) {
            this.LJIIJJI = null;
        } else {
            this.LJIIJJI = str7;
        }
        if ((i & 4096) == 0) {
            this.LJIIL = null;
        } else {
            this.LJIIL = num2;
        }
        if ((i & 8192) == 0) {
            this.LJIILIIL = null;
        } else {
            this.LJIILIIL = halfScreenPopupInfo;
        }
        if ((i & 16384) == 0) {
            this.LJIILJJIL = null;
        } else {
            this.LJIILJJIL = str8;
        }
        if ((32768 & i) == 0) {
            this.LJIILL = null;
        } else {
            this.LJIILL = tipsTaskInfo;
        }
        if ((65536 & i) == 0) {
            this.LJIILLIIL = null;
        } else {
            this.LJIILLIIL = str9;
        }
        if ((131072 & i) == 0) {
            this.LJIIZILJ = null;
        } else {
            this.LJIIZILJ = str10;
        }
        if ((262144 & i) == 0) {
            this.LJIJ = null;
        } else {
            this.LJIJ = clientControl;
        }
        if ((i & 524288) == 0) {
            this.LJIJI = null;
        } else {
            this.LJIJI = str11;
        }
    }
}
