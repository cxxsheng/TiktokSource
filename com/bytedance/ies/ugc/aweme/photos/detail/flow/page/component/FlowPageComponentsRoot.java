package com.bytedance.ies.ugc.aweme.photos.detail.flow.page.component;

import X.C1068860doP;
import X.C1071670dsw;
import X.C1166004aV;
import X.C1663080tGp;
import X.InterfaceC1071960dtP;
import X.InterfaceC1071980dtR;
import android.os.Bundle;
import android.view.View;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.PhotosPageFragment;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.extend.IFlowPageComponentFactory;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.ALambdaS34S0010000_24;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class FlowPageComponentsRoot implements InterfaceC1071980dtR {
    public final InterfaceC1071960dtP a;
    public final List<InterfaceC1071980dtR> b;

    @Override // X.InterfaceC1071970dtQ
    public final void onDestroy() {
        LIZIZ(AFLambdaS382S0000000_24.get$arr$(5));
    }

    @Override // X.InterfaceC1071970dtQ
    public final void onDestroyView() {
        LIZIZ(AFLambdaS382S0000000_24.get$arr$(6));
    }

    @Override // X.InterfaceC1072050dtY
    public final void onFinish() {
        LIZIZ(AFLambdaS382S0000000_24.get$arr$(7));
    }

    @Override // X.InterfaceC1071970dtQ
    public final void onPause() {
        LIZIZ(AFLambdaS382S0000000_24.get$arr$(8));
    }

    @Override // X.InterfaceC1071970dtQ
    public final void onResume() {
        LIZIZ(AFLambdaS382S0000000_24.get$arr$(9));
    }

    @Override // X.InterfaceC1071970dtQ
    public final void onStart() {
        LIZIZ(AFLambdaS382S0000000_24.get$arr$(10));
    }

    @Override // X.InterfaceC1071970dtQ
    public final void onStop() {
        LIZIZ(AFLambdaS382S0000000_24.get$arr$(11));
    }

    @Override // X.InterfaceC1071990dtS
    public final void LIZ(boolean z) {
        LIZIZ(new ALambdaS34S0010000_24(z, 0));
    }

    public final void LIZIZ(Function1<? super InterfaceC1071980dtR, Unit> function1) {
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            function1.invoke(it.next());
        }
    }

    public FlowPageComponentsRoot(PhotosPageFragment pageContext) {
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        this.a = pageContext;
        this.b = new ArrayList();
        C1068860doP pageData = pageContext.getPageData();
        if (!Intrinsics.areEqual(pageData, C1071670dsw.LIZ)) {
            ServiceManager.get();
            Set setCom_bytedance_ies_ugc_aweme_photos_detail_flow_page_extend_IFlowPageComponentFactory = MonsterSingleTon.com_bytedance_ies_ugc_aweme_photos_detail_flow_page_extend_IFlowPageComponentFactory(true);
            Intrinsics.checkNotNullExpressionValue(setCom_bytedance_ies_ugc_aweme_photos_detail_flow_page_extend_IFlowPageComponentFactory, "getServices(...)");
            ArrayList arrayList = new ArrayList();
            for (Object obj : setCom_bytedance_ies_ugc_aweme_photos_detail_flow_page_extend_IFlowPageComponentFactory) {
                IFlowPageComponentFactory iFlowPageComponentFactory = (IFlowPageComponentFactory) obj;
                if (iFlowPageComponentFactory.LIZIZ().contains(this.a.getPage()) && iFlowPageComponentFactory.LIZ(pageData)) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                IFlowPageComponentFactory iFlowPageComponentFactory2 = (IFlowPageComponentFactory) it.next();
                List<InterfaceC1071980dtR> list = this.b;
                InterfaceC1071980dtR interfaceC1071980dtRLIZJ = iFlowPageComponentFactory2.LIZJ(this.a);
                if (interfaceC1071980dtRLIZJ != null) {
                    ((ArrayList) list).add(interfaceC1071980dtRLIZJ);
                }
            }
        }
    }

    @Override // X.InterfaceC1071970dtQ
    public final void onViewCreated(View view, Bundle bundle) {
        LIZIZ(new ALambdaS497S0200000_24(view, bundle, 3));
        ((C1663080tGp) CommonUtilsKt.LJJIJIIJI(C1663080tGp.class, this.a.getFragment())).e.LIZLLL(this.a.getFragment(), new C1166004aV(new ALambdaS908S0100000_24(this, 66)));
    }
}
