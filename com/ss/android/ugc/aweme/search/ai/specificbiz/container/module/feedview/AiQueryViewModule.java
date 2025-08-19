package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.feedview;

import X.C0ZHL;
import X.C1201570hGS;
import X.C1201590hGU;
import X.C1202010hHA;
import X.C857103Gk;
import X.C874120YAt;
import X.C898510Z6o;
import X.C901160ZGt;
import X.C942103fU;
import X.InterfaceC1200350hEU;
import X.InterfaceC1201560hGR;
import X.InterfaceC1202020hHB;
import X.InterfaceC1203810hK4;
import X.InterfaceC1204510hLC;
import X.InterfaceC884120YfX;
import X.InterfaceC887880Ylb;
import X.InterfaceC891850Ys0;
import Y.AObjectS164S0100000_26;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.SearchAiQueryData;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelper;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelperKt;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AiQueryViewModule extends BaseModule implements InterfaceC1204510hLC {
    public final C901160ZGt d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;

    public final C1201570hGS I0() {
        return (C1201570hGS) this.e.getValue();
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

    /* JADX WARN: Removed duplicated region for block: B:19:0x0033  */
    @Override // X.InterfaceC1204510hLC
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void t0() {
        /*
            r4 = this;
            X.0ZHL r0 = r4.B0()
            r3 = 0
            if (r0 == 0) goto L4a
            X.0YAt r0 = r0.LIZLLL
            if (r0 == 0) goto L4a
            java.util.List r0 = r0.LIZIZ()
            java.util.Iterator r2 = r0.iterator()
        L13:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L48
            java.lang.Object r1 = r2.next()
            boolean r0 = r1 instanceof X.InterfaceC1203780hK1
            if (r0 == 0) goto L13
        L21:
            boolean r0 = r1 instanceof X.InterfaceC1203780hK1
            if (r0 != 0) goto L26
            r1 = r3
        L26:
            X.0hK1 r1 = (X.InterfaceC1203780hK1) r1
            if (r1 == 0) goto L4b
            com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder r0 = r1.LJLJLJ()
        L2e:
            r4.K0(r0)
            if (r1 == 0) goto L44
            com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder r0 = r1.LJLJLJ()
            if (r0 == 0) goto L3f
            int r0 = r0.a
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
        L3f:
            r0 = 0
            com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder r3 = r1.LLLFFI(r3, r0)
        L44:
            r4.K0(r3)
            return
        L48:
            r1 = r3
            goto L21
        L4a:
            r1 = r3
        L4b:
            r0 = r3
            goto L2e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.feedview.AiQueryViewModule.t0():void");
    }

    @Override // X.InterfaceC1204510hLC
    public final void LJJZZI(AiCardClientDataHolder dataHolder) {
        C898510Z6o c898510Z6oJ0;
        FlatFeedModelToListHelper flatFeedModelToListHelperLJIIIIZZ;
        Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
        FeedStructModel feedStructModel = dataHolder.f;
        if (feedStructModel != null && (c898510Z6oJ0 = J0()) != null && (flatFeedModelToListHelperLJIIIIZZ = FlatFeedModelToListHelperKt.LJIIIIZZ(c898510Z6oJ0)) != null) {
            flatFeedModelToListHelperLJIIIIZZ.LIZ(feedStructModel).update();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        MutableLiveData<C1201590hGU> mutableLiveData;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        C1201570hGS c1201570hGSI0 = I0();
        if (c1201570hGSI0 != null && (mutableLiveData = c1201570hGSI0.a) != null) {
            mutableLiveData.observe(moduleContext.LIZIZ, new C857103Gk(new ALambdaS910S0100000_26(this, 346)));
        }
    }

    public AiQueryViewModule(C901160ZGt config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.d = config;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 701));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 700));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 699));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 697));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 702));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 698));
    }

    public final void K0(AiCardClientDataHolder aiCardClientDataHolder) {
        InterfaceC1203810hK4 interfaceC1203810hK4;
        C874120YAt c874120YAt;
        Object next;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (c874120YAt = c0zhlB0.LIZLLL) != null) {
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
            if (!(next instanceof InterfaceC1203810hK4)) {
                next = null;
            }
            interfaceC1203810hK4 = (InterfaceC1203810hK4) next;
        } else {
            interfaceC1203810hK4 = null;
        }
        if (aiCardClientDataHolder != null) {
            if (aiCardClientDataHolder.f != null) {
                FeedStructModel feedStructModel = aiCardClientDataHolder.f;
                if (feedStructModel != null) {
                    feedStructModel.traverseLeafNode(new ALambdaS910S0100000_26(interfaceC1203810hK4, 347));
                    return;
                }
                return;
            }
            if (aiCardClientDataHolder == null || interfaceC1203810hK4 == null) {
                return;
            }
            interfaceC1203810hK4.b0(new ALambdaS910S0100000_26(aiCardClientDataHolder, 348));
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object obj;
        Object next;
        NextLiveData<SearchAiQueryData> nextLiveData;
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
            interfaceC1200350hEU.LLJJJJLIIL(moduleContext.LIZIZ, new AObjectS164S0100000_26(this, 133));
        }
        C1202010hHA c1202010hHA = (C1202010hHA) this.f.getValue();
        if (c1202010hHA != null && (nextLiveData = c1202010hHA.a) != null) {
            nextLiveData.observe(moduleContext.LIZIZ, new C857103Gk(new ALambdaS910S0100000_26(this, 345)));
        }
    }

    @Override // X.InterfaceC1204510hLC
    public final void LJLLL(AiCardClientDataHolder cardData) {
        C874120YAt c874120YAt;
        Object next;
        C874120YAt c874120YAt2;
        Object next2;
        C874120YAt c874120YAt3;
        Object next3;
        InterfaceC884120YfX interfaceC884120YfXLJJLIIIJJIZ;
        C874120YAt c874120YAt4;
        Object next4;
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        C0ZHL c0zhlB0 = B0();
        Object obj = null;
        if (c0zhlB0 != null && (c874120YAt4 = c0zhlB0.LIZLLL) != null) {
            Iterator<T> it = c874120YAt4.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next4 = it.next();
                    if (next4 instanceof InterfaceC1204510hLC) {
                        break;
                    }
                } else {
                    next4 = null;
                    break;
                }
            }
            if (!(next4 instanceof InterfaceC1204510hLC)) {
                next4 = null;
            }
            InterfaceC1204510hLC interfaceC1204510hLC = (InterfaceC1204510hLC) next4;
            if (interfaceC1204510hLC != null) {
                interfaceC1204510hLC.t0();
            }
        }
        FeedStructModel feedStructModel = cardData.f;
        if (feedStructModel != null) {
            if (C942103fU.LIZ) {
                C0ZHL c0zhlB02 = B0();
                if (c0zhlB02 != null && (c874120YAt3 = c0zhlB02.LIZLLL) != null) {
                    Iterator<T> it2 = c874120YAt3.LIZIZ().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next3 = it2.next();
                            if (next3 instanceof InterfaceC891850Ys0) {
                                break;
                            }
                        } else {
                            next3 = null;
                            break;
                        }
                    }
                    if (!(next3 instanceof InterfaceC891850Ys0)) {
                        next3 = null;
                    }
                    InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) next3;
                    if (interfaceC891850Ys0 != null && (interfaceC884120YfXLJJLIIIJJIZ = interfaceC891850Ys0.LJJLIIIJJIZ()) != null) {
                        interfaceC884120YfXLJJLIIIJJIZ.LLZLI(feedStructModel, 0);
                    }
                }
            } else {
                C0ZHL c0zhlB03 = B0();
                if (c0zhlB03 != null && (c874120YAt2 = c0zhlB03.LIZLLL) != null) {
                    Iterator<T> it3 = c874120YAt2.LIZIZ().iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            next2 = it3.next();
                            if (next2 instanceof InterfaceC1201560hGR) {
                                break;
                            }
                        } else {
                            next2 = null;
                            break;
                        }
                    }
                    if (!(next2 instanceof InterfaceC1201560hGR)) {
                        next2 = null;
                    }
                    InterfaceC1201560hGR interfaceC1201560hGR = (InterfaceC1201560hGR) next2;
                    if (interfaceC1201560hGR != null) {
                        interfaceC1201560hGR.LLFZ(feedStructModel, false);
                    }
                }
            }
        }
        C0ZHL c0zhlB04 = B0();
        if (c0zhlB04 != null && (c874120YAt = c0zhlB04.LIZLLL) != null) {
            Iterator<T> it4 = c874120YAt.LIZIZ().iterator();
            while (true) {
                if (it4.hasNext()) {
                    next = it4.next();
                    if (next instanceof InterfaceC1202020hHB) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next instanceof InterfaceC1202020hHB) {
                obj = next;
            }
            InterfaceC1202020hHB interfaceC1202020hHB = (InterfaceC1202020hHB) obj;
            if (interfaceC1202020hHB != null) {
                interfaceC1202020hHB.LJZL();
            }
        }
    }
}
