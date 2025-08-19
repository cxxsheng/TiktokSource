package com.bytedance.android.ug.expore.widget.experiment;

import X.C422101do;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("live_icon_11_red_dot_config")
/* loaded from: classes.dex */
public final class LiveIconRedDotExperiment {

    @Group(isDefault = true, value = "无icon红点")
    public static final C422101do LIZ = new C422101do(false, null);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((LiveIconRedDotExperiment$value$2) new Function0<C422101do>() { // from class: com.bytedance.android.ug.expore.widget.experiment.LiveIconRedDotExperiment$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C422101do invoke() {
            try {
                ABManager aBManager = ABManager.getInstance();
                C422101do c422101do = LiveIconRedDotExperiment.LIZ;
                C422101do c422101do2 = (C422101do) aBManager.getValueSafely(true, "live_icon_11_red_dot_config", 31744, C422101do.class, c422101do);
                if (c422101do2 != null) {
                    return c422101do2;
                }
                return c422101do;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ug.exp.w.ex.LiveIconRedDotExperiment$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                return LiveIconRedDotExperiment.LIZ;
            }
        }
    });
}
