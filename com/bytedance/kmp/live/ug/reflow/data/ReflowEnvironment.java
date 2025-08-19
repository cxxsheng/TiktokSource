package com.bytedance.kmp.live.ug.reflow.data;

import X.C0FF5;
import X.C0FF6;
import com.bytedance.kmp.live.bean.UrlModel;
import java.lang.annotation.Annotation;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ReplaceWith;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.PolymorphicSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

@Serializable
/* loaded from: classes54.dex */
public final class ReflowEnvironment {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIJJLI;
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final UrlModel LJIIIZ;
    public final String LJIIJ;
    public final boolean LJIIJJI;
    public final boolean LJIIL;
    public final boolean LJIILIIL;
    public final String LJIILJJIL;
    public final String LJIILL;
    public final Map<String, String> LJIILLIIL;
    public final long LJIIZILJ;
    public final C0FF6 LJIJ;
    public final BackPackData LJIJI;
    public final Lazy LJIJJ;

    public static final class Companion {
        public final KSerializer<ReflowEnvironment> serializer() {
            return C0FF5.LIZ;
        }
    }

    public ReflowEnvironment() {
        this.LIZ = "";
        this.LIZJ = "";
        this.LIZLLL = "";
        this.LJFF = "";
        this.LJI = "";
        this.LJII = "";
        this.LJIIIIZZ = "";
        this.LJIIJ = "";
        this.LJIIJJI = true;
        this.LJIIL = true;
        this.LJIILJJIL = "";
        this.LJIILL = "";
        this.LJIILLIIL = MapsKt__MapsKt.emptyMap();
        this.LJIJJ = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 118));
    }

    static {
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        LJIJJLI = new KSerializer[]{null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, new LinkedHashMapSerializer(stringSerializer, stringSerializer), null, new PolymorphicSerializer(Reflection.getOrCreateKotlinClass(C0FF6.class), new Annotation[0]), null};
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public ReflowEnvironment(int i, String str, int i2, String str2, String str3, String str4, String str5, String str6, String str7, String str8, UrlModel urlModel, String str9, boolean z, boolean z2, boolean z3, String str10, String str11, Map map, long j, C0FF6 c0ff6, BackPackData backPackData) {
        long j2 = j;
        Map map2 = map;
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0FF5.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = "";
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = 0;
        } else {
            this.LIZIZ = i2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = "";
        } else {
            this.LIZJ = str2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = "";
        } else {
            this.LIZLLL = str3;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = str4;
        }
        if ((i & 32) == 0) {
            this.LJFF = "";
        } else {
            this.LJFF = str5;
        }
        if ((i & 64) == 0) {
            this.LJI = "";
        } else {
            this.LJI = str6;
        }
        if ((i & 128) == 0) {
            this.LJII = "";
        } else {
            this.LJII = str7;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = "";
        } else {
            this.LJIIIIZZ = str8;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = urlModel;
        }
        if ((i & 1024) == 0) {
            this.LJIIJ = "";
        } else {
            this.LJIIJ = str9;
        }
        if ((i & 2048) == 0) {
            this.LJIIJJI = true;
        } else {
            this.LJIIJJI = z;
        }
        if ((i & 4096) == 0) {
            this.LJIIL = true;
        } else {
            this.LJIIL = z2;
        }
        if ((i & 8192) == 0) {
            this.LJIILIIL = false;
        } else {
            this.LJIILIIL = z3;
        }
        if ((i & 16384) == 0) {
            this.LJIILJJIL = "";
        } else {
            this.LJIILJJIL = str10;
        }
        if ((32768 & i) == 0) {
            this.LJIILL = "";
        } else {
            this.LJIILL = str11;
        }
        this.LJIILLIIL = (65536 & i) == 0 ? MapsKt__MapsKt.emptyMap() : map2;
        this.LJIIZILJ = (131072 & i) == 0 ? 0L : j2;
        if ((262144 & i) == 0) {
            this.LJIJ = null;
        } else {
            this.LJIJ = c0ff6;
        }
        if ((i & 524288) == 0) {
            this.LJIJI = null;
        } else {
            this.LJIJI = backPackData;
        }
        this.LJIJJ = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 118));
    }
}
