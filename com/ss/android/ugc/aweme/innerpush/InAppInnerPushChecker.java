package com.ss.android.ugc.aweme.innerpush;

import X.C440180H7t;
import android.app.Activity;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.NotificationManager;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.innerpush.api.model.CheckResult;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushIgnoreCheckSituations;
import com.ss.android.ugc.aweme.innerpush.tools.PageUtil;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class InAppInnerPushChecker {
    public static final InAppInnerPushChecker INSTANCE = new InAppInnerPushChecker();

    public final CheckResult shouldAddToAssembleList() {
        if (!C440180H7t.LIZJ()) {
            return new CheckResult(false, "main_process");
        }
        ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
        CheckResult checkResultCanShowInnerNotification = PageUtil.INSTANCE.canShowInnerNotification();
        if (!checkResultCanShowInnerNotification.getPass()) {
            return checkResultCanShowInnerNotification;
        }
        return new CheckResult(true, "");
    }

    public final CheckResult checkShowAssembleNotification() {
        if (!C440180H7t.LIZJ()) {
            return new CheckResult(false, "main_process");
        }
        PageUtil pageUtil = PageUtil.INSTANCE;
        Activity currentActivity = pageUtil.getCurrentActivity();
        if (currentActivity == null) {
            return new CheckResult(false, "error");
        }
        if (pageUtil.isLivePlaying(currentActivity, false)) {
            return new CheckResult(false, "live_playing");
        }
        CheckResult checkResultCanShowInnerNotification = pageUtil.canShowInnerNotification();
        if (!checkResultCanShowInnerNotification.getPass()) {
            return checkResultCanShowInnerNotification;
        }
        if (pageUtil.isInPublishPage()) {
            return new CheckResult(false, "publish_page");
        }
        if (pageUtil.isChatCalling()) {
            return new CheckResult(false, "chat_calling");
        }
        if (pageUtil.isInRedPackActivity()) {
            return new CheckResult(false, "red_pack");
        }
        if (pageUtil.isShakeAShakePushShowing()) {
            return new CheckResult(false, "shake_a_shake");
        }
        if (pageUtil.isHuolongguoGroupRedPacketActivity()) {
            return new CheckResult(false, "huo_long_guo_group");
        }
        return new CheckResult(true, "");
    }

    public final CheckResult checkShowNotification() {
        if (!C440180H7t.LIZJ()) {
            return new CheckResult(false, "main_process");
        }
        PageUtil pageUtil = PageUtil.INSTANCE;
        Activity currentActivity = pageUtil.getCurrentActivity();
        if (currentActivity == null) {
            return new CheckResult(false, "error");
        }
        if (pageUtil.isLivePlaying(currentActivity, false)) {
            return new CheckResult(false, "live_playing");
        }
        if (pageUtil.isShakeAShakePushShowing()) {
            return new CheckResult(false, "shake_a_shake");
        }
        if (TextUtils.equals(currentActivity.getLocalClassName(), "socialnotice.view.activity.NotificationDetailActivity")) {
            return new CheckResult(false, "notification_detail");
        }
        CheckResult checkResultCanShowInnerNotification = pageUtil.canShowInnerNotification();
        if (!checkResultCanShowInnerNotification.getPass()) {
            return checkResultCanShowInnerNotification;
        }
        if (TextUtils.equals(currentActivity.getLocalClassName(), "socialnotice.fans.FansDetailActivity")) {
            return new CheckResult(false, "fans_detail");
        }
        if (pageUtil.isInPublishPage()) {
            return new CheckResult(false, "publish_page");
        }
        if (pageUtil.isChatCalling()) {
            return new CheckResult(false, "chat_calling");
        }
        if (pageUtil.isInRedPackActivity()) {
            return new CheckResult(false, "red_pack");
        }
        if (pageUtil.isHuolongguoGroupRedPacketActivity()) {
            return new CheckResult(false, "huo_long_guo_group");
        }
        return new CheckResult(true, "");
    }

    public final CheckResult shouldAddToAssembleList(InnerPushIgnoreCheckSituations[] ignoreCheckSituations) {
        Intrinsics.checkNotNullParameter(ignoreCheckSituations, "ignoreCheckSituations");
        if (!C440180H7t.LIZJ()) {
            return new CheckResult(false, "main_process");
        }
        IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
        if (iIMServiceCreateIIMServicebyMonsterPlugin.getExperimentService().LJJJ() != null) {
            if (NotificationManager.LIZ().LIZLLL() && IMProxy.get().getExperimentService().LJJJJZ()) {
                CheckResult checkResultCanShowInnerNotification = PageUtil.INSTANCE.canShowInnerNotification();
                if (!checkResultCanShowInnerNotification.getPass()) {
                    return checkResultCanShowInnerNotification;
                }
                if (iIMServiceCreateIIMServicebyMonsterPlugin.isImReduction()) {
                    return new CheckResult(false, "im_reduction");
                }
                return new CheckResult(true, "");
            }
            return new CheckResult(false, "notice_in_app_push");
        }
        return new CheckResult(false, "notice_in_app_push");
    }

    public final CheckResult checkShowAssembleNotification(InnerPushIgnoreCheckSituations[] ignoreCheckSituations) {
        Intrinsics.checkNotNullParameter(ignoreCheckSituations, "ignoreCheckSituations");
        if (!C440180H7t.LIZJ()) {
            return new CheckResult(false, "main_process");
        }
        PageUtil pageUtil = PageUtil.INSTANCE;
        Activity currentActivity = pageUtil.getCurrentActivity();
        if (currentActivity == null) {
            return new CheckResult(false, "error");
        }
        if (!ArraysKt___ArraysKt.contains(ignoreCheckSituations, InnerPushIgnoreCheckSituations.LIVING_ALL) && pageUtil.isLivePlaying(currentActivity, ArraysKt___ArraysKt.contains(ignoreCheckSituations, InnerPushIgnoreCheckSituations.LIVING))) {
            return new CheckResult(false, "live_playing");
        }
        CheckResult checkResultCanShowInnerNotification = pageUtil.canShowInnerNotification();
        if (!checkResultCanShowInnerNotification.getPass()) {
            return checkResultCanShowInnerNotification;
        }
        if (pageUtil.isInPublishPage()) {
            return new CheckResult(false, "publish_page");
        }
        if (pageUtil.isChatCalling()) {
            return new CheckResult(false, "chat_calling");
        }
        if (pageUtil.isInRedPackActivity()) {
            return new CheckResult(false, "red_pack");
        }
        if (pageUtil.isShakeAShakePushShowing()) {
            return new CheckResult(false, "shake_a_shake");
        }
        return new CheckResult(true, "");
    }

    public final CheckResult checkShowNotification(InnerPushIgnoreCheckSituations[] ignoreCheckSituations) {
        Intrinsics.checkNotNullParameter(ignoreCheckSituations, "ignoreCheckSituations");
        if (!C440180H7t.LIZJ()) {
            return new CheckResult(false, "main_process");
        }
        PageUtil pageUtil = PageUtil.INSTANCE;
        Activity currentActivity = pageUtil.getCurrentActivity();
        if (currentActivity == null) {
            return new CheckResult(false, "error");
        }
        if (!ArraysKt___ArraysKt.contains(ignoreCheckSituations, InnerPushIgnoreCheckSituations.LIVING_ALL) && pageUtil.isLivePlaying(currentActivity, ArraysKt___ArraysKt.contains(ignoreCheckSituations, InnerPushIgnoreCheckSituations.LIVING))) {
            return new CheckResult(false, "live_playing");
        }
        CheckResult checkResultCanShowInnerNotification = pageUtil.canShowInnerNotification();
        if (!checkResultCanShowInnerNotification.getPass()) {
            return checkResultCanShowInnerNotification;
        }
        if (pageUtil.isInPublishPage()) {
            return new CheckResult(false, "publish_page");
        }
        if (pageUtil.isChatCalling()) {
            return new CheckResult(false, "chat_calling");
        }
        if (pageUtil.isInRedPackActivity()) {
            return new CheckResult(false, "red_pack");
        }
        if (pageUtil.isShakeAShakePushShowing()) {
            return new CheckResult(false, "shake_a_shake");
        }
        return new CheckResult(true, "");
    }
}
