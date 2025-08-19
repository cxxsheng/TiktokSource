package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.CoverEditInteractivePreviewViewTransform;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class CoverEditInteractivePreviewViewTransform implements Parcelable, Serializable {
    public static final Parcelable.Creator<CoverEditInteractivePreviewViewTransform> CREATOR = new Parcelable.Creator<CoverEditInteractivePreviewViewTransform>() { // from class: X.0eaU
        @Override // android.os.Parcelable.Creator
        public final CoverEditInteractivePreviewViewTransform[] newArray(int i) {
            return new CoverEditInteractivePreviewViewTransform[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CoverEditInteractivePreviewViewTransform createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CoverEditInteractivePreviewViewTransform(parcel.readFloat(), parcel.readFloat(), parcel.readFloat(), parcel.readFloat(), parcel.readFloat(), parcel.readFloat());
        }
    };

    @SerializedName("cover_edit_interactive_preview_view_transform_a")
    public float coverEditInteractivePreviewViewTransformA;

    @SerializedName("cover_edit_interactive_preview_view_transform_b")
    public float coverEditInteractivePreviewViewTransformB;

    @SerializedName("cover_edit_interactive_preview_view_transform_c")
    public float coverEditInteractivePreviewViewTransformC;

    @SerializedName("cover_edit_interactive_preview_view_transform_d")
    public float coverEditInteractivePreviewViewTransformD;

    @SerializedName("cover_edit_interactive_preview_view_transform_tx")
    public float coverEditInteractivePreviewViewTransformTx;

    @SerializedName("cover_edit_interactive_preview_view_transform_ty")
    public float coverEditInteractivePreviewViewTransformTy;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeFloat(this.coverEditInteractivePreviewViewTransformA);
        dest.writeFloat(this.coverEditInteractivePreviewViewTransformB);
        dest.writeFloat(this.coverEditInteractivePreviewViewTransformC);
        dest.writeFloat(this.coverEditInteractivePreviewViewTransformD);
        dest.writeFloat(this.coverEditInteractivePreviewViewTransformTx);
        dest.writeFloat(this.coverEditInteractivePreviewViewTransformTy);
    }

    public final float getCoverEditInteractivePreviewViewTransformA() {
        return this.coverEditInteractivePreviewViewTransformA;
    }

    public final float getCoverEditInteractivePreviewViewTransformB() {
        return this.coverEditInteractivePreviewViewTransformB;
    }

    public final float getCoverEditInteractivePreviewViewTransformC() {
        return this.coverEditInteractivePreviewViewTransformC;
    }

    public final float getCoverEditInteractivePreviewViewTransformD() {
        return this.coverEditInteractivePreviewViewTransformD;
    }

    public final float getCoverEditInteractivePreviewViewTransformTx() {
        return this.coverEditInteractivePreviewViewTransformTx;
    }

    public final float getCoverEditInteractivePreviewViewTransformTy() {
        return this.coverEditInteractivePreviewViewTransformTy;
    }

    public CoverEditInteractivePreviewViewTransform() {
        this(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
    }

    public final void setCoverEditInteractivePreviewViewTransformA(float f) {
        this.coverEditInteractivePreviewViewTransformA = f;
    }

    public final void setCoverEditInteractivePreviewViewTransformB(float f) {
        this.coverEditInteractivePreviewViewTransformB = f;
    }

    public final void setCoverEditInteractivePreviewViewTransformC(float f) {
        this.coverEditInteractivePreviewViewTransformC = f;
    }

    public final void setCoverEditInteractivePreviewViewTransformD(float f) {
        this.coverEditInteractivePreviewViewTransformD = f;
    }

    public final void setCoverEditInteractivePreviewViewTransformTx(float f) {
        this.coverEditInteractivePreviewViewTransformTx = f;
    }

    public final void setCoverEditInteractivePreviewViewTransformTy(float f) {
        this.coverEditInteractivePreviewViewTransformTy = f;
    }

    public CoverEditInteractivePreviewViewTransform(float f, float f2, float f3, float f4, float f5, float f6) {
        this.coverEditInteractivePreviewViewTransformA = f;
        this.coverEditInteractivePreviewViewTransformB = f2;
        this.coverEditInteractivePreviewViewTransformC = f3;
        this.coverEditInteractivePreviewViewTransformD = f4;
        this.coverEditInteractivePreviewViewTransformTx = f5;
        this.coverEditInteractivePreviewViewTransformTy = f6;
    }
}
