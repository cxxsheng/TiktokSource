package com.bytedance.bdp.appbase.service.protocol.share.entity;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class ShareAppMessageEntity {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final boolean LJIIJJI;
    public final int LJIIL;
    public final JSONArray LJIILIIL;
    public final JSONObject LJIILJJIL;
    public final JSONObject LJIILL;
    public final JSONObject LJIILLIIL;
    public final String LJIIZILJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShareAppMessageEntity)) {
            return false;
        }
        ShareAppMessageEntity shareAppMessageEntity = (ShareAppMessageEntity) obj;
        return Intrinsics.areEqual(this.LIZ, shareAppMessageEntity.LIZ) && Intrinsics.areEqual(this.LIZIZ, shareAppMessageEntity.LIZIZ) && Intrinsics.areEqual(this.LIZJ, shareAppMessageEntity.LIZJ) && Intrinsics.areEqual(this.LIZLLL, shareAppMessageEntity.LIZLLL) && Intrinsics.areEqual(this.LJ, shareAppMessageEntity.LJ) && Intrinsics.areEqual(this.LJFF, shareAppMessageEntity.LJFF) && Intrinsics.areEqual(this.LJI, shareAppMessageEntity.LJI) && Intrinsics.areEqual(this.LJII, shareAppMessageEntity.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, shareAppMessageEntity.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, shareAppMessageEntity.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, shareAppMessageEntity.LJIIJ) && this.LJIIJJI == shareAppMessageEntity.LJIIJJI && this.LJIIL == shareAppMessageEntity.LJIIL && Intrinsics.areEqual(this.LJIILIIL, shareAppMessageEntity.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, shareAppMessageEntity.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, shareAppMessageEntity.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, shareAppMessageEntity.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, shareAppMessageEntity.LJIIZILJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.LJIIJ;
        int iHashCode11 = (((((iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31) + (this.LJIIJJI ? 1231 : 1237)) * 31) + this.LJIIL) * 31;
        JSONArray jSONArray = this.LJIILIIL;
        int iHashCode12 = (iHashCode11 + (jSONArray == null ? 0 : jSONArray.hashCode())) * 31;
        JSONObject jSONObject = this.LJIILJJIL;
        int iHashCode13 = (iHashCode12 + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        JSONObject jSONObject2 = this.LJIILL;
        int iHashCode14 = (iHashCode13 + (jSONObject2 == null ? 0 : jSONObject2.hashCode())) * 31;
        JSONObject jSONObject3 = this.LJIILLIIL;
        return ((iHashCode14 + (jSONObject3 != null ? jSONObject3.hashCode() : 0)) * 31) + this.LJIIZILJ.hashCode();
    }

    public final String toString() {
        return "ShareAppMessageEntity(channel=" + this.LIZ + ", from=" + this.LIZIZ + ", functionFrom=" + this.LIZJ + ", title=" + this.LIZLLL + ", desc=" + this.LJ + ", imageUrl=" + this.LJFF + ", templateId=" + this.LJI + ", query=" + this.LJII + ", path=" + this.LJIIIIZZ + ", entryPath=" + this.LJIIIZ + ", linkTitle=" + this.LJIIJ + ", withShareTicket=" + this.LJIIJJI + ", imMsgType=" + this.LJIIL + ", taskIds=" + this.LJIILIIL + ", extra=" + this.LJIILJJIL + ", bdplogObj=" + this.LJIILL + ", bdpPopupSchema=" + this.LJIILLIIL + ", innerExtra=" + this.LJIIZILJ + ')';
    }

    public ShareAppMessageEntity(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, boolean z, int i, JSONArray jSONArray, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, String innerExtra) {
        Intrinsics.checkNotNullParameter(innerExtra, "innerExtra");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = str7;
        this.LJII = str8;
        this.LJIIIIZZ = str9;
        this.LJIIIZ = str10;
        this.LJIIJ = str11;
        this.LJIIJJI = z;
        this.LJIIL = i;
        this.LJIILIIL = jSONArray;
        this.LJIILJJIL = jSONObject;
        this.LJIILL = jSONObject2;
        this.LJIILLIIL = jSONObject3;
        this.LJIIZILJ = innerExtra;
    }
}
