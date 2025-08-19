package com.ss.android.ugc.aweme.im.sdk.chat.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class AIBusinessExt implements Serializable, Parcelable {

    @SerializedName("emojis")
    public List<String> emojiTexts;

    @SerializedName("follow_up_loading")
    public Boolean followUpLoading;

    @SerializedName("retry")
    public Boolean needRetry;

    @SerializedName("sug_extras")
    public List<SugExtra> sugExtras;

    @SerializedName("suggestion_ids")
    public List<String> suggestionIds;

    @SerializedName("suggestions")
    public List<String> suggestions;
    public static final Companion Companion = new Companion();
    public static final Parcelable.Creator<AIBusinessExt> CREATOR = new Parcelable.Creator<AIBusinessExt>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.model.AIBusinessExt$Companion$CREATOR$1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AIBusinessExt[] newArray(int i) {
            return new AIBusinessExt[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AIBusinessExt createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AIBusinessExt(parcel);
        }
    };

    public static final class Companion {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final List<String> getEmojiTexts() {
        return this.emojiTexts;
    }

    public final Boolean getFollowUpLoading() {
        return this.followUpLoading;
    }

    public final Boolean getNeedRetry() {
        return this.needRetry;
    }

    public final List<SugExtra> getSugExtras() {
        return this.sugExtras;
    }

    public final List<String> getSuggestionIds() {
        return this.suggestionIds;
    }

    public final List<String> getSuggestions() {
        return this.suggestions;
    }

    public AIBusinessExt() {
        this.suggestions = CollectionsKt__CollectionsKt.emptyList();
        this.suggestionIds = CollectionsKt__CollectionsKt.emptyList();
        this.emojiTexts = CollectionsKt__CollectionsKt.emptyList();
        this.sugExtras = CollectionsKt__CollectionsKt.emptyList();
        Boolean bool = Boolean.FALSE;
        this.followUpLoading = bool;
        this.needRetry = bool;
    }

    public final void setEmojiTexts(List<String> list) {
        this.emojiTexts = list;
    }

    public final void setFollowUpLoading(Boolean bool) {
        this.followUpLoading = bool;
    }

    public final void setNeedRetry(Boolean bool) {
        this.needRetry = bool;
    }

    public final void setSugExtras(List<SugExtra> list) {
        this.sugExtras = list;
    }

    public final void setSuggestionIds(List<String> list) {
        this.suggestionIds = list;
    }

    public final void setSuggestions(List<String> list) {
        this.suggestions = list;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AIBusinessExt(Parcel parcel) {
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.readStringList(new ArrayList());
        parcel.readStringList(new ArrayList());
        parcel.readStringList(new ArrayList());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeStringList(this.suggestions);
        dest.writeStringList(this.suggestionIds);
        dest.writeStringList(this.emojiTexts);
    }
}
