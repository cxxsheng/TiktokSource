package com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class MallCategoryTabMaskGuide {

    @SerializedName("mask_bubble")
    public final GuideMaskModel maskBubble;

    @SerializedName("mask_guide_icon")
    public final GuideMaskModel maskGuideIcon;

    public final MallCategoryTabMaskGuide copy(GuideMaskModel guideMaskModel, GuideMaskModel guideMaskModel2) {
        return new MallCategoryTabMaskGuide(guideMaskModel, guideMaskModel2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MallCategoryTabMaskGuide)) {
            return false;
        }
        MallCategoryTabMaskGuide mallCategoryTabMaskGuide = (MallCategoryTabMaskGuide) obj;
        return Intrinsics.areEqual(this.maskGuideIcon, mallCategoryTabMaskGuide.maskGuideIcon) && Intrinsics.areEqual(this.maskBubble, mallCategoryTabMaskGuide.maskBubble);
    }

    public int hashCode() {
        GuideMaskModel guideMaskModel = this.maskGuideIcon;
        int iHashCode = (guideMaskModel == null ? 0 : guideMaskModel.hashCode()) * 31;
        GuideMaskModel guideMaskModel2 = this.maskBubble;
        return iHashCode + (guideMaskModel2 != null ? guideMaskModel2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MallCategoryTabMaskGuide(maskGuideIcon=");
        sb.append(this.maskGuideIcon);
        sb.append(", maskBubble=");
        sb.append(this.maskBubble);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static final class GuideMaskModel {

        @SerializedName("mask_all_tabs")
        public Boolean maskAllTabs;

        @SerializedName("mask_tabs")
        public List<String> maskTabs;

        public final GuideMaskModel copy(Boolean bool, List<String> list) {
            return new GuideMaskModel(bool, list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof GuideMaskModel)) {
                return false;
            }
            GuideMaskModel guideMaskModel = (GuideMaskModel) obj;
            return Intrinsics.areEqual(this.maskAllTabs, guideMaskModel.maskAllTabs) && Intrinsics.areEqual(this.maskTabs, guideMaskModel.maskTabs);
        }

        public int hashCode() {
            Boolean bool = this.maskAllTabs;
            int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
            List<String> list = this.maskTabs;
            return iHashCode + (list != null ? list.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("GuideMaskModel(maskAllTabs=");
            sb.append(this.maskAllTabs);
            sb.append(", maskTabs=");
            sb.append(this.maskTabs);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final Boolean getMaskAllTabs() {
            return this.maskAllTabs;
        }

        public final List<String> getMaskTabs() {
            return this.maskTabs;
        }

        public GuideMaskModel() {
            this(null, null);
        }

        public final void setMaskAllTabs(Boolean bool) {
            this.maskAllTabs = bool;
        }

        public final void setMaskTabs(List<String> list) {
            this.maskTabs = list;
        }

        public GuideMaskModel(Boolean bool, List<String> list) {
            this.maskAllTabs = bool;
            this.maskTabs = list;
        }
    }

    public final GuideMaskModel getMaskBubble() {
        return this.maskBubble;
    }

    public final GuideMaskModel getMaskGuideIcon() {
        return this.maskGuideIcon;
    }

    public MallCategoryTabMaskGuide() {
        this(null, null);
    }

    public MallCategoryTabMaskGuide(GuideMaskModel guideMaskModel, GuideMaskModel guideMaskModel2) {
        this.maskGuideIcon = guideMaskModel;
        this.maskBubble = guideMaskModel2;
    }
}
