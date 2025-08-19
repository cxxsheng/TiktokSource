package com.bytedance.ies.ugc.aweme.cube.api.model;

import android.view.View;
import com.bytedance.commerce.base.util.ScreenUtil;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Deprecated;

@Deprecated(message = "use CubeConfig instead")
/* loaded from: classes38.dex */
public final class LynxLayoutParams {
    public int heightSize;
    public int heightSpecMode;
    public int widthSize;
    public int widthSpecMode;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.widthSize), Integer.valueOf(this.widthSpecMode), Integer.valueOf(this.heightSize), Integer.valueOf(this.heightSpecMode)};
    }

    public final LynxLayoutParams copy(int i, int i2, int i3, int i4) {
        return new LynxLayoutParams(i, i2, i3, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LynxLayoutParams) {
            return CheckNpe.checkEqual(((LynxLayoutParams) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("LynxLayoutParams:%s,%s,%s,%s", getObjects());
    }

    public final int getHeightSize() {
        return this.heightSize;
    }

    public final int getHeightSpecMode() {
        return this.heightSpecMode;
    }

    public final int getWidthSize() {
        return this.widthSize;
    }

    public final int getWidthSpecMode() {
        return this.widthSpecMode;
    }

    public LynxLayoutParams() {
        this(ScreenUtil.INSTANCE.getScreenWidth(), 1073741824, 0, 0);
    }

    public final int heightSpec() {
        return View.MeasureSpec.makeMeasureSpec(this.heightSize, this.heightSpecMode);
    }

    public final int widthSpec() {
        return View.MeasureSpec.makeMeasureSpec(this.widthSize, this.widthSpecMode);
    }

    public final void setHeightSize(int i) {
        this.heightSize = i;
    }

    public final void setHeightSpecMode(int i) {
        this.heightSpecMode = i;
    }

    public final void setWidthSize(int i) {
        this.widthSize = i;
    }

    public final void setWidthSpecMode(int i) {
        this.widthSpecMode = i;
    }

    public LynxLayoutParams(int i, int i2, int i3, int i4) {
        this.widthSize = i;
        this.widthSpecMode = i2;
        this.heightSize = i3;
        this.heightSpecMode = i4;
    }
}
