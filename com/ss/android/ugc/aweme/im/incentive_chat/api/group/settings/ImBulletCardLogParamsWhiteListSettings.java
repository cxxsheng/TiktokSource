package com.ss.android.ugc.aweme.im.incentive_chat.api.group.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

@SettingsKey("im_bullet_card_log_params_white_list")
/* loaded from: classes.dex */
public final class ImBulletCardLogParamsWhiteListSettings {

    @Group(isDefault = true)
    public static final ImBulletCardLogParamsWhiteListConfig DEFAULT;
    public static final ImBulletCardLogParamsWhiteListSettings INSTANCE = new ImBulletCardLogParamsWhiteListSettings();
    public static final ImBulletCardLogParamsWhiteListConfig value;

    public final ImBulletCardLogParamsWhiteListConfig getDEFAULT() {
        return DEFAULT;
    }

    public final ImBulletCardLogParamsWhiteListConfig getValue() {
        return value;
    }

    static {
        ImBulletCardLogParamsWhiteListConfig imBulletCardLogParamsWhiteListConfig = new ImBulletCardLogParamsWhiteListConfig(CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{110161, 110191, 110192}));
        DEFAULT = imBulletCardLogParamsWhiteListConfig;
        try {
            ImBulletCardLogParamsWhiteListConfig imBulletCardLogParamsWhiteListConfig2 = (ImBulletCardLogParamsWhiteListConfig) SettingsManager.getInstance().getValueSafely("im_bullet_card_log_params_white_list", ImBulletCardLogParamsWhiteListConfig.class, imBulletCardLogParamsWhiteListConfig);
            if (imBulletCardLogParamsWhiteListConfig2 != null) {
                imBulletCardLogParamsWhiteListConfig = imBulletCardLogParamsWhiteListConfig2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.incentive_chat.api.gr.set1.ImBulletCardLogParamsWhiteListSettings", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            imBulletCardLogParamsWhiteListConfig = DEFAULT;
        }
        value = imBulletCardLogParamsWhiteListConfig;
    }

    public final boolean isInWhiteList(int i) {
        List<Integer> whitelist = value.getWhitelist();
        if (whitelist != null) {
            return whitelist.contains(Integer.valueOf(i));
        }
        return false;
    }
}
