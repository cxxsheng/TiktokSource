package com.ss.android.ugc.campaign.api.coin.bean;

import X.C1104750ekI;
import X.C1104980ekf;
import X.C1105240el5;
import X.C1166630gM6;
import X.C5652022d;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class CoinReplaceTaskData {

    @SerializedName("timestamps")
    public final String LIZ;

    @SerializedName("share_video_task")
    public C1104980ekf LIZIZ;

    @SerializedName("mole_share_video_task")
    public C1104980ekf LIZJ;

    @SerializedName("serial_follow")
    public final C1105240el5 LIZLLL;

    @SerializedName("cold_start_task")
    public final C1104750ekI LJ;

    @SerializedName("search_task")
    public final C1166630gM6 LJFF;

    @SerializedName("pre_load")
    public final List<C5652022d> LJI;

    /* JADX WARN: Multi-variable type inference failed */
    public CoinReplaceTaskData() {
        this(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, NitaOptAB.OPEN_ALL, 0 == true ? 1 : 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CoinReplaceTaskData)) {
            return false;
        }
        CoinReplaceTaskData coinReplaceTaskData = (CoinReplaceTaskData) obj;
        return Intrinsics.areEqual(this.LIZ, coinReplaceTaskData.LIZ) && Intrinsics.areEqual(this.LIZIZ, coinReplaceTaskData.LIZIZ) && Intrinsics.areEqual(this.LIZJ, coinReplaceTaskData.LIZJ) && Intrinsics.areEqual(this.LIZLLL, coinReplaceTaskData.LIZLLL) && Intrinsics.areEqual(this.LJ, coinReplaceTaskData.LJ) && Intrinsics.areEqual(this.LJFF, coinReplaceTaskData.LJFF) && Intrinsics.areEqual(this.LJI, coinReplaceTaskData.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C1104980ekf c1104980ekf = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1104980ekf == null ? 0 : c1104980ekf.hashCode())) * 31;
        C1104980ekf c1104980ekf2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c1104980ekf2 == null ? 0 : c1104980ekf2.hashCode())) * 31;
        C1105240el5 c1105240el5 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c1105240el5 == null ? 0 : c1105240el5.hashCode())) * 31;
        C1104750ekI c1104750ekI = this.LJ;
        int iHashCode5 = (iHashCode4 + (c1104750ekI == null ? 0 : c1104750ekI.hashCode())) * 31;
        C1166630gM6 c1166630gM6 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c1166630gM6 == null ? 0 : c1166630gM6.hashCode())) * 31;
        List<C5652022d> list = this.LJI;
        return iHashCode6 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoinReplaceTaskData(timeStamps=");
        sb.append(this.LIZ);
        sb.append(", shareVideoTask=");
        sb.append(this.LIZIZ);
        sb.append(", moleShareVideoTask=");
        sb.append(this.LIZJ);
        sb.append(", coinFollowTask=");
        sb.append(this.LIZLLL);
        sb.append(", coldStartTask=");
        sb.append(this.LJ);
        sb.append(", searchTask=");
        sb.append(this.LJFF);
        sb.append(", preloadConfigList=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1105240el5 LIZ() {
        return this.LIZLLL;
    }

    public final C1104750ekI LIZIZ() {
        return this.LJ;
    }

    public final C1104980ekf LIZJ() {
        return this.LIZJ;
    }

    public final List<C5652022d> LIZLLL() {
        return this.LJI;
    }

    public final C1104980ekf LJ() {
        return this.LIZIZ;
    }

    public final String LJFF() {
        return this.LIZ;
    }

    public final C1166630gM6 getSearchTask() {
        return this.LJFF;
    }

    public final void LJI(C1104980ekf c1104980ekf) {
        this.LIZIZ = c1104980ekf;
    }

    public CoinReplaceTaskData(String str, C1104980ekf c1104980ekf, C1104980ekf c1104980ekf2, C1105240el5 c1105240el5, C1104750ekI c1104750ekI, C1166630gM6 c1166630gM6, List<C5652022d> list) {
        this.LIZ = str;
        this.LIZIZ = c1104980ekf;
        this.LIZJ = c1104980ekf2;
        this.LIZLLL = c1105240el5;
        this.LJ = c1104750ekI;
        this.LJFF = c1166630gM6;
        this.LJI = list;
    }

    public /* synthetic */ CoinReplaceTaskData(String str, C1104980ekf c1104980ekf, C1104980ekf c1104980ekf2, C1105240el5 c1105240el5, C1104750ekI c1104750ekI, C1166630gM6 c1166630gM6, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? null : c1104980ekf, (i & 4) != 0 ? null : c1104980ekf2, (i & 8) != 0 ? null : c1105240el5, (i & 16) != 0 ? null : c1104750ekI, (i & 32) != 0 ? null : c1166630gM6, (i & 64) == 0 ? list : null);
    }
}
