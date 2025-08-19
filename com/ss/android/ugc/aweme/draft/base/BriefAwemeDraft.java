package com.ss.android.ugc.aweme.draft.base;

import X.C425890GgC;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class BriefAwemeDraft {

    @SerializedName("draftPrimaryKey")
    public String LIZ = "";

    @SerializedName("userId")
    public String LIZIZ;

    @SerializedName("time")
    public long LIZJ;

    @SerializedName("meta_info")
    public C425890GgC LIZLLL;

    @SerializedName("visibility")
    public Integer LJ;

    @SerializedName("isChecked")
    public boolean LJFF;

    @SerializedName("size")
    public long LJI;

    public final C425890GgC LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final long LIZJ() {
        return this.LJI;
    }

    public final long LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final boolean LJFF() {
        return this.LJFF;
    }

    public final Integer getVisibility() {
        return this.LJ;
    }

    public final void LJI(boolean z) {
        this.LJFF = z;
    }

    public final void LJII(C425890GgC c425890GgC) {
        this.LIZLLL = c425890GgC;
    }

    public final void LJIIIZ(long j) {
        this.LJI = j;
    }

    public final void LJIIJ(long j) {
        this.LIZJ = j;
    }

    public final void LJIIJJI(String str) {
        this.LIZIZ = str;
    }

    public final void setVisibility(Integer num) {
        this.LJ = num;
    }

    public final void LJIIIIZZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZ = str;
    }
}
