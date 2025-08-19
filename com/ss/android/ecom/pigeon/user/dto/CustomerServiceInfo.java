package com.ss.android.ecom.pigeon.user.dto;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;

/* loaded from: classes16.dex */
public final class CustomerServiceInfo {

    @SerializedName("avatarAuditFailed")
    public Boolean LIZLLL;

    @SerializedName("bizOnlineStatus")
    public long LJI;

    @SerializedName("maxServiceNum")
    public int LJII;

    @SerializedName("isCrossBorder")
    public boolean LJIIIIZZ;

    @SerializedName("canCrossBorderJumpAfterSale")
    public boolean LJIIIZ;

    @SerializedName("dispatch_status")
    public int LJIIJJI;

    @SerializedName("isRestricted")
    public boolean LJIILJJIL;

    @SerializedName("pigeonCid")
    public String LIZ = "";

    @SerializedName("avatar")
    public String LIZIZ = "";

    @SerializedName("auditingAvatar")
    public String LIZJ = "";

    @SerializedName("nick")
    public String LJ = "";

    @SerializedName("shopName")
    public String LJFF = "";

    @SerializedName("cannotJumpAfterSaleToast")
    public String LJIIJ = "";

    @SerializedName("extend")
    public Map<String, String> LJIIL = MapsKt__MapsKt.emptyMap();

    @SerializedName("extendJsonData")
    public String LJIILIIL = "";

    @SerializedName("restrictedDesc")
    public String LJIILL = "";

    @SerializedName("tags")
    public List<Object> LJIILLIIL = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("service_num_edit_permission")
    public String LJIIZILJ = "0";

    public final String getAvatar() {
        return this.LIZIZ;
    }

    public final long getBizOnlineStatus() {
        return this.LJI;
    }

    public final String getNick() {
        return this.LJ;
    }

    public final String getPigeonCid() {
        return this.LIZ;
    }

    public final String getShopName() {
        return this.LJFF;
    }

    public final String toString() {
        return "CustomerServiceInfo(pigeonCid='" + this.LIZ + "', avatar='" + this.LIZIZ + "', auditingAvatar = '" + this.LIZJ + "', avatarAuditFailed= '" + this.LIZLLL + "', nick='" + this.LJ + "', shopName='" + this.LJFF + "', bizOnlineStatus=" + this.LJI + ", dispatchStatus=" + this.LJIIJJI + ", isCrossBorder=" + this.LJIIIIZZ + ", canCrossBorderJumpAfterSale=" + this.LJIIIZ + ", cannotJumpAfterSaleToast=" + this.LJIIJ + ", extend=" + this.LJIIL + ", isRestricted=" + this.LJIILJJIL + ", restrictedDesc=" + this.LJIILL + ", tags=" + this.LJIILLIIL + ')';
    }
}
