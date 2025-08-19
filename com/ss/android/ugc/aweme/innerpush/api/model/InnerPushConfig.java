package com.ss.android.ugc.aweme.innerpush.api.model;

import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushPriority;
import com.ss.android.ugc.aweme.innerpush.api.request.KickInnerPushPolicy;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class InnerPushConfig {
    public final BannerInfo bannerInfo;
    public final BaseBannerView bannerView;
    public final String businessType;
    public boolean canSlideUp;
    public int duration;
    public boolean isAdaptOldPush;
    public Function0<QueryResult> isEnableToDisplay;
    public boolean isEvadeGlobalDialog;
    public boolean isForceUseDialogWindow;
    public boolean isIgnoreCheckNotLogin;
    public KickInnerPushPolicy kickPolicy;
    public int maxOverTime;
    public int maxRetryCount;
    public InnerPushPriority priority;
    public int tryDisplayCount;

    private Object[] getObjects() {
        return new Object[]{this.bannerInfo, this.bannerView, this.businessType, this.priority, Integer.valueOf(this.duration), Boolean.valueOf(this.canSlideUp), this.kickPolicy, Boolean.valueOf(this.isIgnoreCheckNotLogin), Boolean.valueOf(this.isEvadeGlobalDialog), Boolean.valueOf(this.isAdaptOldPush), Integer.valueOf(this.maxOverTime), Integer.valueOf(this.maxRetryCount), Integer.valueOf(this.tryDisplayCount), this.isEnableToDisplay};
    }

    public final InnerPushConfig copy(BannerInfo bannerInfo, BaseBannerView bannerView, String businessType, InnerPushPriority priority, int i, boolean z, KickInnerPushPolicy kickPolicy, boolean z2, boolean z3, boolean z4, int i2, int i3, int i4, Function0<QueryResult> isEnableToDisplay) {
        Intrinsics.checkNotNullParameter(bannerInfo, "bannerInfo");
        Intrinsics.checkNotNullParameter(bannerView, "bannerView");
        Intrinsics.checkNotNullParameter(businessType, "businessType");
        Intrinsics.checkNotNullParameter(priority, "priority");
        Intrinsics.checkNotNullParameter(kickPolicy, "kickPolicy");
        Intrinsics.checkNotNullParameter(isEnableToDisplay, "isEnableToDisplay");
        return new InnerPushConfig(bannerInfo, bannerView, businessType, priority, i, z, kickPolicy, z2, z3, z4, i2, i3, i4, isEnableToDisplay);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof InnerPushConfig) {
            return CheckNpe.checkEqual(((InnerPushConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("InnerPushConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final BannerInfo getBannerInfo() {
        return this.bannerInfo;
    }

    public final BaseBannerView getBannerView() {
        return this.bannerView;
    }

    public final String getBusinessType() {
        return this.businessType;
    }

    public final boolean getCanSlideUp() {
        return this.canSlideUp;
    }

    public final int getDuration() {
        return this.duration;
    }

    public final KickInnerPushPolicy getKickPolicy() {
        return this.kickPolicy;
    }

    public final int getMaxOverTime() {
        return this.maxOverTime;
    }

    public final int getMaxRetryCount() {
        return this.maxRetryCount;
    }

    public final InnerPushPriority getPriority() {
        return this.priority;
    }

    public final int getTryDisplayCount() {
        return this.tryDisplayCount;
    }

    public final boolean isAdaptOldPush() {
        return this.isAdaptOldPush;
    }

    public final Function0<QueryResult> isEnableToDisplay() {
        return this.isEnableToDisplay;
    }

    public final boolean isEvadeGlobalDialog() {
        return this.isEvadeGlobalDialog;
    }

    public final boolean isForceUseDialogWindow() {
        return this.isForceUseDialogWindow;
    }

    public final boolean isIgnoreCheckNotLogin() {
        return this.isIgnoreCheckNotLogin;
    }

    public final void setAdaptOldPush(boolean z) {
        this.isAdaptOldPush = z;
    }

    public final void setCanSlideUp(boolean z) {
        this.canSlideUp = z;
    }

    public final void setDuration(int i) {
        this.duration = i;
    }

    public final void setEvadeGlobalDialog(boolean z) {
        this.isEvadeGlobalDialog = z;
    }

    public final void setForceUseDialogWindow(boolean z) {
        this.isForceUseDialogWindow = z;
    }

    public final void setIgnoreCheckNotLogin(boolean z) {
        this.isIgnoreCheckNotLogin = z;
    }

    public final void setMaxOverTime(int i) {
        this.maxOverTime = i;
    }

    public final void setMaxRetryCount(int i) {
        this.maxRetryCount = i;
    }

    public final void setTryDisplayCount(int i) {
        this.tryDisplayCount = i;
    }

    public final void setEnableToDisplay(Function0<QueryResult> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.isEnableToDisplay = function0;
    }

    public final void setKickPolicy(KickInnerPushPolicy kickInnerPushPolicy) {
        Intrinsics.checkNotNullParameter(kickInnerPushPolicy, "<set-?>");
        this.kickPolicy = kickInnerPushPolicy;
    }

    public final void setPriority(InnerPushPriority innerPushPriority) {
        Intrinsics.checkNotNullParameter(innerPushPriority, "<set-?>");
        this.priority = innerPushPriority;
    }

    public InnerPushConfig(BannerInfo bannerInfo, BaseBannerView bannerView, String businessType, InnerPushPriority priority, int i, boolean z, KickInnerPushPolicy kickPolicy, boolean z2, boolean z3, boolean z4, int i2, int i3, int i4, Function0<QueryResult> isEnableToDisplay) {
        Intrinsics.checkNotNullParameter(bannerInfo, "bannerInfo");
        Intrinsics.checkNotNullParameter(bannerView, "bannerView");
        Intrinsics.checkNotNullParameter(businessType, "businessType");
        Intrinsics.checkNotNullParameter(priority, "priority");
        Intrinsics.checkNotNullParameter(kickPolicy, "kickPolicy");
        Intrinsics.checkNotNullParameter(isEnableToDisplay, "isEnableToDisplay");
        this.bannerInfo = bannerInfo;
        this.bannerView = bannerView;
        this.businessType = businessType;
        this.priority = priority;
        this.duration = i;
        this.canSlideUp = z;
        this.kickPolicy = kickPolicy;
        this.isIgnoreCheckNotLogin = z2;
        this.isEvadeGlobalDialog = z3;
        this.isAdaptOldPush = z4;
        this.maxOverTime = i2;
        this.maxRetryCount = i3;
        this.tryDisplayCount = i4;
        this.isEnableToDisplay = isEnableToDisplay;
    }
}
