package com.ss.android.ugc.aweme.services.composer.feature.edit.features;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class FeatureEditorImagePreviewWindowSizeStrategy implements Parcelable, Serializable {
    public static final Parcelable.Creator<FeatureEditorImagePreviewWindowSizeStrategy> CREATOR = new Creator();

    @SerializedName("image_preview_window_strategy_usage")
    public boolean usage;

    public static final class Creator implements Parcelable.Creator<FeatureEditorImagePreviewWindowSizeStrategy> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureEditorImagePreviewWindowSizeStrategy createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new FeatureEditorImagePreviewWindowSizeStrategy(parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureEditorImagePreviewWindowSizeStrategy[] newArray(int i) {
            return new FeatureEditorImagePreviewWindowSizeStrategy[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.usage ? 1 : 0);
    }

    public final boolean getUsage() {
        return this.usage;
    }

    public FeatureEditorImagePreviewWindowSizeStrategy() {
        this(false);
    }

    public final void setUsage(boolean z) {
        this.usage = z;
    }

    public FeatureEditorImagePreviewWindowSizeStrategy(boolean z) {
        this.usage = z;
    }
}
