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
@ABKey("has_ug_aweme_widget")
/* loaded from: classes.dex */
public final class UgAwemeWidgetExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((UgAwemeWidgetExp$enableWidget$2) new Function0<Boolean>() { // from class: com.bytedance.android.ug.legacy.api.experiment.UgAwemeWidgetExp$enableWidget$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = false;
            try {
                booleanValue = ABManager.getInstance().getBooleanValue(false, "has_ug_aweme_widget", 31744, false);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.api.ex.UgAwemeWidgetExp$enableWidget$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy = UgAwemeWidgetExp.LIZ;
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
