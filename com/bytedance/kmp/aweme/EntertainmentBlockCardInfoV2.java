package com.bytedance.kmp.aweme;

import X.C0E83;
import X.C367270ELi;
import X.C367280ELj;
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
import kotlinx.serialization.internal.StringSerializer;

@Serializable
/* loaded from: classes54.dex */
public final class EntertainmentBlockCardInfoV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJII;
    public final String LIZ;
    public final List<String> LIZIZ;
    public final List<String> LIZJ;
    public final UrlModel LIZLLL;
    public final UrlModel LJ;
    public final List<EntertainmentButtonInfoV2> LJFF;
    public final EntertainmentItemLabelV2 LJI;

    public static final class Companion {
        public final KSerializer<EntertainmentBlockCardInfoV2> serializer() {
            return C367270ELi.LIZ;
        }
    }

    public EntertainmentBlockCardInfoV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
    }

    static {
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(UrlModel.class);
        C0E83 c0e83 = C0E83.LIZLLL;
        LJII = new KSerializer[]{null, new ArrayListSerializer(stringSerializer), new ArrayListSerializer(stringSerializer), new ContextualSerializer(orCreateKotlinClass, BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), new ArrayListSerializer(C367280ELj.LIZ), null};
    }

    public EntertainmentBlockCardInfoV2(int i, String str, List list, List list2, UrlModel urlModel, UrlModel urlModel2, List list3, EntertainmentItemLabelV2 entertainmentItemLabelV2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C367270ELi.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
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
            this.LIZLLL = urlModel;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = urlModel2;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = list3;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = entertainmentItemLabelV2;
        }
    }
}
