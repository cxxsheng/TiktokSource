package com.bytedance.android.ug.legacy.api.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.NoCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@NoCache
@ABKey("share_panel_can_show_guide")
/* loaded from: classes.dex */
public final class UgSharePanelAwemeWidgetExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((UgSharePanelAwemeWidgetExp$enableWidget$2) new Function0<Boolean>() { // from class: com.bytedance.android.ug.legacy.api.experiment.UgSharePanelAwemeWidgetExp$enableWidget$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = false;
            try {
                booleanValue = ABManager.getInstance().getBooleanValue(false, "share_panel_can_show_guide", 31744, false);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.api.ex.UgSharePanelAwemeWidgetExp$enableWidget$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy = UgSharePanelAwemeWidgetExp.LIZ;
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
