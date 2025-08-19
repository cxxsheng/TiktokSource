package com.ss.android.ugc.aweme.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("hp_tab_frag_load_delay_black_list")
/* loaded from: classes.dex */
public final class HpTopTabLoadDelayBlackList {

    @Group(isDefault = true, value = "default")
    public static final String[] LIZ = new String[0];
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((HpTopTabLoadDelayBlackList$disableList$2) new Function0<String[]>() { // from class: com.ss.android.ugc.aweme.experiment.HpTopTabLoadDelayBlackList$disableList$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String[] invoke() {
            String[] strArr;
            try {
                strArr = (String[]) ABManager.getInstance().getValueSafely(true, "hp_tab_frag_load_delay_black_list", 31744, HpTopTabLoadDelayBlackList.LIZ);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ex.HpTopTabLoadDelayBlackList$disableList$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                strArr = null;
            }
            if (strArr == null) {
                String[] strArr2 = HpTopTabLoadDelayBlackList.LIZ;
                return HpTopTabLoadDelayBlackList.LIZ;
            }
            return strArr;
        }
    });
}
