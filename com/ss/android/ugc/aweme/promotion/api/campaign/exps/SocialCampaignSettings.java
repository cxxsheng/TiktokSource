package com.ss.android.ugc.aweme.promotion.api.campaign.exps;

import X.C1105800elz;
import X.C1105820em1;
import X.C1105830em2;
import X.C1105840em3;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@SettingsKey("social_campaign_settings")
/* loaded from: classes19.dex */
public final class SocialCampaignSettings {
    public static final SocialCampaignSettings LIZ = new SocialCampaignSettings();

    @Group(isDefault = true, value = "默认")
    public static final C1105820em1 LIZIZ = new C1105820em1();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<C1105820em1>() { // from class: com.ss.android.ugc.aweme.promotion.api.campaign.exps.SocialCampaignSettings$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C1105820em1 invoke() {
            try {
                SettingsManager settingsManager = SettingsManager.getInstance();
                C1105820em1 c1105820em1 = SocialCampaignSettings.LIZIZ;
                C1105820em1 c1105820em12 = (C1105820em1) settingsManager.getValueSafely("social_campaign_settings", C1105820em1.class, c1105820em1);
                if (c1105820em12 == null) {
                    SocialCampaignSettings.LIZ.getClass();
                    return c1105820em1;
                }
                return c1105820em12;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro17.api.cam.exps.SocialCampaignSettings$config$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.log("SocialCampaignSettings", e.getStackTrace().toString());
                SocialCampaignSettings.LIZ.getClass();
                return SocialCampaignSettings.LIZIZ;
            }
        }
    });

    public static final C1105820em1 LIZ() {
        return (C1105820em1) LIZJ.getValue();
    }

    @JvmStatic
    public static final String LIZIZ() {
        String strLIZIZ;
        C1105830em2 c1105830em2LIZ = LIZ().LIZ();
        if (c1105830em2LIZ == null || (strLIZIZ = c1105830em2LIZ.LIZIZ()) == null) {
            return "你之前关注过ta哦，换一位朋友试试吧！";
        }
        return strLIZIZ;
    }

    @JvmStatic
    public static final String LIZJ() {
        String strLIZJ;
        C1105800elz c1105800elzLIZLLL = LIZ().LIZLLL();
        if (c1105800elzLIZLLL == null || (strLIZJ = c1105800elzLIZLLL.LIZJ()) == null) {
            return "请你的朋友展示抖音二维码名片～";
        }
        return strLIZJ;
    }

    @JvmStatic
    public static final String getPublishPrivateCannotCompleteToast() {
        String strLIZ;
        C1105840em3 c1105840em3LIZJ = LIZ().LIZJ();
        if (c1105840em3LIZJ == null || (strLIZ = c1105840em3LIZJ.LIZ()) == null) {
            return "发布私密作品无法完成任务哦～";
        }
        return strLIZ;
    }
}
