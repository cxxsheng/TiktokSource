package com.ss.android.ugc.aweme.mvtheme;

import X.C708650RkC;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.draft.DraftTransMark;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class MvSourceItemInfo implements Serializable {
    public static final C708650RkC Companion = new Object() { // from class: X.0RkC
    };

    @SerializedName("duration")
    public long duration;

    @SerializedName("height")
    public int height;

    @SerializedName("mvItemCrop")
    public MvItemCrop mvItemCrop;

    @SerializedName("origin_file_path")
    public String originFilePath;

    @SerializedName("photo_path")
    public final String photoPath;

    @SerializedName("source")
    @DraftTransMark(absolute2Relative = false)
    public String source;

    @SerializedName("sourceStartTime")
    public long sourceStartTime;

    @SerializedName("type")
    public String type;

    @SerializedName("width")
    public int width;

    public final long getDuration() {
        return this.duration;
    }

    public final int getHeight() {
        return this.height;
    }

    public final MvItemCrop getMvItemCrop() {
        return this.mvItemCrop;
    }

    public final String getOriginFilePath() {
        return this.originFilePath;
    }

    public final String getPhotoPath() {
        return this.photoPath;
    }

    public final String getSource() {
        return this.source;
    }

    public final long getSourceStartTime() {
        return this.sourceStartTime;
    }

    public final String getType() {
        return this.type;
    }

    public final int getWidth() {
        return this.width;
    }

    public final void setDuration(long j) {
        this.duration = j;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setMvItemCrop(MvItemCrop mvItemCrop) {
        this.mvItemCrop = mvItemCrop;
    }

    public final void setSourceStartTime(long j) {
        this.sourceStartTime = j;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    public final void setOriginFilePath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.originFilePath = str;
    }

    public final void setSource(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.source = str;
    }

    public final void setType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.type = str;
    }

    public MvSourceItemInfo(String photoPath) {
        Intrinsics.checkNotNullParameter(photoPath, "photoPath");
        this.photoPath = photoPath;
        this.source = "";
        this.originFilePath = "";
        this.type = "";
    }
}
