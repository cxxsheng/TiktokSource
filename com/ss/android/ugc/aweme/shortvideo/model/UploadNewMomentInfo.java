package com.ss.android.ugc.aweme.shortvideo.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* loaded from: classes11.dex */
public final class UploadNewMomentInfo {
    public int momentCount;
    public final List<String> momentFilterList;
    public final List<String> momentFrameList;

    public UploadNewMomentInfo() {
        throw null;
    }

    public final Object[] LIZLLL() {
        return new Object[]{Integer.valueOf(this.momentCount), this.momentFilterList, this.momentFrameList};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof UploadNewMomentInfo) {
            return CheckNpe.checkEqual(((UploadNewMomentInfo) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UploadNewMomentInfo:%s,%s,%s", LIZLLL());
    }

    public final int LIZ() {
        return this.momentCount;
    }

    public final List<String> LIZIZ() {
        return this.momentFilterList;
    }

    public final List<String> LIZJ() {
        return this.momentFrameList;
    }

    public final void LJ(int i) {
        this.momentCount = i;
    }

    public UploadNewMomentInfo(int i) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        this.momentCount = 0;
        this.momentFilterList = arrayList;
        this.momentFrameList = arrayList2;
    }
}
