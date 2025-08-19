package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.model;

import X.C0Z1J;
import X.C0Z1L;
import X.C0Z4V;
import X.C0ZHL;
import X.C1205140hMD;
import X.C1207440hPv;
import X.C898510Z6o;
import X.InterfaceC1207410hPs;
import X.InterfaceC891850Ys0;
import android.view.View;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AiChatCardModelModule extends BaseModule implements C0Z1J {
    public final C1207440hPv d = new C1207440hPv(new InterfaceC1207410hPs() { // from class: X.0hPw
        public final Map<String, C1207430hPu> LIZ = new LinkedHashMap();

        @Override // X.InterfaceC1207410hPs
        public final C1207430hPu LJ(FeedStructModel feedStructModel) {
            return new C1207430hPu(feedStructModel);
        }

        @Override // X.InterfaceC1207410hPs
        public final C1207430hPu LIZIZ(String str) {
            return (C1207430hPu) ((LinkedHashMap) this.LIZ).get(str);
        }

        @Override // X.InterfaceC1207410hPs
        public final void LIZ(C1207430hPu c1207430hPu) {
            String id;
            Map<String, C1207430hPu> map = this.LIZ;
            if (c1207430hPu != null) {
                FeedStructModel feedStructModel = c1207430hPu.LIZ;
                if (feedStructModel == null || (id = feedStructModel.getId()) == null) {
                    id = "";
                }
            } else {
                id = null;
            }
            map.put(id, c1207430hPu);
        }

        @Override // X.InterfaceC1207410hPs
        public final void LIZJ(String str, InterfaceC1207420hPt observer) {
            Intrinsics.checkNotNullParameter(observer, "observer");
            C1207430hPu c1207430hPu = (C1207430hPu) ((LinkedHashMap) this.LIZ).get(str);
            if (c1207430hPu != null) {
                ((ArrayList) c1207430hPu.LJ).add(observer);
            }
        }

        @Override // X.InterfaceC1207410hPs
        public final void LIZLLL(String cardId, InterfaceC1207420hPt observer) {
            Intrinsics.checkNotNullParameter(cardId, "cardId");
            Intrinsics.checkNotNullParameter(observer, "observer");
            C1207430hPu c1207430hPu = (C1207430hPu) ((LinkedHashMap) this.LIZ).get(cardId);
            if (c1207430hPu != null) {
                ((ArrayList) c1207430hPu.LJ).remove(observer);
            }
        }
    });
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 743));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 744));

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void onDetach() {
        super.onDetach();
        C0Z1L c0z1l = (C0Z1L) this.f.getValue();
        if (c0z1l != null) {
            c0z1l.LIZ(this);
        }
    }

    @Override // X.C0Z1J
    public final void LLJIJIL(FeedStructModel feedStructModel) {
        this.d.LLJIJIL(feedStructModel);
    }

    @Override // X.C0Z1J
    public final void LLJLLIL(FeedStructModel feedStructModel) {
        this.d.LLJLLIL(feedStructModel);
    }

    @Override // X.C0Z1J
    public final void LLLLZI(FeedStructModel feedStructModel) {
        this.d.LLLLZI(feedStructModel);
    }

    @Override // X.C0Z1J
    public final void v(FeedStructModel feedStructModel) {
        this.d.v(feedStructModel);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        C1205140hMD c1205140hMD;
        InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0LJIILIIL;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        C0Z4V c0z4v = (C0Z4V) this.e.getValue();
        if (c0z4v != null && (c1205140hMD = c0z4v.b) != null && (interfaceC891850Ys0LJIILIIL = c1205140hMD.LJIILIIL()) != null) {
            interfaceC891850Ys0LJIILIIL.f(InterfaceC1207410hPs.class, new ALambdaS857S0100000_26(this, 745));
        }
        C0Z1L c0z1l = (C0Z1L) this.f.getValue();
        if (c0z1l != null) {
            c0z1l.LIZJ(this);
        }
    }

    @Override // X.C0Z1J
    public final void LLF(FeedStructModel feedStructModel, View view, Integer num) {
        this.d.LLF(feedStructModel, view, num);
    }
}
