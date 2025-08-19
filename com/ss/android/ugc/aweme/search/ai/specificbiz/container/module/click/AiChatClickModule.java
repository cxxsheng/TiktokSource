package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.click;

import X.C0Z4V;
import X.C0ZHL;
import X.C1205140hMD;
import X.C1210340hUb;
import X.C503310Jhm;
import X.C890430Ypi;
import X.C898510Z6o;
import X.InterfaceC1203780hK1;
import X.InterfaceC1205780hNF;
import X.InterfaceC1208980hSP;
import X.InterfaceC1209360hT1;
import X.InterfaceC1210350hUc;
import X.InterfaceC891850Ys0;
import com.larus.business.markdown.api.view.text.IMarkdownTextView;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class AiChatClickModule extends BaseModule implements InterfaceC1205780hNF {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 674));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(390));
    public final C1210340hUb f = new InterfaceC1209360hT1() { // from class: X.0hUb
        @Override // X.InterfaceC1209360hT1
        public final void LIZJ(IMarkdownTextView markdownTextView, String str, Map<String, ? extends Object> map, String str2) {
            C0Z4V c0z4vI0;
            C1205140hMD c1205140hMD;
            InterfaceC1203780hK1 interfaceC1203780hK1LJ;
            Intrinsics.checkNotNullParameter(markdownTextView, "markdownTextView");
            if (str != null && str.length() != 0 && (c0z4vI0 = this.LIZ.I0()) != null && (c1205140hMD = c0z4vI0.b) != null && (interfaceC1203780hK1LJ = c1205140hMD.LJ()) != null) {
                List<InterfaceC1210350hUc> listLIZJ = ((C503310Jhm) this.LIZ.e.getValue()).LIZJ(interfaceC1203780hK1LJ.getToken(str));
                if (listLIZJ != null) {
                    Iterator<T> it = listLIZJ.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC1210350hUc) it.next()).LIZIZ(markdownTextView.asTextView(), str2, map);
                    }
                }
            }
        }

        @Override // X.InterfaceC1209360hT1
        public final void LIZIZ(IMarkdownTextView markdownTextView, String str, String link, JSONObject jSONObject, Map<String, ? extends Object> map, String str2) {
            C0Z4V c0z4vI0;
            C1205140hMD c1205140hMD;
            InterfaceC1203780hK1 interfaceC1203780hK1LJ;
            Intrinsics.checkNotNullParameter(markdownTextView, "markdownTextView");
            Intrinsics.checkNotNullParameter(link, "link");
            if (str != null && str.length() != 0 && (c0z4vI0 = this.LIZ.I0()) != null && (c1205140hMD = c0z4vI0.b) != null && (interfaceC1203780hK1LJ = c1205140hMD.LJ()) != null) {
                List<InterfaceC1210350hUc> listLIZJ = ((C503310Jhm) this.LIZ.e.getValue()).LIZJ(interfaceC1203780hK1LJ.getToken(str));
                if (listLIZJ != null) {
                    Iterator<T> it = listLIZJ.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC1210350hUc) it.next()).LIZ(markdownTextView.asTextView(), link);
                    }
                }
            }
        }

        @Override // X.InterfaceC1209360hT1
        public final void LIZ(IMarkdownTextView markdownTextView, String str, float f, float f2, float f3, float f4, Map<String, ? extends Object> map, String str2) {
            C0Z4V c0z4vI0;
            C1205140hMD c1205140hMD;
            InterfaceC1203780hK1 interfaceC1203780hK1LJ;
            Intrinsics.checkNotNullParameter(markdownTextView, "markdownTextView");
            if (str != null && str.length() != 0 && (c0z4vI0 = this.LIZ.I0()) != null && (c1205140hMD = c0z4vI0.b) != null && (interfaceC1203780hK1LJ = c1205140hMD.LJ()) != null) {
                List<InterfaceC1210350hUc> listLIZJ = ((C503310Jhm) this.LIZ.e.getValue()).LIZJ(interfaceC1203780hK1LJ.getToken(str));
                if (listLIZJ != null) {
                    Iterator<T> it = listLIZJ.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC1210350hUc) it.next()).onLongClick(markdownTextView.asTextView());
                    }
                }
            }
        }
    };

    public final C0Z4V I0() {
        return (C0Z4V) this.d.getValue();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        C1205140hMD c1205140hMD;
        InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0LJIILIIL;
        C1205140hMD c1205140hMD2;
        InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0LJIILIIL2;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        C0Z4V c0z4vI0 = I0();
        if (c0z4vI0 != null && (c1205140hMD2 = c0z4vI0.b) != null && (interfaceC891850Ys0LJIILIIL2 = c1205140hMD2.LJIILIIL()) != null) {
            interfaceC891850Ys0LJIILIIL2.f(InterfaceC1209360hT1.class, new ALambdaS857S0100000_26(this, 675));
        }
        C0Z4V c0z4vI02 = I0();
        if (c0z4vI02 != null && (c1205140hMD = c0z4vI02.b) != null && (interfaceC891850Ys0LJIILIIL = c1205140hMD.LJIILIIL()) != null) {
            interfaceC891850Ys0LJIILIIL.f(InterfaceC1208980hSP.class, new ALambdaS857S0100000_26(this, 676));
        }
    }

    @Override // X.InterfaceC1205780hNF
    public final void L(C890430Ypi view, String str, String str2, Map map) {
        C0Z4V c0z4vI0;
        C1205140hMD c1205140hMD;
        InterfaceC1203780hK1 interfaceC1203780hK1LJ;
        Intrinsics.checkNotNullParameter(view, "view");
        if (str != null && str.length() != 0 && (c0z4vI0 = I0()) != null && (c1205140hMD = c0z4vI0.b) != null && (interfaceC1203780hK1LJ = c1205140hMD.LJ()) != null) {
            List<InterfaceC1210350hUc> listLIZJ = ((C503310Jhm) this.e.getValue()).LIZJ(interfaceC1203780hK1LJ.getToken(str));
            if (listLIZJ != null) {
                Iterator<T> it = listLIZJ.iterator();
                while (it.hasNext()) {
                    ((InterfaceC1210350hUc) it.next()).LIZIZ(view, str2, map);
                }
            }
        }
    }
}
