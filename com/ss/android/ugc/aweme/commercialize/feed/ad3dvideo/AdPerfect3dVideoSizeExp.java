package com.ss.android.ugc.aweme.commercialize.feed.ad3dvideo;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("ad_perfect_3d_video_surface_listener")
/* loaded from: classes.dex */
public final class AdPerfect3dVideoSizeExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AdPerfect3dVideoSizeExp$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.commercialize.feed.ad3dvideo.AdPerfect3dVideoSizeExp$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = false;
            try {
                booleanValue = SettingsManager.getInstance().getBooleanValue("ad_perfect_3d_video_surface_listener", false);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.f.ad3.AdPerfect3dVideoSizeExp$enable$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy = AdPerfect3dVideoSizeExp.LIZ;
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
