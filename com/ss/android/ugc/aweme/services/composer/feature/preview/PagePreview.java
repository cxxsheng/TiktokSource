package com.ss.android.ugc.aweme.services.composer.feature.preview;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.services.composer.feature.ComponentLoadMode;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class PagePreview implements Parcelable, Serializable {
    public static final Parcelable.Creator<PagePreview> CREATOR = new Creator();
    public ComponentLoadMode componentLoadMode;
    public List<String> customTag;

    @SerializedName("feature")
    public FeaturePreview feature;

    public static final class Creator implements Parcelable.Creator<PagePreview> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PagePreview createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PagePreview(parcel.readInt() == 0 ? null : ComponentLoadMode.valueOf(parcel.readString()), (FeaturePreview) parcel.readParcelable(PagePreview.class.getClassLoader()), parcel.createStringArrayList());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PagePreview[] newArray(int i) {
            return new PagePreview[i];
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

    public final FeaturePreview getFeature() {
        return this.feature;
    }

    public PagePreview() {
        this(null, null, null);
    }

    public final void setComponentLoadMode(ComponentLoadMode componentLoadMode) {
        this.componentLoadMode = componentLoadMode;
    }

    public final void setCustomTag(List<String> list) {
        this.customTag = list;
    }

    public final void setFeature(FeaturePreview featurePreview) {
        this.feature = featurePreview;
    }

    public PagePreview(ComponentLoadMode componentLoadMode, FeaturePreview featurePreview, List<String> list) {
        this.componentLoadMode = componentLoadMode;
        this.feature = featurePreview;
        this.customTag = list;
    }
}
