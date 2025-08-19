package com.bytedance.kmp.live.common.ui.staticimage.config;

import X.C385960Exz;
import X.C388910F6o;
import X.C960200az9;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes17.dex */
public final class Label {
    public static final Companion Companion = new Companion();
    public final ParcelableSnapshotMutableState LIZ;
    public final ParcelableSnapshotMutableState LIZIZ;
    public final String LIZJ;
    public final ParcelableSnapshotMutableState LIZLLL;
    public final int LJ;
    public final ParcelableSnapshotMutableState LJFF;
    public final int LJI;
    public final ParcelableSnapshotMutableState LJII;
    public final int LJIIIIZZ;
    public final ParcelableSnapshotMutableState LJIIIZ;
    public final int LJIIJ;
    public final ParcelableSnapshotMutableState LJIIJJI;
    public final int LJIIL;
    public final ParcelableSnapshotMutableState LJIILIIL;
    public final int LJIILJJIL;
    public final ParcelableSnapshotMutableState LJIILL;
    public final String LJIILLIIL;
    public final ParcelableSnapshotMutableState LJIIZILJ;
    public final String LJIJ;
    public final ParcelableSnapshotMutableState LJIJI;
    public final String LJIJJ;
    public final ParcelableSnapshotMutableState LJIJJLI;
    public final ParcelableSnapshotMutableState LJIL;
    public final String LJJ;
    public final ParcelableSnapshotMutableState LJJI;
    public final String LJJIFFI;
    public final ParcelableSnapshotMutableState LJJII;
    public final int LJJIII;
    public final ParcelableSnapshotMutableState LJJIIJ;
    public final int LJJIIJZLJL;
    public final ParcelableSnapshotMutableState LJJIIZ;
    public final boolean LJJIIZI;
    public final ParcelableSnapshotMutableState LJJIJ;

    /* loaded from: classes54.dex */
    public static final class Companion {
        public final KSerializer<Label> serializer() {
            return C960200az9.LIZ;
        }
    }

