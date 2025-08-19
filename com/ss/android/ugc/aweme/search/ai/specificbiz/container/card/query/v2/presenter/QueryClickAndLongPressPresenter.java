package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.presenter;

import X.C1197360h9f;
import X.C1200530hEm;
import X.C1201570hGS;
import X.C1202560hI3;
import X.C1206320hO7;
import X.C1206380hOD;
import X.C1207240hPb;
import X.C1207490hQ0;
import X.C1208070hQw;
import X.C1209780hTh;
import X.C896600Yzf;
import X.C942103fU;
import X.InterfaceC1203140hIz;
import X.InterfaceC1206070hNi;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.ai.EnterMobParams;
import com.ss.android.ugc.aweme.search.ai.module.DispatchTouchEventFrameLayout;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.selector.RichTextSpanInterceptNoTextView;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiViewModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.scene.AiContainerScene;
import com.ss.android.ugc.aweme.search.component.ui.event.SearchAiPageClickEvent;
import kotlin.Pair;

/* loaded from: classes20.dex */
public final class QueryClickAndLongPressPresenter extends BaseQueryCardPresenter {
    public final C1206320hO7 g;
    public RichTextSpanInterceptNoTextView h;
    public DispatchTouchEventFrameLayout i;
    public C1208070hQw j;
    public C1209780hTh k;
    public final QueryClickAndLongPressPresenter$queryLongClickCallback$1 l = new View.OnLongClickListener() { // from class: com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.presenter.QueryClickAndLongPressPresenter$queryLongClickCallback$1
        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                return LIZ(this, view);
            }
            OperateMonitor.onLongClick(view, QueryClickAndLongPressPresenter$queryLongClickCallback$1.class.getName());
            return LIZ(this, view);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:100:0x0219  */
        /* JADX WARN: Removed duplicated region for block: B:113:0x0243  */
        /* JADX WARN: Removed duplicated region for block: B:116:0x0276  */
        /* JADX WARN: Removed duplicated region for block: B:51:0x00f8  */
        /* JADX WARN: Removed duplicated region for block: B:57:0x0127  */
        /* JADX WARN: Removed duplicated region for block: B:60:0x014b  */
        /* JADX WARN: Removed duplicated region for block: B:63:0x0165  */
        /* JADX WARN: Removed duplicated region for block: B:97:0x0202 A[LOOP:1: B:95:0x01fc->B:97:0x0202, LOOP_END] */
        /* JADX WARN: Type inference failed for: r12v6, types: [T, android.view.View, android.widget.LinearLayout] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static boolean LIZ(com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.presenter.QueryClickAndLongPressPresenter$queryLongClickCallback$1 r31, android.view.View r32) {
            /*
                Method dump skipped, instructions count: 1539
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.presenter.QueryClickAndLongPressPresenter$queryLongClickCallback$1.LIZ(com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.presenter.QueryClickAndLongPressPresenter$queryLongClickCallback$1, android.view.View):boolean");
        }
    };

    /* JADX WARN: Type inference failed for: r0v0, types: [com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.presenter.QueryClickAndLongPressPresenter$queryLongClickCallback$1] */
    public QueryClickAndLongPressPresenter(C1206320hO7 c1206320hO7) {
        this.g = c1206320hO7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008c  */
    @Override // com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.presenter.BaseQueryCardPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Y(com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.viewmodule.QueryBindingStateViewModel.BindStat r5) {
        /*
            r4 = this;
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            int[] r1 = X.C1206290hO4.LIZ
            int r0 = r5.ordinal()
            r0 = r1[r0]
            r3 = 1
            if (r0 != r3) goto L89
            android.view.View r1 = r4.getView()
            r0 = 2131363539(0x7f0a06d3, float:1.834689E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.selector.RichTextSpanInterceptNoTextView r0 = (com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.selector.RichTextSpanInterceptNoTextView) r0
            r4.h = r0
            android.view.View r1 = r4.getView()
            r0 = 2131363532(0x7f0a06cc, float:1.8346875E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            com.ss.android.ugc.aweme.search.ai.module.DispatchTouchEventFrameLayout r1 = (com.ss.android.ugc.aweme.search.ai.module.DispatchTouchEventFrameLayout) r1
            r4.i = r1
            if (r1 == 0) goto L38
            X.0hOA r0 = new X.0hOA
            r0.<init>()
            r1.setOnDispatchTouchEventListener(r0)
        L38:
            X.0hO7 r0 = r4.g
            if (r0 == 0) goto L77
            boolean r0 = r0.LIZJ
            if (r0 != r3) goto L77
            com.ss.android.ugc.aweme.kiwi.model.QModel r0 = r4.b
            X.0hPb r0 = (X.C1207240hPb) r0
            r2 = 0
            if (r0 == 0) goto L8c
            X.0hPz r1 = r0.g
            if (r1 == 0) goto L8c
            T r0 = r0.c
            com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.SearchAiQueryData r0 = (com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.SearchAiQueryData) r0
            if (r0 == 0) goto L8a
            com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder r0 = r0.getLocalData()
        L55:
            boolean r0 = r1.LJIILJJIL(r0, r3)
            if (r0 != r3) goto L8c
            com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.selector.RichTextSpanInterceptNoTextView r2 = r4.h
            if (r2 == 0) goto L69
            Y.ACListenerS58S0100000_21 r1 = new Y.ACListenerS58S0100000_21
            r0 = 68
            r1.<init>(r4, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
        L69:
            com.ss.android.ugc.aweme.search.ai.module.DispatchTouchEventFrameLayout r2 = r4.i
            if (r2 == 0) goto L77
            Y.ACListenerS58S0100000_21 r1 = new Y.ACListenerS58S0100000_21
            r0 = 69
            r1.<init>(r4, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
        L77:
            com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.selector.RichTextSpanInterceptNoTextView r1 = r4.h
            if (r1 == 0) goto L80
            com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.presenter.QueryClickAndLongPressPresenter$queryLongClickCallback$1 r0 = r4.l
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(r1, r0)
        L80:
            com.ss.android.ugc.aweme.search.ai.module.DispatchTouchEventFrameLayout r1 = r4.i
            if (r1 == 0) goto L89
            com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.presenter.QueryClickAndLongPressPresenter$queryLongClickCallback$1 r0 = r4.l
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(r1, r0)
        L89:
            return
        L8a:
            r0 = r2
            goto L55
        L8c:
            com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.selector.RichTextSpanInterceptNoTextView r0 = r4.h
            if (r0 == 0) goto L93
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r0, r2)
        L93:
            com.ss.android.ugc.aweme.search.ai.module.DispatchTouchEventFrameLayout r0 = r4.i
            if (r0 == 0) goto L77
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r0, r2)
            goto L77
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.presenter.QueryClickAndLongPressPresenter.Y(com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.viewmodule.QueryBindingStateViewModel$BindStat):void");
    }

    public final void a0(AiCardClientDataHolder aiCardClientDataHolder) {
        C1202560hI3 c1202560hI3Yk1;
        SearchAiViewModel searchAiViewModelLJJJ;
        String str;
        C1197360h9f c1197360h9f;
        String enterFromSecond;
        String enterFrom;
        String str2;
        C896600Yzf c896600Yzf;
        C1201570hGS c1201570hGSLJJIIJZLJL;
        EnterMobParams enterMobParams;
        EnterMobParams enterMobParams2;
        InterfaceC1203140hIz interfaceC1203140hIz;
        String str3;
        C1197360h9f c1197360h9f2;
        C1200530hEm c1200530hEmLIZLLL;
        C1209780hTh c1209780hTh = this.k;
        if (c1209780hTh != null && c1209780hTh.LJII) {
            return;
        }
        InterfaceC1206070hNi interfaceC1206070hNiV = V();
        AiContainerScene aiContainerScene = null;
        if (interfaceC1206070hNiV != null && (c1200530hEmLIZLLL = interfaceC1206070hNiV.LIZLLL()) != null) {
            c1202560hI3Yk1 = c1200530hEmLIZLLL.Yk1();
        } else {
            c1202560hI3Yk1 = null;
        }
        if (C942103fU.LIZ) {
            C1207240hPb c1207240hPb = (C1207240hPb) this.b;
            if (c1207240hPb != null && (interfaceC1203140hIz = c1207240hPb.n) != null && !interfaceC1203140hIz.LJLIIL()) {
                if (aiCardClientDataHolder != null && (c1197360h9f2 = aiCardClientDataHolder.b) != null) {
                    str3 = c1197360h9f2.LJIILJJIL;
                } else {
                    str3 = null;
                }
                interfaceC1203140hIz.LJJLIIIJJIZ(str3);
            }
        } else {
            InterfaceC1206070hNi interfaceC1206070hNiV2 = V();
            if (interfaceC1206070hNiV2 != null && (searchAiViewModelLJJJ = interfaceC1206070hNiV2.LJJJ()) != null && !searchAiViewModelLJJJ.al1()) {
                MutableLiveData<String> mutableLiveData = searchAiViewModelLJJJ.f;
                if (aiCardClientDataHolder != null && (c1197360h9f = aiCardClientDataHolder.b) != null) {
                    str = c1197360h9f.LJIILJJIL;
                } else {
                    str = null;
                }
                mutableLiveData.setValue(str);
            }
        }
        SearchAiPageClickEvent searchAiPageClickEvent = new SearchAiPageClickEvent();
        searchAiPageClickEvent.LJLJL("click_query_underline");
        if (c1202560hI3Yk1 != null && (enterMobParams2 = c1202560hI3Yk1.LIZ) != null) {
            enterFromSecond = enterMobParams2.getEnterFromSecond();
        } else {
            enterFromSecond = null;
        }
        searchAiPageClickEvent.LJJJLL(enterFromSecond);
        if (c1202560hI3Yk1 != null && (enterMobParams = c1202560hI3Yk1.LIZ) != null) {
            enterFrom = enterMobParams.getEnterFrom();
        } else {
            enterFrom = null;
        }
        searchAiPageClickEvent.LJJIJIIJI(enterFrom);
        InterfaceC1206070hNi interfaceC1206070hNiV3 = V();
        if (interfaceC1206070hNiV3 != null && (c1201570hGSLJJIIJZLJL = interfaceC1206070hNiV3.LJJIIJZLJL()) != null) {
            str2 = c1201570hGSLJJIIJZLJL.c;
        } else {
            str2 = null;
        }
        searchAiPageClickEvent.LJJZ(str2);
        C1207240hPb c1207240hPb2 = (C1207240hPb) this.b;
        if (c1207240hPb2 != null && (c896600Yzf = c1207240hPb2.e) != null) {
            aiContainerScene = c896600Yzf.LIZIZ;
        }
        C1207490hQ0.LIZIZ(searchAiPageClickEvent, aiContainerScene);
        searchAiPageClickEvent.post();
    }

    public static Pair Z(RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView, C1206380hOD c1206380hOD, boolean z) {
        int i;
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(richTextSpanInterceptNoTextView, iArr);
        int i2 = iArr[0] + ((c1206380hOD.LIZJ + c1206380hOD.LIZLLL) / 2);
        int i3 = iArr[1];
        if (z) {
            i = c1206380hOD.LIZ;
        } else {
            i = c1206380hOD.LIZIZ;
        }
        return new Pair(Integer.valueOf(i2), Integer.valueOf(i3 + i));
    }
}
