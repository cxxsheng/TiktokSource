package com.ss.android.ugc.aweme.bizlogic.imcontact.data.bizinfo;

import X.InterfaceC378880EmZ;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.localize.biz.imbizinfo.LocalizeImBizInfoEntity;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class BizInfoImUserConverter {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(113));

    public static void LIZ(IMUser from, LocalizeImBizInfoEntity to) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        InterfaceC378880EmZ interfaceC378880EmZ = (InterfaceC378880EmZ) LIZ.getValue();
        if (interfaceC378880EmZ != null) {
            interfaceC378880EmZ.LIZJ(from, to);
        }
    }
}
