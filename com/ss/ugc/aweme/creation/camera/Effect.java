package com.ss.ugc.aweme.creation.camera;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.camera.Effect;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class Effect implements Parcelable, Serializable {
    public static final Parcelable.Creator<Effect> CREATOR = new Parcelable.Creator<Effect>() { // from class: X.0LGi
        @Override // android.os.Parcelable.Creator
        public final Effect[] newArray(int i) {
            return new Effect[i];
        }

        @Override // android.os.Parcelable.Creator
        public final Effect createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            boolean z2;
            Boolean boolValueOf2;
            boolean z3;
            Boolean boolValueOf3;
            boolean z4;
            Boolean boolValueOf4;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            boolean z5 = true;
            Boolean boolValueOf5 = null;
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolValueOf2 = Boolean.valueOf(z2);
            }
            String string2 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf3 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolValueOf3 = Boolean.valueOf(z3);
            }
            String string3 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf4 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolValueOf4 = Boolean.valueOf(z4);
            }
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            if (parcel.readInt() != 0) {
                if (parcel.readInt() == 0) {
                    z5 = false;
                }
                boolValueOf5 = Boolean.valueOf(z5);
            }
            return new Effect(string, boolValueOf, boolValueOf2, string2, boolValueOf3, string3, boolValueOf4, string4, string5, arrayListCreateStringArrayList, boolValueOf5, parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("always_show_panel")
    public Boolean alwaysShowPanel;

    @SerializedName("auto_apply")
    public Boolean autoApply;

    @SerializedName("background_image")
    public String backgroundImage;

    @SerializedName("effect_social_data")
    public String effectSocialData;

    @SerializedName("filter_business")
    public Boolean filterBusiness;

    @SerializedName("follow_material_info")
    public String followMaterialInfo;

    @SerializedName("hint_toast")
    public String hintToast;

    @SerializedName("id")
    public String id;

    @SerializedName("insert_prop_ids")
    public List<String> insertPropIds;

    @SerializedName("prop_req_id")
    public String propReqId;

    @SerializedName("prop_select_from")
    public String propSelectFrom;

    @SerializedName("show_sticker_panel")
    public Boolean showStickerPanel;

    @SerializedName("ui_visible")
    public Boolean uiVisible;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.id);
        Boolean bool = this.uiVisible;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.autoApply;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.backgroundImage);
        Boolean bool3 = this.filterBusiness;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.hintToast);
        Boolean bool4 = this.showStickerPanel;
        if (bool4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool4.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.propReqId);
        dest.writeString(this.propSelectFrom);
        dest.writeStringList(this.insertPropIds);
        Boolean bool5 = this.alwaysShowPanel;
        if (bool5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool5.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.effectSocialData);
        dest.writeString(this.followMaterialInfo);
    }

    public final Boolean getAlwaysShowPanel() {
        return this.alwaysShowPanel;
    }

    public final Boolean getAutoApply() {
        return this.autoApply;
    }

    public final String getBackgroundImage() {
        return this.backgroundImage;
    }

    public final String getEffectSocialData() {
        return this.effectSocialData;
    }

    public final Boolean getFilterBusiness() {
        return this.filterBusiness;
    }

    public final String getFollowMaterialInfo() {
        return this.followMaterialInfo;
    }

    public final String getHintToast() {
        return this.hintToast;
    }

    public final String getId() {
        return this.id;
    }

    public final List<String> getInsertPropIds() {
        return this.insertPropIds;
    }

    public final String getPropReqId() {
        return this.propReqId;
    }

    public final String getPropSelectFrom() {
        return this.propSelectFrom;
    }

    public final Boolean getShowStickerPanel() {
        return this.showStickerPanel;
    }

    public final Boolean getUiVisible() {
        return this.uiVisible;
    }

    public Effect() {
        this(null, null, null, null, null, null, null, null, null, new ArrayList(), null, null, null);
    }

    public final void setAlwaysShowPanel(Boolean bool) {
        this.alwaysShowPanel = bool;
    }

    public final void setAutoApply(Boolean bool) {
        this.autoApply = bool;
    }

    public final void setBackgroundImage(String str) {
        this.backgroundImage = str;
    }

    public final void setEffectSocialData(String str) {
        this.effectSocialData = str;
    }

    public final void setFilterBusiness(Boolean bool) {
        this.filterBusiness = bool;
    }

    public final void setFollowMaterialInfo(String str) {
        this.followMaterialInfo = str;
    }

    public final void setHintToast(String str) {
        this.hintToast = str;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setPropReqId(String str) {
        this.propReqId = str;
    }

    public final void setPropSelectFrom(String str) {
        this.propSelectFrom = str;
    }

    public final void setShowStickerPanel(Boolean bool) {
        this.showStickerPanel = bool;
    }

    public final void setUiVisible(Boolean bool) {
        this.uiVisible = bool;
    }

    public final void setInsertPropIds(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.insertPropIds = list;
    }

    public Effect(String str, Boolean bool, Boolean bool2, String str2, Boolean bool3, String str3, Boolean bool4, String str4, String str5, List<String> insertPropIds, Boolean bool5, String str6, String str7) {
        Intrinsics.checkNotNullParameter(insertPropIds, "insertPropIds");
        this.id = str;
        this.uiVisible = bool;
        this.autoApply = bool2;
        this.backgroundImage = str2;
        this.filterBusiness = bool3;
        this.hintToast = str3;
        this.showStickerPanel = bool4;
        this.propReqId = str4;
        this.propSelectFrom = str5;
        this.insertPropIds = insertPropIds;
        this.alwaysShowPanel = bool5;
        this.effectSocialData = str6;
        this.followMaterialInfo = str7;
    }
}
