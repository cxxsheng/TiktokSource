package com.ss.ugc.aweme.effect;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.effect.EditorEffect;
import com.ss.ugc.aweme.effect.GenericTemplateType;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class EditorEffect implements Parcelable, Serializable {
    public static final Parcelable.Creator<EditorEffect> CREATOR = new Parcelable.Creator<EditorEffect>() { // from class: X.0L81
        @Override // android.os.Parcelable.Creator
        public final EditorEffect[] newArray(int i) {
            return new EditorEffect[i];
        }

        @Override // android.os.Parcelable.Creator
        public final EditorEffect createFromParcel(Parcel parcel) {
            GenericTemplateType genericTemplateTypeValueOf;
            boolean z;
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            Boolean boolValueOf2 = null;
            if (parcel.readInt() == 0) {
                genericTemplateTypeValueOf = null;
            } else {
                genericTemplateTypeValueOf = GenericTemplateType.valueOf(parcel.readString());
            }
            boolean z2 = true;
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
            if (parcel.readInt() != 0) {
                if (parcel.readInt() == 0) {
                    z2 = false;
                }
                boolValueOf2 = Boolean.valueOf(z2);
            }
            return new EditorEffect(string, genericTemplateTypeValueOf, boolValueOf, boolValueOf2, parcel.createStringArrayList());
        }
    };

    @SerializedName("auto_apply")
    public Boolean autoApply;

    @SerializedName("auto_open_panel")
    public Boolean autoOpenPanel;

    @SerializedName("effect_id")
    public String effectId;

    @SerializedName("generic_template_type")
    public GenericTemplateType genericTemplateType;

    @SerializedName("template_ids")
    public List<String> templateIds;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.effectId);
        GenericTemplateType genericTemplateType = this.genericTemplateType;
        if (genericTemplateType == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(genericTemplateType.name());
        }
        Boolean bool = this.autoOpenPanel;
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
        dest.writeStringList(this.templateIds);
    }

    public final Boolean getAutoApply() {
        return this.autoApply;
    }

    public final Boolean getAutoOpenPanel() {
        return this.autoOpenPanel;
    }

    public final String getEffectId() {
        return this.effectId;
    }

    public final GenericTemplateType getGenericTemplateType() {
        return this.genericTemplateType;
    }

    public final List<String> getTemplateIds() {
        return this.templateIds;
    }

    public EditorEffect() {
        this("", null, null, null, new ArrayList());
    }

    public final void setAutoApply(Boolean bool) {
        this.autoApply = bool;
    }

    public final void setAutoOpenPanel(Boolean bool) {
        this.autoOpenPanel = bool;
    }

    public final void setGenericTemplateType(GenericTemplateType genericTemplateType) {
        this.genericTemplateType = genericTemplateType;
    }

    public final void setEffectId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.effectId = str;
    }

    public final void setTemplateIds(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.templateIds = list;
    }

    public EditorEffect(String effectId, GenericTemplateType genericTemplateType, Boolean bool, Boolean bool2, List<String> templateIds) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(templateIds, "templateIds");
        this.effectId = effectId;
        this.genericTemplateType = genericTemplateType;
        this.autoOpenPanel = bool;
        this.autoApply = bool2;
        this.templateIds = templateIds;
    }
}
