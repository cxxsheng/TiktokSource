package com.ss.android.ugc.aweme.search.mob;

import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchCommonMobParam {
    public JsonObject LIZJ;
    public String LIZ = "";
    public String LIZIZ = "";
    public String LIZLLL = "";
    public String LJ = "";
    public String LJFF = "";
    public String LJI = "";
    public int LJII = -1;
    public String LJIIIIZZ = "";
    public String LJIIIZ = "";

    public final String getResultEnterFrom() {
        return this.LJIIIZ;
    }

    public final String getSearchLabel() {
        return this.LJFF;
    }

    public final String getSearchType() {
        return this.LJI;
    }

    public final int getSearchTypeInt() {
        return this.LJII;
    }

    public final void setSearchTypeInt(int i) {
        this.LJII = i;
    }

    public final void LIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZIZ = str;
    }

    public final void setEntranceEnterFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJIIIIZZ = str;
    }

    public final void setResultEnterFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJIIIZ = str;
    }

    public final void setSearchLabel(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJFF = str;
    }

    public final void setSearchType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJI = str;
    }
}
