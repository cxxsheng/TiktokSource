package com.ss.android.ugc.aweme.services.composer.feature.camera;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.services.composer.feature.ComponentLoadMode;
import com.ss.android.ugc.aweme.services.composer.feature.camera.basic.BasicCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCamera;
import com.ss.android.ugc.aweme.services.composer.performance.camera.PerformanceCamera;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class PageCamera implements Parcelable, Serializable {
    public static final Parcelable.Creator<PageCamera> CREATOR = new Creator();

    @SerializedName("basic")
    public BasicCamera basic;
    public ComponentLoadMode componentLoadMode;
    public List<String> customDockBarTag;
    public List<String> customTag;

    @SerializedName("feature")
    public FeatureCamera feature;
    public PerformanceCamera performance;

    /* loaded from: classes5.dex */
    public static final class Creator implements Parcelable.Creator<PageCamera> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PageCamera createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PageCamera((BasicCamera) parcel.readParcelable(PageCamera.class.getClassLoader()), (FeatureCamera) parcel.readParcelable(PageCamera.class.getClassLoader()), parcel.readInt() == 0 ? null : ComponentLoadMode.valueOf(parcel.readString()), parcel.createStringArrayList(), (PerformanceCamera) parcel.readParcelable(PageCamera.class.getClassLoader()), parcel.createStringArrayList());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PageCamera[] newArray(int i) {
            return new PageCamera[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.basic, i);
        dest.writeParcelable(this.feature, i);
        ComponentLoadMode componentLoadMode = this.componentLoadMode;
        if (componentLoadMode == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(componentLoadMode.name());
        }
        dest.writeStringList(this.customTag);
        dest.writeParcelable(this.performance, i);
        dest.writeStringList(this.customDockBarTag);
    }

    public final BasicCamera getBasic() {
        return this.basic;
    }

    public final ComponentLoadMode getComponentLoadMode() {
        return this.componentLoadMode;
    }

    public final List<String> getCustomDockBarTag() {
        return this.customDockBarTag;
    }

    public final List<String> getCustomTag() {
        return this.customTag;
    }

    public final FeatureCamera getFeature() {
        return this.feature;
    }

    public final PerformanceCamera getPerformance() {
        return this.performance;
    }

    public PageCamera() {
        this(null, null, null, null, null, null);
    }

    public final void setBasic(BasicCamera basicCamera) {
        this.basic = basicCamera;
    }

    public final void setComponentLoadMode(ComponentLoadMode componentLoadMode) {
        this.componentLoadMode = componentLoadMode;
    }

    public final void setCustomDockBarTag(List<String> list) {
        this.customDockBarTag = list;
    }

    public final void setCustomTag(List<String> list) {
        this.customTag = list;
    }

    public final void setFeature(FeatureCamera featureCamera) {
        this.feature = featureCamera;
    }

    public final void setPerformance(PerformanceCamera performanceCamera) {
        this.performance = performanceCamera;
    }

    public PageCamera(BasicCamera basicCamera, FeatureCamera featureCamera, ComponentLoadMode componentLoadMode, List<String> list, PerformanceCamera performanceCamera, List<String> list2) {
        this.basic = basicCamera;
        this.feature = featureCamera;
        this.componentLoadMode = componentLoadMode;
        this.customTag = list;
        this.performance = performanceCamera;
        this.customDockBarTag = list2;
    }
}
