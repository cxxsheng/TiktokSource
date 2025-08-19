package com.ss.ugc.aweme;

import O.O;
import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class CreatorDiagnoseSturct implements Serializable, Parcelable {
    public static final Parcelable.Creator<CreatorDiagnoseSturct> CREATOR = new C445510HSg(CreatorDiagnoseSturct.class);

    @SerializedName("biz_data")
    public final String bizData;

    @SerializedName("biz_log_extra")
    public final String bizLogExtra;

    @SerializedName("desc")
    public final String desc;

    @SerializedName("diagnose_style")
    public final int diagnoseStyle;

    @SerializedName("diagnose_type")
    public final int diagnoseType;

    @SerializedName("disable_extra")
    public final String disableExtra;

    @SerializedName("icon")
    public final String icon;

    @SerializedName("outside_desc")
    public String outsideDesc;

    @SerializedName("resident_type")
    public final int residentType;

    @SerializedName("schema")
    public final String schema;

    @SerializedName("tab_desc")
    public final String tabDesc;

    @SerializedName("type_desc")
    public final String typeDesc;
    public final Lazy uniqueId$delegate;

    public final CreatorDiagnoseSturct copy(int i, int i2, int i3, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        return new CreatorDiagnoseSturct(i, i2, i3, str, str2, str3, str4, str5, str6, str7, str8, str9);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CreatorDiagnoseSturct)) {
            return false;
        }
        CreatorDiagnoseSturct creatorDiagnoseSturct = (CreatorDiagnoseSturct) obj;
        return this.diagnoseType == creatorDiagnoseSturct.diagnoseType && this.diagnoseStyle == creatorDiagnoseSturct.diagnoseStyle && this.residentType == creatorDiagnoseSturct.residentType && Intrinsics.areEqual(this.schema, creatorDiagnoseSturct.schema) && Intrinsics.areEqual(this.icon, creatorDiagnoseSturct.icon) && Intrinsics.areEqual(this.desc, creatorDiagnoseSturct.desc) && Intrinsics.areEqual(this.outsideDesc, creatorDiagnoseSturct.outsideDesc) && Intrinsics.areEqual(this.tabDesc, creatorDiagnoseSturct.tabDesc) && Intrinsics.areEqual(this.typeDesc, creatorDiagnoseSturct.typeDesc) && Intrinsics.areEqual(this.bizData, creatorDiagnoseSturct.bizData) && Intrinsics.areEqual(this.bizLogExtra, creatorDiagnoseSturct.bizLogExtra) && Intrinsics.areEqual(this.disableExtra, creatorDiagnoseSturct.disableExtra);
    }

    public int hashCode() {
        int i = ((((this.diagnoseType * 31) + this.diagnoseStyle) * 31) + this.residentType) * 31;
        String str = this.schema;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.icon;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.desc;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.outsideDesc;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.tabDesc;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.typeDesc;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.bizData;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.bizLogExtra;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.disableExtra;
        return iHashCode8 + (str9 != null ? str9.hashCode() : 0);
    }

    public String toString() {
        return O.C("CreatorDiagnoseSturct(diagnoseType=", Integer.valueOf(this.diagnoseType), ", diagnoseStyle=", Integer.valueOf(this.diagnoseStyle), ", residentType=", Integer.valueOf(this.residentType), ", schema=", this.schema, ", icon=", this.icon, ", desc=", this.desc, ", outsideDesc=", this.outsideDesc, ", tabDesc=", this.tabDesc, ", typeDesc=", this.typeDesc, ", bizData=", this.bizData, ", bizLogExtra=", this.bizLogExtra, ", disableExtra=", this.disableExtra, ')');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.diagnoseType);
        parcel.writeInt(this.diagnoseStyle);
        parcel.writeInt(this.residentType);
        parcel.writeString(this.schema);
        parcel.writeString(this.icon);
        parcel.writeString(this.desc);
        parcel.writeString(this.outsideDesc);
        parcel.writeString(this.tabDesc);
        parcel.writeString(this.typeDesc);
        parcel.writeString(this.bizData);
        parcel.writeString(this.bizLogExtra);
        parcel.writeString(this.disableExtra);
    }

    public final String getBizData() {
        return this.bizData;
    }

    public final String getBizLogExtra() {
        return this.bizLogExtra;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final int getDiagnoseStyle() {
        return this.diagnoseStyle;
    }

    public final int getDiagnoseType() {
        return this.diagnoseType;
    }

    public final String getDisableExtra() {
        return this.disableExtra;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getOutsideDesc() {
        return this.outsideDesc;
    }

    public final int getResidentType() {
        return this.residentType;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getTabDesc() {
        return this.tabDesc;
    }

    public final String getTypeDesc() {
        return this.typeDesc;
    }

    public final String getUniqueId() {
        return (String) this.uniqueId$delegate.getValue();
    }

    public CreatorDiagnoseSturct() {
        this(0, 0, -1, null, null, null, null, null, null, null, null, null);
    }

    public final CreatorDiagnoseSturct quickCopy() {
        return copy(this.diagnoseType, this.diagnoseStyle, this.residentType, this.schema, this.icon, this.desc, this.outsideDesc, this.tabDesc, this.typeDesc, this.bizData, this.bizLogExtra, this.disableExtra);
    }

    public final BottomToolBar toBottomToolbarInfo() {
        return new BottomToolBar("creator_center", Long.valueOf(this.diagnoseType), this.icon, null, this.desc, this.schema, -1, LIZ());
    }

    public final CoverTopLeftCorner toCoverTopLeftCornerInfo() {
        return new CoverTopLeftCorner("creator_center", Long.valueOf(this.diagnoseType), null, this.outsideDesc, null, this.residentType, LIZ());
    }

    public final String LIZ() {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("diagnose_style", this.diagnoseStyle).put("tab_desc", this.tabDesc).put("type_desc", this.typeDesc).put("biz_data", this.bizData).put("biz_log_extra", this.bizLogExtra).put("disable_extra", this.disableExtra).put("unique_id", getUniqueId()).put("popup_type", 0).put("ban_backup_and_exit", 1));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.aw.cre30", "buex", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public final void setOutsideDesc(String str) {
        this.outsideDesc = str;
    }

    public CreatorDiagnoseSturct(Parcel parcel) {
        this(0, 0, -1, null, null, null, null, null, null, null, null, null);
        this.diagnoseType = parcel.readInt();
        this.diagnoseStyle = parcel.readInt();
        this.residentType = parcel.readInt();
        this.schema = parcel.readString();
        this.icon = parcel.readString();
        this.desc = parcel.readString();
        this.outsideDesc = parcel.readString();
        this.tabDesc = parcel.readString();
        this.typeDesc = parcel.readString();
        this.bizData = parcel.readString();
        this.bizLogExtra = parcel.readString();
        this.disableExtra = parcel.readString();
    }

    public CreatorDiagnoseSturct(int i, int i2, int i3, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        this.diagnoseType = i;
        this.diagnoseStyle = i2;
        this.residentType = i3;
        this.schema = str;
        this.icon = str2;
        this.desc = str3;
        this.outsideDesc = str4;
        this.tabDesc = str5;
        this.typeDesc = str6;
        this.bizData = str7;
        this.bizLogExtra = str8;
        this.disableExtra = str9;
        this.uniqueId$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 625));
    }
}
