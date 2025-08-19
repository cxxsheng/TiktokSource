package com.bytedance.kmp.performance.model;

import X.C2394281IhL;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

@Serializable
/* loaded from: classes48.dex */
public class KPerfFrameTraceData {
    public static final Companion Companion = new Companion();
    public long LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public int LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;
    public int LJIIL;
    public int LJIILIIL;
    public int LJIILJJIL;
    public int LJIILL;
    public int LJIILLIIL;
    public int LJIIZILJ;
    public int LJIJ;
    public int LJIJI;
    public int LJIJJ;
    public int LJIJJLI;
    public int LJIL;
    public int LJJ;
    public int LJJI;
    public int LJJIFFI;
    public int LJJII;

    public KPerfFrameTraceData() {
        this(0);
    }

    public static final class Companion {
        public final KSerializer<KPerfFrameTraceData> serializer() {
            return C2394281IhL.LIZ;
        }
    }

    public KPerfFrameTraceData(int i) {
        this.LIZ = -1L;
        this.LIZIZ = 0;
        this.LIZJ = 0;
        this.LIZLLL = 60;
        this.LJ = 0;
        this.LJFF = 0;
        this.LJI = 0;
        this.LJII = 0;
        this.LJIIIIZZ = 0;
        this.LJIIIZ = 0;
        this.LJIIJ = 0;
        this.LJIIJJI = 0;
        this.LJIIL = 0;
        this.LJIILIIL = 0;
        this.LJIILJJIL = 0;
        this.LJIILL = 0;
        this.LJIILLIIL = 0;
        this.LJIIZILJ = 0;
        this.LJIJ = 0;
        this.LJIJI = 0;
        this.LJIJJ = 0;
        this.LJIJJLI = 0;
        this.LJIL = 0;
        this.LJJ = 0;
        this.LJJI = 0;
        this.LJJIFFI = 0;
        this.LJJII = 0;
    }

    public final void LIZ(KPerfFrameTraceData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = data.LIZ;
        this.LIZIZ = data.LIZIZ;
        this.LIZLLL = data.LIZLLL;
        this.LJ = data.LJ;
        this.LJFF = data.LJFF;
        this.LJI = data.LJI;
        this.LJII = data.LJII;
        this.LJIIIIZZ = data.LJIIIIZZ;
        this.LJIIIZ = data.LJIIIZ;
        this.LJIIJ = data.LJIIJ;
        this.LJIIJJI = data.LJIIJJI;
        this.LJIIL = data.LJIIL;
        this.LJIILIIL = data.LJIILIIL;
        this.LJIILJJIL = data.LJIILJJIL;
        this.LJIILL = data.LJIILL;
        this.LJIILLIIL = data.LJIILLIIL;
        this.LJIIZILJ = data.LJIIZILJ;
        this.LJIJ = data.LJIJ;
        this.LJIJI = data.LJIJI;
        this.LJIJJ = data.LJIJJ;
        this.LJIJJLI = data.LJIJJLI;
        this.LJIL = data.LJIL;
        this.LJJ = data.LJJ;
        this.LJJII = data.LJJII;
        this.LJJIFFI = data.LJJIFFI;
        this.LJJI = data.LJJI;
    }

