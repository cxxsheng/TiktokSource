package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.specact.pendant.manager.multi_resource.ActivityType;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class ResourceMaterial {

    @SerializedName("activity_name")
    public final String activityName;

    @SerializedName("activity_type")
    public final int activityType;

    @SerializedName("by_settings")
    public final Boolean bySettings;

    @SerializedName("capsule_change_lottie")
    public final LottieStruct capsuleChangeLottie;

    @SerializedName("capsule_content")
    public final CapsuleContent capsuleContent;
    public long countdownTime;
    public final EffectTime currentTime;
    public String cycleId;

    @SerializedName("effect_time")
    public final List<EffectTime> effectTime;
    public boolean hasTimeCounted;

    @SerializedName("id")
    public final String id;

    @SerializedName("lottie_struct")
    public final LottieStruct lottieStruct;

    @SerializedName("multi_schema")
    public final String multiSchema;
    public ResourceMaterial nearbyNext;

    @SerializedName("pendant_type")
    public final int pendantType;
    public long realStartTime;

    @SerializedName("side_bar_caption")
    public final SideBarCaption sideBarCaption;

    @SerializedName("timing_task")
    public final TimingTask timingTask;
    public int versionId;
    public final boolean visible;

    public final ResourceMaterial copy(LottieStruct lottieStruct, String str, int i, String str2, List<EffectTime> list, int i2, String str3, LottieStruct lottieStruct2, CapsuleContent capsuleContent, TimingTask timingTask, Boolean bool, SideBarCaption sideBarCaption, String str4, int i3, EffectTime effectTime, boolean z, boolean z2, long j, long j2) {
        return new ResourceMaterial(lottieStruct, str, i, str2, list, i2, str3, lottieStruct2, capsuleContent, timingTask, bool, sideBarCaption, str4, i3, effectTime, z, z2, j, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ResourceMaterial)) {
            return false;
        }
        ResourceMaterial resourceMaterial = (ResourceMaterial) obj;
        return Intrinsics.areEqual(this.lottieStruct, resourceMaterial.lottieStruct) && Intrinsics.areEqual(this.id, resourceMaterial.id) && this.activityType == resourceMaterial.activityType && Intrinsics.areEqual(this.activityName, resourceMaterial.activityName) && Intrinsics.areEqual(this.effectTime, resourceMaterial.effectTime) && this.pendantType == resourceMaterial.pendantType && Intrinsics.areEqual(this.multiSchema, resourceMaterial.multiSchema) && Intrinsics.areEqual(this.capsuleChangeLottie, resourceMaterial.capsuleChangeLottie) && Intrinsics.areEqual(this.capsuleContent, resourceMaterial.capsuleContent) && Intrinsics.areEqual(this.timingTask, resourceMaterial.timingTask) && Intrinsics.areEqual(this.bySettings, resourceMaterial.bySettings) && Intrinsics.areEqual(this.sideBarCaption, resourceMaterial.sideBarCaption) && Intrinsics.areEqual(this.cycleId, resourceMaterial.cycleId) && this.versionId == resourceMaterial.versionId && Intrinsics.areEqual(this.currentTime, resourceMaterial.currentTime) && this.visible == resourceMaterial.visible && this.hasTimeCounted == resourceMaterial.hasTimeCounted && this.countdownTime == resourceMaterial.countdownTime && this.realStartTime == resourceMaterial.realStartTime;
    }

    public int hashCode() {
        LottieStruct lottieStruct = this.lottieStruct;
        int iHashCode = (lottieStruct == null ? 0 : lottieStruct.hashCode()) * 31;
        String str = this.id;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.activityType) * 31;
        String str2 = this.activityName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<EffectTime> list = this.effectTime;
        int iHashCode4 = (((iHashCode3 + (list == null ? 0 : list.hashCode())) * 31) + this.pendantType) * 31;
        String str3 = this.multiSchema;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        LottieStruct lottieStruct2 = this.capsuleChangeLottie;
        int iHashCode6 = (iHashCode5 + (lottieStruct2 == null ? 0 : lottieStruct2.hashCode())) * 31;
        CapsuleContent capsuleContent = this.capsuleContent;
        int iHashCode7 = (iHashCode6 + (capsuleContent == null ? 0 : capsuleContent.hashCode())) * 31;
        TimingTask timingTask = this.timingTask;
        int iHashCode8 = (iHashCode7 + (timingTask == null ? 0 : timingTask.hashCode())) * 31;
        Boolean bool = this.bySettings;
        int iHashCode9 = (iHashCode8 + (bool == null ? 0 : bool.hashCode())) * 31;
        SideBarCaption sideBarCaption = this.sideBarCaption;
        int iHashCode10 = (iHashCode9 + (sideBarCaption == null ? 0 : sideBarCaption.hashCode())) * 31;
        String str4 = this.cycleId;
        int iHashCode11 = (((iHashCode10 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.versionId) * 31;
        EffectTime effectTime = this.currentTime;
        int iHashCode12 = (((((iHashCode11 + (effectTime != null ? effectTime.hashCode() : 0)) * 31) + (this.visible ? 1231 : 1237)) * 31) + (this.hasTimeCounted ? 1231 : 1237)) * 31;
        long j = this.countdownTime;
        int i = (iHashCode12 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.realStartTime;
        return i + ((int) (j2 ^ (j2 >>> 32)));
    }

    public final String getActivityName() {
        return this.activityName;
    }

    public final int getActivityType() {
        return this.activityType;
    }

    public final Boolean getBySettings() {
        return this.bySettings;
    }

    public final LottieStruct getCapsuleChangeLottie() {
        return this.capsuleChangeLottie;
    }

    public final CapsuleContent getCapsuleContent() {
        return this.capsuleContent;
    }

    public final long getCountdownTime() {
        return this.countdownTime;
    }

    public final EffectTime getCurrentTime() {
        return this.currentTime;
    }

    public final String getCycleId() {
        return this.cycleId;
    }

    public final List<EffectTime> getEffectTime() {
        return this.effectTime;
    }

    public final boolean getHasTimeCounted() {
        return this.hasTimeCounted;
    }

    public final String getId() {
        return this.id;
    }

    public final LottieStruct getLottieStruct() {
        return this.lottieStruct;
    }

    public final String getMultiSchema() {
        return this.multiSchema;
    }

    public final ResourceMaterial getNearbyNext() {
        return this.nearbyNext;
    }

    public final int getPendantType() {
        return this.pendantType;
    }

    public final long getRealStartTime() {
        return this.realStartTime;
    }

    public final SideBarCaption getSideBarCaption() {
        return this.sideBarCaption;
    }

    public final TimingTask getTimingTask() {
        return this.timingTask;
    }

    public final int getVersionId() {
        return this.versionId;
    }

    public final boolean getVisible() {
        return this.visible;
    }

    public final boolean currentTimeValid() {
        EffectTime effectTime = this.currentTime;
        if (effectTime != null && effectTime.getStartTime() != 0 && this.currentTime.getEndTime() != 0 && this.currentTime.getEndTime() > this.currentTime.getStartTime()) {
            return true;
        }
        return false;
    }

    public final boolean hasCountdown() {
        String str;
        CapsuleContent capsuleContent;
        if (this.activityType == ActivityType.TIME_LIMITED.getType() || (str = this.activityName) == null || str.length() == 0 || (capsuleContent = this.capsuleContent) == null || capsuleContent.getCountdown() == null || !StringExtKt.isNotNullOrEmpty(this.capsuleContent.getCountdown().getTextColor())) {
            return false;
        }
        return true;
    }

    public final boolean isValidForTimeSort() {
        String str;
        LottieStruct lottieStruct;
        if (this.effectTime == null || !(!r0.isEmpty()) || (str = this.multiSchema) == null || str.length() <= 0 || (lottieStruct = this.lottieStruct) == null || !lottieStruct.isValid()) {
            return false;
        }
        return true;
    }

    public ResourceMaterial() {
        this(null, null, 0, "", new ArrayList(), 0, null, null, null, null, Boolean.FALSE, null, null, 0, null, false, false, 0L, 0L);
    }

    public final ResourceMaterial someDeepCopy() {
        long startTime;
        CapsuleContent capsuleContentCopy;
        DefaultContent defaultContentDeepCopy;
        EffectTime effectTime = this.currentTime;
        long endTime = 0;
        if (effectTime != null) {
            startTime = effectTime.getStartTime();
        } else {
            startTime = 0;
        }
        EffectTime effectTime2 = this.currentTime;
        if (effectTime2 != null) {
            endTime = effectTime2.getEndTime();
        }
        EffectTime effectTime3 = new EffectTime(startTime, endTime);
        CapsuleContent capsuleContent = this.capsuleContent;
        SideBarCaption sideBarCaptionCopy = null;
        if (capsuleContent != null) {
            DefaultContent defaultContent = capsuleContent.getDefaultContent();
            if (defaultContent != null) {
                defaultContentDeepCopy = defaultContent.deepCopy();
            } else {
                defaultContentDeepCopy = null;
            }
            capsuleContentCopy = capsuleContent.copy(defaultContentDeepCopy, capsuleContent.progressBar, capsuleContent.countdown);
        } else {
            capsuleContentCopy = null;
        }
        SideBarCaption sideBarCaption = this.sideBarCaption;
        if (sideBarCaption != null) {
            sideBarCaptionCopy = sideBarCaption.copy(sideBarCaption.lightIcon, sideBarCaption.darkIcon, sideBarCaption.text, sideBarCaption.businessId, sideBarCaption.componentId, sideBarCaption.schema);
        }
        return copy(this.lottieStruct, this.id, this.activityType, this.activityName, this.effectTime, this.pendantType, this.multiSchema, this.capsuleChangeLottie, capsuleContentCopy, this.timingTask, this.bySettings, sideBarCaptionCopy, this.cycleId, this.versionId, effectTime3, this.visible, this.hasTimeCounted, this.countdownTime, this.realStartTime);
    }

    public String toString() {
        long startTime;
        String str;
        EffectTime effectTime;
        DefaultContent defaultContent;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("挂件素材currentTime=");
        EffectTime effectTime2 = this.currentTime;
        long endTime = 0;
        if (effectTime2 != null) {
            startTime = effectTime2.getStartTime();
        } else {
            startTime = 0;
        }
        sb.append(ResourceMaterialKt.getFormatTime(startTime));
        sb.append('~');
        EffectTime effectTime3 = this.currentTime;
        if (effectTime3 != null) {
            endTime = effectTime3.getEndTime();
        }
        sb.append(ResourceMaterialKt.getFormatTime(endTime));
        sb.append(',');
        if (this.activityType == 1) {
            str = "限时玩法";
        } else {
            str = "非限时玩法";
        }
        sb.append(str);
        sb.append(",activityName=");
        sb.append(this.activityName);
        sb.append(",cycleId=");
        sb.append(this.cycleId);
        sb.append(", next=");
        ResourceMaterial resourceMaterial = this.nearbyNext;
        String text = null;
        if (resourceMaterial != null) {
            effectTime = resourceMaterial.currentTime;
        } else {
            effectTime = null;
        }
        sb.append(effectTime);
        sb.append(",胶囊区文案=");
        CapsuleContent capsuleContent = this.capsuleContent;
        if (capsuleContent != null && (defaultContent = capsuleContent.getDefaultContent()) != null) {
            text = defaultContent.getText();
        }
        sb.append(text);
        sb.append(", versionId=");
        sb.append(this.versionId);
        sb.append(", visible=");
        sb.append(this.visible);
        return StringBuilderCache.release(sb);
    }

    public final void setCountdownTime(long j) {
        this.countdownTime = j;
    }

    public final void setCycleId(String str) {
        this.cycleId = str;
    }

    public final void setHasTimeCounted(boolean z) {
        this.hasTimeCounted = z;
    }

    public final void setNearbyNext(ResourceMaterial resourceMaterial) {
        this.nearbyNext = resourceMaterial;
    }

    public final void setRealStartTime(long j) {
        this.realStartTime = j;
    }

    public final void setVersionId(int i) {
        this.versionId = i;
    }

    public final boolean isSame(ResourceMaterial resourceMaterial) {
        String str;
        EffectTime effectTime;
        CapsuleContent capsuleContent;
        SideBarCaption sideBarCaption;
        String str2;
        String str3 = this.id;
        String str4 = null;
        if (resourceMaterial != null) {
            str = resourceMaterial.id;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str3, str)) {
            return false;
        }
        EffectTime effectTime2 = this.currentTime;
        if (resourceMaterial != null) {
            effectTime = resourceMaterial.currentTime;
        } else {
            effectTime = null;
        }
        if (!Intrinsics.areEqual(effectTime2, effectTime)) {
            return false;
        }
        CapsuleContent capsuleContent2 = this.capsuleContent;
        if (resourceMaterial != null) {
            capsuleContent = resourceMaterial.capsuleContent;
        } else {
            capsuleContent = null;
        }
        if (!Intrinsics.areEqual(capsuleContent2, capsuleContent)) {
            return false;
        }
        SideBarCaption sideBarCaption2 = this.sideBarCaption;
        if (resourceMaterial != null) {
            sideBarCaption = resourceMaterial.sideBarCaption;
        } else {
            sideBarCaption = null;
        }
        if (!Intrinsics.areEqual(sideBarCaption2, sideBarCaption)) {
            return false;
        }
        String str5 = this.activityName;
        if (resourceMaterial != null) {
            str2 = resourceMaterial.activityName;
        } else {
            str2 = null;
        }
        if (!Intrinsics.areEqual(str5, str2)) {
            return false;
        }
        String str6 = this.cycleId;
        if (resourceMaterial != null) {
            str4 = resourceMaterial.cycleId;
        }
        if (!Intrinsics.areEqual(str6, str4) || resourceMaterial == null || this.versionId != resourceMaterial.versionId) {
            return false;
        }
        return true;
    }

    public ResourceMaterial(LottieStruct lottieStruct, String str, int i, String str2, List<EffectTime> list, int i2, String str3, LottieStruct lottieStruct2, CapsuleContent capsuleContent, TimingTask timingTask, Boolean bool, SideBarCaption sideBarCaption, String str4, int i3, EffectTime effectTime, boolean z, boolean z2, long j, long j2) {
        this.lottieStruct = lottieStruct;
        this.id = str;
        this.activityType = i;
        this.activityName = str2;
        this.effectTime = list;
        this.pendantType = i2;
        this.multiSchema = str3;
        this.capsuleChangeLottie = lottieStruct2;
        this.capsuleContent = capsuleContent;
        this.timingTask = timingTask;
        this.bySettings = bool;
        this.sideBarCaption = sideBarCaption;
        this.cycleId = str4;
        this.versionId = i3;
        this.currentTime = effectTime;
        this.visible = z;
        this.hasTimeCounted = z2;
        this.countdownTime = j;
        this.realStartTime = j2;
    }
}
