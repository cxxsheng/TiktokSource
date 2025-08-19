package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class MainPictureRegion implements Serializable {

    @SerializedName("animation")
    public final LabelAnimation labelAnimation;

    @SerializedName("icon_tag_element_list")
    public final List<TagLabel> mainPictureLabels;

    @SerializedName("only_server_icon")
    public final Integer onlyServerIcon;

    public final MainPictureRegion copy(Integer num, List<TagLabel> list, LabelAnimation labelAnimation) {
        return new MainPictureRegion(num, list, labelAnimation);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MainPictureRegion)) {
            return false;
        }
        MainPictureRegion mainPictureRegion = (MainPictureRegion) obj;
        return Intrinsics.areEqual(this.onlyServerIcon, mainPictureRegion.onlyServerIcon) && Intrinsics.areEqual(this.mainPictureLabels, mainPictureRegion.mainPictureLabels) && Intrinsics.areEqual(this.labelAnimation, mainPictureRegion.labelAnimation);
    }

    public int hashCode() {
        Integer num = this.onlyServerIcon;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        List<TagLabel> list = this.mainPictureLabels;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        LabelAnimation labelAnimation = this.labelAnimation;
        return iHashCode2 + (labelAnimation != null ? labelAnimation.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MainPictureRegion(onlyServerIcon=");
        sb.append(this.onlyServerIcon);
        sb.append(", mainPictureLabels=");
        sb.append(this.mainPictureLabels);
        sb.append(", labelAnimation=");
        sb.append(this.labelAnimation);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final LabelAnimation getLabelAnimation() {
        return this.labelAnimation;
    }

    public final List<TagLabel> getMainPictureLabels() {
        return this.mainPictureLabels;
    }

    public final Integer getOnlyServerIcon() {
        return this.onlyServerIcon;
    }

    public MainPictureRegion() {
        this(null, null, null);
    }

    public MainPictureRegion(Integer num, List<TagLabel> list, LabelAnimation labelAnimation) {
        this.onlyServerIcon = num;
        this.mainPictureLabels = list;
        this.labelAnimation = labelAnimation;
    }
}