    public Label() {
        C388910F6o.LJIILIIL();
        this.LIZ = C388910F6o.LJ("", C385960Exz.LIZ);
        C388910F6o.LJIILIIL();
        this.LIZIZ = C388910F6o.LJ("bottom", C385960Exz.LIZ);
        this.LIZJ = "";
        C388910F6o.LJIILIIL();
        this.LIZLLL = C388910F6o.LJ(4, C385960Exz.LIZ);
        C388910F6o.LJIILIIL();
        this.LJFF = C388910F6o.LJ(0, C385960Exz.LIZ);
        C388910F6o.LJIILIIL();
        this.LJII = C388910F6o.LJ(0, C385960Exz.LIZ);
        C388910F6o.LJIILIIL();
        this.LJIIIZ = C388910F6o.LJ(0, C385960Exz.LIZ);
        C388910F6o.LJIILIIL();
        this.LJIIJJI = C388910F6o.LJ(0, C385960Exz.LIZ);
        C388910F6o.LJIILIIL();
        this.LJIILIIL = C388910F6o.LJ(0, C385960Exz.LIZ);
        C388910F6o.LJIILIIL();
        this.LJIILL = C388910F6o.LJ(0, C385960Exz.LIZ);
        this.LJIILLIIL = "E6FFFFFF";
        C388910F6o.LJIILIIL();
        this.LJIIZILJ = C388910F6o.LJ(0, C385960Exz.LIZ);
        this.LJIJ = "0";
        C388910F6o.LJIILIIL();
        this.LJIJI = C388910F6o.LJ("", C385960Exz.LIZ);
        this.LJIJJ = "";
        C388910F6o.LJIILIIL();
        this.LJIJJLI = C388910F6o.LJ("", C385960Exz.LIZ);
        C388910F6o.LJIILIIL();
        this.LJIL = C388910F6o.LJ("", C385960Exz.LIZ);
        this.LJJ = "";
        C388910F6o.LJIILIIL();
        this.LJJI = C388910F6o.LJ(0, C385960Exz.LIZ);
        this.LJJIFFI = "E6FFFFFF";
        C388910F6o.LJIILIIL();
        this.LJJII = C388910F6o.LJ(0, C385960Exz.LIZ);
        C388910F6o.LJIILIIL();
        this.LJJIIJ = C388910F6o.LJ(0, C385960Exz.LIZ);
        Boolean bool = Boolean.FALSE;
        C388910F6o.LJIILIIL();
        this.LJJIIZ = C388910F6o.LJ(bool, C385960Exz.LIZ);
        C388910F6o.LJIILIIL();
        this.LJJIJ = C388910F6o.LJ("", C385960Exz.LIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        return "Label(gravity='" + ((String) this.LIZIZ.getValue()) + "', url='" + ((String) this.LIZ.getValue()) + "', padding=" + ((Number) this.LIZLLL.getValue()).intValue() + ", widthMin=" + ((Number) this.LJFF.getValue()).intValue() + ", widthMax=" + ((Number) this.LJII.getValue()).intValue() + ", heightMin=" + ((Number) this.LJIIIZ.getValue()).intValue() + ", heightMax=" + ((Number) this.LJIIJJI.getValue()).intValue() + ", corners=" + ((Number) this.LJIILIIL.getValue()).intValue() + ", bgColor=" + ((Number) this.LJIILL.getValue()).intValue() + ", textLabelColor=" + ((Number) this.LJIIZILJ.getValue()).intValue() + ", textLabelBgUrl='" + ((String) this.LJIJI.getValue()) + "', textLabelLocalRes='" + ((String) this.LJIJJLI.getValue()) + "', textLabelBgImage='" + ((String) this.LJIL.getValue()) + "', textColor=" + ((Number) this.LJJI.getValue()).intValue() + ", textSizeSp=" + ((Number) this.LJJII.getValue()).intValue() + ", iconSize=" + ((Number) this.LJJIIJ.getValue()).intValue() + ", showIcon=" + ((Boolean) this.LJJIIZ.getValue()).booleanValue() + ", text='" + ((String) this.LJJIJ.getValue()) + "')";
    }

    public Label(int i, String str, int i2, int i3, int i4, int i5, int i6, int i7, String str2, String str3, String str4, String str5, String str6, int i8, int i9, boolean z) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C960200az9.LIZIZ);
        }
        C388910F6o.LJIILIIL();
        this.LIZ = C388910F6o.LJ("", C385960Exz.LIZ);
        C388910F6o.LJIILIIL();
        this.LIZIZ = C388910F6o.LJ("bottom", C385960Exz.LIZ);
        if ((i & 1) == 0) {
            this.LIZJ = "";
        } else {
            this.LIZJ = str;
        }
        C388910F6o.LJIILIIL();
        this.LIZLLL = C388910F6o.LJ(4, C385960Exz.LIZ);
        if ((i & 2) == 0) {
            this.LJ = 0;
        } else {
            this.LJ = i2;
        }
        C388910F6o.LJIILIIL();
        this.LJFF = C388910F6o.LJ(0, C385960Exz.LIZ);
        if ((i & 4) == 0) {
            this.LJI = 0;
        } else {
            this.LJI = i3;
        }
        C388910F6o.LJIILIIL();
        this.LJII = C388910F6o.LJ(0, C385960Exz.LIZ);
        if ((i & 8) == 0) {
            this.LJIIIIZZ = 0;
        } else {
            this.LJIIIIZZ = i4;
        }
        C388910F6o.LJIILIIL();
        this.LJIIIZ = C388910F6o.LJ(0, C385960Exz.LIZ);
        if ((i & 16) == 0) {
            this.LJIIJ = 0;
        } else {
            this.LJIIJ = i5;
        }
        C388910F6o.LJIILIIL();
        this.LJIIJJI = C388910F6o.LJ(0, C385960Exz.LIZ);
        if ((i & 32) == 0) {
            this.LJIIL = 0;
        } else {
            this.LJIIL = i6;
        }
        C388910F6o.LJIILIIL();
        this.LJIILIIL = C388910F6o.LJ(0, C385960Exz.LIZ);
        if ((i & 64) == 0) {
            this.LJIILJJIL = 0;
        } else {
            this.LJIILJJIL = i7;
        }
        C388910F6o.LJIILIIL();
        this.LJIILL = C388910F6o.LJ(0, C385960Exz.LIZ);
        if ((i & 128) == 0) {
            this.LJIILLIIL = "E6FFFFFF";
        } else {
            this.LJIILLIIL = str2;
        }
        C388910F6o.LJIILIIL();
        this.LJIIZILJ = C388910F6o.LJ(0, C385960Exz.LIZ);
        this.LJIJ = (i & 256) == 0 ? "0" : str3;
        C388910F6o.LJIILIIL();
        this.LJIJI = C388910F6o.LJ("", C385960Exz.LIZ);
        if ((i & 512) == 0) {
            this.LJIJJ = "";
        } else {
            this.LJIJJ = str4;
        }
        C388910F6o.LJIILIIL();
        this.LJIJJLI = C388910F6o.LJ("", C385960Exz.LIZ);
        C388910F6o.LJIILIIL();
        this.LJIL = C388910F6o.LJ("", C385960Exz.LIZ);
        if ((i & 1024) == 0) {
            this.LJJ = "";
        } else {
            this.LJJ = str5;
        }
        C388910F6o.LJIILIIL();
        this.LJJI = C388910F6o.LJ(0, C385960Exz.LIZ);
        if ((i & 2048) == 0) {
            this.LJJIFFI = "E6FFFFFF";
        } else {
            this.LJJIFFI = str6;
        }
        C388910F6o.LJIILIIL();
        this.LJJII = C388910F6o.LJ(0, C385960Exz.LIZ);
        if ((i & 4096) == 0) {
            this.LJJIII = 0;
        } else {
            this.LJJIII = i8;
        }
        C388910F6o.LJIILIIL();
        this.LJJIIJ = C388910F6o.LJ(0, C385960Exz.LIZ);
        if ((i & 8192) == 0) {
            this.LJJIIJZLJL = 0;
        } else {
            this.LJJIIJZLJL = i9;
        }
        Boolean bool = Boolean.FALSE;
        C388910F6o.LJIILIIL();
        this.LJJIIZ = C388910F6o.LJ(bool, C385960Exz.LIZ);
        if ((i & 16384) == 0) {
            this.LJJIIZI = false;
        } else {
            this.LJJIIZI = z;
        }
        C388910F6o.LJIILIIL();
        this.LJJIJ = C388910F6o.LJ("", C385960Exz.LIZ);
    }
}
