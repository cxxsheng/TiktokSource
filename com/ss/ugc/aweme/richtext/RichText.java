package com.ss.ugc.aweme.richtext;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.richtext.RichText;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class RichText implements Parcelable, Serializable {
    public static final Parcelable.Creator<RichText> CREATOR = new Parcelable.Creator<RichText>() { // from class: X.0L7h
        @Override // android.os.Parcelable.Creator
        public final RichText[] newArray(int i) {
            return new RichText[i];
        }

        @Override // android.os.Parcelable.Creator
        public final RichText createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            boolean z2;
            Boolean boolValueOf2;
            boolean z3;
            Boolean boolValueOf3;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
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
            if (parcel.readInt() != 0) {
                if (parcel.readInt() == 0) {
                    z4 = false;
                }
                boolValueOf4 = Boolean.valueOf(z4);
            }
            return new RichText(arrayListCreateStringArrayList, boolValueOf, string, string2, boolValueOf2, boolValueOf3, string3, boolValueOf4);
        }
    };

    @SerializedName("background_color")
    public String backgroundColor;

    @SerializedName("default_show_keyboard")
    public Boolean defaultShowKeyboard;

    @SerializedName("enable_set_show_in_post_list")
    public Boolean enableSetShowInPostList;

    @SerializedName("hashtag_list")
    public List<String> hashtagList;

    @SerializedName("is_text2image")
    public Boolean isText2image;

    @SerializedName("resume_music")
    public Boolean resumeMusic;

    @SerializedName("shoot_same_effect_id")
    public String shootSameEffectId;

    @SerializedName("signature_content")
    public String signatureContent;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeStringList(this.hashtagList);
        Boolean bool = this.enableSetShowInPostList;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.backgroundColor);
        dest.writeString(this.signatureContent);
        Boolean bool2 = this.defaultShowKeyboard;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Boolean bool3 = this.resumeMusic;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.shootSameEffectId);
        Boolean bool4 = this.isText2image;
        if (bool4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool4.booleanValue() ? 1 : 0);
        }
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final Boolean getDefaultShowKeyboard() {
        return this.defaultShowKeyboard;
    }

    public final Boolean getEnableSetShowInPostList() {
        return this.enableSetShowInPostList;
    }

    public final List<String> getHashtagList() {
        return this.hashtagList;
    }

    public final Boolean getResumeMusic() {
        return this.resumeMusic;
    }

    public final String getShootSameEffectId() {
        return this.shootSameEffectId;
    }

    public final String getSignatureContent() {
        return this.signatureContent;
    }

    public final Boolean isText2image() {
        return this.isText2image;
    }

    public RichText() {
        this(new ArrayList(), null, null, null, null, null, null, null);
    }

    public final void setBackgroundColor(String str) {
        this.backgroundColor = str;
    }

    public final void setDefaultShowKeyboard(Boolean bool) {
        this.defaultShowKeyboard = bool;
    }

    public final void setEnableSetShowInPostList(Boolean bool) {
        this.enableSetShowInPostList = bool;
    }

    public final void setResumeMusic(Boolean bool) {
        this.resumeMusic = bool;
    }

    public final void setShootSameEffectId(String str) {
        this.shootSameEffectId = str;
    }

    public final void setSignatureContent(String str) {
        this.signatureContent = str;
    }

    public final void setText2image(Boolean bool) {
        this.isText2image = bool;
    }

    public final void setHashtagList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.hashtagList = list;
    }

    public RichText(List<String> hashtagList, Boolean bool, String str, String str2, Boolean bool2, Boolean bool3, String str3, Boolean bool4) {
        Intrinsics.checkNotNullParameter(hashtagList, "hashtagList");
        this.hashtagList = hashtagList;
        this.enableSetShowInPostList = bool;
        this.backgroundColor = str;
        this.signatureContent = str2;
        this.defaultShowKeyboard = bool2;
        this.resumeMusic = bool3;
        this.shootSameEffectId = str3;
        this.isText2image = bool4;
    }
}
