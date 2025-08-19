package com.ss.android.ugc.aweme.familiar.canvas;

import X.C0L96;
import com.ss.android.ugc.aweme.draft.DraftTransMark;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class PhotoCanvasBackground implements Serializable {
    public static final C0L96 Companion = new C0L96();
    public int endColor;

    @DraftTransMark
    public String filePath = "";
    public int startColor;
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

    public final void setEndColor(int i) {
        this.endColor = i;
    }

    public final void setFilePath(String str) {
        this.filePath = str;
    }

    public final void setStartColor(int i) {
        this.startColor = i;
    }

    public PhotoCanvasBackground(int i) {
        this.type = i;
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(PhotoCanvasBackground.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.familiar.canvas.PhotoCanvasBackground");
        PhotoCanvasBackground photoCanvasBackground = (PhotoCanvasBackground) obj;
        int i = this.type;
        if (i != photoCanvasBackground.type) {
            return false;
        }
        if (i != 0) {
            if (i != 2) {
                if (i != 3) {
                    return true;
                }
                return Intrinsics.areEqual(this.filePath, photoCanvasBackground.filePath);
            }
            if (this.startColor == photoCanvasBackground.startColor && this.endColor == photoCanvasBackground.endColor) {
                return true;
            }
            return false;
        }
        if (this.startColor == photoCanvasBackground.startColor) {
            return true;
        }
        return false;
    }
}
