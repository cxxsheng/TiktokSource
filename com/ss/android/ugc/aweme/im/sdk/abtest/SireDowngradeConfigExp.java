package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C576810Md2;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.abtest.ImThreadSetting;
import com.ss.android.ugc.aweme.im.sdk.core.MessageExtKt;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.Intrinsics;

@ABKey("im_msg_sire_downgrade_config")
/* loaded from: classes6.dex */
public final class SireDowngradeConfigExp {

    @Group(isDefault = true, value = "线上对照")
    public static final C576810Md2 LIZ = new C576810Md2();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(314));

    public static boolean LIZ(int i, Message currentMsg) {
        Set<Integer> setLIZ;
        Intrinsics.checkNotNullParameter(currentMsg, "currentMsg");
        if (MessageExtKt.LJIIIIZZ(currentMsg) && ImThreadSetting.LIZ()) {
            return true;
        }
        C576810Md2 c576810Md2 = (C576810Md2) LIZIZ.getValue();
        if (c576810Md2 != null && (setLIZ = c576810Md2.LIZ()) != null) {
            return setLIZ.contains(Integer.valueOf(i));
        }
        return false;
    }
}
