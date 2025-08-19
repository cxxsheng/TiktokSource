package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C576810Md2;
import X.C576820Md3;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

@ABKey("im_externalref_downgrade_config")
/* loaded from: classes6.dex */
public final class ExternalRefDowngradeConfig {

    @Group(isDefault = true, value = "线上对照")
    public static final C576820Md3 LIZ = new C576820Md3();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(289));

    public static boolean LIZ(Integer num) {
        if (num != null) {
            num.intValue();
            if (num.intValue() == 8001 && !((Boolean) ABMateApplyMessageReply.LIZ.getValue()).booleanValue()) {
                return true;
            }
            Set<Integer> setLIZ = ((C576810Md2) LIZIZ.getValue()).LIZ();
            if (setLIZ != null) {
                return setLIZ.contains(num);
            }
            return false;
        }
        return false;
    }
}
