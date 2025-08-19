package com.ss.android.ugc.aweme.sticker.model;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class PropInfoData implements Serializable {
    public long addHandlerStartTime;
    public String applyWhileSliding;
    public String clickMethod;
    public String composerApplyDuration;
    public Integer continuousApplyCount;
    public int curPosition;
    public long downloadFailedEndTime;
    public long downloadHitCacheEndTime;
    public long downloadStartTime;
    public long downloadSuccessEndTime;
    public Long firstScrollDuration;
    public long hitIconEndTime;
    public long hitIconStartTime;
    public Boolean iconShowMob;
    public long interceptorEndTime;
    public boolean isDirectNextApply;
    public String lastClickEffectId;
    public Long lastClickEffectTime;
    public Long panelInfoInvokeTime;
    public Long panelInfoInvokeTime1;
    public int prePosition;
    public Long receivePanelInfoTime;
    public Long receivePanelInfoTime1;
    public Long receivePanelInfoTime2;
    public Long receivePanelInfoTime3;
    public long rvScrollEndTime;
    public String setStickerApplyDuration;
    public Long setStickerTime;
    public long switchEffectStartTime;
    public long useEffectStartTime;

    public final PropInfoData copy(Boolean bool, Long l, Long l2, Long l3, Long l4, Long l5, Long l6, Long l7, String str, boolean z, Long l8, String str2, String str3, Long l9, Integer num, String str4, String str5, long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, int i, int i2) {
        return new PropInfoData(bool, l, l2, l3, l4, l5, l6, l7, str, z, l8, str2, str3, l9, num, str4, str5, j, j2, j3, j4, j5, j6, j7, j8, j9, j10, j11, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PropInfoData)) {
            return false;
        }
        PropInfoData propInfoData = (PropInfoData) obj;
        return Intrinsics.areEqual(this.iconShowMob, propInfoData.iconShowMob) && Intrinsics.areEqual(this.panelInfoInvokeTime, propInfoData.panelInfoInvokeTime) && Intrinsics.areEqual(this.panelInfoInvokeTime1, propInfoData.panelInfoInvokeTime1) && Intrinsics.areEqual(this.receivePanelInfoTime1, propInfoData.receivePanelInfoTime1) && Intrinsics.areEqual(this.receivePanelInfoTime2, propInfoData.receivePanelInfoTime2) && Intrinsics.areEqual(this.receivePanelInfoTime, propInfoData.receivePanelInfoTime) && Intrinsics.areEqual(this.receivePanelInfoTime3, propInfoData.receivePanelInfoTime3) && Intrinsics.areEqual(this.setStickerTime, propInfoData.setStickerTime) && Intrinsics.areEqual(this.lastClickEffectId, propInfoData.lastClickEffectId) && this.isDirectNextApply == propInfoData.isDirectNextApply && Intrinsics.areEqual(this.lastClickEffectTime, propInfoData.lastClickEffectTime) && Intrinsics.areEqual(this.clickMethod, propInfoData.clickMethod) && Intrinsics.areEqual(this.applyWhileSliding, propInfoData.applyWhileSliding) && Intrinsics.areEqual(this.firstScrollDuration, propInfoData.firstScrollDuration) && Intrinsics.areEqual(this.continuousApplyCount, propInfoData.continuousApplyCount) && Intrinsics.areEqual(this.composerApplyDuration, propInfoData.composerApplyDuration) && Intrinsics.areEqual(this.setStickerApplyDuration, propInfoData.setStickerApplyDuration) && this.rvScrollEndTime == propInfoData.rvScrollEndTime && this.interceptorEndTime == propInfoData.interceptorEndTime && this.downloadStartTime == propInfoData.downloadStartTime && this.hitIconStartTime == propInfoData.hitIconStartTime && this.hitIconEndTime == propInfoData.hitIconEndTime && this.downloadHitCacheEndTime == propInfoData.downloadHitCacheEndTime && this.downloadSuccessEndTime == propInfoData.downloadSuccessEndTime && this.downloadFailedEndTime == propInfoData.downloadFailedEndTime && this.useEffectStartTime == propInfoData.useEffectStartTime && this.addHandlerStartTime == propInfoData.addHandlerStartTime && this.switchEffectStartTime == propInfoData.switchEffectStartTime && this.prePosition == propInfoData.prePosition && this.curPosition == propInfoData.curPosition;
    }

    public int hashCode() {
        Boolean bool = this.iconShowMob;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Long l = this.panelInfoInvokeTime;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.panelInfoInvokeTime1;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.receivePanelInfoTime1;
        int iHashCode4 = (iHashCode3 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.receivePanelInfoTime2;
        int iHashCode5 = (iHashCode4 + (l4 == null ? 0 : l4.hashCode())) * 31;
        Long l5 = this.receivePanelInfoTime;
        int iHashCode6 = (iHashCode5 + (l5 == null ? 0 : l5.hashCode())) * 31;
        Long l6 = this.receivePanelInfoTime3;
        int iHashCode7 = (iHashCode6 + (l6 == null ? 0 : l6.hashCode())) * 31;
        Long l7 = this.setStickerTime;
        int iHashCode8 = (iHashCode7 + (l7 == null ? 0 : l7.hashCode())) * 31;
        String str = this.lastClickEffectId;
        int iHashCode9 = (((iHashCode8 + (str == null ? 0 : str.hashCode())) * 31) + (this.isDirectNextApply ? 1231 : 1237)) * 31;
        Long l8 = this.lastClickEffectTime;
        int iHashCode10 = (iHashCode9 + (l8 == null ? 0 : l8.hashCode())) * 31;
        String str2 = this.clickMethod;
        int iHashCode11 = (iHashCode10 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.applyWhileSliding;
        int iHashCode12 = (iHashCode11 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l9 = this.firstScrollDuration;
        int iHashCode13 = (iHashCode12 + (l9 == null ? 0 : l9.hashCode())) * 31;
        Integer num = this.continuousApplyCount;
        int iHashCode14 = (iHashCode13 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.composerApplyDuration;
        int iHashCode15 = (iHashCode14 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.setStickerApplyDuration;
        int iHashCode16 = (iHashCode15 + (str5 != null ? str5.hashCode() : 0)) * 31;
        long j = this.rvScrollEndTime;
        int i = (iHashCode16 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.interceptorEndTime;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.downloadStartTime;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.hitIconStartTime;
        int i4 = (i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.hitIconEndTime;
        int i5 = (i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        long j6 = this.downloadHitCacheEndTime;
        int i6 = (i5 + ((int) (j6 ^ (j6 >>> 32)))) * 31;
        long j7 = this.downloadSuccessEndTime;
        int i7 = (i6 + ((int) (j7 ^ (j7 >>> 32)))) * 31;
        long j8 = this.downloadFailedEndTime;
        int i8 = (i7 + ((int) (j8 ^ (j8 >>> 32)))) * 31;
        long j9 = this.useEffectStartTime;
        int i9 = (i8 + ((int) (j9 ^ (j9 >>> 32)))) * 31;
        long j10 = this.addHandlerStartTime;
        int i10 = (i9 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
        long j11 = this.switchEffectStartTime;
        return ((((i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31) + this.prePosition) * 31) + this.curPosition;
    }

    public String toString() {
        return "PropInfoData(iconShowMob=" + this.iconShowMob + ", panelInfoInvokeTime=" + this.panelInfoInvokeTime + ", panelInfoInvokeTime1=" + this.panelInfoInvokeTime1 + ", receivePanelInfoTime1=" + this.receivePanelInfoTime1 + ", receivePanelInfoTime2=" + this.receivePanelInfoTime2 + ", receivePanelInfoTime=" + this.receivePanelInfoTime + ", receivePanelInfoTime3=" + this.receivePanelInfoTime3 + ", setStickerTime=" + this.setStickerTime + ", lastClickEffectId=" + this.lastClickEffectId + ", isDirectNextApply=" + this.isDirectNextApply + ", lastClickEffectTime=" + this.lastClickEffectTime + ", clickMethod=" + this.clickMethod + ", applyWhileSliding=" + this.applyWhileSliding + ", firstScrollDuration=" + this.firstScrollDuration + ", continuousApplyCount=" + this.continuousApplyCount + ", composerApplyDuration=" + this.composerApplyDuration + ", setStickerApplyDuration=" + this.setStickerApplyDuration + ", rvScrollEndTime=" + this.rvScrollEndTime + ", interceptorEndTime=" + this.interceptorEndTime + ", downloadStartTime=" + this.downloadStartTime + ", hitIconStartTime=" + this.hitIconStartTime + ", hitIconEndTime=" + this.hitIconEndTime + ", downloadHitCacheEndTime=" + this.downloadHitCacheEndTime + ", downloadSuccessEndTime=" + this.downloadSuccessEndTime + ", downloadFailedEndTime=" + this.downloadFailedEndTime + ", useEffectStartTime=" + this.useEffectStartTime + ", addHandlerStartTime=" + this.addHandlerStartTime + ", switchEffectStartTime=" + this.switchEffectStartTime + ", prePosition=" + this.prePosition + ", curPosition=" + this.curPosition + ')';
    }

    public final long getAddHandlerStartTime() {
        return this.addHandlerStartTime;
    }

    public final String getApplyWhileSliding() {
        return this.applyWhileSliding;
    }

    public final String getClickMethod() {
        return this.clickMethod;
    }

    public final String getComposerApplyDuration() {
        return this.composerApplyDuration;
    }

    public final Integer getContinuousApplyCount() {
        return this.continuousApplyCount;
    }

    public final int getCurPosition() {
        return this.curPosition;
    }

    public final long getDownloadFailedEndTime() {
        return this.downloadFailedEndTime;
    }

    public final long getDownloadHitCacheEndTime() {
        return this.downloadHitCacheEndTime;
    }

    public final long getDownloadStartTime() {
        return this.downloadStartTime;
    }

    public final long getDownloadSuccessEndTime() {
        return this.downloadSuccessEndTime;
    }

    public final Long getFirstScrollDuration() {
        return this.firstScrollDuration;
    }

    public final long getHitIconEndTime() {
        return this.hitIconEndTime;
    }

    public final long getHitIconStartTime() {
        return this.hitIconStartTime;
    }

    public final Boolean getIconShowMob() {
        return this.iconShowMob;
    }

    public final long getInterceptorEndTime() {
        return this.interceptorEndTime;
    }

    public final String getLastClickEffectId() {
        return this.lastClickEffectId;
    }

    public final Long getLastClickEffectTime() {
        return this.lastClickEffectTime;
    }

    public final Long getPanelInfoInvokeTime() {
        return this.panelInfoInvokeTime;
    }

    public final Long getPanelInfoInvokeTime1() {
        return this.panelInfoInvokeTime1;
    }

    public final int getPrePosition() {
        return this.prePosition;
    }

    public final Long getReceivePanelInfoTime() {
        return this.receivePanelInfoTime;
    }

    public final Long getReceivePanelInfoTime1() {
        return this.receivePanelInfoTime1;
    }

    public final Long getReceivePanelInfoTime2() {
        return this.receivePanelInfoTime2;
    }

    public final Long getReceivePanelInfoTime3() {
        return this.receivePanelInfoTime3;
    }

    public final long getRvScrollEndTime() {
        return this.rvScrollEndTime;
    }

    public final String getSetStickerApplyDuration() {
        return this.setStickerApplyDuration;
    }

    public final Long getSetStickerTime() {
        return this.setStickerTime;
    }

    public final long getSwitchEffectStartTime() {
        return this.switchEffectStartTime;
    }

    public final long getUseEffectStartTime() {
        return this.useEffectStartTime;
    }

    public final boolean isDirectNextApply() {
        return this.isDirectNextApply;
    }

    public PropInfoData() {
        this(Boolean.FALSE, null, null, null, null, null, null, null, null, false, null, null, null, -1L, 0, null, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -1, -1);
    }

    public final void resetApplyEffect() {
        this.composerApplyDuration = null;
        this.setStickerApplyDuration = null;
        this.lastClickEffectId = null;
        this.lastClickEffectTime = null;
        this.clickMethod = null;
        this.applyWhileSliding = null;
        this.rvScrollEndTime = 0L;
        this.interceptorEndTime = 0L;
        this.downloadStartTime = 0L;
        this.hitIconStartTime = 0L;
        this.hitIconEndTime = 0L;
        this.downloadHitCacheEndTime = 0L;
        this.downloadSuccessEndTime = 0L;
        this.downloadFailedEndTime = 0L;
        this.useEffectStartTime = 0L;
        this.addHandlerStartTime = 0L;
        this.switchEffectStartTime = 0L;
        this.isDirectNextApply = false;
    }

    public final void setAddHandlerStartTime(long j) {
        this.addHandlerStartTime = j;
    }

    public final void setApplyWhileSliding(String str) {
        this.applyWhileSliding = str;
    }

    public final void setClickMethod(String str) {
        this.clickMethod = str;
    }

    public final void setComposerApplyDuration(String str) {
        this.composerApplyDuration = str;
    }

    public final void setContinuousApplyCount(Integer num) {
        this.continuousApplyCount = num;
    }

    public final void setCurPosition(int i) {
        this.curPosition = i;
    }

    public final void setDirectNextApply(boolean z) {
        this.isDirectNextApply = z;
    }

    public final void setDownloadFailedEndTime(long j) {
        this.downloadFailedEndTime = j;
    }

    public final void setDownloadHitCacheEndTime(long j) {
        this.downloadHitCacheEndTime = j;
    }

    public final void setDownloadStartTime(long j) {
        this.downloadStartTime = j;
    }

    public final void setDownloadSuccessEndTime(long j) {
        this.downloadSuccessEndTime = j;
    }

    public final void setFirstScrollDuration(Long l) {
        this.firstScrollDuration = l;
    }

    public final void setHitIconEndTime(long j) {
        this.hitIconEndTime = j;
    }

    public final void setHitIconStartTime(long j) {
        this.hitIconStartTime = j;
    }

    public final void setIconShowMob(Boolean bool) {
        this.iconShowMob = bool;
    }

    public final void setInterceptorEndTime(long j) {
        this.interceptorEndTime = j;
    }

    public final void setLastClickEffectId(String str) {
        this.lastClickEffectId = str;
    }

    public final void setLastClickEffectTime(Long l) {
        this.lastClickEffectTime = l;
    }

    public final void setPanelInfoInvokeTime(Long l) {
        this.panelInfoInvokeTime = l;
    }

    public final void setPanelInfoInvokeTime1(Long l) {
        this.panelInfoInvokeTime1 = l;
    }

    public final void setPrePosition(int i) {
        this.prePosition = i;
    }

    public final void setReceivePanelInfoTime(Long l) {
        this.receivePanelInfoTime = l;
    }

    public final void setReceivePanelInfoTime1(Long l) {
        this.receivePanelInfoTime1 = l;
    }

    public final void setReceivePanelInfoTime2(Long l) {
        this.receivePanelInfoTime2 = l;
    }

    public final void setReceivePanelInfoTime3(Long l) {
        this.receivePanelInfoTime3 = l;
    }

    public final void setRvScrollEndTime(long j) {
        this.rvScrollEndTime = j;
    }

    public final void setSetStickerApplyDuration(String str) {
        this.setStickerApplyDuration = str;
    }

    public final void setSetStickerTime(Long l) {
        this.setStickerTime = l;
    }

    public final void setSwitchEffectStartTime(long j) {
        this.switchEffectStartTime = j;
    }

    public final void setUseEffectStartTime(long j) {
        this.useEffectStartTime = j;
    }

    public PropInfoData(Boolean bool, Long l, Long l2, Long l3, Long l4, Long l5, Long l6, Long l7, String str, boolean z, Long l8, String str2, String str3, Long l9, Integer num, String str4, String str5, long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, int i, int i2) {
        this.iconShowMob = bool;
        this.panelInfoInvokeTime = l;
        this.panelInfoInvokeTime1 = l2;
        this.receivePanelInfoTime1 = l3;
        this.receivePanelInfoTime2 = l4;
        this.receivePanelInfoTime = l5;
        this.receivePanelInfoTime3 = l6;
        this.setStickerTime = l7;
        this.lastClickEffectId = str;
        this.isDirectNextApply = z;
        this.lastClickEffectTime = l8;
        this.clickMethod = str2;
        this.applyWhileSliding = str3;
        this.firstScrollDuration = l9;
        this.continuousApplyCount = num;
        this.composerApplyDuration = str4;
        this.setStickerApplyDuration = str5;
        this.rvScrollEndTime = j;
        this.interceptorEndTime = j2;
        this.downloadStartTime = j3;
        this.hitIconStartTime = j4;
        this.hitIconEndTime = j5;
        this.downloadHitCacheEndTime = j6;
        this.downloadSuccessEndTime = j7;
        this.downloadFailedEndTime = j8;
        this.useEffectStartTime = j9;
        this.addHandlerStartTime = j10;
        this.switchEffectStartTime = j11;
        this.prePosition = i;
        this.curPosition = i2;
    }
}
