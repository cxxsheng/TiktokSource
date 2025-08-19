package com.ss.ugc.aweme.creation;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.MVDataConfig;
import com.ss.ugc.aweme.creation.MVTargetPageType;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class MVDataConfig implements Parcelable, Serializable {
    public static final Parcelable.Creator<MVDataConfig> CREATOR = new Parcelable.Creator<MVDataConfig>() { // from class: X.0Gle
        @Override // android.os.Parcelable.Creator
        public final MVDataConfig[] newArray(int i) {
            return new MVDataConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final MVDataConfig createFromParcel(Parcel parcel) {
            MVTargetPageType mVTargetPageTypeValueOf;
            boolean z;
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            Integer numValueOf = null;
            if (parcel.readInt() == 0) {
                mVTargetPageTypeValueOf = null;
            } else {
                mVTargetPageTypeValueOf = MVTargetPageType.valueOf(parcel.readString());
            }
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
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            String string2 = parcel.readString();
            if (parcel.readInt() != 0) {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            return new MVDataConfig(string, mVTargetPageTypeValueOf, boolValueOf, arrayListCreateStringArrayList, string2, numValueOf);
        }
    };

    @SerializedName("dynamic_template_transition_path")
    public String dynamicTemplateTransitionPath;

    @SerializedName("is_dynamic_template")
    public Integer isDynamicTemplate;

    @SerializedName("is_pic_template")
    public Boolean isPicTemplate;

    @SerializedName("music_id_list")
    public List<String> musicIdList;

    @SerializedName("target_page_type")
    public MVTargetPageType targetPageType;

    @SerializedName("template_id")
    public String templateId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.templateId);
        MVTargetPageType mVTargetPageType = this.targetPageType;
        if (mVTargetPageType == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(mVTargetPageType.name());
        }
        Boolean bool = this.isPicTemplate;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeStringList(this.musicIdList);
        dest.writeString(this.dynamicTemplateTransitionPath);
        Integer num = this.isDynamicTemplate;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
    }

    public final String getDynamicTemplateTransitionPath() {
        return this.dynamicTemplateTransitionPath;
    }

    public final List<String> getMusicIdList() {
        return this.musicIdList;
    }

    public final MVTargetPageType getTargetPageType() {
        return this.targetPageType;
    }

    public final String getTemplateId() {
        return this.templateId;
    }

    public final Integer isDynamicTemplate() {
        return this.isDynamicTemplate;
    }

    public final Boolean isPicTemplate() {
        return this.isPicTemplate;
    }

    public MVDataConfig() {
        this(null, null, null, new ArrayList(), null, null);
    }

    public final void setDynamicTemplate(Integer num) {
        this.isDynamicTemplate = num;
    }

    public final void setDynamicTemplateTransitionPath(String str) {
        this.dynamicTemplateTransitionPath = str;
    }

    public final void setPicTemplate(Boolean bool) {
        this.isPicTemplate = bool;
    }

    public final void setTargetPageType(MVTargetPageType mVTargetPageType) {
        this.targetPageType = mVTargetPageType;
    }

    public final void setTemplateId(String str) {
        this.templateId = str;
    }

    public final void setMusicIdList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.musicIdList = list;
    }

    public MVDataConfig(String str, MVTargetPageType mVTargetPageType, Boolean bool, List<String> musicIdList, String str2, Integer num) {
        Intrinsics.checkNotNullParameter(musicIdList, "musicIdList");
        this.templateId = str;
        this.targetPageType = mVTargetPageType;
        this.isPicTemplate = bool;
        this.musicIdList = musicIdList;
        this.dynamicTemplateTransitionPath = str2;
        this.isDynamicTemplate = num;
    }
}
