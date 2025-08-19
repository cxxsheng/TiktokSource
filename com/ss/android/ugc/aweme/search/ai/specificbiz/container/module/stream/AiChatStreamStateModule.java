package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.stream;

import X.C0Z4V;
import X.C0Z4X;
import X.C0ZHL;
import X.C1205140hMD;
import X.C1205200hMJ;
import X.C888020Ylp;
import X.InterfaceC1205450hMi;
import X.InterfaceC891850Ys0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.stream.SearchAiStreamControlManageVM;
import java.util.Iterator;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AiChatStreamStateModule extends BaseModule {
    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC891850Ys0) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof InterfaceC891850Ys0) {
            obj = next;
        }
        InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) obj;
        if (interfaceC891850Ys0 != null) {
            interfaceC891850Ys0.f(InterfaceC1205450hMi.class, new ALambdaS857S0100000_26(this, 766));
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        C1205140hMD c1205140hMD;
        Object next;
        SearchAiStreamControlManageVM searchAiStreamControlManageVMLIZ;
        Fragment fragment;
        C0Z4V c0z4vLIZ;
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            c1205140hMD = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC891850Ys0) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof InterfaceC891850Ys0)) {
            next = null;
        }
        InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) next;
        if (interfaceC891850Ys0 != null) {
            C0ZHL c0zhlB0 = B0();
            if (c0zhlB0 != null && (fragmentActivity = c0zhlB0.LIZJ) != null) {
                searchAiStreamControlManageVMLIZ = C888020Ylp.LIZ(fragmentActivity);
            } else {
                searchAiStreamControlManageVMLIZ = null;
            }
            C0ZHL c0zhlB02 = B0();
            if (c0zhlB02 != null && (fragment = c0zhlB02.LIZIZ) != null && (c0z4vLIZ = C0Z4X.LIZ(fragment)) != null) {
                c1205140hMD = c0z4vLIZ.b;
            }
            interfaceC891850Ys0.A("StreamStateProviderWithParentSearch", new C1205200hMJ(searchAiStreamControlManageVMLIZ, c1205140hMD));
        }
    }
}
