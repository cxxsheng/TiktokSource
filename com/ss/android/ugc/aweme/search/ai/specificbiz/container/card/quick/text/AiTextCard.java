package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.text;

import X.AbstractC1206410hOG;
import X.C09CR;
import X.C0Z0Y;
import X.C1200500hEj;
import X.C1205590hMw;
import X.C1205660hN3;
import X.C1205890hNQ;
import X.C1206370hOC;
import X.C1207210hPY;
import X.C1207240hPb;
import X.C1207330hPk;
import X.C1208250hRE;
import X.InterfaceC1204930hLs;
import X.InterfaceC1207480hPz;
import X.InterfaceC1208540hRh;
import Y.ACListenerS39S0200000_26;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.search.ai.AiConversationSearchInfo;
import com.ss.android.ugc.aweme.search.ai.data.AiStatusRecordInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.monitor.AiCardRenderInfo;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes20.dex */
public final class AiTextCard extends AbstractC1206410hOG<C1207210hPY> implements InterfaceC1204930hLs {
    public Long o;
    public Long p;
    public final Lazy q;

    @Override // X.AbstractC1206410hOG
    public final QUIModule LJJLIL() {
        return new AiTextRootModule(C1206370hOC.LIZ(getContext()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1206410hOG, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onViewRecycled() throws JSONException {
        String str;
        C1207210hPY c1207210hPY;
        C1207330hPk c1207330hPkLJ;
        AiCardClientDataHolder aiCardClientDataHolder;
        super.onViewRecycled();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextCard: onViewRecycled ");
        C1207240hPb<T> c1207240hPb = this.j;
        if (c1207240hPb != 0 && (c1207210hPY = (C1207210hPY) c1207240hPb.c) != null && (c1207330hPkLJ = c1207210hPY.LJ()) != null && (aiCardClientDataHolder = c1207330hPkLJ.LIZ) != null) {
            str = aiCardClientDataHolder.c;
        } else {
            str = null;
        }
        sb.append(str);
        C1200500hEj.LJII("AiTextCard", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1204930hLs
    public final void LJIILIIL(List<C1205890hNQ> content) {
        C1208250hRE c1208250hRE;
        Intrinsics.checkNotNullParameter(content, "content");
        if (!((ArrayList) content).isEmpty() && (c1208250hRE = (C1208250hRE) this.q.getValue()) != null) {
            c1208250hRE.d.setValue(content);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final int onCardBindError(FeedStructModel model) {
        InterfaceC1208540hRh interfaceC1208540hRh;
        AiStatusRecordInfo aiStatusRecordInfoLJII;
        C1207210hPY c1207210hPY;
        C1207330hPk c1207330hPkLJ;
        AiCardClientDataHolder aiCardClientDataHolder;
        C1205590hMw c1205590hMwLIZIZ;
        C1207330hPk c1207330hPkLJ2;
        AiCardClientDataHolder aiCardClientDataHolder2;
        Intrinsics.checkNotNullParameter(model, "model");
        C1207240hPb<T> c1207240hPb = this.j;
        if (c1207240hPb != 0 && (interfaceC1208540hRh = c1207240hPb.l) != null) {
            AiCardRenderInfo aiCardRenderInfoLIZ = null;
            C1207210hPY c1207210hPY2 = (C1207210hPY) c1207240hPb.c;
            if (c1207210hPY2 != null && (c1207330hPkLJ2 = c1207210hPY2.LJ()) != null && (aiCardClientDataHolder2 = c1207330hPkLJ2.LIZ) != null) {
                aiStatusRecordInfoLJII = aiCardClientDataHolder2.LJII();
            } else {
                aiStatusRecordInfoLJII = null;
            }
            C1207240hPb<T> c1207240hPb2 = this.j;
            if (c1207240hPb2 != 0 && (c1207210hPY = (C1207210hPY) c1207240hPb2.c) != null && (c1207330hPkLJ = c1207210hPY.LJ()) != null && (aiCardClientDataHolder = c1207330hPkLJ.LIZ) != null && (c1205590hMwLIZIZ = aiCardClientDataHolder.LIZIZ()) != null) {
                aiCardRenderInfoLIZ = c1205590hMwLIZIZ.LIZ(model);
            }
            interfaceC1208540hRh.LJIIIZ(aiStatusRecordInfoLJII, 3, aiCardRenderInfoLIZ);
        }
        return super.onCardBindError(model);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1206410hOG, X.AbstractC1207230hPa
    public final void LJJLIIJ(C1207240hPb<C1207210hPY> model) {
        String strLIZ;
        boolean z;
        String str;
        C1207330hPk c1207330hPkLJ;
        AiCardClientDataHolder aiCardClientDataHolder;
        C1207330hPk c1207330hPkLJ2;
        AiCardClientDataHolder aiCardClientDataHolder2;
        AiStatusRecordInfo aiStatusRecordInfoLJII;
        AiCardRenderInfo aiCardRenderInfoLIZ;
        C1207210hPY c1207210hPY;
        C1207330hPk c1207330hPkLJ3;
        AiCardClientDataHolder aiCardClientDataHolder3;
        C1205590hMw c1205590hMwLIZIZ;
        C1207330hPk c1207330hPkLJ4;
        AiCardClientDataHolder aiCardClientDataHolder4;
        InterfaceC1207480hPz interfaceC1207480hPz;
        AiCardClientDataHolder aiCardClientDataHolderLJIJ;
        C1207210hPY c1207210hPY2;
        C1207330hPk c1207330hPkLJ5;
        List<C1205890hNQ> listLJFF;
        List<C1205890hNQ> listLJFF2;
        C1207330hPk c1207330hPkLJ6;
        AiConversationSearchInfo conversationInfo;
        Intrinsics.checkNotNullParameter(model, "model");
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1207210hPY c1207210hPY3 = model.c;
        if (c1207210hPY3 == null || (conversationInfo = c1207210hPY3.getConversationInfo()) == null || (strLIZ = conversationInfo.getSearchId()) == null) {
            strLIZ = model.LIZ();
        }
        boolean z2 = true;
        AiStatusRecordInfo aiStatusRecordInfoLJII2 = null;
        if (strLIZ != null && (interfaceC1207480hPz = model.g) != null && (aiCardClientDataHolderLJIJ = interfaceC1207480hPz.LJIJ(strLIZ, true)) != null) {
            C1207210hPY c1207210hPY4 = model.c;
            if (c1207210hPY4 != null && (c1207330hPkLJ6 = c1207210hPY4.LJ()) != null) {
                c1207330hPkLJ6.LIZ = aiCardClientDataHolderLJIJ;
            }
            C1207210hPY c1207210hPY5 = model.c;
            if (c1207210hPY5 != null && (listLJFF2 = c1207210hPY5.LJFF()) != null && listLJFF2.isEmpty()) {
                C1207210hPY c1207210hPY6 = model.c;
                List<String> listLIZJ = c1207210hPY6.LIZJ();
                if (listLIZJ == null) {
                    listLIZJ = CollectionsKt__CollectionsKt.emptyList();
                }
                c1207210hPY6.LIZIZ(C0Z0Y.LIZ(listLIZJ));
            }
            C1207210hPY c1207210hPY7 = model.c;
            if (c1207210hPY7 != null && (listLJFF = c1207210hPY7.LJFF()) != null && !listLJFF.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            InterfaceC1207480hPz interfaceC1207480hPz2 = model.g;
            if ((interfaceC1207480hPz2 == null || !interfaceC1207480hPz2.LJIILJJIL(aiCardClientDataHolderLJIJ, true)) && (c1207210hPY2 = model.c) != null && (c1207330hPkLJ5 = c1207210hPY2.LJ()) != null) {
                c1207330hPkLJ5.LIZIZ();
            }
        } else {
            z = false;
        }
        if (this.e > 1) {
            this.o = null;
            this.p = null;
        }
        InterfaceC1208540hRh interfaceC1208540hRh = model.l;
        if (interfaceC1208540hRh != null) {
            C1207210hPY c1207210hPY8 = model.c;
            if (c1207210hPY8 != null && (c1207330hPkLJ4 = c1207210hPY8.LJ()) != null && (aiCardClientDataHolder4 = c1207330hPkLJ4.LIZ) != null) {
                aiStatusRecordInfoLJII = aiCardClientDataHolder4.LJII();
            } else {
                aiStatusRecordInfoLJII = null;
            }
            C1207240hPb<T> c1207240hPb = this.j;
            if (c1207240hPb != 0 && (c1207210hPY = (C1207210hPY) c1207240hPb.c) != null && (c1207330hPkLJ3 = c1207210hPY.LJ()) != null && (aiCardClientDataHolder3 = c1207330hPkLJ3.LIZ) != null && (c1205590hMwLIZIZ = aiCardClientDataHolder3.LIZIZ()) != null) {
                aiCardRenderInfoLIZ = c1205590hMwLIZIZ.LIZ(model.d);
            } else {
                aiCardRenderInfoLIZ = null;
            }
            Long l = this.o;
            Long l2 = this.p;
            Long lValueOf = Long.valueOf(jCurrentTimeMillis);
            Boolean boolValueOf = Boolean.valueOf(z);
            if (this.e <= 1) {
                z2 = false;
            }
            interfaceC1208540hRh.LIZ(aiStatusRecordInfoLJII, aiCardRenderInfoLIZ, new C1205660hN3(l, l2, lValueOf, boolValueOf, Boolean.valueOf(z2)));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextCard: onBind thread=");
        sb.append(ThreadMethodProxy.currentThread().getName());
        sb.append(", ");
        C1207210hPY c1207210hPY9 = model.c;
        if (c1207210hPY9 != null && (c1207330hPkLJ2 = c1207210hPY9.LJ()) != null && (aiCardClientDataHolder2 = c1207330hPkLJ2.LIZ) != null) {
            str = aiCardClientDataHolder2.c;
        } else {
            str = null;
        }
        sb.append(str);
        C1200500hEj.LJII("AiTextCard", StringBuilderCache.release(sb));
        super.LJJLIIJ(model);
        InterfaceC1208540hRh interfaceC1208540hRh2 = model.l;
        if (interfaceC1208540hRh2 != null) {
            C1207210hPY c1207210hPY10 = model.c;
            if (c1207210hPY10 != null && (c1207330hPkLJ = c1207210hPY10.LJ()) != null && (aiCardClientDataHolder = c1207330hPkLJ.LIZ) != null) {
                aiStatusRecordInfoLJII2 = aiCardClientDataHolder.LJII();
            }
            interfaceC1208540hRh2.LJIIIIZZ(aiStatusRecordInfoLJII2);
        }
        View view = (View) this.g.getValue();
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS39S0200000_26(this, model, 22));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiTextCard(CachalotContext context, ViewGroup parent) {
        super(context, parent);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 638));
        if (Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), ThreadMethodProxy.currentThread())) {
            C1208250hRE c1208250hRE = (C1208250hRE) C09CR.LIZ(this.l, C1208250hRE.class);
            if (c1208250hRE != null) {
                c1208250hRE.cl1();
                return;
            }
            return;
        }
        SearchTool.LJII().post(new Runnable() { // from class: X.0hPf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1208250hRE c1208250hRE2 = (C1208250hRE) C09CR.LIZ(this.a.l, C1208250hRE.class);
                if (c1208250hRE2 != null) {
                    c1208250hRE2.cl1();
                }
            }
        });
    }
}
