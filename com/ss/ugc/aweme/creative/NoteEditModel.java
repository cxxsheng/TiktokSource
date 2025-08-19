package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.NoteEditModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class NoteEditModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<NoteEditModel> CREATOR = new Parcelable.Creator<NoteEditModel>() { // from class: X.0TQC
        @Override // android.os.Parcelable.Creator
        public final NoteEditModel[] newArray(int i) {
            return new NoteEditModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final NoteEditModel createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            boolean z2;
            Boolean boolValueOf2;
            boolean z3;
            Boolean boolValueOf3;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            boolean z4 = true;
            Boolean boolValueOf4 = null;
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
            String string = parcel.readString();
            String string2 = parcel.readString();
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
            String string3 = parcel.readString();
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
            if (parcel.readInt() != 0) {
                if (parcel.readInt() == 0) {
                    z4 = false;
                }
                boolValueOf4 = Boolean.valueOf(z4);
            }
            return new NoteEditModel(boolValueOf, string, string2, boolValueOf2, string3, boolValueOf3, boolValueOf4);
        }
    };

    @SerializedName("first_pre_crop_state")
    public Boolean firstPreCropState;

    @SerializedName("reuseTemplateId")
    public String reusetemplateid;

    @SerializedName("skip_edit_to_publish")
    public Boolean skipEditToPublish;

    @SerializedName("start_to_edit")
    public Boolean startToEdit;

    @SerializedName("template_category_id")
    public String templateCategoryId;

    @SerializedName("template_id")
    public String templateId;

    @SerializedName("use_image_template")
    public Boolean useImageTemplate;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Boolean bool = this.skipEditToPublish;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.templateId);
        dest.writeString(this.templateCategoryId);
        Boolean bool2 = this.startToEdit;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.reusetemplateid);
        Boolean bool3 = this.useImageTemplate;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        Boolean bool4 = this.firstPreCropState;
        if (bool4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool4.booleanValue() ? 1 : 0);
        }
    }

    public final Boolean getFirstPreCropState() {
        return this.firstPreCropState;
    }

    public final String getReusetemplateid() {
        return this.reusetemplateid;
    }

    public final Boolean getSkipEditToPublish() {
        return this.skipEditToPublish;
    }

    public final Boolean getStartToEdit() {
        return this.startToEdit;
    }

    public final String getTemplateCategoryId() {
        return this.templateCategoryId;
    }

    public final String getTemplateId() {
        return this.templateId;
    }

    public final Boolean getUseImageTemplate() {
        return this.useImageTemplate;
    }

    public NoteEditModel() {
        this(null, null, null, null, null, null, null);
    }

    public final void setFirstPreCropState(Boolean bool) {
        this.firstPreCropState = bool;
    }

    public final void setReusetemplateid(String str) {
        this.reusetemplateid = str;
    }

    public final void setSkipEditToPublish(Boolean bool) {
        this.skipEditToPublish = bool;
    }

    public final void setStartToEdit(Boolean bool) {
        this.startToEdit = bool;
    }

    public final void setTemplateCategoryId(String str) {
        this.templateCategoryId = str;
    }

    public final void setTemplateId(String str) {
        this.templateId = str;
    }

    public final void setUseImageTemplate(Boolean bool) {
        this.useImageTemplate = bool;
    }

    public NoteEditModel(Boolean bool, String str, String str2, Boolean bool2, String str3, Boolean bool3, Boolean bool4) {
        this.skipEditToPublish = bool;
        this.templateId = str;
        this.templateCategoryId = str2;
        this.startToEdit = bool2;
        this.reusetemplateid = str3;
        this.useImageTemplate = bool3;
        this.firstPreCropState = bool4;
    }
}
