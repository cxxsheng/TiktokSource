package com.bytedance.qss.common.blackinfodata;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class BlackInfoData {
    public int feedViewHeight;
    public int feedViewVisibility;
    public int feedViewWidth;
    public int feedViewX;
    public int feedViewY;
    public boolean isGetSomeErrorInfo;
    public boolean isNetworkAvailable;
    public boolean isPlayerInfoProviderPlaying;
    public boolean isPlayerInfoProviderPrepared;
    public boolean isVideoInfoNotNull;
    public String playerType;
    public int screenHeight;
    public int screenWidth;
    public String someErrorInfo;
    public String traceId;
    public int videoInfoHWDecErrReason;
    public int videoInfoHeight;
    public int videoInfoWidth;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.isNetworkAvailable), Integer.valueOf(this.feedViewWidth), Integer.valueOf(this.feedViewHeight), Integer.valueOf(this.feedViewX), Integer.valueOf(this.feedViewY), Integer.valueOf(this.feedViewVisibility), Integer.valueOf(this.screenWidth), Integer.valueOf(this.screenHeight), Boolean.valueOf(this.isPlayerInfoProviderPrepared), Boolean.valueOf(this.isPlayerInfoProviderPlaying), Boolean.valueOf(this.isVideoInfoNotNull), Integer.valueOf(this.videoInfoWidth), Integer.valueOf(this.videoInfoHeight), Integer.valueOf(this.videoInfoHWDecErrReason), this.playerType, this.traceId, Boolean.valueOf(this.isGetSomeErrorInfo), this.someErrorInfo};
    }

    public final BlackInfoData copy(boolean z, int i, int i2, int i3, int i4, int i5, int i6, int i7, boolean z2, boolean z3, boolean z4, int i8, int i9, int i10, String str, String str2, boolean z5, String str3) {
        return new BlackInfoData(z, i, i2, i3, i4, i5, i6, i7, z2, z3, z4, i8, i9, i10, str, str2, z5, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BlackInfoData) {
            return CheckNpe.checkEqual(((BlackInfoData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("BlackInfoData:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final int getFeedViewHeight() {
        return this.feedViewHeight;
    }

    public final int getFeedViewVisibility() {
        return this.feedViewVisibility;
    }

    public final int getFeedViewWidth() {
        return this.feedViewWidth;
    }

    public final int getFeedViewX() {
        return this.feedViewX;
    }

    public final int getFeedViewY() {
        return this.feedViewY;
    }

    public final String getPlayerType() {
        return this.playerType;
    }

    public final int getScreenHeight() {
        return this.screenHeight;
    }

    public final int getScreenWidth() {
        return this.screenWidth;
    }

    public final String getSomeErrorInfo() {
        return this.someErrorInfo;
    }

    public final String getTraceId() {
        return this.traceId;
    }

    public final int getVideoInfoHWDecErrReason() {
        return this.videoInfoHWDecErrReason;
    }

    public final int getVideoInfoHeight() {
        return this.videoInfoHeight;
    }

    public final int getVideoInfoWidth() {
        return this.videoInfoWidth;
    }

    public final boolean isGetSomeErrorInfo() {
        return this.isGetSomeErrorInfo;
    }

    public final boolean isNetworkAvailable() {
        return this.isNetworkAvailable;
    }

    public final boolean isPlayerInfoProviderPlaying() {
        return this.isPlayerInfoProviderPlaying;
    }

    public final boolean isPlayerInfoProviderPrepared() {
        return this.isPlayerInfoProviderPrepared;
    }

    public final boolean isVideoInfoNotNull() {
        return this.isVideoInfoNotNull;
    }

    public final String toJson() {
        String res = GsonProtectorUtils.toJson(new Gson(), this);
        Intrinsics.checkExpressionValueIsNotNull(res, "res");
        return res;
    }

    public BlackInfoData() {
        this(true, -1, -1, -1, -1, -1, -1, -1, true, true, true, -1, -1, -1, "", "", false, "");
    }

    public final void setFeedViewHeight(int i) {
        this.feedViewHeight = i;
    }

    public final void setFeedViewVisibility(int i) {
        this.feedViewVisibility = i;
    }

    public final void setFeedViewWidth(int i) {
        this.feedViewWidth = i;
    }

    public final void setFeedViewX(int i) {
        this.feedViewX = i;
    }

    public final void setFeedViewY(int i) {
        this.feedViewY = i;
    }

    public final void setGetSomeErrorInfo(boolean z) {
        this.isGetSomeErrorInfo = z;
    }

    public final void setNetworkAvailable(boolean z) {
        this.isNetworkAvailable = z;
    }

    public final void setPlayerInfoProviderPlaying(boolean z) {
        this.isPlayerInfoProviderPlaying = z;
    }

    public final void setPlayerInfoProviderPrepared(boolean z) {
        this.isPlayerInfoProviderPrepared = z;
    }

    public final void setPlayerType(String str) {
        this.playerType = str;
    }

    public final void setScreenHeight(int i) {
        this.screenHeight = i;
    }

    public final void setScreenWidth(int i) {
        this.screenWidth = i;
    }

    public final void setSomeErrorInfo(String str) {
        this.someErrorInfo = str;
    }

    public final void setTraceId(String str) {
        this.traceId = str;
    }

    public final void setVideoInfoHWDecErrReason(int i) {
        this.videoInfoHWDecErrReason = i;
    }

    public final void setVideoInfoHeight(int i) {
        this.videoInfoHeight = i;
    }

    public final void setVideoInfoNotNull(boolean z) {
        this.isVideoInfoNotNull = z;
    }

    public final void setVideoInfoWidth(int i) {
        this.videoInfoWidth = i;
    }

    public BlackInfoData(boolean z, int i, int i2, int i3, int i4, int i5, int i6, int i7, boolean z2, boolean z3, boolean z4, int i8, int i9, int i10, String str, String str2, boolean z5, String str3) {
        this.isNetworkAvailable = z;
        this.feedViewWidth = i;
        this.feedViewHeight = i2;
        this.feedViewX = i3;
        this.feedViewY = i4;
        this.feedViewVisibility = i5;
        this.screenWidth = i6;
        this.screenHeight = i7;
        this.isPlayerInfoProviderPrepared = z2;
        this.isPlayerInfoProviderPlaying = z3;
        this.isVideoInfoNotNull = z4;
        this.videoInfoWidth = i8;
        this.videoInfoHeight = i9;
        this.videoInfoHWDecErrReason = i10;
        this.playerType = str;
        this.traceId = str2;
        this.isGetSomeErrorInfo = z5;
        this.someErrorInfo = str3;
    }
}
