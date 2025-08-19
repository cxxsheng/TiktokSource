package com.ss.android.ugc.aweme.feed.model.search;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class VideoAbstract implements Serializable, Parcelable {
    public static final Parcelable.Creator<VideoAbstract> CREATOR = new C445510HSg(VideoAbstract.class);
    public static final Companion Companion = new Companion();

    @SerializedName("content_text")
    public String contentText;

    @SerializedName("display_title")
    public String displayTitle;

    @SerializedName("jump_time")
    public long jumpTime;

    @SerializedName("position")
    public Integer position;

    @SerializedName("prefix")
    public Prefix prefix;

    @SerializedName("sections")
    public List<VideoAbstractSections> sections;

    @SerializedName("sections_type")
    public int sectionsType;

    @SerializedName("short_answer")
    public final ShortAnswer shortAnswer;

    @SerializedName("text_extra")
    public List<? extends TextExtraStruct> textExtra;

    public static final class Companion {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.shortAnswer, i);
        parcel.writeLong(this.jumpTime);
        parcel.writeString(this.contentText);
        parcel.writeTypedList(this.textExtra);
        parcel.writeTypedList(this.sections);
        parcel.writeInt(this.sectionsType);
        parcel.writeString(this.displayTitle);
        if (this.position == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.position.intValue());
        }
        parcel.writeParcelable(this.prefix, i);
    }

    public final String getContentText() {
        return this.contentText;
    }

    public final String getDisplayTitle() {
        return this.displayTitle;
    }

    public final long getJumpTime() {
        return this.jumpTime;
    }

    public final Integer getPosition() {
        return this.position;
    }

    public final Prefix getPrefix() {
        return this.prefix;
    }

    public final List<VideoAbstractSections> getSections() {
        return this.sections;
    }

    public final int getSectionsType() {
        return this.sectionsType;
    }

    public final ShortAnswer getShortAnswer() {
        return this.shortAnswer;
    }

    public final List<TextExtraStruct> getTextExtra() {
        return this.textExtra;
    }

    public VideoAbstract() {
        this.displayTitle = "";
    }

    public final void setContentText(String str) {
        this.contentText = str;
    }

    public final void setJumpTime(long j) {
        this.jumpTime = j;
    }

    public final void setPosition(Integer num) {
        this.position = num;
    }

    public final void setPrefix(Prefix prefix) {
        this.prefix = prefix;
    }

    public final void setSections(List<VideoAbstractSections> list) {
        this.sections = list;
    }

    public final void setSectionsType(int i) {
        this.sectionsType = i;
    }

    public final void setTextExtra(List<? extends TextExtraStruct> list) {
        this.textExtra = list;
    }

    public final void setDisplayTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.displayTitle = str;
    }

    public VideoAbstract(Parcel parcel) {
        Integer numValueOf;
        this.displayTitle = "";
        this.shortAnswer = (ShortAnswer) parcel.readParcelable(ShortAnswer.class.getClassLoader());
        this.jumpTime = parcel.readLong();
        this.contentText = parcel.readString();
        this.textExtra = parcel.createTypedArrayList(TextExtraStruct.CREATOR);
        this.sections = parcel.createTypedArrayList(VideoAbstractSections.CREATOR);
        this.sectionsType = parcel.readInt();
        this.displayTitle = parcel.readString();
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.position = numValueOf;
        this.prefix = (Prefix) parcel.readParcelable(Prefix.class.getClassLoader());
    }
}
