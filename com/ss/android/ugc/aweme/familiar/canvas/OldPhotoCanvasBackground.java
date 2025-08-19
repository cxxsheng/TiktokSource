package com.ss.android.ugc.aweme.familiar.canvas;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.draft.DraftTransMark;
import java.io.Serializable;
import kotlin.Deprecated;

@Deprecated(message = "use PhotoCanvasBackground")
/* loaded from: classes5.dex */
public final class OldPhotoCanvasBackground implements Serializable {

    @SerializedName("c")
    public int endColor;

    @SerializedName("a")
    @DraftTransMark
    public String filePath;

    @SerializedName("b")
    public int startColor;

    @SerializedName("d")
    public final int type;

    public final int getEndColor() {
        return this.endColor;
    }

    public final String getFilePath() {
        return this.filePath;
    }

    public final int getStartColor() {
        return this.startColor;
    }

    public final int getType() {
        return this.type;
    }

    public final PhotoCanvasBackground transferToNewStruct() {
        PhotoCanvasBackground photoCanvasBackground = new PhotoCanvasBackground(this.type);
        photoCanvasBackground.setFilePath(this.filePath);
        photoCanvasBackground.setStartColor(this.startColor);
        photoCanvasBackground.setEndColor(this.endColor);
        return photoCanvasBackground;
    }

    public final void setEndColor(int i) {
        this.endColor = i;
    }

    public final void setFilePath(String str) {
        this.filePath = str;
    }

    public final void setStartColor(int i) {
        this.startColor = i;
    }

    public OldPhotoCanvasBackground(int i) {
        this.type = i;
    }
}
