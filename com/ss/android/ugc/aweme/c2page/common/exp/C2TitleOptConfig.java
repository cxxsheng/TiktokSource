package com.ss.android.ugc.aweme.c2page.common.exp;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.c2page.common.C2Scene;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class C2TitleOptConfig {

    @SerializedName("enable_remove_collect_info")
    public boolean enableRemoveCollectInfo;

    @SerializedName("enable_typesetting_opt")
    public boolean enableTypesettingOpt;

    @SerializedName("keep_collect_info_white_list")
    public List<String> keepCollectInfoWhiteList;

    @SerializedName("android_title_font_weight")
    public int titleFontWeight;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.enableTypesettingOpt), Boolean.valueOf(this.enableRemoveCollectInfo), this.keepCollectInfoWhiteList, Integer.valueOf(this.titleFontWeight)};
    }

    public final C2TitleOptConfig copy(boolean z, boolean z2, List<String> keepCollectInfoWhiteList, int i) {
        Intrinsics.checkNotNullParameter(keepCollectInfoWhiteList, "keepCollectInfoWhiteList");
        return new C2TitleOptConfig(z, z2, keepCollectInfoWhiteList, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2TitleOptConfig) {
            return CheckNpe.checkEqual(((C2TitleOptConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("C2TitleOptConfig:%s,%s,%s,%s", getObjects());
    }

    public final boolean getEnableRemoveCollectInfo() {
        return this.enableRemoveCollectInfo;
    }

    public final boolean getEnableTypesettingOpt() {
        return this.enableTypesettingOpt;
    }

    public final List<String> getKeepCollectInfoWhiteList() {
        return this.keepCollectInfoWhiteList;
    }

    public final int getTitleFontWeight() {
        return this.titleFontWeight;
    }

    public C2TitleOptConfig() {
        this(false, false, CollectionsKt__CollectionsJVMKt.listOf(C2Scene.FEED_RECOMMEND_PAGE.getValue()), -1);
    }

    public final void setEnableRemoveCollectInfo(boolean z) {
        this.enableRemoveCollectInfo = z;
    }

    public final void setEnableTypesettingOpt(boolean z) {
        this.enableTypesettingOpt = z;
    }

    public final void setTitleFontWeight(int i) {
        this.titleFontWeight = i;
    }

    public final void setKeepCollectInfoWhiteList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.keepCollectInfoWhiteList = list;
    }

    public C2TitleOptConfig(boolean z, boolean z2, List<String> keepCollectInfoWhiteList, int i) {
        Intrinsics.checkNotNullParameter(keepCollectInfoWhiteList, "keepCollectInfoWhiteList");
        this.enableTypesettingOpt = z;
        this.enableRemoveCollectInfo = z2;
        this.keepCollectInfoWhiteList = keepCollectInfoWhiteList;
        this.titleFontWeight = i;
    }
}
