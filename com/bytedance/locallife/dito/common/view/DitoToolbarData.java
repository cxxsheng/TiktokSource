package com.bytedance.locallife.dito.common.view;

import com.bytedance.locallife.dito.common.data.DitoImageTextData;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class DitoToolbarData implements Serializable {
    public final String backGround;
    public final JsonObject bizParams;
    public final List<DitoImageTextData> leftContainer;
    public final String notFitStatusBar;
    public final List<DitoImageTextData> rightContainer;
    public final boolean shouldShowLine;
    public final DitoImageTextData title;

    public final DitoToolbarData copy(String str, List<DitoImageTextData> list, List<DitoImageTextData> list2, DitoImageTextData ditoImageTextData, boolean z, String notFitStatusBar, JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(notFitStatusBar, "notFitStatusBar");
        return new DitoToolbarData(str, list, list2, ditoImageTextData, z, notFitStatusBar, jsonObject);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DitoToolbarData)) {
            return false;
        }
        DitoToolbarData ditoToolbarData = (DitoToolbarData) obj;
        return Intrinsics.areEqual(this.backGround, ditoToolbarData.backGround) && Intrinsics.areEqual(this.leftContainer, ditoToolbarData.leftContainer) && Intrinsics.areEqual(this.rightContainer, ditoToolbarData.rightContainer) && Intrinsics.areEqual(this.title, ditoToolbarData.title) && this.shouldShowLine == ditoToolbarData.shouldShowLine && Intrinsics.areEqual(this.notFitStatusBar, ditoToolbarData.notFitStatusBar) && Intrinsics.areEqual(this.bizParams, ditoToolbarData.bizParams);
    }

    public int hashCode() {
        String str = this.backGround;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<DitoImageTextData> list = this.leftContainer;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<DitoImageTextData> list2 = this.rightContainer;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        DitoImageTextData ditoImageTextData = this.title;
        int iHashCode4 = (((((iHashCode3 + (ditoImageTextData == null ? 0 : ditoImageTextData.hashCode())) * 31) + (this.shouldShowLine ? 1231 : 1237)) * 31) + this.notFitStatusBar.hashCode()) * 31;
        JsonObject jsonObject = this.bizParams;
        return iHashCode4 + (jsonObject != null ? jsonObject.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DitoToolbarData(backGround=");
        sb.append(this.backGround);
        sb.append(", leftContainer=");
        sb.append(this.leftContainer);
        sb.append(", rightContainer=");
        sb.append(this.rightContainer);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", shouldShowLine=");
        sb.append(this.shouldShowLine);
        sb.append(", notFitStatusBar=");
        sb.append(this.notFitStatusBar);
        sb.append(", bizParams=");
        sb.append(this.bizParams);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBackGround() {
        return this.backGround;
    }

    public final JsonObject getBizParams() {
        return this.bizParams;
    }

    public final List<DitoImageTextData> getLeftContainer() {
        return this.leftContainer;
    }

    public final String getNotFitStatusBar() {
        return this.notFitStatusBar;
    }

    public final List<DitoImageTextData> getRightContainer() {
        return this.rightContainer;
    }

    public final boolean getShouldShowLine() {
        return this.shouldShowLine;
    }

    public final DitoImageTextData getTitle() {
        return this.title;
    }

    public DitoToolbarData() {
        this(null, null, null, null, false, "0", null);
    }

    public DitoToolbarData(String str, List<DitoImageTextData> list, List<DitoImageTextData> list2, DitoImageTextData ditoImageTextData, boolean z, String notFitStatusBar, JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(notFitStatusBar, "notFitStatusBar");
        this.backGround = str;
        this.leftContainer = list;
        this.rightContainer = list2;
        this.title = ditoImageTextData;
        this.shouldShowLine = z;
        this.notFitStatusBar = notFitStatusBar;
        this.bizParams = jsonObject;
    }
}
