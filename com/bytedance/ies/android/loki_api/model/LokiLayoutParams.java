package com.bytedance.ies.android.loki_api.model;

import X.C192G;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class LokiLayoutParams implements Serializable {
    public static final C192G Companion = new Object() { // from class: X.192G
    };

    @SerializedName("background")
    public final String background;

    @SerializedName("bottom_to_bottom_of")
    public final String bottomToBottomOf;

    @SerializedName("bottom_to_top_of")
    public final String bottomToTopOf;
    public int componentIndex;
    public int extraPaddingBottom;
    public int extraPaddingLeft;
    public int extraPaddingRight;
    public int extraPaddingTop;

    @SerializedName("height")
    public final Integer height;

    @SerializedName("left_to_left_of")
    public final String leftToLeftOf;

    @SerializedName("left_to_right_of")
    public final String leftToRightOf;

    @SerializedName("offset_bottom")
    public final Integer offsetBottom;

    @SerializedName("offset_center_x")
    public final Integer offsetCenterX;

    @SerializedName("offset_center_y")
    public final Integer offsetCenterY;

    @SerializedName("offset_left")
    public final Integer offsetLeft;

    @SerializedName("offset_right")
    public final Integer offsetRight;

    @SerializedName("offset_top")
    public final Integer offsetTop;

    @SerializedName("render_delay_time")
    public int renderDelayTime;

    @SerializedName("render_mode")
    public int renderMode;

    @SerializedName("right_to_left_of")
    public final String rightToLeftOf;

    @SerializedName("right_to_right_of")
    public final String rightToRightOf;

    @SerializedName("slot_name")
    public String slotName;

    @SerializedName("top_to_bottom_of")
    public final String topToBottomOf;

    @SerializedName("top_to_top_of")
    public final String topToTopOf;

    @SerializedName("visible")
    public final Boolean visible;

    @SerializedName("width")
    public final Integer width;

    public final Object[] LIZ() {
        return new Object[]{this.slotName, this.width, this.height, this.visible, this.topToTopOf, this.topToBottomOf, this.bottomToTopOf, this.bottomToBottomOf, this.leftToLeftOf, this.leftToRightOf, this.rightToRightOf, this.rightToLeftOf, this.offsetLeft, this.offsetRight, this.offsetTop, this.offsetBottom, Integer.valueOf(this.renderDelayTime), Integer.valueOf(this.renderMode), this.background, this.offsetCenterX, this.offsetCenterY};
    }

    public final LokiLayoutParams copy(String slotName, Integer num, Integer num2, Boolean bool, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Integer num3, Integer num4, Integer num5, Integer num6, int i, int i2, String background, Integer num7, Integer num8) {
        Intrinsics.checkNotNullParameter(slotName, "slotName");
        Intrinsics.checkNotNullParameter(background, "background");
        return new LokiLayoutParams(slotName, num, num2, bool, str, str2, str3, str4, str5, str6, str7, str8, num3, num4, num5, num6, i, i2, background, num7, num8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LokiLayoutParams) {
            return CheckNpe.checkEqual(((LokiLayoutParams) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("LokiLayoutParams:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final String getBackground() {
        return this.background;
    }

    public final String getBottomToBottomOf() {
        return this.bottomToBottomOf;
    }

    public final String getBottomToTopOf() {
        return this.bottomToTopOf;
    }

    public final int getComponentIndex() {
        return this.componentIndex;
    }

    public final int getExtraPaddingBottom() {
        return this.extraPaddingBottom;
    }

    public final int getExtraPaddingLeft() {
        return this.extraPaddingLeft;
    }

    public final int getExtraPaddingRight() {
        return this.extraPaddingRight;
    }

    public final int getExtraPaddingTop() {
        return this.extraPaddingTop;
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final String getLeftToLeftOf() {
        return this.leftToLeftOf;
    }

    public final String getLeftToRightOf() {
        return this.leftToRightOf;
    }

    public final Integer getOffsetBottom() {
        return this.offsetBottom;
    }

    public final Integer getOffsetCenterX() {
        return this.offsetCenterX;
    }

    public final Integer getOffsetCenterY() {
        return this.offsetCenterY;
    }

    public final Integer getOffsetLeft() {
        return this.offsetLeft;
    }

    public final Integer getOffsetRight() {
        return this.offsetRight;
    }

    public final Integer getOffsetTop() {
        return this.offsetTop;
    }

    public final int getRenderDelayTime() {
        return this.renderDelayTime;
    }

    public final int getRenderMode() {
        return this.renderMode;
    }

    public final String getRightToLeftOf() {
        return this.rightToLeftOf;
    }

    public final String getRightToRightOf() {
        return this.rightToRightOf;
    }

    public final String getSlotName() {
        return this.slotName;
    }

    public final String getTopToBottomOf() {
        return this.topToBottomOf;
    }

    public final String getTopToTopOf() {
        return this.topToTopOf;
    }

    public final Boolean getVisible() {
        return this.visible;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public final Integer getProcessedHeight() {
        if (isMatchParentMode()) {
            return this.height;
        }
        Integer num = this.height;
        if (num == null) {
            return null;
        }
        return Integer.valueOf(num.intValue() + this.extraPaddingTop + this.extraPaddingBottom);
    }

    public final Integer getProcessedOffsetBottom() {
        if (isMatchParentMode()) {
            return this.offsetBottom;
        }
        Integer num = this.offsetBottom;
        if (num == null) {
            return null;
        }
        return Integer.valueOf(num.intValue() + this.extraPaddingBottom);
    }

    public final Integer getProcessedOffsetLeft() {
        if (isMatchParentMode()) {
            return this.offsetLeft;
        }
        Integer num = this.offsetLeft;
        if (num == null) {
            return null;
        }
        return Integer.valueOf(num.intValue() - this.extraPaddingLeft);
    }

    public final Integer getProcessedOffsetRight() {
        if (isMatchParentMode()) {
            return this.offsetRight;
        }
        Integer num = this.offsetRight;
        if (num == null) {
            return null;
        }
        return Integer.valueOf(num.intValue() + this.extraPaddingRight);
    }

    public final Integer getProcessedOffsetTop() {
        if (isMatchParentMode()) {
            return this.offsetTop;
        }
        Integer num = this.offsetTop;
        if (num == null) {
            return null;
        }
        return Integer.valueOf(num.intValue() - this.extraPaddingTop);
    }

    public final Integer getProcessedWidth() {
        if (isMatchParentMode()) {
            return this.width;
        }
        Integer num = this.width;
        if (num == null) {
            return null;
        }
        return Integer.valueOf(num.intValue() + this.extraPaddingLeft + this.extraPaddingRight);
    }

    public LokiLayoutParams() {
        this("", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, "", null, null);
    }

    public final boolean isMatchParentMode() {
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4 = this.offsetBottom;
        if (num4 != null && num4.intValue() == 0 && (num = this.offsetTop) != null && num.intValue() == 0 && (num2 = this.offsetLeft) != null && num2.intValue() == 0 && (num3 = this.offsetRight) != null && num3.intValue() == 0) {
            return true;
        }
        return false;
    }

    public final void setComponentIndex(int i) {
        this.componentIndex = i;
    }

    public final void setExtraPaddingBottom(int i) {
        this.extraPaddingBottom = i;
    }

    public final void setExtraPaddingLeft(int i) {
        this.extraPaddingLeft = i;
    }

    public final void setExtraPaddingRight(int i) {
        this.extraPaddingRight = i;
    }

    public final void setExtraPaddingTop(int i) {
        this.extraPaddingTop = i;
    }

    public final void setRenderDelayTime(int i) {
        this.renderDelayTime = i;
    }

    public final void setRenderMode(int i) {
        this.renderMode = i;
    }

    public final void setHotAreaPadding(int i) {
        this.extraPaddingLeft = i;
        this.extraPaddingRight = i;
        this.extraPaddingTop = i;
    }

    public final void setSlotName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.slotName = str;
    }

    public LokiLayoutParams(String slotName, Integer num, Integer num2, Boolean bool, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Integer num3, Integer num4, Integer num5, Integer num6, int i, int i2, String background, Integer num7, Integer num8) {
        Intrinsics.checkNotNullParameter(slotName, "slotName");
        Intrinsics.checkNotNullParameter(background, "background");
        this.slotName = slotName;
        this.width = num;
        this.height = num2;
        this.visible = bool;
        this.topToTopOf = str;
        this.topToBottomOf = str2;
        this.bottomToTopOf = str3;
        this.bottomToBottomOf = str4;
        this.leftToLeftOf = str5;
        this.leftToRightOf = str6;
        this.rightToRightOf = str7;
        this.rightToLeftOf = str8;
        this.offsetLeft = num3;
        this.offsetRight = num4;
        this.offsetTop = num5;
        this.offsetBottom = num6;
        this.renderDelayTime = i;
        this.renderMode = i2;
        this.background = background;
        this.offsetCenterX = num7;
        this.offsetCenterY = num8;
    }
}
