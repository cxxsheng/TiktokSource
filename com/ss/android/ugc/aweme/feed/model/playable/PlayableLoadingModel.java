package com.ss.android.ugc.aweme.feed.model.playable;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class PlayableLoadingModel implements Serializable, Parcelable {
    public static final Parcelable.Creator<PlayableLoadingModel> CREATOR = new C445510HSg(PlayableLoadingModel.class);

    @SerializedName("background_color")
    public final String backgroundColor;

    @SerializedName("capsule_subtitle")
    public final String capsuleSubtitle;

    @SerializedName("capsule_title")
    public final String capsuleTitle;

    @SerializedName("icon")
    public final UrlModel icon;

    @SerializedName("loading_bgm")
    public final String loadingBGM;

    @SerializedName("loading_finish_bgm")
    public final String loadingFinishBGM;

    @SerializedName("subtitle")
    public final String subtitle;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final PlayableLoadingModel copy(String str, UrlModel urlModel, String str2, String str3, String str4, String str5, String str6, String str7) {
        return new PlayableLoadingModel(str, urlModel, str2, str3, str4, str5, str6, str7);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlayableLoadingModel)) {
            return false;
        }
        PlayableLoadingModel playableLoadingModel = (PlayableLoadingModel) obj;
        return Intrinsics.areEqual(this.backgroundColor, playableLoadingModel.backgroundColor) && Intrinsics.areEqual(this.icon, playableLoadingModel.icon) && Intrinsics.areEqual(this.title, playableLoadingModel.title) && Intrinsics.areEqual(this.subtitle, playableLoadingModel.subtitle) && Intrinsics.areEqual(this.capsuleTitle, playableLoadingModel.capsuleTitle) && Intrinsics.areEqual(this.capsuleSubtitle, playableLoadingModel.capsuleSubtitle) && Intrinsics.areEqual(this.loadingBGM, playableLoadingModel.loadingBGM) && Intrinsics.areEqual(this.loadingFinishBGM, playableLoadingModel.loadingFinishBGM);
    }

    public int hashCode() {
        String str = this.backgroundColor;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        UrlModel urlModel = this.icon;
        int iHashCode2 = (iHashCode + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        String str2 = this.title;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.subtitle;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.capsuleTitle;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.capsuleSubtitle;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.loadingBGM;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.loadingFinishBGM;
        return iHashCode7 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayableLoadingModel(backgroundColor=");
        sb.append(this.backgroundColor);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", subtitle=");
        sb.append(this.subtitle);
        sb.append(", capsuleTitle=");
        sb.append(this.capsuleTitle);
        sb.append(", capsuleSubtitle=");
        sb.append(this.capsuleSubtitle);
        sb.append(", loadingBGM=");
        sb.append(this.loadingBGM);
        sb.append(", loadingFinishBGM=");
        sb.append(this.loadingFinishBGM);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.backgroundColor);
        parcel.writeParcelable(this.icon, i);
        parcel.writeString(this.title);
        parcel.writeString(this.subtitle);
        parcel.writeString(this.capsuleTitle);
        parcel.writeString(this.capsuleSubtitle);
        parcel.writeString(this.loadingBGM);
        parcel.writeString(this.loadingFinishBGM);
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final String getCapsuleSubtitle() {
        return this.capsuleSubtitle;
    }

    public final String getCapsuleTitle() {
        return this.capsuleTitle;
    }

    public final UrlModel getIcon() {
        return this.icon;
    }

    public final String getLoadingBGM() {
        return this.loadingBGM;
    }

    public final String getLoadingFinishBGM() {
        return this.loadingFinishBGM;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public PlayableLoadingModel() {
        this(null, null, null, null, null, null, null, null);
    }

    public PlayableLoadingModel(Parcel parcel) {
        this(null, null, null, null, null, null, null, null);
        this.backgroundColor = parcel.readString();
        this.icon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.title = parcel.readString();
        this.subtitle = parcel.readString();
        this.capsuleTitle = parcel.readString();
        this.capsuleSubtitle = parcel.readString();
        this.loadingBGM = parcel.readString();
        this.loadingFinishBGM = parcel.readString();
    }

    public PlayableLoadingModel(String str, UrlModel urlModel, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.backgroundColor = str;
        this.icon = urlModel;
        this.title = str2;
        this.subtitle = str3;
        this.capsuleTitle = str4;
        this.capsuleSubtitle = str5;
        this.loadingBGM = str6;
        this.loadingFinishBGM = str7;
    }
}
