package com.ss.android.ugc.aweme.experiment;

import com.bytedance.dataplatform.ExperimentManager;
import com.bytedance.dataplatform.client.ClientDataSource;
import com.bytedance.dataplatform.client.ClientGroup;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ABKey("baseline_shunt_exp")
/* loaded from: classes.dex */
public final class BaselineShuntExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((BaselineShuntExp$vid$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.experiment.BaselineShuntExp$vid$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return ABManager.getInstance().getStringValue(true, "baseline_shunt_exp", 31744, "");
        }
    });

    public static void LIZ() {
        Class cls = Integer.TYPE;
        String[] strArr = {"baseline_profile_shunt_vid"};
        ClientGroup[] clientGroupArr = new ClientGroup[1];
        String str = "";
        String string = Keva.getRepo("baseline_profile_shunt").getString("vid", "");
        Lazy lazy = LIZ;
        if (Intrinsics.areEqual(string, lazy.getValue())) {
            Intrinsics.checkNotNull(string);
            str = string;
        } else if (Intrinsics.areEqual(lazy.getValue(), "")) {
            Keva.getRepo("baseline_profile_shunt").clear();
        }
        clientGroupArr[0] = new ClientGroup(str, 1.0d, 0);
        ExperimentManager.getExperimentValue("baseline_profile_shunt_vid", cls, 0, false, true, new ClientDataSource("com.ss.android.ugc.aweme.experiment.BaselineShuntExp", 0.0d, "launch", strArr, clientGroupArr));
    }
}
