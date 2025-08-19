package com.ss.android.ugc.aweme.services.composer.feature.publish;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.services.composer.feature.ComponentLoadMode;
import com.ss.android.ugc.aweme.services.composer.feature.publish.features.FeaturePublish;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class PagePublish implements Parcelable, Serializable {
    public static final Parcelable.Creator<PagePublish> CREATOR = new Creator();
    public ComponentLoadMode componentLoadMode;
    public List<String> customTag;

    @SerializedName("feature")
    public FeaturePublish feature;

    public static final class Creator implements Parcelable.Creator<PagePublish> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PagePublish createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PagePublish(parcel.readInt() == 0 ? null : ComponentLoadMode.valueOf(parcel.readString()), (FeaturePublish) parcel.readParcelable(PagePublish.class.getClassLoader()), parcel.createStringArrayList());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PagePublish[] newArray(int i) {
            return new PagePublish[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        ComponentLoadMode componentLoadMode = this.componentLoadMode;
        if (componentLoadMode == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(componentLoadMode.name());
        }
        dest.writeParcelable(this.feature, i);
        dest.writeStringList(this.customTag);
    }

    public final ComponentLoadMode getComponentLoadMode() {
        return this.componentLoadMode;
    }

    public final List<String> getCustomTag() {
        return this.customTag;
    }

    public final FeaturePublish getFeature() {
        return this.feature;
    }

    public PagePublish() {
        this(null, null, null);
    }

    public final void setComponentLoadMode(ComponentLoadMode componentLoadMode) {
        this.componentLoadMode = componentLoadMode;
    }

    public final void setCustomTag(List<String> list) {
        this.customTag = list;
    }

    public final void setFeature(FeaturePublish featurePublish) {
        this.feature = featurePublish;
    }

    public PagePublish(ComponentLoadMode componentLoadMode, FeaturePublish featurePublish, List<String> list) {
        this.componentLoadMode = componentLoadMode;
        this.feature = featurePublish;
        this.customTag = list;
    }
}
