package com.ss.android.ugc.aweme.im;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ShootTogetherPageText {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ShootTogetherPageText) {
            return CheckNpe.checkEqual(((ShootTogetherPageText) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ShootTogetherPageText:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final String getBtnBack() {
        return this.LIZLLL;
    }

    public final String getBtnOK() {
        return this.LJFF;
    }

    public final String getBtnRetry() {
        return this.LJ;
    }

    public final String getDescBadFace() {
        return this.LIZIZ;
    }

    public final String getDescBadNet() {
        return this.LIZJ;
    }

    public final String getTitle() {
        return this.LIZ;
    }

    public ShootTogetherPageText() {
        this("", "", "", "", "", "");
    }

    public ShootTogetherPageText(String title, String descBadFace, String descBadNet, String btnBack, String btnRetry, String btnOK) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(descBadFace, "descBadFace");
        Intrinsics.checkNotNullParameter(descBadNet, "descBadNet");
        Intrinsics.checkNotNullParameter(btnBack, "btnBack");
        Intrinsics.checkNotNullParameter(btnRetry, "btnRetry");
        Intrinsics.checkNotNullParameter(btnOK, "btnOK");
        this.LIZ = title;
        this.LIZIZ = descBadFace;
        this.LIZJ = descBadNet;
        this.LIZLLL = btnBack;
        this.LJ = btnRetry;
        this.LJFF = btnOK;
    }
}
