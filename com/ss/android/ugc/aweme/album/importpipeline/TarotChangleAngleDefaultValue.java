package com.ss.android.ugc.aweme.album.importpipeline;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("tarot_meta_info_angle_changle_default_value")
/* loaded from: classes.dex */
public final class TarotChangleAngleDefaultValue {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((TarotChangleAngleDefaultValue$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.album.importpipeline.TarotChangleAngleDefaultValue$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = -1;
            try {
                intValue = ABManager.getInstance().getIntValue(true, "tarot_meta_info_angle_changle_default_value", 31744, -1);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.imp2.TarotChangleAngleDefaultValue$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
            return Integer.valueOf(intValue);
        }
    });
}
