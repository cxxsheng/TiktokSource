package com.ss.android.ugc.aweme.shortvideo.followingshoot;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("record_template_video_allowed_host_list")
/* loaded from: classes.dex */
public final class RecordTemplateVideoAllowedHostSettings {

    @Group(isDefault = true)
    public static final String[] LIZ = {"https://p95-bj-sign.douyinpic.com", "https://p11-sign.douyinpic.com", "https://v5-f.douyinvod.com", "https://video-cn.snssdk.com", "https://api-play.amemv.com/aweme/v1/play/"};
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((RecordTemplateVideoAllowedHostSettings$allowedHostList$2) new Function0<String[]>() { // from class: com.ss.android.ugc.aweme.shortvideo.followingshoot.RecordTemplateVideoAllowedHostSettings$allowedHostList$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String[] invoke() {
            String[] strArr;
            try {
                strArr = (String[]) SettingsManager.getInstance().getValueSafely("record_template_video_allowed_host_list", String[].class, RecordTemplateVideoAllowedHostSettings.LIZ);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.fol67.RecordTemplateVideoAllowedHostSettings$allowedHostList$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                strArr = null;
            }
            if (strArr == null) {
                return RecordTemplateVideoAllowedHostSettings.LIZ;
            }
            return strArr;
        }
    });
}
