package com.bytedance.ies.ugc.aweme.photos.ab;

import android.content.Context;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

@ABKey("slides_align_desc_config")
/* loaded from: classes28.dex */
public final class SlidesFeedAlignAndDescConfigHelper {

    @Group(isDefault = true, value = "默认")
    public static final AlignAndDescConfig LIZ = new AlignAndDescConfig(false, CollectionsKt__CollectionsKt.mutableListOf(new SingleRule(0.0f, Float.MAX_VALUE, 0, true, 4, 2, 0, 0, 0, null)), 0, 0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(40));
    public static final int LIZJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(41));

    public static final class AlignAndDescConfig {

        @SerializedName("container_align_height")
        public final int alignContainerHeight;

        @SerializedName("container_align_type")
        public final int alignTypeForContainer;

        @SerializedName("enable")
        public final boolean enable;

        @SerializedName("rule_list")
        public final List<SingleRule> rules;

        private Object[] getObjects() {
            return new Object[]{Boolean.valueOf(this.enable), this.rules, Integer.valueOf(this.alignContainerHeight), Integer.valueOf(this.alignTypeForContainer)};
        }

        public final AlignAndDescConfig copy(boolean z, List<SingleRule> rules, int i, int i2) {
            Intrinsics.checkNotNullParameter(rules, "rules");
            return new AlignAndDescConfig(z, rules, i, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof AlignAndDescConfig) {
                return CheckNpe.checkEqual(((AlignAndDescConfig) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("SlidesFeedAlignAndDescConfigHelper$AlignAndDescConfig:%s,%s,%s,%s", getObjects());
        }

        public final int getAlignContainerHeight() {
            return this.alignContainerHeight;
        }

        public final int getAlignTypeForContainer() {
            return this.alignTypeForContainer;
        }

        public final boolean getEnable() {
            return this.enable;
        }

        public final List<SingleRule> getRules() {
            return this.rules;
        }

        public AlignAndDescConfig() {
            this(false, CollectionsKt__CollectionsKt.mutableListOf(new SingleRule(0.0f, Float.MAX_VALUE, 0, true, 4, 2, 0, 0, 0, null)), 0, 0);
        }

        public AlignAndDescConfig(boolean z, List<SingleRule> rules, int i, int i2) {
            Intrinsics.checkNotNullParameter(rules, "rules");
            this.enable = z;
            this.rules = rules;
            this.alignContainerHeight = i;
            this.alignTypeForContainer = i2;
        }
    }

    public static final class SingleRule {

        @SerializedName("align_type")
        public final int alignType;

        @SerializedName("bottom_margin")
        public final int bottomMargin;

        @SerializedName("collapse_lines")
        public final int collapseLines;

        @SerializedName("from_ratio")
        public final float fromRatio;

        @SerializedName("max_line_count_under_pic")
        public final Integer maxLineCountUnderPic;

        @SerializedName("desc_modify")
        public final boolean modifyDesc;

        @SerializedName("original_max_lines")
        public final int originalMaxLines;

        @SerializedName("to_ratio")
        public final float toRatio;

        @SerializedName("top_margin")
        public final int topMargin;

        @SerializedName("text_top_inset_type")
        public final int useTagTop;

        public final SingleRule copy(float f, float f2, int i, boolean z, int i2, int i3, int i4, int i5, int i6, Integer num) {
            return new SingleRule(f, f2, i, z, i2, i3, i4, i5, i6, num);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SingleRule)) {
                return false;
            }
            SingleRule singleRule = (SingleRule) obj;
            return Float.compare(this.fromRatio, singleRule.fromRatio) == 0 && Float.compare(this.toRatio, singleRule.toRatio) == 0 && this.alignType == singleRule.alignType && this.modifyDesc == singleRule.modifyDesc && this.originalMaxLines == singleRule.originalMaxLines && this.collapseLines == singleRule.collapseLines && this.topMargin == singleRule.topMargin && this.bottomMargin == singleRule.bottomMargin && this.useTagTop == singleRule.useTagTop && Intrinsics.areEqual(this.maxLineCountUnderPic, singleRule.maxLineCountUnderPic);
        }

        public int hashCode() {
            int iFloatToIntBits = ((((((((((((((((Float.floatToIntBits(this.fromRatio) * 31) + Float.floatToIntBits(this.toRatio)) * 31) + this.alignType) * 31) + (this.modifyDesc ? 1231 : 1237)) * 31) + this.originalMaxLines) * 31) + this.collapseLines) * 31) + this.topMargin) * 31) + this.bottomMargin) * 31) + this.useTagTop) * 31;
            Integer num = this.maxLineCountUnderPic;
            return iFloatToIntBits + (num == null ? 0 : num.hashCode());
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SingleRule(fromRatio=");
            sb.append(this.fromRatio);
            sb.append(", toRatio=");
            sb.append(this.toRatio);
            sb.append(", alignType=");
            sb.append(this.alignType);
            sb.append(", modifyDesc=");
            sb.append(this.modifyDesc);
            sb.append(", originalMaxLines=");
            sb.append(this.originalMaxLines);
            sb.append(", collapseLines=");
            sb.append(this.collapseLines);
            sb.append(", topMargin=");
            sb.append(this.topMargin);
            sb.append(", bottomMargin=");
            sb.append(this.bottomMargin);
            sb.append(", useTagTop=");
            sb.append(this.useTagTop);
            sb.append(", maxLineCountUnderPic=");
            sb.append(this.maxLineCountUnderPic);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final int getAlignType() {
            return this.alignType;
        }

        public final int getBottomMargin() {
            return this.bottomMargin;
        }

        public final int getCollapseLines() {
            return this.collapseLines;
        }

        public final float getFromRatio() {
            return this.fromRatio;
        }

        public final Integer getMaxLineCountUnderPic() {
            return this.maxLineCountUnderPic;
        }

        public final boolean getModifyDesc() {
            return this.modifyDesc;
        }

        public final int getOriginalMaxLines() {
            return this.originalMaxLines;
        }

        public final float getToRatio() {
            return this.toRatio;
        }

        public final int getTopMargin() {
            return this.topMargin;
        }

        public final int getUseTagTop() {
            return this.useTagTop;
        }

        public SingleRule() {
            this(0.0f, Float.MAX_VALUE, 0, true, 4, 2, 0, 0, 0, null);
        }

        public SingleRule(float f, float f2, int i, boolean z, int i2, int i3, int i4, int i5, int i6, Integer num) {
            this.fromRatio = f;
            this.toRatio = f2;
            this.alignType = i;
            this.modifyDesc = z;
            this.originalMaxLines = i2;
            this.collapseLines = i3;
            this.topMargin = i4;
            this.bottomMargin = i5;
            this.useTagTop = i6;
            this.maxLineCountUnderPic = num;
        }
    }

    public static int LJFF() {
        return ((Number) LIZLLL.getValue()).intValue();
    }

    @JvmStatic
    public static final int LIZIZ() {
        int alignTypeForContainer = ((AlignAndDescConfig) LIZIZ.getValue()).getAlignTypeForContainer();
        if (alignTypeForContainer == AlignStrategy.TAB_BOTTOM.getType()) {
            return LIZJ + LJFF();
        }
        if (alignTypeForContainer == AlignStrategy.STATUS_BAR_BOTTOM.getType()) {
            return LJFF();
        }
        return 0;
    }

    @JvmStatic
    public static final int LIZ(Context context) {
        if (((AlignAndDescConfig) LIZIZ.getValue()).getAlignContainerHeight() == 1) {
            return (int) (ScreenUtils.getScreenWidth(context) / 0.75f);
        }
        return 0;
    }

    @JvmStatic
    public static final SingleRule LIZJ(float f) {
        SingleRule singleRuleLJ = LJ(f);
        if (singleRuleLJ == null) {
            return new SingleRule(0.0f, Float.MAX_VALUE, 0, true, 4, 2, 0, 0, 0, null);
        }
        return singleRuleLJ;
    }

    @JvmStatic
    public static final int LIZLLL(SingleRule alignRule) {
        Intrinsics.checkNotNullParameter(alignRule, "alignRule");
        int alignType = alignRule.getAlignType();
        if (alignType == AlignStrategy.TAB_BOTTOM.getType()) {
            return LIZJ + LJFF();
        }
        if (alignType == AlignStrategy.STATUS_BAR_BOTTOM.getType()) {
            return LJFF();
        }
        return 0;
    }

    @JvmStatic
    public static final SingleRule LJ(float f) {
        Object next;
        Iterator<T> it = ((AlignAndDescConfig) LIZIZ.getValue()).getRules().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                SingleRule singleRule = (SingleRule) next;
                float fromRatio = singleRule.getFromRatio();
                if (f <= singleRule.getToRatio() && fromRatio <= f) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (SingleRule) next;
    }
}
