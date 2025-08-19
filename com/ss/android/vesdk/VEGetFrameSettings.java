package com.ss.android.vesdk;

import X.InterfaceC1756380vhJ;
import X.InterfaceC1756390vhK;
import X.InterfaceC1756500vhV;
import X.InterfaceC1756540vhZ;
import android.graphics.Bitmap;
import android.text.TextUtils;
import java.util.Objects;

/* loaded from: classes30.dex */
public final class VEGetFrameSettings {
    public boolean LJFF;
    public InterfaceC1756540vhZ LJIIIZ;
    public InterfaceC1756380vhJ LJIIJ;
    public VEGetFrameType LIZ = VEGetFrameType.NORMAL_GET_FRAME_MODE;
    public VESize LIZIZ = new VESize(576, 1024);
    public VESize LIZJ = new VESize(360, 640);
    public boolean LIZLLL = false;
    public VEGetFrameEffectType LJ = VEGetFrameEffectType.NO_EFFECT;
    public VEGetFrameFitMode LJI = VEGetFrameFitMode.CENTER_CROP;
    public InterfaceC1756390vhK LJII = null;
    public InterfaceC1756500vhV LJIIIIZZ = null;
    public VEMirrorMode LJIIJJI = VEMirrorMode.NO_MIRROR;
    public boolean LJIIL = true;
    public int LJIILIIL = 0;
    public int LJIILJJIL = 0;
    public boolean LJIILL = false;
    public String LJIILLIIL = "";
    public VEResultType LJIIZILJ = VEResultType.RGBA_ARRAY;
    public String LJIJ = null;
    public String LJIJI = "";
    public final String LJIJJ = "";
    public final int LJIJJLI = -1;
    public boolean LJIL = false;
    public Bitmap LJJ = null;
    public int LJJI = -1;
    public boolean LJJIFFI = false;
    public String LJJII = "";
    public VEQualityScoreType LJJIII = VEQualityScoreType.VQScoreNone;
    public String LJJIIJ = null;
    public String LJJIIJZLJL = null;
    public boolean LJJIIZ = false;

    public enum VEGetFrameEffectType {
        NO_EFFECT,
        SOME_EFFECT,
        FULL_EFFECT,
        CAPTURE_IMAGE,
        ORIGIN_AND_SOME_EFFECT
    }

    public enum VEGetFrameFitMode {
        NONE,
        CENTER_INSIDE,
        CENTER_CROP
    }

    public enum VEGetFrameType {
        NORMAL_GET_FRAME_MODE,
        HD_GET_FRAME_MODE,
        RENDER_PICTURE_MODE,
        FOLLOW_SHOT_FRAME_MODE,
        SEQUENCE_FRAME_MODE,
        RECORD_FRAME_MODE,
        EFF_FRAME_BY_CONFIG,
        NO_FRAME_MODE
    }

    public enum VEMirrorMode {
        NO_MIRROR,
        X_MIRROR,
        Y_MIRROR
    }

    /* loaded from: classes9.dex */
    public enum VEResultType {
        RGBA_ARRAY,
        IMAGE_FILE,
        TEXTURE
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof VEGetFrameSettings)) {
            return false;
        }
        VEGetFrameSettings vEGetFrameSettings = (VEGetFrameSettings) obj;
        if (this.LIZ != vEGetFrameSettings.LIZ || this.LJ != vEGetFrameSettings.LJ || this.LJFF != vEGetFrameSettings.LJFF || this.LJI != vEGetFrameSettings.LJI || !this.LIZIZ.equals(vEGetFrameSettings.LIZIZ) || !this.LIZJ.equals(vEGetFrameSettings.LIZJ) || this.LJI != vEGetFrameSettings.LJI || this.LJIIJJI != vEGetFrameSettings.LJIIJJI || this.LJIIL != vEGetFrameSettings.LJIIL || this.LJIILIIL != vEGetFrameSettings.LJIILIIL || this.LJIILJJIL != vEGetFrameSettings.LJIILJJIL || this.LJIILL != vEGetFrameSettings.LJIILL || !this.LJIILLIIL.equals(vEGetFrameSettings.LJIILLIIL) || this.LJIIZILJ != vEGetFrameSettings.LJIIZILJ || !this.LJIJI.equals(vEGetFrameSettings.LJIJI) || !this.LJIJJ.equals(vEGetFrameSettings.LJIJJ) || this.LJIJJLI != vEGetFrameSettings.LJIJJLI || this.LJJ != vEGetFrameSettings.LJJ || this.LJIL != vEGetFrameSettings.LJIL || this.LJJI != vEGetFrameSettings.LJJI || this.LJJIFFI != vEGetFrameSettings.LJJIFFI || !Objects.equals(this.LJIJ, vEGetFrameSettings.LJIJ) || !Objects.equals(this.LJJII, vEGetFrameSettings.LJJII) || !TextUtils.equals(this.LJJIIJ, vEGetFrameSettings.LJJIIJ) || !TextUtils.equals(this.LJJIIJZLJL, vEGetFrameSettings.LJJIIJZLJL) || this.LJJIIZ != vEGetFrameSettings.LJJIIZ) {
            return false;
        }
        return true;
    }
}
