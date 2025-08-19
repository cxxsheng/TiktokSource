package com.ss.android.ugc.aweme.main.landing.newgenerallanding;

import X.C192267103q;
import X.C1DEQ;
import X.C1DEZ;
import X.C2203151B4k;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.exp.GeneralBootLandingExperiment;
import com.ss.android.ugc.aweme.main.landing.IGeneralBootLandingApi;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class GeneralBootLandingApiImpl implements IGeneralBootLandingApi {
    public static volatile GeneralBootLandingApiImpl LIZ;

    public static GeneralBootLandingApiImpl LJ() {
        if (LIZ == null) {
            synchronized (GeneralBootLandingApiImpl.class) {
                if (LIZ == null) {
                    LIZ = new GeneralBootLandingApiImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.main.landing.IGeneralBootLandingApi
    public final C1DEZ LIZJ() {
        C1DEZ c1dez = C192267103q.LIZ;
        return C192267103q.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.main.landing.IGeneralBootLandingApi
    public final List<C1DEZ> LIZLLL() {
        C1DEZ c1dez = C192267103q.LIZ;
        if (!GeneralBootLandingExperiment.LIZIZ()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        String curUserId = AccountProxyService.userService().getCurUserId();
        Keva keva = C1DEQ.LIZ;
        Intrinsics.checkNotNull(curUserId);
        return C1DEQ.LIZ(curUserId);
    }

    @Override // com.ss.android.ugc.aweme.main.landing.IGeneralBootLandingApi
    public final void LIZIZ(C2203151B4k listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1DEZ c1dez = C192267103q.LIZ;
        ((ArrayList) C192267103q.LIZJ).remove(listener);
    }

    @Override // com.ss.android.ugc.aweme.main.landing.IGeneralBootLandingApi
    public final void LIZ(C2203151B4k listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1DEZ c1dez = C192267103q.LIZ;
        ArrayList arrayList = (ArrayList) C192267103q.LIZJ;
        if (!arrayList.contains(listener)) {
            arrayList.add(listener);
        }
    }
}
