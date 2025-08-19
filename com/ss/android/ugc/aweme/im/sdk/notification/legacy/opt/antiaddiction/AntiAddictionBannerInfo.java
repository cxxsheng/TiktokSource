package com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.antiaddiction;

import X.C2246451CpU;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RemindEvent;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class AntiAddictionBannerInfo extends BannerInfo {
    public final boolean enableManageTime;
    public final String enterFrom;
    public final C2246451CpU push;
    public final RemindEvent toastEvent;
    public final String toastType;

    public final boolean getEnableManageTime() {
        return this.enableManageTime;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final C2246451CpU getPush() {
        return this.push;
    }

    public final RemindEvent getToastEvent() {
        return this.toastEvent;
    }

    public final String getToastType() {
        return this.toastType;
    }

    public AntiAddictionBannerInfo(C2246451CpU push, String enterFrom, boolean z, String toastType, RemindEvent remindEvent) {
        Intrinsics.checkNotNullParameter(push, "push");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(toastType, "toastType");
        this.push = push;
        this.enterFrom = enterFrom;
        this.enableManageTime = z;
        this.toastType = toastType;
        this.toastEvent = remindEvent;
    }
}
