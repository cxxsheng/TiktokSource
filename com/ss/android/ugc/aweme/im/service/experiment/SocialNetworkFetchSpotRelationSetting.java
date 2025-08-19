package com.ss.android.ugc.aweme.im.service.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_need_network_recommend_time_interval")
/* loaded from: classes.dex */
public final class SocialNetworkFetchSpotRelationSetting {
    public static final SocialNetworkFetchSpotRelationSetting LIZ = new SocialNetworkFetchSpotRelationSetting();

    @Group(isDefault = true, value = "线上默认")
    public static final long LIZIZ = 86400;
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((SocialNetworkFetchSpotRelationSetting$value$2) new Function0<Long>() { // from class: com.ss.android.ugc.aweme.im.service.experiment.SocialNetworkFetchSpotRelationSetting$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Long invoke() {
            long longValue;
            try {
                longValue = SettingsManager.getInstance().getLongValue("im_need_network_recommend_time_interval", 86400L);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.se.ex.SocialNetworkFetchSpotRelationSetting$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                longValue = SocialNetworkFetchSpotRelationSetting.LIZIZ;
            }
            return Long.valueOf(longValue);
        }
    });
}
