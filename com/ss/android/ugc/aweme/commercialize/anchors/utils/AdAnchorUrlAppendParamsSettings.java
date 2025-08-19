package com.ss.android.ugc.aweme.commercialize.anchors.utils;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("other_anchor_append_time")
/* loaded from: classes.dex */
public final class AdAnchorUrlAppendParamsSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AdAnchorUrlAppendParamsSettings$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.commercialize.anchors.utils.AdAnchorUrlAppendParamsSettings$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = true;
            try {
                booleanValue = SettingsManager.getInstance().getBooleanValue("other_anchor_append_time", true);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.anc2.ut.AdAnchorUrlAppendParamsSettings$enable$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy = AdAnchorUrlAppendParamsSettings.LIZ;
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
