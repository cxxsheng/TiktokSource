package com.ss.android.ugc.aweme.im.streak.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_streak_entry_schema")
/* loaded from: classes.dex */
public final class IMStreakEntryNotAchieveSchemaSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((IMStreakEntryNotAchieveSchemaSetting$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.im.streak.settings.IMStreakEntryNotAchieveSchemaSetting$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = SettingsManager.getInstance().getStringValue("im_streak_entry_schema", "aweme://im/dynamic_router?schema_sub_scene=streak_rule_or_achieve&enter_from=chat_setting&need_im_data=1&default_schema=aweme%3A%2F%2Fhunter_popup%3Fchannel%3Dim_flame_reactlynx%26bundle%3Dreact_popup_flame_notice_panel%2Ftemplate.js%26surl%3Dhttps%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fies%2Fim%2Fresource%2Fim_flame_reactlynx%2Freact_popup_flame_notice_panel%2Ftemplate.js%26need_page_config_scene%3Dstreak_introduction");
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.str4.set1.IMStreakEntryNotAchieveSchemaSetting$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            String str = (String) objCreateFailure;
            if (str == null) {
                Lazy lazy = IMStreakEntryNotAchieveSchemaSetting.LIZ;
                return "aweme://im/dynamic_router?schema_sub_scene=streak_rule_or_achieve&enter_from=chat_setting&need_im_data=1&default_schema=aweme%3A%2F%2Fhunter_popup%3Fchannel%3Dim_flame_reactlynx%26bundle%3Dreact_popup_flame_notice_panel%2Ftemplate.js%26surl%3Dhttps%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fies%2Fim%2Fresource%2Fim_flame_reactlynx%2Freact_popup_flame_notice_panel%2Ftemplate.js%26need_page_config_scene%3Dstreak_introduction";
            }
            return str;
        }
    });
}
