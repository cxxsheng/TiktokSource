package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.feedview;

import X.AbstractC1203350hJK;
import X.C013K;
import X.C0Z42;
import X.C0Z4V;
import X.C0ZHL;
import X.C1200500hEj;
import X.C1200530hEm;
import X.C1202260hHZ;
import X.C1202270hHa;
import X.C1202560hI3;
import X.C1204250hKm;
import X.C1205140hMD;
import X.C177400fR;
import X.C177700fU;
import X.C517580KBl;
import X.C854603Fl;
import X.C874120YAt;
import X.C888020Ylp;
import X.C888150Ym2;
import X.C895680YyB;
import X.C895690YyC;
import X.C898510Z6o;
import X.C899950ZCc;
import X.C938603ev;
import X.InterfaceC1201560hGR;
import X.InterfaceC1203780hK1;
import X.InterfaceC1203810hK4;
import X.InterfaceC1203970hKK;
import X.InterfaceC884120YfX;
import X.InterfaceC887880Ylb;
import X.InterfaceC891850Ys0;
import Y.AObjectS164S0100000_26;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAiOptContentAttachBottomExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAiRemoveCommendExperiment;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.stream.SearchAiStreamControlManageVM;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiHistoryViewModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.common.container.core.CachalotLayoutManager;
import com.ss.ugc.android.cachalot.common.container.core.FeedRecyclerView;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelper;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelperKt;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS499S0200000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* loaded from: classes20.dex */
public final class SearchAiLegacyFeedViewModule extends BaseModule implements InterfaceC1201560hGR {
    public static final int h = (int) C938603ev.LIZ(50);
    public final String d = "ChatFeedViewModule";
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 706));
    public final float f = C938603ev.LIZ(52);
    public final float g;

    public final void V0() {
        InterfaceC1203810hK4 interfaceC1203810hK4L0 = L0();
        if (interfaceC1203810hK4L0 != null) {
            interfaceC1203810hK4L0.LJLIIIL(666779);
        }
    }

    public final C1200530hEm M0() {
        FragmentActivity fragmentActivity;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragmentActivity = c0zhlB0.LIZJ) != null) {
            return C895680YyB.LIZ(fragmentActivity);
        }
        return null;
    }

    public final C1204250hKm N0() {
        FragmentActivity fragmentActivity;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragmentActivity = c0zhlB0.LIZJ) != null) {
            return C895690YyC.LIZ(fragmentActivity);
        }
        return null;
    }

    public final SearchAiViewModel P0() {
        FragmentActivity fragmentActivity;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragmentActivity = c0zhlB0.LIZJ) != null) {
            return C517580KBl.LIZ(fragmentActivity);
        }
        return null;
    }

    public SearchAiLegacyFeedViewModule() {
        int i = C177400fR.LIZ;
        this.g = C938603ev.LIZ(C177400fR.LIZ);
    }

    public final InterfaceC1203810hK4 L0() {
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
                if (next instanceof InterfaceC1203810hK4) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof InterfaceC1203810hK4) {
            obj = next;
        }
        return (InterfaceC1203810hK4) obj;
    }

    public final C898510Z6o O0() {
        C874120YAt c874120YAt;
        Object next;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 == null || (c874120YAt = c0zhlB0.LIZLLL) == null) {
            return null;
        }
        Iterator<T> it = c874120YAt.LIZIZ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC887880Ylb) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof InterfaceC887880Ylb)) {
            next = null;
        }
        InterfaceC887880Ylb interfaceC887880Ylb = (InterfaceC887880Ylb) next;
        if (interfaceC887880Ylb == null) {
            return null;
        }
        return interfaceC887880Ylb.h();
    }

    public final void Q0() {
        InterfaceC1203810hK4 interfaceC1203810hK4L0;
        C1205140hMD c1205140hMD;
        InterfaceC1203780hK1 interfaceC1203780hK1LJ;
        AiCardClientDataHolder aiCardClientDataHolderLJLJLJ;
        C0Z4V c0z4v = (C0Z4V) this.e.getValue();
        if ((c0z4v == null || (c1205140hMD = c0z4v.b) == null || (interfaceC1203780hK1LJ = c1205140hMD.LJ()) == null || (aiCardClientDataHolderLJLJLJ = interfaceC1203780hK1LJ.LJLJLJ()) == null || aiCardClientDataHolderLJLJLJ.r) && (interfaceC1203810hK4L0 = L0()) != null) {
            interfaceC1203810hK4L0.LJJIIJ(C899950ZCc.LIZ.LIZLLL(K0(false)));
        }
    }

    public final boolean S0() {
        boolean zBl1;
        SearchAiViewModel searchAiViewModelP0 = P0();
        if (searchAiViewModelP0 != null) {
            zBl1 = searchAiViewModelP0.bl1();
        } else {
            zBl1 = false;
        }
        if (!SearchAiRemoveCommendExperiment.LIZ() || !((Boolean) SearchAiOptContentAttachBottomExperiment.LIZ.getValue()).booleanValue() || zBl1) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1202020hHB
    public final void LJZL() {
        List<FeedStructModel> flatList;
        String asString;
        C898510Z6o c898510Z6oO0;
        FlatFeedModelToListHelper flatFeedModelToListHelperLJIIIIZZ;
        JsonObject jsonObjectLIZ;
        JsonElement jsonElement;
        C898510Z6o c898510Z6oO02 = O0();
        if (c898510Z6oO02 != null && (flatList = c898510Z6oO02.getFlatList()) != null) {
            for (FeedStructModel feedStructModel : flatList) {
                RenderInfoItem renderInfoItem = feedStructModel.getRenderInfoItem();
                if (renderInfoItem != null && (jsonObjectLIZ = renderInfoItem.LIZ()) != null && (jsonElement = jsonObjectLIZ.get("schema")) != null) {
                    asString = jsonElement.getAsString();
                } else {
                    asString = null;
                }
                if (C0Z42.LIZ(asString) && (c898510Z6oO0 = O0()) != null && (flatFeedModelToListHelperLJIIIIZZ = FlatFeedModelToListHelperKt.LJIIIIZZ(c898510Z6oO0)) != null) {
                    flatFeedModelToListHelperLJIIIIZZ.LJIILL(feedStructModel);
                }
            }
        }
        InterfaceC1203810hK4 interfaceC1203810hK4L0 = L0();
        if (interfaceC1203810hK4L0 != null) {
            interfaceC1203810hK4L0.r(666981);
        }
    }

    @Override // X.InterfaceC1201560hGR
    public final void S() {
        C874120YAt c874120YAt;
        Object obj;
        Object next;
        C898510Z6o c898510Z6oLJIIIIZZ = C899950ZCc.LIZ.LJIIIIZZ(666369, "", null, 1, 0, 999668, null, null);
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (c874120YAt = c0zhlB0.LIZLLL) != null) {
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
            if (interfaceC891850Ys0 != null) {
                interfaceC891850Ys0.LJJIIJ(c898510Z6oLJIIIIZZ);
            }
        }
    }

    @Override // X.InterfaceC1201560hGR
    public final void k0() {
        List<FeedStructModel> flatList;
        JsonObject jsonObjectLIZ;
        JsonElement jsonElement;
        C898510Z6o c898510Z6oO0;
        FlatFeedModelToListHelper flatFeedModelToListHelperLJIIIIZZ;
        C898510Z6o c898510Z6oO02 = O0();
        if (c898510Z6oO02 != null && (flatList = c898510Z6oO02.getFlatList()) != null) {
            for (FeedStructModel feedStructModel : flatList) {
                RenderInfoItem renderInfoItem = feedStructModel.getRenderInfoItem();
                if (renderInfoItem != null && (jsonObjectLIZ = renderInfoItem.LIZ()) != null && (jsonElement = jsonObjectLIZ.get("type")) != null && jsonElement.getAsInt() == 999668 && (c898510Z6oO0 = O0()) != null && (flatFeedModelToListHelperLJIIIIZZ = FlatFeedModelToListHelperKt.LJIIIIZZ(c898510Z6oO0)) != null) {
                    flatFeedModelToListHelperLJIIIIZZ.LJIILL(feedStructModel);
                }
            }
        }
    }

    public final void J0() {
        C0ZHL c0zhlB0;
        C874120YAt c874120YAt;
        Object obj;
        Object next;
        final View viewLJJIJL;
        if (!SearchAiRemoveCommendExperiment.LIZ() || !((Boolean) SearchAiOptContentAttachBottomExperiment.LIZ.getValue()).booleanValue()) {
            return;
        }
        SearchAiViewModel searchAiViewModelP0 = P0();
        if ((searchAiViewModelP0 == null || !searchAiViewModelP0.bl1()) && (c0zhlB0 = B0()) != null && (c874120YAt = c0zhlB0.LIZLLL) != null) {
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
            if (interfaceC891850Ys0 != null && (viewLJJIJL = interfaceC891850Ys0.LJJIJL()) != null && (viewLJJIJL instanceof FeedRecyclerView)) {
                FeedRecyclerView feedRecyclerView = (FeedRecyclerView) viewLJJIJL;
                if (feedRecyclerView.getLayoutManager() instanceof CachalotLayoutManager) {
                    feedRecyclerView.LJIIL();
                    RecyclerView.LayoutManager layoutManager = feedRecyclerView.getLayoutManager();
                    Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type com.ss.ugc.android.cachalot.common.container.core.CachalotLayoutManager");
                    CachalotLayoutManager cachalotLayoutManager = (CachalotLayoutManager) layoutManager;
                    Runnable runnable = new Runnable() { // from class: X.0hK0
                        public CallbackRunnable _d_p;

                        /* JADX WARN: Removed duplicated region for block: B:25:0x0092  */
                        /* JADX WARN: Removed duplicated region for block: B:28:0x00a6  */
                        /* JADX WARN: Removed duplicated region for block: B:34:0x00c6  */
                        /* JADX WARN: Removed duplicated region for block: B:35:0x00c8  */
                        /* JADX WARN: Removed duplicated region for block: B:36:0x00eb  */
                        /* JADX WARN: Removed duplicated region for block: B:51:0x015c  */
                        /* JADX WARN: Removed duplicated region for block: B:52:0x015f  */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void run() {
                            /*
                                Method dump skipped, instructions count: 364
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1203770hK0.run():void");
                        }
                    };
                    cachalotLayoutManager.getClass();
                    cachalotLayoutManager.b.add(runnable);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x00f6  */
    @Override // X.InterfaceC1201560hGR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJ() {
        /*
            r6 = this;
            X.0Z6o r0 = r6.O0()
            if (r0 == 0) goto Lf3
            java.util.List r0 = r0.getFlatList()
            if (r0 == 0) goto Lf3
            java.lang.Object r0 = kotlin.collections.CollectionsKt.lastOrNull(r0)
            com.ss.ugc.android.cachalot.core.model.FeedStructModel r0 = (com.ss.ugc.android.cachalot.core.model.FeedStructModel) r0
            if (r0 == 0) goto Lf3
            com.ss.ugc.android.cachalot.core.model.RenderInfoItem r0 = r0.getRenderInfoItem()
            java.lang.String r5 = "schema"
            r4 = 0
            if (r0 == 0) goto Lfd
            com.google.gson.JsonObject r0 = r0.LIZ()
            if (r0 == 0) goto Lfd
            com.google.gson.JsonElement r0 = r0.get(r5)
            if (r0 == 0) goto Lfd
            java.lang.String r0 = r0.getAsString()
        L2d:
            boolean r0 = X.C0Z42.LIZ(r0)
            if (r0 != 0) goto Lf3
            X.0hK4 r2 = r6.L0()
            if (r2 == 0) goto L47
            X.0ZCc r1 = X.C899950ZCc.LIZ
            r0 = 1
            java.lang.String r0 = r6.K0(r0)
            X.0Z6o r0 = r1.LIZLLL(r0)
            r2.LJJIIJ(r0)
        L47:
            X.0ZHL r0 = r6.B0()
            if (r0 == 0) goto Lf3
            X.0YAt r0 = r0.LIZLLL
            if (r0 == 0) goto Lf3
            java.util.List r0 = r0.LIZIZ()
            java.util.Iterator r2 = r0.iterator()
        L59:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lfa
            java.lang.Object r1 = r2.next()
            boolean r0 = r1 instanceof X.InterfaceC891850Ys0
            if (r0 == 0) goto L59
        L67:
            boolean r0 = r1 instanceof X.InterfaceC891850Ys0
            if (r0 != 0) goto L6c
            r1 = r4
        L6c:
            X.0Ys0 r1 = (X.InterfaceC891850Ys0) r1
            if (r1 == 0) goto Lf3
            android.view.View r0 = r1.LJJIJL()
            if (r0 == 0) goto Lf3
            X.0Z6o r0 = r6.O0()
            if (r0 == 0) goto Lf3
            java.util.List r0 = r0.getFlatList()
            if (r0 == 0) goto Lf3
            java.lang.Object r3 = kotlin.collections.CollectionsKt.lastOrNull(r0)
            com.ss.ugc.android.cachalot.core.model.FeedStructModel r3 = (com.ss.ugc.android.cachalot.core.model.FeedStructModel) r3
            if (r3 == 0) goto Lf3
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "doSmoothScrollToBottom: type-"
            r1.append(r0)
            com.ss.ugc.android.cachalot.core.model.RenderInfoItem r0 = r3.getRenderInfoItem()
            if (r0 == 0) goto Lf8
            com.google.gson.JsonObject r0 = r0.LIZ()
            if (r0 == 0) goto Lf8
            com.google.gson.JsonElement r0 = r0.get(r5)
            if (r0 == 0) goto Lf8
            java.lang.String r0 = r0.getAsString()
        La9:
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.0ZHL r0 = r6.B0()
            if (r0 == 0) goto Lf6
            X.0YAt r0 = r0.LIZLLL
            if (r0 == 0) goto Lf6
            java.util.List r0 = r0.LIZIZ()
            java.util.Iterator r2 = r0.iterator()
        Lc1:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lf4
            java.lang.Object r1 = r2.next()
            boolean r0 = r1 instanceof X.InterfaceC891850Ys0
            if (r0 == 0) goto Lc1
        Lcf:
            boolean r0 = r1 instanceof X.InterfaceC891850Ys0
            if (r0 == 0) goto Ld4
            r4 = r1
        Ld4:
            X.0Ys0 r4 = (X.InterfaceC891850Ys0) r4
            if (r4 == 0) goto Lf6
            android.view.View r0 = r4.LJJIJL()
            if (r0 == 0) goto Lf6
            int r1 = r0.getHeight()
        Le2:
            r0 = 70
            float r0 = X.C938603ev.LIZ(r0)
            int r0 = (int) r0
            int r1 = r1 - r0
            X.0hK4 r0 = r6.L0()
            if (r0 == 0) goto Lf3
            r0.LJJIJIIJI(r3, r1)
        Lf3:
            return
        Lf4:
            r1 = r4
            goto Lcf
        Lf6:
            r1 = 0
            goto Le2
        Lf8:
            r0 = r4
            goto La9
        Lfa:
            r1 = r4
            goto L67
        Lfd:
            r0 = r4
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.feedview.SearchAiLegacyFeedViewModule.LLJ():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void T0() {
        /*
            r4 = this;
            X.0ZHL r0 = r4.B0()
            r3 = 0
            if (r0 == 0) goto L88
            X.0YAt r0 = r0.LIZLLL
            if (r0 == 0) goto L88
            java.util.List r0 = r0.LIZIZ()
            java.util.Iterator r2 = r0.iterator()
        L13:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L86
            java.lang.Object r1 = r2.next()
            boolean r0 = r1 instanceof X.InterfaceC891850Ys0
            if (r0 == 0) goto L13
        L21:
            boolean r0 = r1 instanceof X.InterfaceC891850Ys0
            if (r0 != 0) goto L26
            r1 = r3
        L26:
            X.0Ys0 r1 = (X.InterfaceC891850Ys0) r1
            if (r1 == 0) goto L88
            X.0Z0q r1 = r1.a0()
        L2e:
            boolean r0 = r1 instanceof X.InterfaceC898280Z5r
            if (r0 == 0) goto L35
            r3 = r1
            X.0Z5r r3 = (X.InterfaceC898280Z5r) r3
        L35:
            com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiViewModel r0 = r4.P0()
            r2 = 0
            if (r0 == 0) goto L57
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.D
            if (r0 == 0) goto L57
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L57
            if (r3 == 0) goto L56
            com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.feedview.SearchAiLegacyFeedViewModule$lastCardListener$1 r0 = new com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.feedview.SearchAiLegacyFeedViewModule$lastCardListener$1
            r0.<init>(r4)
            r3.o(r0)
        L56:
            return
        L57:
            if (r3 == 0) goto L56
            int r0 = r3.getItemCount()
            int r0 = r0 + (-1)
            android.view.View r0 = r3.findViewByPosition(r0)
            if (r0 == 0) goto L84
            int r1 = r0.getBottom()
        L69:
            androidx.recyclerview.widget.RecyclerView r0 = r3.getRecyclerView()
            if (r0 == 0) goto L82
            int r0 = r0.getBottom()
        L73:
            int r1 = r1 - r0
            if (r1 <= 0) goto L56
            r3.smoothScrollBy(r2, r1)
            com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.feedview.SearchAiLegacyFeedViewModule$lastCardListener$2$1 r0 = new com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.feedview.SearchAiLegacyFeedViewModule$lastCardListener$2$1
            r0.<init>(r4)
            r3.o(r0)
            return
        L82:
            r0 = 0
            goto L73
        L84:
            r1 = 0
            goto L69
        L86:
            r1 = r3
            goto L21
        L88:
            r1 = r3
            goto L2e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.feedview.SearchAiLegacyFeedViewModule.T0():void");
    }

    public final void U0() {
        C874120YAt c874120YAt;
        Object obj;
        Object next;
        List<CachalotCard<?>> listLLZZZZ;
        Object next2;
        C874120YAt c874120YAt2;
        Object next3;
        InterfaceC884120YfX interfaceC884120YfXLJJLIIIJJIZ;
        JsonObject jsonObjectLIZ;
        JsonElement jsonElement;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (c874120YAt = c0zhlB0.LIZLLL) != null) {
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
            if (!(next instanceof InterfaceC891850Ys0)) {
                next = null;
            }
            InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) next;
            if (interfaceC891850Ys0 != null && (listLLZZZZ = interfaceC891850Ys0.LLZZZZ()) != null) {
                Iterator<T> it2 = listLLZZZZ.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next2 = it2.next();
                        RenderInfoItem renderInfo = ((CachalotCard) next2).getRenderInfo();
                        if (renderInfo != null && (jsonObjectLIZ = renderInfo.LIZ()) != null && (jsonElement = jsonObjectLIZ.get("type")) != null && jsonElement.getAsInt() == 999666) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                CachalotCard cachalotCard = (CachalotCard) next2;
                if (cachalotCard != null) {
                    int cardBottom = cachalotCard.getCardBottom();
                    String str = this.d;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("scrollAnswerCardToTop cardBottom ");
                    sb.append(cardBottom);
                    C1200500hEj.LIZIZ(str, StringBuilderCache.release(sb));
                    C0ZHL c0zhlB02 = B0();
                    if (c0zhlB02 != null && (c874120YAt2 = c0zhlB02.LIZLLL) != null) {
                        Iterator<T> it3 = c874120YAt2.LIZIZ().iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                next3 = it3.next();
                                if (next3 instanceof InterfaceC891850Ys0) {
                                    break;
                                }
                            } else {
                                next3 = null;
                                break;
                            }
                        }
                        if (next3 instanceof InterfaceC891850Ys0) {
                            obj = next3;
                        }
                        InterfaceC891850Ys0 interfaceC891850Ys02 = (InterfaceC891850Ys0) obj;
                        if (interfaceC891850Ys02 != null && (interfaceC884120YfXLJJLIIIJJIZ = interfaceC891850Ys02.LJJLIIIJJIZ()) != null) {
                            interfaceC884120YfXLJJLIIIJJIZ.LLZLI(cachalotCard.getModel(), -cardBottom);
                        }
                    }
                }
            }
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.feedview.SearchAiLegacyFeedViewModule$onViewCreated$1", f = "SearchAiLegacyFeedViewModule.kt", i = {}, l = {133}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.feedview.SearchAiLegacyFeedViewModule$onViewCreated$1, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SearchAiLegacyFeedViewModule.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                MainCoroutineDispatcher main = Dispatchers.getMain();
                C03521 c03521 = new C03521(SearchAiLegacyFeedViewModule.this, null);
                this.label = 1;
                if (BuildersKt.withContext(main, c03521, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.feedview.SearchAiLegacyFeedViewModule$onViewCreated$1$1", f = "SearchAiLegacyFeedViewModule.kt", i = {}, l = {139}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.feedview.SearchAiLegacyFeedViewModule$onViewCreated$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes20.dex */
        public static final class C03521 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public int label;
            public final /* synthetic */ SearchAiLegacyFeedViewModule this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03521(SearchAiLegacyFeedViewModule searchAiLegacyFeedViewModule, Continuation<? super C03521> continuation) {
                super(2, continuation);
                this.this$0 = searchAiLegacyFeedViewModule;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C03521(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Fragment fragment;
                SearchAiViewModel searchAiViewModelP0;
                AbstractC1203350hJK abstractC1203350hJK;
                C1202560hI3 c1202560hI3Yk1;
                SearchAiHistoryViewModel searchAiHistoryViewModelZk1;
                NextLiveData<Boolean> nextLiveData;
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i != 0) {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    C1204250hKm c1204250hKmN0 = this.this$0.N0();
                    if (c1204250hKmN0 != null) {
                        c1204250hKmN0.Zk1();
                    }
                    C0ZHL c0zhlB0 = this.this$0.B0();
                    if (c0zhlB0 != null && (fragment = c0zhlB0.LIZIZ) != null && C888150Ym2.LIZIZ(fragment)) {
                        SearchAiLegacyFeedViewModule searchAiLegacyFeedViewModule = this.this$0;
                        boolean z = C177700fU.LIZ;
                        boolean z2 = !C177700fU.LIZ;
                        this.label = 1;
                        if (searchAiLegacyFeedViewModule.R0(z2, false, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        return Unit.INSTANCE;
                    }
                }
                SearchAiViewModel searchAiViewModelP02 = this.this$0.P0();
                if (searchAiViewModelP02 != null && (searchAiHistoryViewModelZk1 = searchAiViewModelP02.Zk1()) != null && (nextLiveData = searchAiHistoryViewModelZk1.a) != null) {
                    nextLiveData.setValue(Boxing.boxBoolean(true));
                }
                C1204250hKm c1204250hKmN02 = this.this$0.N0();
                if (c1204250hKmN02 != null) {
                    C1200530hEm c1200530hEmM0 = this.this$0.M0();
                    if (c1200530hEmM0 != null) {
                        c1202560hI3Yk1 = c1200530hEmM0.Yk1();
                    } else {
                        c1202560hI3Yk1 = null;
                    }
                    c1204250hKmN02.Yk1(c1202560hI3Yk1);
                }
                C0ZHL c0zhlB02 = this.this$0.B0();
                if (c0zhlB02 != null && c0zhlB02.LIZJ != null && (searchAiViewModelP0 = this.this$0.P0()) != null && (abstractC1203350hJK = searchAiViewModelP0.c) != null) {
                    abstractC1203350hJK.LJIIIZ();
                }
                return Unit.INSTANCE;
            }
        }
    }

    @Override // X.InterfaceC1201560hGR
    public final Object K(Continuation continuation) {
        C874120YAt c874120YAt;
        Object obj;
        Object next;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (c874120YAt = c0zhlB0.LIZLLL) != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
                obj = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof InterfaceC1203810hK4) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next instanceof InterfaceC1203810hK4) {
                obj = next;
            }
            InterfaceC1203810hK4 interfaceC1203810hK4 = (InterfaceC1203810hK4) obj;
            if (interfaceC1203810hK4 != null) {
                interfaceC1203810hK4.resetData();
            }
        }
        Object objR0 = R0(false, true, continuation);
        if (objR0 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objR0;
        }
        return Unit.INSTANCE;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<String> mutableLiveData2;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        SearchAiViewModel searchAiViewModelP0 = P0();
        if (searchAiViewModelP0 != null && (mutableLiveData2 = searchAiViewModelP0.f) != null) {
            mutableLiveData2.observe(moduleContext.LIZIZ, new C854603Fl(new ALambdaS499S0200000_26(this, moduleContext, 56)));
        }
        SearchAiViewModel searchAiViewModelP02 = P0();
        if (searchAiViewModelP02 != null && (mutableLiveData = searchAiViewModelP02.D) != null) {
            mutableLiveData.observe(moduleContext.LIZIZ, new C854603Fl(new ALambdaS499S0200000_26(moduleContext, this, 57)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void I0(boolean r7) {
        /*
            r6 = this;
            r6.Q0()
            X.0ZHL r0 = r6.B0()
            r5 = 0
            if (r0 == 0) goto La7
            X.0YAt r0 = r0.LIZLLL
            if (r0 == 0) goto La7
            java.util.List r0 = r0.LIZIZ()
            java.util.Iterator r2 = r0.iterator()
        L16:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto La4
            java.lang.Object r1 = r2.next()
            boolean r0 = r1 instanceof X.InterfaceC891850Ys0
            if (r0 == 0) goto L16
        L24:
            boolean r0 = r1 instanceof X.InterfaceC891850Ys0
            if (r0 != 0) goto L29
            r1 = r5
        L29:
            X.0Ys0 r1 = (X.InterfaceC891850Ys0) r1
            if (r1 == 0) goto La7
            android.view.View r0 = r1.LJJIJL()
            if (r0 == 0) goto La7
            int r4 = r0.getHeight()
        L37:
            int r0 = com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.feedview.SearchAiLegacyFeedViewModule.h
            int r4 = r4 - r0
            X.0Z6o r0 = r6.O0()
            if (r0 == 0) goto La1
            java.util.List r0 = r0.getFlatList()
            if (r0 == 0) goto La1
            java.util.Iterator r3 = r0.iterator()
        L4a:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto La1
            java.lang.Object r2 = r3.next()
            com.ss.ugc.android.cachalot.core.model.FeedStructModel r2 = (com.ss.ugc.android.cachalot.core.model.FeedStructModel) r2
            com.ss.ugc.android.cachalot.core.model.RenderInfoItem r0 = r2.getRenderInfoItem()
            if (r0 == 0) goto La2
            com.google.gson.JsonObject r1 = r0.LIZ()
            if (r1 == 0) goto La2
            java.lang.String r0 = "schema"
            com.google.gson.JsonElement r0 = r1.get(r0)
            if (r0 == 0) goto La2
            java.lang.String r0 = r0.getAsString()
        L6e:
            boolean r0 = X.C0Z42.LIZ(r0)
            if (r0 == 0) goto L4a
            X.0hK4 r0 = r6.L0()
            if (r0 == 0) goto L7d
            r0.LJJIJIIJI(r2, r4)
        L7d:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.search.abtest.experiment.SearchAiSkipFirstLoadErrorExperiment.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L93
            X.0hIP r0 = new X.0hIP
            r0.<init>()
            com.ss.android.ugc.aweme.base.utils.ThreadUtils.runOnUiThread(r0)
        L93:
            if (r7 == 0) goto La1
            android.os.Handler r1 = com.ss.android.ugc.aweme.search.utils.SearchTool.LJII()
            com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.feedview.SearchAiLegacyFeedViewModule$attachSugCarToBottom$1$1 r0 = new com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.feedview.SearchAiLegacyFeedViewModule$attachSugCarToBottom$1$1
            r0.<init>()
            r1.post(r0)
        La1:
            return
        La2:
            r0 = r5
            goto L6e
        La4:
            r1 = r5
            goto L24
        La7:
            r4 = 0
            goto L37
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.feedview.SearchAiLegacyFeedViewModule.I0(boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String K0(boolean r10) {
        /*
            r9 = this;
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.search.ai.specificbiz.abtest.SearchAiSchemaConfig.LIZIZ
            java.lang.Object r0 = r0.getValue()
            X.0hKP r0 = (X.C1204020hKP) r0
            java.lang.String r7 = r0.LIZ()
            if (r7 != 0) goto L10
            java.lang.String r7 = ""
        L10:
            boolean r0 = X.C229400np.LIZ
            java.lang.String r6 = "1"
            java.lang.String r8 = "0"
            if (r0 == 0) goto L7f
            r5 = r6
        L19:
            X.0ZHL r0 = r9.B0()
            r4 = 1
            if (r0 == 0) goto L7d
            X.0YAt r0 = r0.LIZLLL
            if (r0 == 0) goto L7d
            java.util.List r0 = r0.LIZIZ()
            java.util.Iterator r3 = r0.iterator()
        L2c:
            boolean r0 = r3.hasNext()
            r2 = 0
            if (r0 == 0) goto L7b
            java.lang.Object r1 = r3.next()
            boolean r0 = r1 instanceof X.InterfaceC1203970hKK
            if (r0 == 0) goto L2c
        L3b:
            boolean r0 = r1 instanceof X.InterfaceC1203970hKK
            if (r0 == 0) goto L40
            r2 = r1
        L40:
            X.0hKK r2 = (X.InterfaceC1203970hKK) r2
            if (r2 == 0) goto L7d
            boolean r0 = r2.z()
            if (r0 != r4) goto L7d
        L4a:
            int r0 = r7.length()
            if (r0 <= 0) goto L81
            X.0nU4 r2 = new X.0nU4
            r2.<init>(r7)
            java.lang.String r0 = "isHasLocalHistoryStorage"
            r2.LIZLLL(r0, r6)
            java.lang.String r0 = "AIGCHomePageOnboarding"
            r2.LIZLLL(r0, r5)
            java.lang.String r1 = "isRemoveRecommend"
            if (r10 == 0) goto L70
            r2.LIZIZ(r1, r4)
        L66:
            java.lang.String r1 = r2.LJ()
            java.lang.String r0 = "build(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        L70:
            boolean r0 = com.ss.android.ugc.aweme.search.abtest.experiment.SearchAiRemoveCommendExperiment.LIZ()
            if (r0 != 0) goto L77
            r4 = -1
        L77:
            r2.LIZIZ(r1, r4)
            goto L66
        L7b:
            r1 = r2
            goto L3b
        L7d:
            r6 = r8
            goto L4a
        L7f:
            r5 = r8
            goto L19
        L81:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.feedview.SearchAiLegacyFeedViewModule.K0(boolean):java.lang.String");
    }

    @Override // X.InterfaceC1201560hGR
    public final void LLLLLIL(boolean z) {
        Fragment fragment;
        FragmentActivity fragmentActivity;
        SearchAiStreamControlManageVM searchAiStreamControlManageVMLIZ;
        MutableLiveData<AiCardClientDataHolder> mutableLiveData;
        C874120YAt c874120YAt;
        Object next;
        C0ZHL c0zhlB0;
        C874120YAt c874120YAt2;
        Object next2;
        C0ZHL c0zhlB02 = B0();
        if (c0zhlB02 != null && (c874120YAt = c0zhlB02.LIZLLL) != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof InterfaceC1203970hKK) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (!(next instanceof InterfaceC1203970hKK)) {
                next = null;
            }
            InterfaceC1203970hKK interfaceC1203970hKK = (InterfaceC1203970hKK) next;
            if (interfaceC1203970hKK != null && interfaceC1203970hKK.z() && (c0zhlB0 = B0()) != null && (c874120YAt2 = c0zhlB0.LIZLLL) != null) {
                Iterator<T> it2 = c874120YAt2.LIZIZ().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next2 = it2.next();
                        if (next2 instanceof InterfaceC891850Ys0) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                if (!(next2 instanceof InterfaceC891850Ys0)) {
                    next2 = null;
                }
                InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) next2;
                if (interfaceC891850Ys0 != null) {
                    interfaceC891850Ys0.LJJIIJ(C899950ZCc.LIZ.LJIIIIZZ(123456, "", null, 1, 0, 999892, null, null));
                }
            }
        }
        if (!z) {
            C0ZHL c0zhlB03 = B0();
            if (c0zhlB03 == null || (fragment = c0zhlB03.LIZIZ) == null) {
                return;
            }
            AObjectS164S0100000_26 aObjectS164S0100000_26 = new AObjectS164S0100000_26(this, 131);
            C0ZHL c0zhlB04 = B0();
            if (c0zhlB04 == null || (fragmentActivity = c0zhlB04.LIZJ) == null || (searchAiStreamControlManageVMLIZ = C888020Ylp.LIZ(fragmentActivity)) == null || (mutableLiveData = searchAiStreamControlManageVMLIZ.b) == null) {
                return;
            }
            mutableLiveData.observe(fragment, aObjectS164S0100000_26);
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new SearchAiLegacyFeedViewModule$enterAutoQueryMode$1(this, null), 2, null);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        boolean zPush = SceneContextTracker.push(this, "onViewCreated", "business");
        super.onViewCreated(view, bundle);
        SceneContextTracker.pop(zPush);
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new AnonymousClass1(null), 2, null);
    }

    @Override // X.InterfaceC1201560hGR
    public final void LLFZ(FeedStructModel node, boolean z) {
        C874120YAt c874120YAt;
        Object next;
        InterfaceC884120YfX interfaceC884120YfXLJJLIIIJJIZ;
        FragmentActivity fragmentActivity;
        C1202270hHa c1202270hHaLIZ;
        MutableLiveData<Boolean> mutableLiveData;
        C874120YAt c874120YAt2;
        Object next2;
        Context context;
        Resources resources;
        Intrinsics.checkNotNullParameter(node, "node");
        int dimension = 0;
        Object obj = null;
        if (!z && C013K.LIZ) {
            C0ZHL c0zhlB0 = B0();
            if (c0zhlB0 != null && (context = c0zhlB0.LIZ) != null && (resources = context.getResources()) != null) {
                dimension = (int) resources.getDimension(R.dimen.__res_0x7f0709d9);
            }
            C0ZHL c0zhlB02 = B0();
            if (c0zhlB02 != null && (c874120YAt2 = c0zhlB02.LIZLLL) != null) {
                Iterator<T> it = c874120YAt2.LIZIZ().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next2 = it.next();
                        if (next2 instanceof InterfaceC1203810hK4) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                if (!(next2 instanceof InterfaceC1203810hK4)) {
                    next2 = null;
                }
                InterfaceC1203810hK4 interfaceC1203810hK4 = (InterfaceC1203810hK4) next2;
                if (interfaceC1203810hK4 != null) {
                    interfaceC1203810hK4.LJJIJIIJI(node, dimension);
                }
            }
            C0ZHL c0zhlB03 = B0();
            if (c0zhlB03 != null && (fragmentActivity = c0zhlB03.LIZJ) != null && (c1202270hHaLIZ = C1202260hHZ.LIZ(fragmentActivity)) != null && (mutableLiveData = c1202270hHaLIZ.f) != null) {
                mutableLiveData.setValue(Boolean.TRUE);
                return;
            }
            return;
        }
        C0ZHL c0zhlB04 = B0();
        if (c0zhlB04 == null || (c874120YAt = c0zhlB04.LIZLLL) == null) {
            return;
        }
        Iterator<T> it2 = c874120YAt.LIZIZ().iterator();
        while (true) {
            if (it2.hasNext()) {
                next = it2.next();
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
        if (interfaceC891850Ys0 == null || (interfaceC884120YfXLJJLIIIJJIZ = interfaceC891850Ys0.LJJLIIIJJIZ()) == null) {
            return;
        }
        interfaceC884120YfXLJJLIIIJJIZ.LLZLI(node, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x0146  */
    @Override // X.InterfaceC1201560hGR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g0(boolean r11, com.ss.ugc.android.cachalot.core.model.FeedModel r12) {
        /*
            Method dump skipped, instructions count: 440
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.feedview.SearchAiLegacyFeedViewModule.g0(boolean, com.ss.ugc.android.cachalot.core.model.FeedModel):void");
    }

    public final Object R0(boolean z, boolean z2, Continuation<? super Unit> continuation) {
        AbstractC1203350hJK abstractC1203350hJK;
        SearchAiViewModel searchAiViewModelP0 = P0();
        if (searchAiViewModelP0 != null && (abstractC1203350hJK = searchAiViewModelP0.c) != null) {
            Object objLJI = abstractC1203350hJK.LJI(z, z2, true, continuation);
            if (objLJI == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objLJI;
            }
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0499  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ae  */
    @Override // X.InterfaceC1201560hGR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LLJILJILJ(boolean r12, boolean r13, boolean r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
        /*
            Method dump skipped, instructions count: 1244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.feedview.SearchAiLegacyFeedViewModule.LLJILJILJ(boolean, boolean, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
