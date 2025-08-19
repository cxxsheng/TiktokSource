package com.ss.android.ugc.aweme.account.business.multiaccounts;

import X.C0VM8;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.account.service.IMultiSidService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class MultiSidServiceImpl implements IMultiSidService {
    public static volatile MultiSidServiceImpl LIZ;

    public static MultiSidServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (MultiSidServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new MultiSidServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.account.service.IMultiSidService
    public final String LIZ() {
        String strLIZ = C0VM8.LIZ(AppContextManager.INSTANCE.getApplicationContext()).LIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZ, "getMultiSid(...)");
        return strLIZ;
    }
}