    @JvmStatic
    public static final /* synthetic */ void LIZIZ(KPerfFrameTraceData kPerfFrameTraceData, CompositeEncoder compositeEncoder, PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor) {
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 0) || kPerfFrameTraceData.LIZ != -1) {
            compositeEncoder.encodeLongElement(pluginGeneratedSerialDescriptor, 0, kPerfFrameTraceData.LIZ);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 1) || kPerfFrameTraceData.LIZIZ != 0) {
            compositeEncoder.encodeIntElement(pluginGeneratedSerialDescriptor, 1, kPerfFrameTraceData.LIZIZ);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 2) || kPerfFrameTraceData.LIZJ != 0) {
            compositeEncoder.encodeIntElement(pluginGeneratedSerialDescriptor, 2, kPerfFrameTraceData.LIZJ);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 3) || kPerfFrameTraceData.LIZLLL != 60) {
            compositeEncoder.encodeIntElement(pluginGeneratedSerialDescriptor, 3, kPerfFrameTraceData.LIZLLL);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 4) || kPerfFrameTraceData.LJ != 0) {
            compositeEncoder.encodeIntElement(pluginGeneratedSerialDescriptor, 4, kPerfFrameTraceData.LJ);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 5) || kPerfFrameTraceData.LJFF != 0) {
            compositeEncoder.encodeIntElement(pluginGeneratedSerialDescriptor, 5, kPerfFrameTraceData.LJFF);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 6) || kPerfFrameTraceData.LJI != 0) {
            compositeEncoder.encodeIntElement(pluginGeneratedSerialDescriptor, 6, kPerfFrameTraceData.LJI);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 7) || kPerfFrameTraceData.LJII != 0) {
            compositeEncoder.encodeIntElement(pluginGeneratedSerialDescriptor, 7, kPerfFrameTraceData.LJII);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 8) || kPerfFrameTraceData.LJIIIIZZ != 0) {
            compositeEncoder.encodeIntElement(pluginGeneratedSerialDescriptor, 8, kPerfFrameTraceData.LJIIIIZZ);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 9) || kPerfFrameTraceData.LJIIIZ != 0) {
            compositeEncoder.encodeIntElement(pluginGeneratedSerialDescriptor, 9, kPerfFrameTraceData.LJIIIZ);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 10) || kPerfFrameTraceData.LJIIJ != 0) {
            compositeEncoder.encodeIntElement(pluginGeneratedSerialDescriptor, 10, kPerfFrameTraceData.LJIIJ);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 11) || kPerfFrameTraceData.LJIIJJI != 0) {
            compositeEncoder.encodeIntElement(pluginGeneratedSerialDescriptor, 11, kPerfFrameTraceData.LJIIJJI);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 12) || kPerfFrameTraceData.LJIIL != 0) {
            compositeEncoder.encodeIntElement(pluginGeneratedSerialDescriptor, 12, kPerfFrameTraceData.LJIIL);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 13) || kPerfFrameTraceData.LJIILIIL != 0) {
            compositeEncoder.encodeIntElement(pluginGeneratedSerialDescriptor, 13, kPerfFrameTraceData.LJIILIIL);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 14) || kPerfFrameTraceData.LJIILJJIL != 0) {
            compositeEncoder.encodeIntElement(pluginGeneratedSerialDescriptor, 14, kPerfFrameTraceData.LJIILJJIL);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 15) || kPerfFrameTraceData.LJIILL != 0) {
            compositeEncoder.encodeIntElement(pluginGeneratedSerialDescriptor, 15, kPerfFrameTraceData.LJIILL);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 16) || kPerfFrameTraceData.LJIILLIIL != 0) {
            compositeEncoder.encodeIntElement(pluginGeneratedSerialDescriptor, 16, kPerfFrameTraceData.LJIILLIIL);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 17) || kPerfFrameTraceData.LJIIZILJ != 0) {
            compositeEncoder.encodeIntElement(pluginGeneratedSerialDescriptor, 17, kPerfFrameTraceData.LJIIZILJ);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 18) || kPerfFrameTraceData.LJIJ != 0) {
            compositeEncoder.encodeIntElement(pluginGeneratedSerialDescriptor, 18, kPerfFrameTraceData.LJIJ);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 19) || kPerfFrameTraceData.LJIJI != 0) {
            compositeEncoder.encodeIntElement(pluginGeneratedSerialDescriptor, 19, kPerfFrameTraceData.LJIJI);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 20) || kPerfFrameTraceData.LJIJJ != 0) {
            compositeEncoder.encodeIntElement(pluginGeneratedSerialDescriptor, 20, kPerfFrameTraceData.LJIJJ);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 21) || kPerfFrameTraceData.LJIJJLI != 0) {
            compositeEncoder.encodeIntElement(pluginGeneratedSerialDescriptor, 21, kPerfFrameTraceData.LJIJJLI);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 22) || kPerfFrameTraceData.LJIL != 0) {
            compositeEncoder.encodeIntElement(pluginGeneratedSerialDescriptor, 22, kPerfFrameTraceData.LJIL);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 23) || kPerfFrameTraceData.LJJ != 0) {
            compositeEncoder.encodeIntElement(pluginGeneratedSerialDescriptor, 23, kPerfFrameTraceData.LJJ);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 24) || kPerfFrameTraceData.LJJI != 0) {
            compositeEncoder.encodeIntElement(pluginGeneratedSerialDescriptor, 24, kPerfFrameTraceData.LJJI);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 25) || kPerfFrameTraceData.LJJIFFI != 0) {
            compositeEncoder.encodeIntElement(pluginGeneratedSerialDescriptor, 25, kPerfFrameTraceData.LJJIFFI);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 26) || kPerfFrameTraceData.LJJII != 0) {
            compositeEncoder.encodeIntElement(pluginGeneratedSerialDescriptor, 26, kPerfFrameTraceData.LJJII);
        }
    }

    public KPerfFrameTraceData(int i, long j, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21, int i22, int i23, int i24, int i25, int i26, int i27) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C2394281IhL.LIZIZ);
        }
        this.LIZ = (i & 1) == 0 ? -1L : j;
        if ((i & 2) == 0) {
            this.LIZIZ = 0;
        } else {
            this.LIZIZ = i2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = 0;
        } else {
            this.LIZJ = i3;
        }
        this.LIZLLL = (i & 8) == 0 ? 60 : i4;
        if ((i & 16) == 0) {
            this.LJ = 0;
        } else {
            this.LJ = i5;
        }
        if ((i & 32) == 0) {
            this.LJFF = 0;
        } else {
            this.LJFF = i6;
        }
        if ((i & 64) == 0) {
            this.LJI = 0;
        } else {
            this.LJI = i7;
        }
        if ((i & 128) == 0) {
            this.LJII = 0;
        } else {
            this.LJII = i8;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = 0;
        } else {
            this.LJIIIIZZ = i9;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = 0;
        } else {
            this.LJIIIZ = i10;
        }
        if ((i & 1024) == 0) {
            this.LJIIJ = 0;
        } else {
            this.LJIIJ = i11;
        }
        if ((i & 2048) == 0) {
            this.LJIIJJI = 0;
        } else {
            this.LJIIJJI = i12;
        }
        if ((i & 4096) == 0) {
            this.LJIIL = 0;
        } else {
            this.LJIIL = i13;
        }
        if ((i & 8192) == 0) {
            this.LJIILIIL = 0;
        } else {
            this.LJIILIIL = i14;
        }
        if ((i & 16384) == 0) {
            this.LJIILJJIL = 0;
        } else {
            this.LJIILJJIL = i15;
        }
        if ((32768 & i) == 0) {
            this.LJIILL = 0;
        } else {
            this.LJIILL = i16;
        }
        if ((65536 & i) == 0) {
            this.LJIILLIIL = 0;
        } else {
            this.LJIILLIIL = i17;
        }
        if ((131072 & i) == 0) {
            this.LJIIZILJ = 0;
        } else {
            this.LJIIZILJ = i18;
        }
        if ((262144 & i) == 0) {
            this.LJIJ = 0;
        } else {
            this.LJIJ = i19;
        }
        if ((524288 & i) == 0) {
            this.LJIJI = 0;
        } else {
            this.LJIJI = i20;
        }
        if ((1048576 & i) == 0) {
            this.LJIJJ = 0;
        } else {
            this.LJIJJ = i21;
        }
        if ((2097152 & i) == 0) {
            this.LJIJJLI = 0;
        } else {
            this.LJIJJLI = i22;
        }
        if ((4194304 & i) == 0) {
            this.LJIL = 0;
        } else {
            this.LJIL = i23;
        }
        if ((8388608 & i) == 0) {
            this.LJJ = 0;
        } else {
            this.LJJ = i24;
        }
        if ((16777216 & i) == 0) {
            this.LJJI = 0;
        } else {
            this.LJJI = i25;
        }
        if ((33554432 & i) == 0) {
            this.LJJIFFI = 0;
        } else {
            this.LJJIFFI = i26;
        }
        if ((i & 67108864) == 0) {
            this.LJJII = 0;
        } else {
            this.LJJII = i27;
        }
    }
}
