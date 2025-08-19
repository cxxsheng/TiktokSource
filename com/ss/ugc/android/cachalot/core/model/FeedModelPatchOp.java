package com.ss.ugc.android.cachalot.core.model;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class FeedModelPatchOp {

    @SerializedName("type")
    public String LIZ = "";

    @SerializedName("delete_fps")
    public ArrayList<String> LIZIZ;

    @SerializedName("business_data")
    public ArrayList<BusinessDataItem> LIZJ;

    @SerializedName("render_info")
    public ArrayList<RenderInfoItem> LIZLLL;

    @SerializedName("struct")
    public FeedStructModel LJ;

    @SerializedName("reorder_struct")
    public FeedStructModel LJFF;

    @SerializedName("patch_data")
    public ArrayList<FeedModelPatchData> LJI;

    public final ArrayList<BusinessDataItem> getBusinessData() {
        return this.LIZJ;
    }

    public final ArrayList<String> getDeleteFps() {
        return this.LIZIZ;
    }

    public final ArrayList<FeedModelPatchData> getPatchData() {
        return this.LJI;
    }

    public final ArrayList<RenderInfoItem> getRenderInfo() {
        return this.LIZLLL;
    }

    public final FeedStructModel getReorderStruct() {
        return this.LJFF;
    }

    public final FeedStructModel getStruct() {
        return this.LJ;
    }

    public final boolean isAppendOp() {
        return Intrinsics.areEqual(this.LIZ, "append");
    }

    public final boolean isDeleteOp() {
        return Intrinsics.areEqual(this.LIZ, "delete");
    }

    public final boolean isPatchOp() {
        return Intrinsics.areEqual(this.LIZ, "patch");
    }

    public final boolean isReorderOp() {
        return Intrinsics.areEqual(this.LIZ, "reorder");
    }
}
