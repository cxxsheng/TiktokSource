package com.ss.android.ugc.aweme.app.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("trans_deeplink_activity_exp_vid")
/* loaded from: classes.dex */
public final class TransDeeplinkActivityExpVid {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((TransDeeplinkActivityExpVid$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.app.experiment.TransDeeplinkActivityExpVid$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            String stringValue = "";
            try {
                stringValue = ABManager.getInstance().getStringValue(true, "trans_deeplink_activity_exp_vid", 31744, "");
                return stringValue;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.ex.TransDeeplinkActivityExpVid$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                return stringValue;
            }
        }
    });
}
