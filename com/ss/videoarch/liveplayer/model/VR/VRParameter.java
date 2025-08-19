package com.ss.videoarch.liveplayer.model.VR;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes3.dex */
public final class VRParameter {
    public int LIZ;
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
    public float LJIILIIL;
    public int LJIILJJIL;
    public int LJIILL;
    public int LJIILLIIL;
    public float LJIIZILJ = 0.015625f;
    public float LJIJ = 1.006289f;
    public float LJIJI = 4.0f;
    public float LJIJJ = 0.2f;
    public float LJIJJLI = -1.0f;
    public float LJIL = 1.1f;
    public float LJJ = 100.0f;
    public float LJJI = 0.7f;

    public enum DOF {
        UNKNOWN,
        THREE_DOF,
        SIX_DOF
    }

    public enum Dimensional {
        UNKNOWN,
        TWO_DIMENSIONAL,
        THREE_DIMENSIONAL
    }

    public enum Layout {
        UNKNOWN,
        HORIZONTAL,
        VERTICAL
    }

    public enum ProjectionModel {
        UNKNOWN,
        ERP,
        EAC,
        CMP,
        MESH
    }

    public enum ViewingAngle {
        UNKNOWN,
        VIEWING_ANGLE_360,
        VIEWING_ANGLE_180,
        VIEWING_ANGLE_90
    }

    public final int LIZIZ() {
        int i = this.LJIIIIZZ;
        if (i == 2) {
            if (LIZJ() == ViewingAngle.VIEWING_ANGLE_90) {
                return 1;
            }
            return 5;
        }
        if (i == 1) {
            if (LIZJ() == ViewingAngle.VIEWING_ANGLE_360) {
                return 2;
            }
            LIZJ();
        }
        return 1;
    }

    public final ViewingAngle LIZJ() {
        int i = this.LIZJ;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return ViewingAngle.UNKNOWN;
                }
                return ViewingAngle.VIEWING_ANGLE_90;
            }
            return ViewingAngle.VIEWING_ANGLE_360;
        }
        return ViewingAngle.VIEWING_ANGLE_180;
    }

    public VRParameter() {
        LIZLLL();
    }

    public final void LIZLLL() {
        this.LIZ = -1;
        this.LJIIIZ = -1;
        this.LIZIZ = 0;
        this.LIZJ = 1;
        this.LIZLLL = 1;
        this.LJIIJ = -1;
        this.LJFF = 0;
        this.LJI = 3;
        this.LJII = 1;
        this.LJIIJJI = 1;
        this.LJIIL = 1;
        this.LJIILIIL = 1.0f;
        this.LJIIIIZZ = 0;
        this.LJIILJJIL = 1;
        this.LJIILL = 1;
        this.LJIIZILJ = 0.015625f;
        this.LJIJ = 1.006289f;
        this.LJIILLIIL = 0;
        this.LJIJI = 4.0f;
        this.LJIJJ = 0.2f;
        this.LJIJJLI = -1.0f;
        this.LJIL = 1.1f;
        this.LJJ = 100.0f;
        this.LJJI = 0.7f;
    }

    public final String toString() {
        Dimensional dimensional;
        Layout layout;
        DOF dof;
        ProjectionModel projectionModel;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VRParameter {Dimensional = ");
        int i = this.LIZIZ;
        if (i != 0) {
            if (i != 1 && i != 2) {
                dimensional = Dimensional.UNKNOWN;
            } else {
                dimensional = Dimensional.THREE_DIMENSIONAL;
            }
        } else {
            dimensional = Dimensional.TWO_DIMENSIONAL;
        }
        sb.append(dimensional);
        sb.append(", ViewingAngle = ");
        sb.append(LIZJ());
        sb.append(", Layout = ");
        int i2 = this.LIZIZ;
        if (i2 != 1) {
            if (i2 != 2) {
                layout = Layout.UNKNOWN;
            } else {
                layout = Layout.VERTICAL;
            }
        } else {
            layout = Layout.HORIZONTAL;
        }
        sb.append(layout);
        sb.append(", DOF = ");
        int i3 = this.LJ;
        if (i3 != 0) {
            if (i3 != 1) {
                dof = DOF.UNKNOWN;
            } else {
                dof = DOF.SIX_DOF;
            }
        } else {
            dof = DOF.THREE_DOF;
        }
        sb.append(dof);
        sb.append(", ProjectionModel = ");
        int i4 = this.LJIIIIZZ;
        if (i4 != 0) {
            if (i4 != 1) {
                if (i4 != 2) {
                    if (i4 != 3) {
                        projectionModel = ProjectionModel.UNKNOWN;
                    } else {
                        projectionModel = ProjectionModel.MESH;
                    }
                } else {
                    projectionModel = ProjectionModel.CMP;
                }
            } else {
                projectionModel = ProjectionModel.EAC;
            }
        } else {
            projectionModel = ProjectionModel.ERP;
        }
        sb.append(projectionModel);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final int[] LIZ(int i) {
        double dCeil;
        if (LIZIZ() != 2 || this.LIZJ != 0) {
            dCeil = Math.ceil((this.LJJ / 180.0f) * i * this.LJIL);
        } else {
            dCeil = Math.ceil((this.LJJ / 90.0f) * i * this.LJIL);
        }
        int i2 = (int) dCeil;
        return new int[]{(int) Math.ceil(r4 * 1.0f * this.LJJI), ((4 - (i2 % 4)) % 4) + i2};
    }
}
