package com.ss.android.ugc.aweme.im.abtest;

import X.C559630LqQ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("format_deep_seek_switch_exp")
/* loaded from: classes.dex */
public final class AbImDeepSeekSwitchExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AbImDeepSeekSwitchExp$defaultValue$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.im.abtest.AbImDeepSeekSwitchExp$defaultValue$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            String stringValue;
            try {
                stringValue = ABManager.getInstance().getStringValue(true, "format_deep_seek_switch_exp", 31744, "0");
                if (stringValue == null) {
                    stringValue = "0";
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.ab.AbImDeepSeekSwitchExp$defaultValue$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                C559630LqQ.LJI(th, false, false, 14);
                stringValue = null;
            }
            if (stringValue == null) {
                return "0";
            }
            return stringValue;
        }
    });
}
