package com.ss.android.ugc.aweme.feed.model.search;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchVideoPhData implements Serializable, Parcelable {
    public static final Parcelable.Creator<SearchVideoPhData> CREATOR = new C445510HSg(SearchVideoPhData.class);

    @SerializedName("popping_bubble_delay")
    public String bubbleDelay;

    @SerializedName("popping_bubble_text")
    public String bubbleText;

    @SerializedName("group_id")
    public String groupId;

    @SerializedName("hide_words")
    public String hideWords;
    public String imprId;

    @SerializedName("popping_bubble")
    public String showBubble;

    @SerializedName("word_list")
    public List<SearchVideoPhWord> words;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.groupId);
        parcel.writeTypedList(this.words);
        parcel.writeString(this.imprId);
        parcel.writeString(this.hideWords);
        parcel.writeString(this.showBubble);
        parcel.writeString(this.bubbleDelay);
        parcel.writeString(this.bubbleText);
    }

    public final String getBubbleDelay() {
        return this.bubbleDelay;
    }

    public final String getBubbleText() {
        return this.bubbleText;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final String getHideWords() {
        return this.hideWords;
    }

    public final String getImprId() {
        return this.imprId;
    }

    public final String getShowBubble() {
        return this.showBubble;
    }

    public final List<SearchVideoPhWord> getWords() {
        return this.words;
    }

    public SearchVideoPhData() {
        this.bubbleDelay = "0";
    }

    public final boolean shouldShowBubble() {
        return Intrinsics.areEqual(ProfileManager.VERSION, this.showBubble);
    }

    public final void setBubbleDelay(String str) {
        this.bubbleDelay = str;
    }

    public final void setBubbleText(String str) {
        this.bubbleText = str;
    }

    public final void setGroupId(String str) {
        this.groupId = str;
    }

    public final void setHideWords(String str) {
        this.hideWords = str;
    }

    public final void setImprId(String str) {
        this.imprId = str;
    }

    public final void setShowBubble(String str) {
        this.showBubble = str;
    }

    public final void setWords(List<SearchVideoPhWord> list) {
        this.words = list;
    }

    public SearchVideoPhData(Parcel parcel) {
        this.bubbleDelay = "0";
        this.groupId = parcel.readString();
        this.words = parcel.createTypedArrayList(SearchVideoPhWord.CREATOR);
        this.imprId = parcel.readString();
        this.hideWords = parcel.readString();
        this.showBubble = parcel.readString();
        this.bubbleDelay = parcel.readString();
        this.bubbleText = parcel.readString();
    }
}
