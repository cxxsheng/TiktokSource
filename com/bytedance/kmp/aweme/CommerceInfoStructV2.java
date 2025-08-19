package com.bytedance.kmp.aweme;

import X.C0E83;
import X.C0ENK;
import X.C0ERC;
import X.C0ERD;
import X.C2394361IhT;
import X.C368210EOy;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.List;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class CommerceInfoStructV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIIJ;
    public final UrlModel LIZ;
    public final List<OfflineInfoStructV2> LIZIZ;
    public final List<ChallengeStructV2> LIZJ;
    public final SmartPhoneSettingsStructV2 LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final List<CommerceTaskStruct> LJII;
    public final List<UrlModel> LJIIIIZZ;
    public final List<SmartPhoneSettingsStructV2> LJIIIZ;

    public static final class Companion {
        public final KSerializer<CommerceInfoStructV2> serializer() {
            return C0ERD.LIZ;
        }
    }

    public CommerceInfoStructV2() {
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
    }

    static {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(UrlModel.class);
        C0E83 c0e83 = C0E83.LIZLLL;
        LJIIJ = new KSerializer[]{new ContextualSerializer(orCreateKotlinClass, BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), new ArrayListSerializer(C368210EOy.LIZ), new ArrayListSerializer(C2394361IhT.LIZ), null, null, null, null, new ArrayListSerializer(C0ENK.LIZ), new ArrayListSerializer(new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), c0e83, new KSerializer[0])), new ArrayListSerializer(C0ERC.LIZ)};
    }

    public CommerceInfoStructV2(int i, UrlModel urlModel, List list, List list2, SmartPhoneSettingsStructV2 smartPhoneSettingsStructV2, String str, String str2, String str3, List list3, List list4, List list5) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0ERD.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = urlModel;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = list;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = list2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = smartPhoneSettingsStructV2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = str;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = str2;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = str3;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = list3;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = list4;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = list5;
        }
    }
}
