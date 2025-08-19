package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.CoverEditInteractivePreviewViewFrame;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class CoverEditInteractivePreviewViewFrame implements Parcelable, Serializable {
    public static final Parcelable.Creator<CoverEditInteractivePreviewViewFrame> CREATOR = new Parcelable.Creator<CoverEditInteractivePreviewViewFrame>() { // from class: X.0eaT
        @Override // android.os.Parcelable.Creator
        public final CoverEditInteractivePreviewViewFrame[] newArray(int i) {
            return new CoverEditInteractivePreviewViewFrame[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CoverEditInteractivePreviewViewFrame createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CoverEditInteractivePreviewViewFrame(parcel.readFloat(), parcel.readFloat(), parcel.readFloat(), parcel.readFloat());
        }
    };

    @SerializedName("cover_edit_interactive_preview_view_frame_h")
    public float coverEditInteractivePreviewViewFrameH;

    @SerializedName("cover_edit_interactive_preview_view_frame_w")
    public float coverEditInteractivePreviewViewFrameW;

    @SerializedName("cover_edit_interactive_preview_view_frame_x")
    public float coverEditInteractivePreviewViewFrameX;

    @SerializedName("cover_edit_interactive_preview_view_frame_y")
    public float coverEditInteractivePreviewViewFrameY;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeFloat(this.coverEditInteractivePreviewViewFrameX);
        dest.writeFloat(this.coverEditInteractivePreviewViewFrameY);
        dest.writeFloat(this.coverEditInteractivePreviewViewFrameW);
        dest.writeFloat(this.coverEditInteractivePreviewViewFrameH);
    }

    public final float getCoverEditInteractivePreviewViewFrameH() {
        return this.coverEditInteractivePreviewViewFrameH;
    }

    public final float getCoverEditInteractivePreviewViewFrameW() {
        return this.coverEditInteractivePreviewViewFrameW;
    }

    public final float getCoverEditInteractivePreviewViewFrameX() {
        return this.coverEditInteractivePreviewViewFrameX;
    }

    public final float getCoverEditInteractivePreviewViewFrameY() {
        return this.coverEditInteractivePreviewViewFrameY;
    }

    public CoverEditInteractivePreviewViewFrame() {
        this(0.0f, 0.0f, 0.0f, 0.0f);
    }

    public final void setCoverEditInteractivePreviewViewFrameH(float f) {
        this.coverEditInteractivePreviewViewFrameH = f;
    }

    public final void setCoverEditInteractivePreviewViewFrameW(float f) {
        this.coverEditInteractivePreviewViewFrameW = f;
    }

    public final void setCoverEditInteractivePreviewViewFrameX(float f) {
        this.coverEditInteractivePreviewViewFrameX = f;
    }

    public final void setCoverEditInteractivePreviewViewFrameY(float f) {
        this.coverEditInteractivePreviewViewFrameY = f;
    }

    public CoverEditInteractivePreviewViewFrame(float f, float f2, float f3, float f4) {
        this.coverEditInteractivePreviewViewFrameX = f;
        this.coverEditInteractivePreviewViewFrameY = f2;
        this.coverEditInteractivePreviewViewFrameW = f3;
        this.coverEditInteractivePreviewViewFrameH = f4;
    }
}
