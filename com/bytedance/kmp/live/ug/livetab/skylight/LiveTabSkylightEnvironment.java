package com.bytedance.kmp.live.ug.livetab.skylight;

import X.C1F8P;
import X.C384880EwF;
import X.InterfaceC384220EvB;
import X.InterfaceC384360EvP;
import X.InterfaceC384440EvX;
import X.InterfaceC384890EwG;
import com.bytedance.kmp.live.ug.livetab.skylight.environment.ISkylightViewModel;
import com.xiaomi.mipush.sdk.Constants;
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
public final class LiveTabSkylightEnvironment {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIIJJI = {null, new PolymorphicSerializer(Reflection.getOrCreateKotlinClass(InterfaceC384360EvP.class), new Annotation[0]), new PolymorphicSerializer(Reflection.getOrCreateKotlinClass(InterfaceC384440EvX.class), new Annotation[0]), new PolymorphicSerializer(Reflection.getOrCreateKotlinClass(InterfaceC384220EvB.class), new Annotation[0]), new PolymorphicSerializer(Reflection.getOrCreateKotlinClass(InterfaceC384890EwG.class), new Annotation[0]), null, null, null, null, null, null};
    public final long LIZ;
    public InterfaceC384360EvP LIZIZ;
    public InterfaceC384440EvX LIZJ;
    public InterfaceC384220EvB LIZLLL;
    public InterfaceC384890EwG LJ;
    public String LJFF;
    public long LJI;
    public boolean LJII;
    public int LJIIIIZZ;
    public boolean LJIIIZ;
    public final ISkylightViewModel LJIIJ;

    public static final class Companion {
        public final KSerializer<LiveTabSkylightEnvironment> serializer() {
            return C384880EwF.LIZ;
        }
    }

    public LiveTabSkylightEnvironment() {
        this.LIZ = C1F8P.LIZ().LIZIZ();
        this.LJFF = "FF000000";
        this.LJI = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
        this.LJIIJ = new LiveTabSkylightViewModel(this);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public LiveTabSkylightEnvironment(int i, long j, InterfaceC384360EvP interfaceC384360EvP, InterfaceC384440EvX interfaceC384440EvX, InterfaceC384220EvB interfaceC384220EvB, InterfaceC384890EwG interfaceC384890EwG, String str, long j2, boolean z, int i2, boolean z2, ISkylightViewModel iSkylightViewModel) {
        if (1024 != (i & 1024)) {
            PluginExceptionsKt.throwMissingFieldException(i, 1024, C384880EwF.LIZIZ);
        }
        this.LIZ = (i & 1) == 0 ? C1F8P.LIZ().LIZIZ() : j;
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = interfaceC384360EvP;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = interfaceC384440EvX;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = interfaceC384220EvB;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = interfaceC384890EwG;
        }
        this.LJFF = (i & 32) == 0 ? "FF000000" : str;
        this.LJI = (i & 64) == 0 ? Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL : j2;
        if ((i & 128) == 0) {
            this.LJII = false;
        } else {
            this.LJII = z;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = 0;
        } else {
            this.LJIIIIZZ = i2;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = false;
        } else {
            this.LJIIIZ = z2;
        }
        this.LJIIJ = iSkylightViewModel;
    }
}
