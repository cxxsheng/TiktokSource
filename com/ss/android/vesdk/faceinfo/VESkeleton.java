package com.ss.android.vesdk.faceinfo;

import android.graphics.PointF;
import android.graphics.RectF;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;

/* loaded from: classes30.dex */
public class VESkeleton {
    public int ID;
    public PointF[] points;
    public RectF rect;

    public int getID() {
        return this.ID;
    }

    public PointF[] getPoints() {
        return this.points;
    }

    public RectF getRect() {
        return this.rect;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VESkeleton{rect=");
        sb.append(this.rect);
        sb.append(", ID=");
        sb.append(this.ID);
        sb.append(", points=");
        sb.append(Arrays.toString(this.points));
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setID(int i) {
        this.ID = i;
    }

    public void setPoints(PointF[] pointFArr) {
        this.points = pointFArr;
    }

    public void setRect(RectF rectF) {
        this.rect = rectF;
    }
}
