package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.EditStagePreviewParams;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class EditStagePreviewParams implements Parcelable, Serializable {
    public static final Parcelable.Creator<EditStagePreviewParams> CREATOR = new Parcelable.Creator<EditStagePreviewParams>() { // from class: X.0Tc8
        @Override // android.os.Parcelable.Creator
        public final EditStagePreviewParams[] newArray(int i) {
            return new EditStagePreviewParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final EditStagePreviewParams createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            return new EditStagePreviewParams(arrayListCreateStringArrayList, string, string2, string3, string4, string5, boolValueOf, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("canvas_size_on_surface")
    public String canvasSizeOnSurface;

    @SerializedName("is_edit")
    public Boolean isEdit;

    @SerializedName("material_id_list")
    public List<String> materialIdList;

    @SerializedName("origin_size_on_surface")
    public String originSizeOnSurface;

    @SerializedName("pack_uuid")
    public String packUuid;

    @SerializedName("render_canvas_export_size")
    public String renderCanvasExportSize;

    @SerializedName("render_canvas_size")
    public String renderCanvasSize;

    @SerializedName("render_change_business")
    public String renderChangeBusiness;

    @SerializedName("render_change_operation")
    public String renderChangeOperation;

    @SerializedName("render_download_sample_size")
    public String renderDownloadSampleSize;

    @SerializedName("render_init_calculate_size")
    public String renderInitCalculateSize;

    @SerializedName("render_output_size")
    public String renderOutputSize;

    @SerializedName("render_up_sample_size")
    public String renderUpSampleSize;

    @SerializedName("surface_size")
    public String surfaceSize;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        int iBooleanValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeStringList(this.materialIdList);
        dest.writeString(this.packUuid);
        dest.writeString(this.surfaceSize);
        dest.writeString(this.canvasSizeOnSurface);
        dest.writeString(this.originSizeOnSurface);
        dest.writeString(this.renderCanvasSize);
        Boolean bool = this.isEdit;
        if (bool == null) {
            iBooleanValue = 0;
        } else {
            dest.writeInt(1);
            iBooleanValue = bool.booleanValue();
        }
        dest.writeInt(iBooleanValue);
        dest.writeString(this.renderChangeBusiness);
        dest.writeString(this.renderChangeOperation);
        dest.writeString(this.renderOutputSize);
        dest.writeString(this.renderInitCalculateSize);
        dest.writeString(this.renderCanvasExportSize);
        dest.writeString(this.renderUpSampleSize);
        dest.writeString(this.renderDownloadSampleSize);
    }

    public final String getCanvasSizeOnSurface() {
        return this.canvasSizeOnSurface;
    }

    public final List<String> getMaterialIdList() {
        return this.materialIdList;
    }

    public final String getOriginSizeOnSurface() {
        return this.originSizeOnSurface;
    }

    public final String getPackUuid() {
        return this.packUuid;
    }

    public final String getRenderCanvasExportSize() {
        return this.renderCanvasExportSize;
    }

    public final String getRenderCanvasSize() {
        return this.renderCanvasSize;
    }

    public final String getRenderChangeBusiness() {
        return this.renderChangeBusiness;
    }

    public final String getRenderChangeOperation() {
        return this.renderChangeOperation;
    }

    public final String getRenderDownloadSampleSize() {
        return this.renderDownloadSampleSize;
    }

    public final String getRenderInitCalculateSize() {
        return this.renderInitCalculateSize;
    }

    public final String getRenderOutputSize() {
        return this.renderOutputSize;
    }

    public final String getRenderUpSampleSize() {
        return this.renderUpSampleSize;
    }

    public final String getSurfaceSize() {
        return this.surfaceSize;
    }

    public final Boolean isEdit() {
        return this.isEdit;
    }

    public EditStagePreviewParams() {
        this(new ArrayList(), null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void setCanvasSizeOnSurface(String str) {
        this.canvasSizeOnSurface = str;
    }

    public final void setEdit(Boolean bool) {
        this.isEdit = bool;
    }

    public final void setOriginSizeOnSurface(String str) {
        this.originSizeOnSurface = str;
    }

    public final void setPackUuid(String str) {
        this.packUuid = str;
    }

    public final void setRenderCanvasExportSize(String str) {
        this.renderCanvasExportSize = str;
    }

    public final void setRenderCanvasSize(String str) {
        this.renderCanvasSize = str;
    }

    public final void setRenderChangeBusiness(String str) {
        this.renderChangeBusiness = str;
    }

    public final void setRenderChangeOperation(String str) {
        this.renderChangeOperation = str;
    }

    public final void setRenderDownloadSampleSize(String str) {
        this.renderDownloadSampleSize = str;
    }

    public final void setRenderInitCalculateSize(String str) {
        this.renderInitCalculateSize = str;
    }

    public final void setRenderOutputSize(String str) {
        this.renderOutputSize = str;
    }

    public final void setRenderUpSampleSize(String str) {
        this.renderUpSampleSize = str;
    }

    public final void setSurfaceSize(String str) {
        this.surfaceSize = str;
    }

    public final void setMaterialIdList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.materialIdList = list;
    }

    public EditStagePreviewParams(List<String> materialIdList, String str, String str2, String str3, String str4, String str5, Boolean bool, String str6, String str7, String str8, String str9, String str10, String str11, String str12) {
        Intrinsics.checkNotNullParameter(materialIdList, "materialIdList");
        this.materialIdList = materialIdList;
        this.packUuid = str;
        this.surfaceSize = str2;
        this.canvasSizeOnSurface = str3;
        this.originSizeOnSurface = str4;
        this.renderCanvasSize = str5;
        this.isEdit = bool;
        this.renderChangeBusiness = str6;
        this.renderChangeOperation = str7;
        this.renderOutputSize = str8;
        this.renderInitCalculateSize = str9;
        this.renderCanvasExportSize = str10;
        this.renderUpSampleSize = str11;
        this.renderDownloadSampleSize = str12;
    }
}
