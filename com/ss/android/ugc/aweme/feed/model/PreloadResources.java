package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class PreloadResources implements Serializable, Parcelable {
    public static final Parcelable.Creator<PreloadResources> CREATOR = new C445510HSg(PreloadResources.class);

    @SerializedName("alpha_video_url")
    public final UrlModel alphaVideoUrl;

    @SerializedName("long_press_guide_url")
    public final UrlModel longClickGuideUrl;

    @SerializedName("long_press_progress_url")
    public final UrlModel longClickProgressUrl;

    @SerializedName("transition_animated_egg_url")
    public final UrlModel transitionImage;

    public final PreloadResources copy(UrlModel urlModel, UrlModel urlModel2, UrlModel urlModel3, UrlModel urlModel4) {
        return new PreloadResources(urlModel, urlModel2, urlModel3, urlModel4);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PreloadResources)) {
            return false;
        }
        PreloadResources preloadResources = (PreloadResources) obj;
        return Intrinsics.areEqual(this.transitionImage, preloadResources.transitionImage) && Intrinsics.areEqual(this.alphaVideoUrl, preloadResources.alphaVideoUrl) && Intrinsics.areEqual(this.longClickGuideUrl, preloadResources.longClickGuideUrl) && Intrinsics.areEqual(this.longClickProgressUrl, preloadResources.longClickProgressUrl);
    }

    public int hashCode() {
        UrlModel urlModel = this.transitionImage;
        int iHashCode = (urlModel == null ? 0 : urlModel.hashCode()) * 31;
        UrlModel urlModel2 = this.alphaVideoUrl;
        int iHashCode2 = (iHashCode + (urlModel2 == null ? 0 : urlModel2.hashCode())) * 31;
        UrlModel urlModel3 = this.longClickGuideUrl;
        int iHashCode3 = (iHashCode2 + (urlModel3 == null ? 0 : urlModel3.hashCode())) * 31;
        UrlModel urlModel4 = this.longClickProgressUrl;
        return iHashCode3 + (urlModel4 != null ? urlModel4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreloadResources(transitionImage=");
        sb.append(this.transitionImage);
        sb.append(", alphaVideoUrl=");
        sb.append(this.alphaVideoUrl);
        sb.append(", longClickGuideUrl=");
        sb.append(this.longClickGuideUrl);
        sb.append(", longClickProgressUrl=");
        sb.append(this.longClickProgressUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.transitionImage, i);
        parcel.writeParcelable(this.alphaVideoUrl, i);
        parcel.writeParcelable(this.longClickGuideUrl, i);
        parcel.writeParcelable(this.longClickProgressUrl, i);
    }

    public final UrlModel getAlphaVideoUrl() {
        return this.alphaVideoUrl;
    }

    public final UrlModel getLongClickGuideUrl() {
        return this.longClickGuideUrl;
    }

    public final UrlModel getLongClickProgressUrl() {
        return this.longClickProgressUrl;
    }

    public final UrlModel getTransitionImage() {
        return this.transitionImage;
    }

    public PreloadResources() {
        this(null, null, null, null);
    }

    public PreloadResources(Parcel parcel) {
        this(null, null, null, null);
        this.transitionImage = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.alphaVideoUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.longClickGuideUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.longClickProgressUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
    }

    public PreloadResources(UrlModel urlModel, UrlModel urlModel2, UrlModel urlModel3, UrlModel urlModel4) {
        this.transitionImage = urlModel;
        this.alphaVideoUrl = urlModel2;
        this.longClickGuideUrl = urlModel3;
        this.longClickProgressUrl = urlModel4;
    }
}
