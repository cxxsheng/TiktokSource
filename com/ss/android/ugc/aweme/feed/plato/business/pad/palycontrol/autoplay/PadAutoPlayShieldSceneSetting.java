package com.ss.android.ugc.aweme.feed.plato.business.pad.palycontrol.autoplay;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.constants.BottomBarName;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("auto_play_feed_black_list")
/* loaded from: classes.dex */
public final class PadAutoPlayShieldSceneSetting {

    @Group(isDefault = true, value = "默认黑名单")
    public static final String[] LIZ = {"homepage_tablive", "general_search", BottomBarName.RECOMMEND_RELATED_PAGE.getNameValue(), BottomBarName.COMPILATION_DETAIL.getNameValue()};
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((PadAutoPlayShieldSceneSetting$blackList$2) new Function0<String[]>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.pad.palycontrol.autoplay.PadAutoPlayShieldSceneSetting$blackList$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String[] invoke() {
            try {
                SettingsManager settingsManager = SettingsManager.getInstance();
                String[] strArr = PadAutoPlayShieldSceneSetting.LIZ;
                String[] strArr2 = (String[]) settingsManager.getValueSafely("auto_play_feed_black_list", String[].class, strArr);
                if (strArr2 != null) {
                    return strArr2;
                }
                return strArr;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.pad1.palycontrol.autoplay.PadAutoPlayShieldSceneSetting$blackList$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                return PadAutoPlayShieldSceneSetting.LIZ;
            }
        }
    });
}
