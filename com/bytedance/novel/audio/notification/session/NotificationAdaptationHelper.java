package com.bytedance.novel.audio.notification.session;

import android.os.Build;
import com.ss.android.ugc.aweme.dsp.DspApiHelper;
import com.ss.android.ugc.aweme.dsp.IDspApiHelper;
import com.ss.android.ugc.aweme.settings.Target34AdaptionSettings;

/* loaded from: classes42.dex */
public final class NotificationAdaptationHelper {
    public static final NotificationAdaptationHelper INSTANCE = new NotificationAdaptationHelper();

    public final Class<?> getNotificationActivityClass() {
        IDspApiHelper iDspApiHelperCreateIDspApiHelperbyMonsterPlugin = DspApiHelper.createIDspApiHelperbyMonsterPlugin(false);
        if (iDspApiHelperCreateIDspApiHelperbyMonsterPlugin != null) {
            return iDspApiHelperCreateIDspApiHelperbyMonsterPlugin.getNotificationActivityClass();
        }
        return null;
    }

    public final boolean isHitOldNotificationStyleRule() {
        return Target34AdaptionSettings.INSTANCE.applyRule("old_notification_style", true);
    }

    public final boolean isHitOldNotificationIntentRule() {
        boolean z;
        Target34AdaptionSettings target34AdaptionSettings = Target34AdaptionSettings.INSTANCE;
        if (Build.VERSION.SDK_INT < 31) {
            z = true;
        } else {
            z = false;
        }
        return target34AdaptionSettings.applyRule("old_notification_intent", z);
    }

    public final boolean isHitUseNotificationLargeIconRule() {
        boolean z;
        Target34AdaptionSettings target34AdaptionSettings = Target34AdaptionSettings.INSTANCE;
        if (Build.VERSION.SDK_INT < 33) {
            z = true;
        } else {
            z = false;
        }
        return target34AdaptionSettings.applyRule("use_notification_large_icon", z);
    }
}
