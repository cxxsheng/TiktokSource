package com.ss.android.ugc.aweme.setting;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("miniapp_share_douyin_bgm_split_info")
/* loaded from: classes21.dex */
public final class MiniAppShareDouyinBgmSplitInfo {
    public static final MiniAppShareDouyinBgmSplitInfo INSTANCE = new MiniAppShareDouyinBgmSplitInfo();

    @Group
    public static final ShareDouyinBgmSplitModel MODEL = new ShareDouyinBgmSplitModel("/share/music/", 1);

    public final ShareDouyinBgmSplitModel getMODEL() {
        return MODEL;
    }

    public final int getIndex() {
        ShareDouyinBgmSplitModel shareDouyinBgmSplitModel;
        ShareDouyinBgmSplitModel shareDouyinBgmSplitModel2 = MODEL;
        try {
            shareDouyinBgmSplitModel = (ShareDouyinBgmSplitModel) SettingsManager.getInstance().getValueSafely("miniapp_share_douyin_bgm_split_info", ShareDouyinBgmSplitModel.class, shareDouyinBgmSplitModel2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.min57", "gind", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        if (shareDouyinBgmSplitModel == null) {
            if (shareDouyinBgmSplitModel2 == null) {
                return 1;
            }
        } else {
            shareDouyinBgmSplitModel2 = shareDouyinBgmSplitModel;
        }
        return shareDouyinBgmSplitModel2.getIndex();
    }

    public final String getRegex() {
        String regex;
        ShareDouyinBgmSplitModel shareDouyinBgmSplitModel = MODEL;
        try {
            ShareDouyinBgmSplitModel shareDouyinBgmSplitModel2 = (ShareDouyinBgmSplitModel) SettingsManager.getInstance().getValueSafely("miniapp_share_douyin_bgm_split_info", ShareDouyinBgmSplitModel.class, shareDouyinBgmSplitModel);
            if (shareDouyinBgmSplitModel2 != null) {
                shareDouyinBgmSplitModel = shareDouyinBgmSplitModel2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.min57", "greg3", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        if (shareDouyinBgmSplitModel == null || (regex = shareDouyinBgmSplitModel.getRegex()) == null) {
            return "";
        }
        return regex;
    }
}
