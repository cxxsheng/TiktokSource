package com.bytedance.kmp.live.room.roomavatar;

import X.C372940Ecz;
import X.InterfaceC372950Ed0;
import com.bytedance.kmp.live.bean.UrlModel;
import java.lang.annotation.Annotation;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.PolymorphicSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class KmpRoomAvatarEnvironment {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJ = {null, null, null, new PolymorphicSerializer(Reflection.getOrCreateKotlinClass(InterfaceC372950Ed0.class), new Annotation[0])};
    public final UrlModel LIZ;
    public final UrlModel LIZIZ;
    public final String LIZJ;
    public final InterfaceC372950Ed0 LIZLLL;

    public static final class Companion {
        public final KSerializer<KmpRoomAvatarEnvironment> serializer() {
            return C372940Ecz.LIZ;
        }
    }

    public KmpRoomAvatarEnvironment() {
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public KmpRoomAvatarEnvironment(int i, UrlModel urlModel, UrlModel urlModel2, String str, InterfaceC372950Ed0 interfaceC372950Ed0) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C372940Ecz.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = urlModel;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = urlModel2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = interfaceC372950Ed0;
        }
    }
}
