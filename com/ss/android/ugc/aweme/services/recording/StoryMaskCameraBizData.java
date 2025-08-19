package com.ss.android.ugc.aweme.services.recording;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class StoryMaskCameraBizData {
    public final Integer categoryDA;
    public final String enterFrom;
    public final String fromGroupId;
    public final Integer relationTag;
    public final String shootEnterFrom;
    public final String shootWay;

    public final StoryMaskCameraBizData copy(String str, String str2, String str3, Integer num, String str4, Integer num2) {
        return new StoryMaskCameraBizData(str, str2, str3, num, str4, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StoryMaskCameraBizData)) {
            return false;
        }
        StoryMaskCameraBizData storyMaskCameraBizData = (StoryMaskCameraBizData) obj;
        return Intrinsics.areEqual(this.shootWay, storyMaskCameraBizData.shootWay) && Intrinsics.areEqual(this.shootEnterFrom, storyMaskCameraBizData.shootEnterFrom) && Intrinsics.areEqual(this.enterFrom, storyMaskCameraBizData.enterFrom) && Intrinsics.areEqual(this.categoryDA, storyMaskCameraBizData.categoryDA) && Intrinsics.areEqual(this.fromGroupId, storyMaskCameraBizData.fromGroupId) && Intrinsics.areEqual(this.relationTag, storyMaskCameraBizData.relationTag);
    }

    public int hashCode() {
        String str = this.shootWay;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.shootEnterFrom;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.enterFrom;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.categoryDA;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.fromGroupId;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num2 = this.relationTag;
        return iHashCode5 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StoryMaskCameraBizData(shootWay=");
        sb.append(this.shootWay);
        sb.append(", shootEnterFrom=");
        sb.append(this.shootEnterFrom);
        sb.append(", enterFrom=");
        sb.append(this.enterFrom);
        sb.append(", categoryDA=");
        sb.append(this.categoryDA);
        sb.append(", fromGroupId=");
        sb.append(this.fromGroupId);
        sb.append(", relationTag=");
        sb.append(this.relationTag);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getCategoryDA() {
        return this.categoryDA;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getFromGroupId() {
        return this.fromGroupId;
    }

    public final Integer getRelationTag() {
        return this.relationTag;
    }

    public final String getShootEnterFrom() {
        return this.shootEnterFrom;
    }

    public final String getShootWay() {
        return this.shootWay;
    }

    public StoryMaskCameraBizData() {
        this("", "", "", 30, "", -1);
    }

    public StoryMaskCameraBizData(String str, String str2, String str3, Integer num, String str4, Integer num2) {
        this.shootWay = str;
        this.shootEnterFrom = str2;
        this.enterFrom = str3;
        this.categoryDA = num;
        this.fromGroupId = str4;
        this.relationTag = num2;
    }
}
