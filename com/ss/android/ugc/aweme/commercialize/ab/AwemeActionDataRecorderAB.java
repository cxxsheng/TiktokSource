package com.ss.android.ugc.aweme.commercialize.ab;

import X.C372901Qe;
import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("aweme_action_data_record_ab")
/* loaded from: classes.dex */
public final class AwemeActionDataRecorderAB {

    @Group(isDefault = true, value = "")
    public static final C372901Qe LIZ = new C372901Qe(90);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((AwemeActionDataRecorderAB$value$2) new Function0<C372901Qe>() { // from class: com.ss.android.ugc.aweme.commercialize.ab.AwemeActionDataRecorderAB$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C372901Qe invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            C372901Qe c372901Qe = AwemeActionDataRecorderAB.LIZ;
            C372901Qe c372901Qe2 = (C372901Qe) c385001UvLJ.LJII("aweme_action_data_record_ab", "com/ss/android/ugc/aweme/commercialize/ab/AwemeActionDataRecorderAB", C372901Qe.class, c372901Qe, "ExpGroup1");
            if (c372901Qe2 != null) {
                return c372901Qe2;
            }
            return c372901Qe;
        }
    });
}
