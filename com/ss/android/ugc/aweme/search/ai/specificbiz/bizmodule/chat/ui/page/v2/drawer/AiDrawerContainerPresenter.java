package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.drawer;

import X.C0Z7H;
import X.C0ZF3;
import X.C892850Ytc;
import X.InterfaceC893620Yur;
import android.app.Activity;
import android.content.Context;
import com.lynx.tasm.TemplateData;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.android.ugc.aweme.search.utils.SearchDynamicTools;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class AiDrawerContainerPresenter extends QPresenter implements C0Z7H {
    public C0ZF3 b;
    public CachalotContext c;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 825));
    public final C892850Ytc d = new InterfaceC893620Yur() { // from class: X.0Ytc
        @Override // X.InterfaceC893620Yur
        public final Map<String, Object> LIZIZ(Context context, C893960YvP dynamicData) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(dynamicData, "dynamicData");
            return new LinkedHashMap();
        }

        @Override // X.InterfaceC893620Yur
        public final Map<String, Object> LIZJ(DynamicCardContext cardContext, C893960YvP dynamicData) {
            Intrinsics.checkNotNullParameter(cardContext, "cardContext");
            Intrinsics.checkNotNullParameter(dynamicData, "dynamicData");
            return new LinkedHashMap();
        }

        @Override // X.InterfaceC893620Yur
        public final TemplateData LIZ(Context context, C893960YvP dynamicData) {
            String rawData;
            SearchDynamicPatch dynamicPatch;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(dynamicData, "dynamicData");
            DynamicCardData dynamicCardData = (DynamicCardData) C889670YoU.LIZ(dynamicData);
            Activity activity = null;
            if (dynamicCardData == null || (dynamicPatch = dynamicCardData.getDynamicPatch()) == null || (rawData = dynamicPatch.getRawData()) == null) {
                rawData = "";
            }
            TemplateData templateDataFromString = TemplateData.fromString(rawData);
            Intrinsics.checkNotNullExpressionValue(templateDataFromString, "fromString(...)");
            templateDataFromString.markConcurrent();
            if (dynamicCardData != null) {
                SearchDynamicTools searchDynamicTools = SearchDynamicTools.LIZ;
                SearchDynamicPatch dynamicPatch2 = dynamicCardData.getDynamicPatch();
                if (context instanceof Activity) {
                    activity = (Activity) context;
                }
                SearchDynamicTools.LJIJ(templateDataFromString, dynamicPatch2, activity);
                templateDataFromString.put("__isPreload", Boolean.FALSE);
                templateDataFromString.put("preIndex", -1);
                templateDataFromString.put("scrollIndex", -1);
                templateDataFromString.flush();
            }
            return templateDataFromString;
        }
    };

    @Override // X.C0Z7H
    public final boolean isViewValid() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00a2  */
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBind(com.ss.android.ugc.aweme.kiwi.model.QModel r7) {
        /*
            r6 = this;
            com.ss.android.ugc.aweme.kiwi.presenter.QContext r0 = r6.getQContext()
            com.ss.android.ugc.aweme.kiwi.ui.QUIManager r0 = r0.getUiManager()
            androidx.fragment.app.Fragment r0 = r0.getFragment()
            if (r0 == 0) goto La1
            androidx.fragment.app.FragmentActivity r4 = r0.getActivity()
            if (r4 == 0) goto La1
            X.0gRD r1 = X.C1169910gRO.LIZ(r4)
            java.lang.Class<X.0gPY> r0 = X.C1168770gPY.class
            X.0gRG r0 = r1.LIZLLL(r0)
            X.0gR7 r0 = (X.AbstractC1169740gR7) r0
            if (r0 == 0) goto L2a
            java.lang.Object r0 = r0.LIZLLL()
            X.0ZF3 r0 = (X.C0ZF3) r0
            if (r0 != 0) goto L32
        L2a:
            X.0ZET r1 = X.C900620ZEr.LIZ
            java.lang.String r0 = "search_ai_history"
            X.0ZF3 r0 = com.ss.ugc.android.cachalot.common.CachalotExtendsKt.LIZIZ(r1, r0, r4)
        L32:
            r6.b = r0
            java.lang.String r5 = "<set-?>"
            if (r0 == 0) goto La2
            com.ss.ugc.android.cachalot.core.CachalotContext r3 = r0.k
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            if (r3 == 0) goto La2
            r3.LJFF = r6
        L41:
            r6.c = r3
            if (r3 == 0) goto L51
            java.lang.Class<X.0Z7H> r2 = X.C0Z7H.class
            kotlin.jvm.internal.ALambdaS852S0100000_21 r1 = new kotlin.jvm.internal.ALambdaS852S0100000_21
            r0 = 826(0x33a, float:1.157E-42)
            r1.<init>(r6, r0)
            r3.LIZIZ(r2, r1)
        L51:
            com.ss.ugc.android.cachalot.core.CachalotContext r1 = r6.c
            if (r1 == 0) goto L62
            r0 = 59
            kotlin.jvm.internal.AFLambdaS379S0000000_21 r0 = kotlin.jvm.internal.AFLambdaS379S0000000_21.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS379S0000000_21 r0 = (kotlin.jvm.internal.AFLambdaS379S0000000_21) r0
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r5)
            r1.LJIIIIZZ = r0
        L62:
            kotlin.Lazy r0 = r6.a
            java.lang.Object r1 = r0.getValue()
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            if (r1 == 0) goto L73
            X.0ZF3 r0 = r6.b
            if (r0 == 0) goto L73
            r0.LJJ(r1)
        L73:
            com.ss.ugc.android.cachalot.core.CachalotContext r3 = r6.c
            if (r3 == 0) goto L83
            java.lang.Class<com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument> r2 = com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument.class
            kotlin.jvm.internal.ALambdaS546S0200000_21 r1 = new kotlin.jvm.internal.ALambdaS546S0200000_21
            r0 = 68
            r1.<init>(r6, r4, r0)
            r3.LIZIZ(r2, r1)
        L83:
            X.0ZF3 r0 = r6.b
            r1 = 0
            if (r0 == 0) goto L8b
            r0.LJJJJJL(r1)
        L8b:
            X.0ZF3 r0 = r6.b
            if (r0 == 0) goto L92
            r0.LJJIL(r1)
        L92:
            X.0ZF3 r2 = r6.b
            if (r2 == 0) goto La1
            X.0ZCc r1 = X.C899950ZCc.LIZ
            java.lang.String r0 = "aweme://lynxview/?surl=https%3A%2F%2Flf-dy-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2F1325%2Fgecko%2Fresource%2Fsearch_reactlynx_mono%2Fsearch_ai_popup_warning%2Fhistory%2Ftemplate.js&bundle=search_ai_popup_warning%2Fhistory%2Ftemplate.js&dynamic=1&group=search_reactlynx_mono&channel=search_reactlynx_mono&should_full_screen=1&user_domain_storage_keys=search_ai_settings&enable_new_style=1"
            X.0Z6o r0 = r1.LIZLLL(r0)
            r2.t(r0)
        La1:
            return
        La2:
            r3 = 0
            goto L41
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.drawer.AiDrawerContainerPresenter.onBind(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }
}
