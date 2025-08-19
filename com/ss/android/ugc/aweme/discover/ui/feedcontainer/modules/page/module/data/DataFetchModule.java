package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data;

import X.C0YSH;
import X.C0Z12;
import X.C0Z14;
import X.C0Z15;
import X.C0Z2H;
import X.C0Z4H;
import X.C0ZHL;
import X.C1170860gSv;
import X.C1172020gUn;
import X.C1182980gmT;
import X.C1184720gpH;
import X.C1196770h8i;
import X.C877210YMq;
import X.InterfaceC888240YmB;
import Y.AObjectS159S0100000_21;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.LoadState;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.mob.SearchResultSessionFinishMobEvent;
import com.ss.android.ugc.aweme.search.smart.common.ISearchSmartPostService;
import com.ss.android.ugc.aweme.search.smart.paging.ISearchSmartPagingService;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class DataFetchModule extends BaseModule implements C0Z12 {
    public C1184720gpH<Object> g;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 655));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 656));
    public final C1196770h8i<C0Z15> f = new C1196770h8i<>();
    public boolean h = true;
    public boolean i = true;

    @Override // X.C0Z12
    public final C1184720gpH<Object> LJJJZ() {
        return this.g;
    }

    public final C0Z4H<Object> I0() {
        return (C0Z4H) this.d.getValue();
    }

    @Override // X.C0Z12
    public final Boolean isRefreshing() {
        C0Z4H<Object> c0z4hI0 = I0();
        if (c0z4hI0 != null) {
            return Boolean.valueOf(c0z4hI0.isRefreshing());
        }
        return null;
    }

    public final void J0() {
        C0Z2H c0z2h;
        String str;
        C0ZHL c0zhlB0 = B0();
        PageConfig pageConfig = null;
        if (c0zhlB0 != null) {
            pageConfig = c0zhlB0.LJ;
        }
        if ((pageConfig instanceof C0Z2H) && (c0z2h = (C0Z2H) pageConfig) != null && (str = c0z2h.LIZLLL) != null) {
            ISearchSmartPagingService.Companion.instance().updateGeneralFeature(str);
            ISearchSmartPostService.LIZ.getClass();
            ISearchSmartPostService.Companion.LIZ().updateGeneralFeature(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public void LLLLLLLZIL(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        C0Z4H<Object> c0z4hI0 = I0();
        if (c0z4hI0 != null) {
            c0z4hI0.LJJIIZI(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 259));
        }
        C0Z4H<Object> c0z4hI02 = I0();
        if (c0z4hI02 != null) {
            c0z4hI02.LJJJJJ(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 260));
        }
    }

    @Override // X.C0Z12
    public final void LJLLILLLL(LifecycleOwner lifecycleOwner, Observer<C0Z15> observer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.f.LIZ(lifecycleOwner, observer);
    }

    public void LJLJLLL(HashMap<String, Object> params, C1172020gUn requestEnv) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(requestEnv, "requestEnv");
        C1196770h8i.LJ(this.f, new C0Z15(RequestType.LOAD_MORE, ResponseType.COMMON, LoadState.START, false, params, null, null, requestEnv));
        InterfaceC888240YmB interfaceC888240YmB = (InterfaceC888240YmB) this.e.getValue();
        if (interfaceC888240YmB != null) {
            interfaceC888240YmB.LLILLJJLI(0);
        }
        J0();
        C0Z4H<Object> c0z4hI0 = I0();
        if (c0z4hI0 != null) {
            c0z4hI0.LLLLZLLIL(requestEnv, params);
        }
    }

    public void c(HashMap<String, Object> params, C1172020gUn requestEnv) {
        Fragment fragment;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(requestEnv, "requestEnv");
        if (!this.h) {
            this.i = false;
        } else {
            C1182980gmT c1182980gmT = C1182980gmT.LIZ;
            C1182980gmT.LJIIIZ(D0()).LJIIL();
            this.h = false;
        }
        J0();
        ISearchBusinessService.LIZ.getClass();
        ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
        if (iSearchBusinessServiceLIZIZ != null && iSearchBusinessServiceLIZIZ.LJJIII() != null) {
            SearchResultSessionFinishMobEvent.LJJII = System.currentTimeMillis();
        }
        C0Z4H<Object> c0z4hI0 = I0();
        if (c0z4hI0 != null) {
            c0z4hI0.LJJLIIIJL(requestEnv, params);
        }
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null) {
            fragment = c0zhlB0.LIZIZ;
        } else {
            fragment = null;
        }
        C0Z14 c0z14LIZ = C0YSH.LIZ(fragment);
        if (c0z14LIZ != null) {
            C1170860gSv.LIZJ(c0z14LIZ.c);
        }
    }
}
