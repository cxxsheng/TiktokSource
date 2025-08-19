package com.ss.android.ugc.aweme.sticker.slideslip.refactor;

import X.C2301191Eva;
import com.ss.android.ugc.aweme.sticker.slideslip.model.PresetResource;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class SlideDataProcessSession<T> {
    public final C2301191Eva LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final PresetResource LJ;
    public final List<T> LJFF;
    public List<T> LJI;
    public List<T> LJII;
    public T LJIIIIZZ;
    public T LJIIIZ;
    public final List<T> LJIIJ;
    public final T LJIIJJI;
    public final T LJIIL;

    public SlideDataProcessSession() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SlideDataProcessSession)) {
            return false;
        }
        SlideDataProcessSession slideDataProcessSession = (SlideDataProcessSession) obj;
        return Intrinsics.areEqual(this.LIZ, slideDataProcessSession.LIZ) && Intrinsics.areEqual(this.LIZIZ, slideDataProcessSession.LIZIZ) && this.LIZJ == slideDataProcessSession.LIZJ && this.LIZLLL == slideDataProcessSession.LIZLLL && Intrinsics.areEqual(this.LJ, slideDataProcessSession.LJ) && Intrinsics.areEqual(this.LJFF, slideDataProcessSession.LJFF) && Intrinsics.areEqual(this.LJI, slideDataProcessSession.LJI) && Intrinsics.areEqual(this.LJII, slideDataProcessSession.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, slideDataProcessSession.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, slideDataProcessSession.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, slideDataProcessSession.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, slideDataProcessSession.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, slideDataProcessSession.LJIIL);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        PresetResource presetResource = this.LJ;
        int iHashCode2 = (((((((iHashCode + (presetResource == null ? 0 : presetResource.hashCode())) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31;
        T t2 = this.LJIIIIZZ;
        int iHashCode3 = (iHashCode2 + (t2 == null ? 0 : t2.hashCode())) * 31;
        T t3 = this.LJIIIZ;
        int iHashCode4 = (iHashCode3 + (t3 == null ? 0 : t3.hashCode())) * 31;
        List<T> list = this.LJIIJ;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        T t4 = this.LJIIJJI;
        int iHashCode6 = (iHashCode5 + (t4 == null ? 0 : t4.hashCode())) * 31;
        T t5 = this.LJIIL;
        return iHashCode6 + (t5 != null ? t5.hashCode() : 0);
    }

    public final String toString() {
        return "SlideDataProcessSession(slideConfig=" + this.LIZ + ", enterMethod=" + this.LIZIZ + ", hitCache=" + this.LIZJ + ", usePlaceHolder=" + this.LIZLLL + ", presetResource=" + this.LJ + ", responseList=" + this.LJFF + ", leftData=" + this.LJI + ", rightData=" + this.LJII + ", lastSlideEffect=" + this.LJIIIIZZ + ", lastApplyEffect=" + this.LJIIIZ + ", editInsertEffectList=" + this.LJIIJ + ", editInsertEffect=" + this.LJIIJJI + ", editInsertTemplate=" + this.LJIIL + ')';
    }

    public final T getEditInsertTemplate() {
        return this.LJIIL;
    }

    public SlideDataProcessSession(C2301191Eva slideConfig, String enterMethod, boolean z, boolean z2, PresetResource presetResource, List responseList, List list, SlipEffect slipEffect, SlipEffect slipEffect2, int i) {
        ArrayList leftData;
        ArrayList rightData;
        z = (i & 4) != 0 ? false : z;
        z2 = (i & 8) != 0 ? false : z2;
        presetResource = (i & 16) != 0 ? null : presetResource;
        if ((i & 64) != 0) {
            leftData = new ArrayList();
        } else {
            leftData = null;
        }
        if ((i & 128) != 0) {
            rightData = new ArrayList();
        } else {
            rightData = null;
        }
        list = (i & 1024) != 0 ? null : list;
        Object obj = (i & 2048) != 0 ? (T) null : slipEffect;
        Object obj2 = (i & 4096) != 0 ? (T) null : slipEffect2;
        Intrinsics.checkNotNullParameter(slideConfig, "slideConfig");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(responseList, "responseList");
        Intrinsics.checkNotNullParameter(leftData, "leftData");
        Intrinsics.checkNotNullParameter(rightData, "rightData");
        this.LIZ = slideConfig;
        this.LIZIZ = enterMethod;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = presetResource;
        this.LJFF = responseList;
        this.LJI = leftData;
        this.LJII = rightData;
        this.LJIIIIZZ = null;
        this.LJIIIZ = null;
        this.LJIIJ = list;
        this.LJIIJJI = (T) obj;
        this.LJIIL = (T) obj2;
    }
}
