package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.feedview;

import X.C0Z4V;
import X.C0ZHL;
import X.C1196770h8i;
import X.C1200890hFM;
import X.C1203130hIy;
import X.C1204000hKN;
import X.C1205140hMD;
import X.C857403Gn;
import X.C874120YAt;
import X.C888020Ylp;
import X.C888150Ym2;
import X.C897600Z3b;
import X.C897820Z3x;
import X.C898510Z6o;
import X.C899950ZCc;
import X.InterfaceC1200350hEU;
import X.InterfaceC1200440hEd;
import X.InterfaceC1204510hLC;
import X.InterfaceC1205100hM9;
import X.InterfaceC887880Ylb;
import X.InterfaceC891850Ys0;
import Y.AObjectS164S0100000_26;
import android.graphics.Bitmap;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.stream.SearchAiStreamControlManageVM;
import com.ss.android.ugc.aweme.search.ai.specificbiz.utils.SearchAiKeepLiveStructGenerate;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS494S0200000_21;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchAiStatusViewModule extends BaseModule implements InterfaceC1200440hEd {
    public final C1204000hKN d;
    public final Set<C898510Z6o> e;
    public FeedStructModel f;
    public final Lazy g;
    public final Lazy h;

    public final C0Z4V I0() {
        return (C0Z4V) this.h.getValue();
    }

    public final SearchAiStreamControlManageVM K0() {
        FragmentActivity fragmentActivity;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragmentActivity = c0zhlB0.LIZJ) != null) {
            return C888020Ylp.LIZ(fragmentActivity);
        }
        return null;
    }

    public final C898510Z6o J0() {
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

    public SearchAiStatusViewModule(C1204000hKN config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.d = config;
        this.e = new LinkedHashSet();
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 708));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 707));
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC1200350hEU) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof InterfaceC1200350hEU) {
            obj = next;
        }
        InterfaceC1200350hEU interfaceC1200350hEU = (InterfaceC1200350hEU) obj;
        if (interfaceC1200350hEU != null) {
            interfaceC1200350hEU.p(moduleContext.LIZIZ, new AObjectS164S0100000_26(this, 135));
        }
    }

    public final void M0(Function1<? super FeedStructModel, Boolean> function1) {
        Fragment fragment;
        C874120YAt c874120YAt;
        Object next;
        RecyclerViewAbstract recyclerViewAbstractE;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragment = c0zhlB0.LIZIZ) != null && C888150Ym2.LIZIZ(fragment)) {
            CollectionsKt__MutableCollectionsKt.removeAll(this.e, new ALambdaS905S0100000_21(function1, (Function1<? super Bitmap, Unit>) 162));
            C0ZHL c0zhlB02 = B0();
            Object obj = null;
            if (c0zhlB02 != null && (c874120YAt = c0zhlB02.LIZLLL) != null) {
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
                InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) obj;
                if (interfaceC891850Ys0 != null && (recyclerViewAbstractE = interfaceC891850Ys0.e()) != null) {
                    C897820Z3x.LIZ(recyclerViewAbstractE, interfaceC891850Ys0.LJJIJL(), new ALambdaS494S0200000_21(this, (SearchAiStatusViewModule) function1, (Function1<? super FeedStructModel, Boolean>) 47));
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        NextLiveData<C1200890hFM> nextLiveData;
        NextLiveData<Integer> nextLiveData2;
        C1196770h8i<String> c1196770h8i;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        SearchAiStreamControlManageVM searchAiStreamControlManageVMK0 = K0();
        if (searchAiStreamControlManageVMK0 != null && (c1196770h8i = searchAiStreamControlManageVMK0.i) != null) {
            c1196770h8i.LIZ(moduleContext.LIZIZ, new AObjectS164S0100000_26(this, 132));
        }
        C1203130hIy c1203130hIy = (C1203130hIy) this.g.getValue();
        if (c1203130hIy != null && (nextLiveData2 = c1203130hIy.b) != null) {
            nextLiveData2.observe(moduleContext.LIZIZ, new C857403Gn(new ALambdaS910S0100000_26(this, 355)));
        }
        C1203130hIy c1203130hIy2 = (C1203130hIy) this.g.getValue();
        if (c1203130hIy2 != null && (nextLiveData = c1203130hIy2.a) != null) {
            nextLiveData.observe(moduleContext.LIZIZ, new C857403Gn(new ALambdaS910S0100000_26(this, 356)));
        }
    }

    @Override // X.InterfaceC1200440hEd
    public final void LLLIL(AiCardClientDataHolder data) {
        C1205140hMD c1205140hMD;
        C1205140hMD c1205140hMD2;
        InterfaceC1205100hM9 interfaceC1205100hM9LIZIZ;
        C874120YAt c874120YAt;
        Object next;
        Intrinsics.checkNotNullParameter(data, "data");
        C0ZHL c0zhlB0 = B0();
        C897600Z3b config = null;
        if (c0zhlB0 != null && (c874120YAt = c0zhlB0.LIZLLL) != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof InterfaceC1204510hLC) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (!(next instanceof InterfaceC1204510hLC)) {
                next = null;
            }
            InterfaceC1204510hLC interfaceC1204510hLC = (InterfaceC1204510hLC) next;
            if (interfaceC1204510hLC != null) {
                interfaceC1204510hLC.t0();
            }
        }
        if (Intrinsics.areEqual(data.s, Boolean.TRUE) && this.d.LIZ) {
            C898510Z6o c898510Z6oLJIIIIZZ = C899950ZCc.LIZ.LJIIIIZZ(666369, data, null, 1, 0, 999665, null, null);
            c898510Z6oLJIIIIZZ.getFlatList();
            SearchAiKeepLiveStructGenerate searchAiKeepLiveStructGenerate = SearchAiKeepLiveStructGenerate.LIZIZ;
            FeedStructModel struct = c898510Z6oLJIIIIZZ.getStruct();
            C0Z4V c0z4vI0 = I0();
            if (c0z4vI0 != null) {
                c1205140hMD = c0z4vI0.b;
            } else {
                c1205140hMD = null;
            }
            C0Z4V c0z4vI02 = I0();
            if (c0z4vI02 != null && (c1205140hMD2 = c0z4vI02.b) != null && (interfaceC1205100hM9LIZIZ = c1205140hMD2.LIZIZ()) != null) {
                config = interfaceC1205100hM9LIZIZ.getConfig();
            }
            searchAiKeepLiveStructGenerate.getClass();
            SearchAiKeepLiveStructGenerate.LJIIJ(struct, c1205140hMD, config, false);
            L0(this, c898510Z6oLJIIIIZZ, data, data.k, null, 8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:188:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x03ac  */
    @Override // X.InterfaceC1200440hEd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLIILIL(com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder r34) {
        /*
            Method dump skipped, instructions count: 943
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.feedview.SearchAiStatusViewModule.LLLIILIL(com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder):void");
    }

    public static void L0(final SearchAiStatusViewModule searchAiStatusViewModule, final C898510Z6o c898510Z6o, final AiCardClientDataHolder aiCardClientDataHolder, final FeedStructModel feedStructModel, final Function0 function0, int i) {
        Fragment fragment;
        C0ZHL c0zhlB0;
        C874120YAt c874120YAt;
        Object next;
        Object obj = null;
        if ((i & 4) != 0) {
            feedStructModel = null;
        }
        if ((i & 8) != 0) {
            function0 = null;
        }
        C0ZHL c0zhlB02 = searchAiStatusViewModule.B0();
        if (c0zhlB02 != null && (fragment = c0zhlB02.LIZIZ) != null && C888150Ym2.LIZIZ(fragment) && (c0zhlB0 = searchAiStatusViewModule.B0()) != null && (c874120YAt = c0zhlB0.LIZLLL) != null) {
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
            InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) obj;
            if (interfaceC891850Ys0 != null) {
                if (searchAiStatusViewModule.J0() == null && searchAiStatusViewModule.d.LIZIZ) {
                    interfaceC891850Ys0.LJLI(new SearchAiStatusViewModule$insertCard$observer$1(aiCardClientDataHolder, searchAiStatusViewModule, c898510Z6o, interfaceC891850Ys0));
                    return;
                }
                searchAiStatusViewModule.e.add(c898510Z6o);
                RecyclerViewAbstract recyclerViewAbstractE = interfaceC891850Ys0.e();
                if (recyclerViewAbstractE == null) {
                    return;
                }
                C897820Z3x.LIZ(recyclerViewAbstractE, interfaceC891850Ys0.LJJIJL(), new Function1<RecyclerViewAbstract, Unit>() { // from class: com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.feedview.SearchAiStatusViewModule$insertCard$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:102:0x0196  */
                    /* JADX WARN: Removed duplicated region for block: B:105:0x01a8  */
                    /* JADX WARN: Removed duplicated region for block: B:91:0x0167  */
                    /* JADX WARN: Removed duplicated region for block: B:98:0x0182 A[LOOP:2: B:96:0x017c->B:98:0x0182, LOOP_END] */
                    @Override // kotlin.jvm.functions.Function1
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract r12) {
                        /*
                            Method dump skipped, instructions count: 465
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.feedview.SearchAiStatusViewModule$insertCard$1.invoke(java.lang.Object):java.lang.Object");
                    }
                });
            }
        }
    }
}
