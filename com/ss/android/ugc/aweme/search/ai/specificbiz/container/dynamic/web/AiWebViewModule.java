package com.ss.android.ugc.aweme.search.ai.specificbiz.container.dynamic.web;

import X.AbstractC1210290hUW;
import X.C0ZHL;
import X.C1205590hMw;
import X.C1205630hN0;
import X.C1205670hN4;
import X.C1214220har;
import X.C517530KBg;
import X.C778002u7;
import X.C874120YAt;
import X.C888020Ylp;
import X.C900590ZEo;
import X.InterfaceC1197390h9i;
import X.InterfaceC1208200hR9;
import X.InterfaceC1214210haq;
import X.InterfaceC884120YfX;
import X.InterfaceC891850Ys0;
import X.InterfaceC897020Z0v;
import Y.AObjectS159S0100000_21;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.ss.android.ugc.aweme.discover.webview.SearchWebViewContainer;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.operation.ShareType;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.monitor.AiCardRenderInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.stream.SearchAiStreamControlManageVM;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.data.AiDataHolderViewModel;
import com.ss.android.ugc.aweme.search.module.OperationType;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.SearchAiStreamControlVM;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class AiWebViewModule extends AbstractC1210290hUW {
    public final C778002u7 e;
    public boolean f;
    public String h;
    public JSONObject i;
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 669));
    public long j = -1;
    public final C1205630hN0 k = new C900590ZEo() { // from class: X.0hN0
        @Override // X.C900590ZEo, X.C0ZFA
        public final void LIZIZ(int i, int i2) throws JSONException {
            Integer numValueOf;
            View viewLJJIJL;
            View viewLJJIJL2;
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.b.j <= C333901Be.LIZ * 1000) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.b.I0().f, iArr);
            int i3 = iArr[1];
            InterfaceC891850Ys0<?> interfaceC891850Ys0K0 = this.b.K0();
            if (interfaceC891850Ys0K0 != null && (viewLJJIJL2 = interfaceC891850Ys0K0.LJJIJL()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewLJJIJL2, iArr);
            }
            jSONObject.put("containerOffset", C850710XIs.LIZLLL(i3 - iArr[1]));
            InterfaceC891850Ys0<?> interfaceC891850Ys0K02 = this.b.K0();
            if (interfaceC891850Ys0K02 != null && (viewLJJIJL = interfaceC891850Ys0K02.LJJIJL()) != null) {
                numValueOf = Integer.valueOf(C850710XIs.LIZLLL(viewLJJIJL.getHeight()));
            } else {
                numValueOf = null;
            }
            jSONObject.put("containerHeight", numValueOf);
            this.b.I0().LJIILJJIL("search_ai_webview_scroll", jSONObject, false);
            this.b.j = jCurrentTimeMillis;
        }
    };
    public final AiWebViewModule$aiCardEventSubscriber$1 l = new JsEventSubscriber() { // from class: com.ss.android.ugc.aweme.search.ai.specificbiz.container.dynamic.web.AiWebViewModule$aiCardEventSubscriber$1
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX WARN: Removed duplicated region for block: B:70:0x0145  */
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void onReceiveJsEvent(com.bytedance.ies.xbridge.event.Js2NativeEvent r11) {
            /*
                Method dump skipped, instructions count: 560
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.specificbiz.container.dynamic.web.AiWebViewModule$aiCardEventSubscriber$1.onReceiveJsEvent(com.bytedance.ies.xbridge.event.Js2NativeEvent):void");
        }
    };

    @Override // X.AbstractC1210290hUW, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onDestroy() {
        EventBusWrapper.unregister(this);
    }

    public final AiDataHolderViewModel J0() {
        FragmentActivity fragmentActivity;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragmentActivity = c0zhlB0.LIZJ) != null) {
            return C517530KBg.LIZ(fragmentActivity);
        }
        return null;
    }

    public final SearchAiStreamControlManageVM L0() {
        FragmentActivity fragmentActivity;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragmentActivity = c0zhlB0.LIZJ) != null) {
            return C888020Ylp.LIZ(fragmentActivity);
        }
        return null;
    }

    @Override // X.AbstractC1210290hUW, X.C1IWY
    public final void Ug() {
        C1214220har c1214220har;
        InterfaceC1214210haq interfaceC1214210haq;
        C778002u7 c778002u7 = this.e;
        if (c778002u7 != null && c778002u7.LIZ && (interfaceC1214210haq = (c1214220har = I0().f).c) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(c1214220har, interfaceC1214210haq.getView());
            c1214220har.c = null;
        }
    }

    public final InterfaceC891850Ys0<?> K0() {
        C874120YAt c874120YAt;
        Object next;
        C0ZHL c0zhlB0 = B0();
        Object obj = null;
        if (c0zhlB0 == null || (c874120YAt = c0zhlB0.LIZLLL) == null) {
            return null;
        }
        Iterator<T> it = c874120YAt.LIZIZ().iterator();
        while (true) {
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
        return (InterfaceC891850Ys0) obj;
    }

    @Override // X.AbstractC1210290hUW, X.C1IWY, X.InterfaceC887500Ykz
    public final void onViewRecycled() {
        AiCardClientDataHolder aiCardClientDataHolderCl1;
        AiDataHolderViewModel aiDataHolderViewModelJ0 = J0();
        if (aiDataHolderViewModelJ0 != null && (aiCardClientDataHolderCl1 = aiDataHolderViewModelJ0.cl1(I0().LJ(), false)) != null) {
            ((Map) aiCardClientDataHolderCl1.H.getValue()).put(I0().LJFF(), Integer.valueOf(I0().f.getHeight()));
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0hN0] */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.ss.android.ugc.aweme.search.ai.specificbiz.container.dynamic.web.AiWebViewModule$aiCardEventSubscriber$1] */
    public AiWebViewModule(C778002u7 c778002u7) {
        this.e = c778002u7;
    }

    @Override // X.AbstractC1210290hUW, X.C1IWY
    public final void Gr(ViewGroup.LayoutParams layoutParams) {
        AiDataHolderViewModel aiDataHolderViewModelJ0;
        AiCardClientDataHolder aiCardClientDataHolderCl1;
        if (layoutParams != null && (aiDataHolderViewModelJ0 = J0()) != null && (aiCardClientDataHolderCl1 = aiDataHolderViewModelJ0.cl1(I0().LJ(), false)) != null && layoutParams.height >= 0) {
            ((Map) aiCardClientDataHolderCl1.H.getValue()).put(I0().LJFF(), Integer.valueOf(layoutParams.height));
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C1205670hN4 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        I0().LJIILJJIL("aiChatNewRound", new JSONObject(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("timestamp", Long.valueOf(event.LIZ)))), true);
    }

    @Override // X.AbstractC1210290hUW, X.C1IWY, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        InterfaceC884120YfX interfaceC884120YfXLJJLIIIJJIZ;
        Intrinsics.checkNotNullParameter(v, "v");
        EventCenter.registerJsEventSubscriber("card_render_finish", this.l);
        EventCenter.registerJsEventSubscriber("ai_card_render_first_word", this.l);
        EventCenter.registerJsEventSubscriber("search_agent_status_change", this.l);
        EventCenter.registerJsEventSubscriber("search_ai_card_render_monitor", this.l);
        InterfaceC891850Ys0<?> interfaceC891850Ys0K0 = K0();
        if (interfaceC891850Ys0K0 != null && (interfaceC884120YfXLJJLIIIJJIZ = interfaceC891850Ys0K0.LJJLIIIJJIZ()) != null) {
            interfaceC884120YfXLJJLIIIJJIZ.LJIIIIZZ(this.k);
        }
    }

    @Override // X.AbstractC1210290hUW, X.C1IWY, android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        InterfaceC884120YfX interfaceC884120YfXLJJLIIIJJIZ;
        Intrinsics.checkNotNullParameter(v, "v");
        EventCenter.unregisterJsEventSubscriber("card_render_finish", this.l);
        EventCenter.unregisterJsEventSubscriber("ai_card_render_first_word", this.l);
        EventCenter.unregisterJsEventSubscriber("search_agent_status_change", this.l);
        EventCenter.unregisterJsEventSubscriber("search_ai_card_render_monitor", this.l);
        InterfaceC891850Ys0<?> interfaceC891850Ys0K0 = K0();
        if (interfaceC891850Ys0K0 != null && (interfaceC884120YfXLJJLIIIJJIZ = interfaceC891850Ys0K0.LJJLIIIJJIZ()) != null) {
            interfaceC884120YfXLJJLIIIJJIZ.LIZJ(this.k);
        }
    }

    @Override // X.AbstractC1210290hUW, X.C1IWY
    public final void EM(SearchWebViewContainer host) {
        Fragment fragment;
        C874120YAt c874120YAt;
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(host, "host");
        super.EM(host);
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragment = c0zhlB0.LIZIZ) != null) {
            C0ZHL c0zhlB02 = B0();
            if (c0zhlB02 != null && (c874120YAt = c0zhlB02.LIZLLL) != null) {
                Iterator<T> it = c874120YAt.LIZIZ().iterator();
                while (true) {
                    obj = null;
                    if (it.hasNext()) {
                        next = it.next();
                        if (next instanceof InterfaceC1197390h9i) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                if (next instanceof InterfaceC1197390h9i) {
                    obj = next;
                }
                InterfaceC897020Z0v interfaceC897020Z0v = (InterfaceC897020Z0v) obj;
                if (interfaceC897020Z0v != null) {
                    interfaceC897020Z0v.LLJJJ(fragment, new AObjectS159S0100000_21(this, 331));
                }
            }
            EventBusWrapper.register(this);
        }
    }

    @Override // X.AbstractC1210290hUW, X.C1IWY
    public final void onLoadFail(String str) {
        final String strOptString;
        final String str2;
        AiCardClientDataHolder aiCardClientDataHolderCl1;
        C1205590hMw c1205590hMwLIZIZ;
        AiCardRenderInfo aiCardRenderInfoLIZIZ;
        SearchTool.LJIILL("webview load failed");
        JSONObject jSONObject = this.i;
        if (jSONObject == null || (strOptString = jSONObject.optString("search_id")) == null || (str2 = this.h) == null) {
            return;
        }
        SearchTool.LJIILJJIL(new Runnable() { // from class: X.0hN9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SearchAiStreamControlVM searchAiStreamControlVMCl1;
                SearchAiStreamControlManageVM searchAiStreamControlManageVML0 = this.a.L0();
                if (searchAiStreamControlManageVML0 != null && (searchAiStreamControlVMCl1 = searchAiStreamControlManageVML0.cl1(strOptString)) != null) {
                    searchAiStreamControlVMCl1.LJIIIIZZ(str2, null);
                }
            }
        });
        AiDataHolderViewModel aiDataHolderViewModelJ0 = J0();
        if (aiDataHolderViewModelJ0 != null && (aiCardClientDataHolderCl1 = aiDataHolderViewModelJ0.cl1(strOptString, false)) != null && (c1205590hMwLIZIZ = aiCardClientDataHolderCl1.LIZIZ()) != null && (aiCardRenderInfoLIZIZ = c1205590hMwLIZIZ.LIZIZ(str2)) != null) {
            aiCardRenderInfoLIZIZ.setCard_render_status(5);
            if (str != null) {
                aiCardRenderInfoLIZIZ.setCard_render_status_info(str);
            }
        }
    }

    @Override // X.AbstractC1210290hUW, X.C1IWY
    public void onReceivedFeEvent(Js2NativeEvent event) {
        String string;
        C0ZHL c0zhlB0;
        C874120YAt c874120YAt;
        Object obj;
        Object next;
        InterfaceC1208200hR9 interfaceC1208200hR9;
        Intrinsics.checkNotNullParameter(event, "event");
        String eventName = event.getEventName();
        if (Intrinsics.areEqual(eventName, "search_ai_action_share")) {
            XReadableMap params = event.getParams();
            if (params != null && (string = params.getString("search_id")) != null && (c0zhlB0 = B0()) != null && (c874120YAt = c0zhlB0.LIZLLL) != null) {
                Iterator<T> it = c874120YAt.LIZIZ().iterator();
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
                if (interfaceC891850Ys0 != null && (interfaceC1208200hR9 = (InterfaceC1208200hR9) interfaceC891850Ys0.LLZLI(InterfaceC1208200hR9.class)) != null) {
                    interfaceC1208200hR9.LJIIJ(string, OperationType.SHARE, ShareType.SHARE_DIRECT);
                    return;
                }
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(eventName, "search_ai_canvas_in_map")) {
            return;
        }
        I0().f.getParent().requestDisallowInterceptTouchEvent(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0076  */
    @Override // X.C1210310hUY, X.InterfaceC892000YsF
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject LLFII(com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData r12, java.lang.String r13, org.json.JSONObject r14) {
        /*
            r11 = this;
            r5 = r13
            r11.h = r5
            r7 = r14
            r11.i = r7
            X.0ZHL r0 = r11.B0()
            r9 = 0
            if (r0 == 0) goto L78
            androidx.fragment.app.FragmentActivity r1 = r0.LIZJ
            if (r1 == 0) goto L78
            boolean r0 = X.C942103fU.LIZ
            if (r0 == 0) goto L6d
            X.0hJx r0 = X.C893550Yuk.LIZ(r1)
            if (r0 == 0) goto L76
            X.0hJG r2 = r0.b
        L1d:
            X.0ZHL r0 = r11.B0()
            if (r0 == 0) goto L6b
            com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig r0 = r0.LJ
            if (r0 == 0) goto L6b
            java.lang.String r0 = r0.LIZ
            if (r0 == 0) goto L6b
            com.ss.android.ugc.aweme.search.ai.specificbiz.scene.AiContainerScene r0 = X.C1206370hOC.LIZIZ(r0)
            if (r0 == 0) goto L6b
            java.lang.String r10 = X.C901150ZGs.LIZ(r0)
        L35:
            com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.data.AiDataHolderViewModel r3 = r11.J0()
            X.0ZHL r0 = r11.B0()
            if (r0 == 0) goto L69
            androidx.fragment.app.FragmentActivity r0 = r0.LIZJ
            if (r0 == 0) goto L69
            com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.AiTTSViewModel r4 = X.C1190700gyv.LIZ(r0)
        L47:
            kotlin.Lazy r0 = r11.g
            java.lang.Object r0 = r0.getValue()
            X.0hGy r0 = (X.C1201890hGy) r0
            if (r0 == 0) goto L67
            java.lang.String r6 = r0.b
        L53:
            X.0ZHL r0 = r11.B0()
            if (r0 == 0) goto L61
            androidx.fragment.app.FragmentActivity r0 = r0.LIZJ
            if (r0 == 0) goto L61
            X.0hLr r9 = X.C888160Ym3.LIZ(r0)
        L61:
            r8 = r12
            org.json.JSONObject r0 = X.C1204890hLo.LIZ(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return r0
        L67:
            r6 = r9
            goto L53
        L69:
            r4 = r9
            goto L47
        L6b:
            r10 = r9
            goto L35
        L6d:
            com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiViewModel r0 = X.C517580KBl.LIZ(r1)
            if (r0 == 0) goto L76
            X.0hJK r2 = r0.c
            goto L1d
        L76:
            r2 = r9
            goto L1d
        L78:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.specificbiz.container.dynamic.web.AiWebViewModule.LLFII(com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData, java.lang.String, org.json.JSONObject):org.json.JSONObject");
    }
}
