package com.bytedance.android.shopping.mall.homepage.card.common;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class CommonModel$ModuleDesc {
    public final CommonModel$LayoutStyle layoutStyle;
    public final CommonModel$CusTextStyle textStyle;

    private Object[] getObjects() {
        return new Object[]{this.layoutStyle, this.textStyle};
    }

    public final CommonModel$ModuleDesc copy(CommonModel$LayoutStyle layoutStyle, CommonModel$CusTextStyle textStyle) {
        Intrinsics.checkNotNullParameter(layoutStyle, "layoutStyle");
        Intrinsics.checkNotNullParameter(textStyle, "textStyle");
        return new CommonModel$ModuleDesc(layoutStyle, textStyle);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CommonModel$ModuleDesc) {
            return CheckNpe.checkEqual(((CommonModel$ModuleDesc) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CommonModel$ModuleDesc:%s,%s", getObjects());
    }

    public final CommonModel$LayoutStyle getLayoutStyle() {
        return this.layoutStyle;
    }

    public final CommonModel$CusTextStyle getTextStyle() {
        return this.textStyle;
    }

    public CommonModel$ModuleDesc(CommonModel$LayoutStyle layoutStyle, CommonModel$CusTextStyle textStyle) {
        Intrinsics.checkNotNullParameter(layoutStyle, "layoutStyle");
        Intrinsics.checkNotNullParameter(textStyle, "textStyle");
        this.layoutStyle = layoutStyle;
        this.textStyle = textStyle;
    }
}
