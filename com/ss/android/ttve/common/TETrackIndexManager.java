package com.ss.android.ttve.common;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes30.dex */
public final class TETrackIndexManager {
    public int LIZ = -1;
    public int LIZIZ = -1;
    public final List<Integer> LIZJ = new ArrayList();
    public final List<Integer> LIZLLL = new ArrayList();

    public final void LIZLLL() {
        this.LIZ = -1;
        this.LIZIZ = -1;
        ((ArrayList) this.LIZJ).clear();
        ((ArrayList) this.LIZLLL).clear();
    }

    public final void LIZJ(int i, int i2) {
        if (i != 1) {
            if (i != 2) {
                return;
            }
            ((ArrayList) this.LIZLLL).remove(Integer.valueOf(i2));
            return;
        }
        ((ArrayList) this.LIZJ).remove(Integer.valueOf(i2));
    }

    public final int LIZ(int i, int i2) {
        if (i2 < 0) {
            return i2;
        }
        if (i != 1) {
            if (i != 2) {
                return i2;
            }
            if (this.LIZIZ == -1) {
                this.LIZIZ = i2;
            }
            if (((ArrayList) this.LIZLLL).size() > 0) {
                List<Integer> list = this.LIZLLL;
                i2 = ((Integer) ((ArrayList) list).get(((ArrayList) list).size() - 1)).intValue() + 1;
            }
            ((ArrayList) this.LIZLLL).add(Integer.valueOf(i2));
            return i2;
        }
        if (this.LIZ == -1) {
            this.LIZ = i2;
        }
        if (((ArrayList) this.LIZJ).size() > 0) {
            List<Integer> list2 = this.LIZJ;
            i2 = ((Integer) ((ArrayList) list2).get(((ArrayList) list2).size() - 1)).intValue() + 1;
        }
        ((ArrayList) this.LIZJ).add(Integer.valueOf(i2));
        return i2;
    }

    public final int LIZIZ(int i, int i2) {
        int i3;
        int i4;
        int i5 = 0;
        if (i != 1) {
            if (i != 2 || i2 < (i4 = this.LIZIZ) || i4 == -1) {
                return i2;
            }
            while (i5 < ((ArrayList) this.LIZLLL).size()) {
                if (i2 == ((Integer) ((ArrayList) this.LIZLLL).get(i5)).intValue()) {
                    i3 = this.LIZIZ;
                    return i5 + i3;
                }
                i5++;
            }
            return i2;
        }
        int i6 = this.LIZ;
        if (i2 < i6 || i6 == -1) {
            return i2;
        }
        while (i5 < ((ArrayList) this.LIZJ).size()) {
            if (i2 == ((Integer) ((ArrayList) this.LIZJ).get(i5)).intValue()) {
                i3 = this.LIZ;
                return i5 + i3;
            }
            i5++;
        }
        return i2;
    }
}
