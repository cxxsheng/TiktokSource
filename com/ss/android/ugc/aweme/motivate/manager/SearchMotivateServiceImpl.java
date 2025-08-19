package com.ss.android.ugc.aweme.motivate.manager;

import X.C2269751Dly;
import X.InterfaceC2269741Dlx;
import com.ss.android.ugc.aweme.commercialize.search.service.ISearchMotivateService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class SearchMotivateServiceImpl implements ISearchMotivateService {
    public static volatile SearchMotivateServiceImpl LIZJ;
    public InterfaceC2269741Dlx LIZ;
    public String LIZIZ = "search_motivate_aweme_list";

    public static SearchMotivateServiceImpl LIZJ() {
        if (LIZJ == null) {
            synchronized (SearchMotivateServiceImpl.class) {
                if (LIZJ == null) {
                    LIZJ = new SearchMotivateServiceImpl();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.service.ISearchMotivateService
    public final String getCacheKey() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.service.ISearchMotivateService
    public final void LIZ(C2269751Dly c2269751Dly) {
        this.LIZ = c2269751Dly;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.service.ISearchMotivateService
    public final void setCacheKey(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZIZ = str;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.service.ISearchMotivateService
    public final void LIZIZ(int i, String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        InterfaceC2269741Dlx interfaceC2269741Dlx = this.LIZ;
        if (interfaceC2269741Dlx != null) {
            interfaceC2269741Dlx.LIZ(aid);
        }
    }
}
