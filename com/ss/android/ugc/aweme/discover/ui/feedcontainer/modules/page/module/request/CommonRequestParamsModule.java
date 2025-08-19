package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.request;

import X.C0Z4H;
import X.C0Z4L;
import X.C0ZDW;
import X.C0ZHL;
import X.C888640Ymp;
import X.C898510Z6o;
import X.C899600ZAt;
import X.C900150ZCw;
import X.InterfaceC887880Ylb;
import Y.AObjectS82S0200000_26;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.discover.model.request.DefaultCachalotSearchRequest;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.search.components.absettings.DefaultSearchKeywordProviderExperiment;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public abstract class CommonRequestParamsModule extends BaseModule implements C0Z4L {
    public boolean e;
    public C0ZDW f;
    public C900150ZCw g;
    public C899600ZAt h;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 187));
    public String i = "";

    public abstract DefaultCachalotSearchRequest I0(RequestType requestType, DefaultCachalotSearchRequest defaultCachalotSearchRequest);

    public abstract DefaultCachalotSearchRequest J0(String str);

    public abstract String N0();

    public abstract String O0();

    public final InterfaceC887880Ylb<?, C898510Z6o> L0() {
        return (InterfaceC887880Ylb) this.d.getValue();
    }

    public static int K0(SearchResultParam searchResultParam) {
        String searchFrom;
        if (searchResultParam != null) {
            searchFrom = searchResultParam.getSearchFrom();
        } else {
            searchFrom = null;
        }
        return !Intrinsics.areEqual(searchFrom, "correct_word") ? 1 : 0;
    }

    public String M0(String str) {
        if (DefaultSearchKeywordProviderExperiment.LIZIZ) {
            if (str != null && !TextUtils.isEmpty(str)) {
                return str;
            }
            C899600ZAt c899600ZAt = this.h;
            if (c899600ZAt == null) {
                return "";
            }
            return c899600ZAt.getEditText();
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        this.h = new C899600ZAt(moduleContext.LIZJ);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public void LLLLLLLZIL(C0ZHL moduleContext) {
        C0Z4H c0z4h;
        Object next;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        IModule iModuleLIZ = moduleContext.LIZLLL.LIZ("network");
        Object obj = null;
        if (iModuleLIZ instanceof C0Z4H) {
            c0z4h = (C0Z4H) iModuleLIZ;
        } else {
            c0z4h = null;
        }
        if (!this.e) {
            if (c0z4h != null) {
                c0z4h.LJLJJL(this);
            }
            this.e = true;
        }
        this.f = C888640Ymp.LIZ(moduleContext.LIZJ);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof C900150ZCw) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof C900150ZCw) {
            obj = next;
        }
        this.g = (C900150ZCw) obj;
        if (c0z4h != null) {
            c0z4h.LJJIIZI(moduleContext.LIZIZ, new AObjectS82S0200000_26(this, moduleContext, 5));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LLLLLZL(com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType r18, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType r19, java.util.Map<java.lang.String, java.lang.Object> r20) {
        /*
            Method dump skipped, instructions count: 629
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.request.CommonRequestParamsModule.LLLLLZL(com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType, java.util.Map):void");
    }
}
