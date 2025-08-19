package com.bytedance.ug.sdk.luckydog.api.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class ActionTaskModel {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public String LIZLLL;
    public String LJ;
    public final String LJFF;
    public final String LJI;
    public final JSONObject LJII;
    public JSONObject LJIIIIZZ;
    public Long LJIIIZ;
    public String LJIIJ;
    public Long LJIIJJI;
    public Integer LJIIL;
    public String LJIILIIL;
    public final String LJIILJJIL;
    public final String LJIILL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ, this.LJIIJJI, this.LJIIL, this.LJIILIIL, this.LJIILJJIL, this.LJIILL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ActionTaskModel) {
            return CheckNpe.checkEqual(((ActionTaskModel) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ActionTaskModel:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final String getActivityId() {
        return this.LJFF;
    }

    public final JSONObject getCacheJson() {
        return this.LJIIIIZZ;
    }

    public final Long getCreateTime() {
        return this.LJIIIZ;
    }

    public final String getFrom() {
        return this.LJIIJ;
    }

    public final String getGlobalTaskId() {
        return this.LIZ;
    }

    public final String getTargetPage() {
        return this.LJ;
    }

    public final String getTaskId() {
        return this.LIZJ;
    }

    public final String getTaskType() {
        return this.LIZIZ;
    }

    public final void setCacheJson(JSONObject jSONObject) {
        this.LJIIIIZZ = jSONObject;
    }

    public final void setCreateTime(Long l) {
        this.LJIIIZ = l;
    }

    public final void setExpireTimeMs(Long l) {
        this.LJIIJJI = l;
    }

    public final void setFrom(String str) {
        this.LJIIJ = str;
    }

    public ActionTaskModel(String str, String str2, String str3, String str4, String str5, String str6, String str7, JSONObject jSONObject, JSONObject jSONObject2, String str8, String str9, String str10, String str11, int i) {
        String str12 = str9;
        String str13 = str10;
        String str14 = str11;
        String str15 = (i & 1024) != 0 ? null : str8;
        str12 = (i & 8192) != 0 ? null : str12;
        str13 = (i & 16384) != 0 ? null : str13;
        str14 = (i & 32768) != 0 ? null : str14;
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = str7;
        this.LJII = jSONObject;
        this.LJIIIIZZ = jSONObject2;
        this.LJIIIZ = null;
        this.LJIIJ = str15;
        this.LJIIJJI = null;
        this.LJIIL = null;
        this.LJIILIIL = str12;
        this.LJIILJJIL = str13;
        this.LJIILL = str14;
    }
}
