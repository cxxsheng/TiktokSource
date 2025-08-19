package com.ss.android.ugc.aweme.miniapp_impl.abtest.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.Intrinsics;

@ABKey(preciseExperiment = true, value = "bdp_preload_miniapp_after_boot_finish")
/* loaded from: classes48.dex */
public final class BdpPreloadMiniAppAfterBootFinishAB {
    public static final BdpPreloadMiniAppAfterBootFinishAB LIZ = new BdpPreloadMiniAppAfterBootFinishAB();

    @Group(isDefault = true, value = "线上策略")
    public static final a LIZIZ = new a(false, 0, false, null, null, null, null, null, null);
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(206));

    public static final class a {

        @SerializedName("enable")
        public final boolean LIZ;

        @SerializedName("delay")
        public final int LIZIZ;

        @SerializedName("isCancel")
        public final boolean LIZJ;

        @SerializedName("entrance_form")
        public final ArrayList<String> LIZLLL;

        @SerializedName("enter_from_merge")
        public final ArrayList<String> LJ;

        @SerializedName("enter_position")
        public final ArrayList<String> LJFF;

        @SerializedName("block_entrance_form")
        public final ArrayList<String> LJI;

        @SerializedName("block_enter_from_merge")
        public final ArrayList<String> LJII;

        @SerializedName("block_enter_position")
        public final ArrayList<String> LJIIIIZZ;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.LIZ == aVar.LIZ && this.LIZIZ == aVar.LIZIZ && this.LIZJ == aVar.LIZJ && Intrinsics.areEqual(this.LIZLLL, aVar.LIZLLL) && Intrinsics.areEqual(this.LJ, aVar.LJ) && Intrinsics.areEqual(this.LJFF, aVar.LJFF) && Intrinsics.areEqual(this.LJI, aVar.LJI) && Intrinsics.areEqual(this.LJII, aVar.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, aVar.LJIIIIZZ);
        }

        public final int hashCode() {
            int i = (((((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
            ArrayList<String> arrayList = this.LIZLLL;
            int iHashCode = (i + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
            ArrayList<String> arrayList2 = this.LJ;
            int iHashCode2 = (iHashCode + (arrayList2 == null ? 0 : arrayList2.hashCode())) * 31;
            ArrayList<String> arrayList3 = this.LJFF;
            int iHashCode3 = (iHashCode2 + (arrayList3 == null ? 0 : arrayList3.hashCode())) * 31;
            ArrayList<String> arrayList4 = this.LJI;
            int iHashCode4 = (iHashCode3 + (arrayList4 == null ? 0 : arrayList4.hashCode())) * 31;
            ArrayList<String> arrayList5 = this.LJII;
            int iHashCode5 = (iHashCode4 + (arrayList5 == null ? 0 : arrayList5.hashCode())) * 31;
            ArrayList<String> arrayList6 = this.LJIIIIZZ;
            return iHashCode5 + (arrayList6 != null ? arrayList6.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BdpPreloadMiniAppAfterBootFinishConfig(enable=");
            sb.append(this.LIZ);
            sb.append(", delay=");
            sb.append(this.LIZIZ);
            sb.append(", isCancel=");
            sb.append(this.LIZJ);
            sb.append(", entranceForm=");
            sb.append(this.LIZLLL);
            sb.append(", enterFromMerge=");
            sb.append(this.LJ);
            sb.append(", enterPosition=");
            sb.append(this.LJFF);
            sb.append(", blockEntranceForm=");
            sb.append(this.LJI);
            sb.append(", blockEnterFromMerge=");
            sb.append(this.LJII);
            sb.append(", blockEnterPosition=");
            sb.append(this.LJIIIIZZ);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final ArrayList<String> LIZ() {
            return this.LJII;
        }

        public final ArrayList<String> LIZIZ() {
            return this.LJIIIIZZ;
        }

        public final ArrayList<String> LIZJ() {
            return this.LJI;
        }

        public final int LIZLLL() {
            return this.LIZIZ;
        }

        public final boolean LJ() {
            return this.LIZ;
        }

        public final ArrayList<String> LJFF() {
            return this.LJ;
        }

        public final ArrayList<String> LJI() {
            return this.LJFF;
        }

        public final ArrayList<String> LJII() {
            return this.LIZLLL;
        }

        public final boolean LJIIIIZZ() {
            return this.LIZJ;
        }

        public a() {
            this(false, 0, false, null, null, null, null, null, null);
        }

        public a(boolean z, int i, boolean z2, ArrayList<String> arrayList, ArrayList<String> arrayList2, ArrayList<String> arrayList3, ArrayList<String> arrayList4, ArrayList<String> arrayList5, ArrayList<String> arrayList6) {
            this.LIZ = z;
            this.LIZIZ = i;
            this.LIZJ = z2;
            this.LIZLLL = arrayList;
            this.LJ = arrayList2;
            this.LJFF = arrayList3;
            this.LJI = arrayList4;
            this.LJII = arrayList5;
            this.LJIIIIZZ = arrayList6;
        }
    }

    public static final a LIZ() {
        return (a) LIZJ.getValue();
    }
}
