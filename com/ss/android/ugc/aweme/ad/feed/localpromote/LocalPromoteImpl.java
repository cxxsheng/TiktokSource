package com.ss.android.ugc.aweme.ad.feed.localpromote;

import X.C372500EcH;
import com.ss.android.ugc.aweme.ad.feed.doushop.ILocalPromoteService;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes54.dex */
public final class LocalPromoteImpl implements ILocalPromoteService {
    public static volatile LocalPromoteImpl LIZ;

    public static LocalPromoteImpl LIZJ() {
        if (LIZ == null) {
            synchronized (LocalPromoteImpl.class) {
                if (LIZ == null) {
                    LIZ = new LocalPromoteImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.ad.feed.doushop.ILocalPromoteService
    public final boolean LIZ() {
        return ((Boolean) LocalPromoteGetAdUrlAB.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.ad.feed.doushop.ILocalPromoteService
    public final void LIZIZ(String str, String type, String str2, String str3, Function1<? super String, ? extends Object> callback) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C372500EcH c372500EcH = new C372500EcH();
        if (!CoroutineScopeKt.isActive(c372500EcH.LIZJ)) {
            c372500EcH.LIZJ = C372500EcH.LIZ();
        }
        BuildersKt__Builders_commonKt.launch$default(c372500EcH.LIZJ, null, null, new LocalPromoteApiHelper$getLocalAdsUrlFlow$2(c372500EcH, str2, str, str3, type, callback, null), 3, null);
    }
}
