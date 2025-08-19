package com.tt.miniapp.lynx;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class BulletLocation {
    public Integer bottom;
    public int height;
    public int left;
    public Integer top;
    public VerticalPosition verticalPosition;
    public int width;

    public final Integer getBottom() {
        return this.bottom;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getLeft() {
        return this.left;
    }

    public final Integer getTop() {
        return this.top;
    }

    public final VerticalPosition getVerticalPosition() {
        return this.verticalPosition;
    }

    public final int getWidth() {
        return this.width;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BulletLocation(left=");
        sb.append(this.left);
        sb.append(", top=");
        sb.append(this.top);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(", bottom=");
        sb.append(this.bottom);
        sb.append(", verticalPosition=");
        sb.append(this.verticalPosition);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setBottom(Integer num) {
        this.bottom = num;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setLeft(int i) {
        this.left = i;
    }

    public final void setTop(Integer num) {
        this.top = num;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    public final void setVerticalPosition(VerticalPosition verticalPosition) {
        Intrinsics.checkNotNullParameter(verticalPosition, "<set-?>");
        this.verticalPosition = verticalPosition;
    }

    public BulletLocation(int i, Integer num, int i2, int i3, Integer num2, VerticalPosition verticalPosition) {
        Intrinsics.checkNotNullParameter(verticalPosition, "verticalPosition");
        this.left = i;
        this.top = num;
        this.width = i2;
        this.height = i3;
        this.bottom = num2;
        this.verticalPosition = verticalPosition;
    }
}
