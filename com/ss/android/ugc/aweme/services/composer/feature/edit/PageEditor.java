package com.ss.android.ugc.aweme.services.composer.feature.edit;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.services.composer.feature.ComponentLoadMode;
import com.ss.android.ugc.aweme.services.composer.feature.edit.basic.BasicEditor;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditor;
import com.ss.android.ugc.aweme.services.composer.performance.editor.PerformanceEditor;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class PageEditor implements Parcelable, Serializable {
    public static final Parcelable.Creator<PageEditor> CREATOR = new Creator();

    @SerializedName("basic")
    public BasicEditor basic;
    public ComponentLoadMode componentLoadMode;
    public List<String> customTag;

    @SerializedName("feature")
    public FeatureEditor feature;
    public Boolean forceUseIncreaseMode;
    public Boolean isForbidBackToRecord;
    public PerformanceEditor performance;

    /* loaded from: classes2.dex */
    public static final class Creator implements Parcelable.Creator<PageEditor> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PageEditor createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            BasicEditor basicEditor = (BasicEditor) parcel.readParcelable(PageEditor.class.getClassLoader());
            FeatureEditor featureEditor = (FeatureEditor) parcel.readParcelable(PageEditor.class.getClassLoader());
            ComponentLoadMode componentLoadModeValueOf = ComponentLoadMode.valueOf(parcel.readString());
            Boolean boolValueOf2 = null;
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            PerformanceEditor performanceEditor = (PerformanceEditor) parcel.readParcelable(PageEditor.class.getClassLoader());
            if (parcel.readInt() != 0) {
                boolValueOf2 = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new PageEditor(basicEditor, featureEditor, componentLoadModeValueOf, boolValueOf, arrayListCreateStringArrayList, performanceEditor, boolValueOf2);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PageEditor[] newArray(int i) {
            return new PageEditor[i];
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
        dest.writeString(this.componentLoadMode.name());
        Boolean bool = this.forceUseIncreaseMode;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeStringList(this.customTag);
        dest.writeParcelable(this.performance, i);
        Boolean bool2 = this.isForbidBackToRecord;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
    }

    public final BasicEditor getBasic() {
        return this.basic;
    }

    public final ComponentLoadMode getComponentLoadMode() {
        return this.componentLoadMode;
    }

    public final List<String> getCustomTag() {
        return this.customTag;
    }

    public final FeatureEditor getFeature() {
        return this.feature;
    }

    public final Boolean getForceUseIncreaseMode() {
        return this.forceUseIncreaseMode;
    }

    public final PerformanceEditor getPerformance() {
        return this.performance;
    }

    public final Boolean isForbidBackToRecord() {
        return this.isForbidBackToRecord;
    }

    public PageEditor() {
        this(null, null, ComponentLoadMode.DECREASE, null, null, null, null);
    }

    public final void setBasic(BasicEditor basicEditor) {
        this.basic = basicEditor;
    }

    public final void setCustomTag(List<String> list) {
        this.customTag = list;
    }

    public final void setFeature(FeatureEditor featureEditor) {
        this.feature = featureEditor;
    }

    public final void setForbidBackToRecord(Boolean bool) {
        this.isForbidBackToRecord = bool;
    }

    public final void setForceUseIncreaseMode(Boolean bool) {
        this.forceUseIncreaseMode = bool;
    }

    public final void setPerformance(PerformanceEditor performanceEditor) {
        this.performance = performanceEditor;
    }

    public final void setComponentLoadMode(ComponentLoadMode componentLoadMode) {
        Intrinsics.checkNotNullParameter(componentLoadMode, "<set-?>");
        this.componentLoadMode = componentLoadMode;
    }

    public PageEditor(BasicEditor basicEditor, FeatureEditor featureEditor, ComponentLoadMode componentLoadMode, Boolean bool, List<String> list, PerformanceEditor performanceEditor, Boolean bool2) {
        Intrinsics.checkNotNullParameter(componentLoadMode, "componentLoadMode");
        this.basic = basicEditor;
        this.feature = featureEditor;
        this.componentLoadMode = componentLoadMode;
        this.forceUseIncreaseMode = bool;
        this.customTag = list;
        this.performance = performanceEditor;
        this.isForbidBackToRecord = bool2;
    }
}
