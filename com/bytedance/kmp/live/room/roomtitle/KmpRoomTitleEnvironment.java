package com.bytedance.kmp.live.room.roomtitle;

import X.C372290Ebw;
import X.InterfaceC372300Ebx;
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
public final class KmpRoomTitleEnvironment {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJFF = {null, null, null, new PolymorphicSerializer(Reflection.getOrCreateKotlinClass(InterfaceC372300Ebx.class), new Annotation[0]), null};
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final InterfaceC372300Ebx LIZLLL;
    public final IRoomTitleFuncExport LJ;

    public static final class Companion {
        public final KSerializer<KmpRoomTitleEnvironment> serializer() {
            return C372290Ebw.LIZ;
        }
    }

    public KmpRoomTitleEnvironment() {
        this.LIZJ = true;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public KmpRoomTitleEnvironment(int i, String str, String str2, boolean z, InterfaceC372300Ebx interfaceC372300Ebx, IRoomTitleFuncExport iRoomTitleFuncExport) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C372290Ebw.LIZIZ);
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
            this.LIZJ = true;
        } else {
            this.LIZJ = z;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = interfaceC372300Ebx;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = iRoomTitleFuncExport;
        }
    }
}
