package com.ss.android.ugc.aweme.shortvideo.infini;

import com.ss.android.ugc.aweme.shortvideo.infini.draft.CCG;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes11.dex */
public final class InfiniPackBrushData implements Serializable {

    @CCG(draftName = "brushStickerBottom", owner = "zhangdaoyi")
    public float brushStickerBottom;

    @CCG(draftName = "brushStickerTop", owner = "zhangdaoyi")
    public float brushStickerTop;

    @CCG(draftName = "use_brush", owner = "zhangjianfeng")
    public int useBrush;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.brushStickerTop), Float.valueOf(this.brushStickerBottom), Integer.valueOf(this.useBrush)};
    }

    public final InfiniPackBrushData copy(float f, float f2, int i) {
        return new InfiniPackBrushData(f, f2, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof InfiniPackBrushData) {
            return CheckNpe.checkEqual(((InfiniPackBrushData) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("InfiniPackBrushData:%s,%s,%s", LIZ());
    }

    public final float getBrushStickerBottom() {
        return this.brushStickerBottom;
    }

    public final float getBrushStickerTop() {
        return this.brushStickerTop;
    }

    public final int getUseBrush() {
        return this.useBrush;
    }

    public InfiniPackBrushData() {
        this(-1.0f, -1.0f, 0);
    }

    public final void setBrushStickerBottom(float f) {
        this.brushStickerBottom = f;
    }

    public final void setBrushStickerTop(float f) {
        this.brushStickerTop = f;
    }

    public final void setUseBrush(int i) {
        this.useBrush = i;
    }

    public InfiniPackBrushData(float f, float f2, int i) {
        this.brushStickerTop = f;
        this.brushStickerBottom = f2;
        this.useBrush = i;
    }
}
