package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.network;

import X.C0Z16;
import X.C0Z4H;
import X.C0ZHL;
import X.C1172020gUn;
import X.C1196770h8i;
import X.C1200300hEP;
import X.C1200340hET;
import X.C1200360hEV;
import X.C874120YAt;
import X.InterfaceC1197140h9J;
import X.InterfaceC1197340h9d;
import X.InterfaceC1200350hEU;
import X.InterfaceC897020Z0v;
import Y.AObjectS164S0100000_26;
import android.graphics.Bitmap;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.AiQueryAppendInfo;
import java.lang.ref.SoftReference;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS24S1400000_26;
import kotlin.jvm.internal.ALambdaS602S0200000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchAiNetDelegateModule extends BaseModule implements InterfaceC1200350hEU {
    public final C1196770h8i<C1200340hET> d = new C1196770h8i<>();
    public final C1196770h8i<Pair<AiCardClientDataHolder, AiQueryAppendInfo>> e = new C1196770h8i<>();
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 746));

    @Override // X.InterfaceC1200350hEU
    public final void cancelAll() {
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
                    if (next instanceof InterfaceC1197140h9J) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next instanceof InterfaceC1197140h9J) {
                obj = next;
            }
            C0Z4H c0z4h = (C0Z4H) obj;
            if (c0z4h != null) {
                c0z4h.cancelAll();
            }
        }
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
                if (next instanceof InterfaceC1197140h9J) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof InterfaceC1197140h9J) {
            obj = next;
        }
        C0Z4H c0z4h = (C0Z4H) obj;
        if (c0z4h != null) {
            c0z4h.LJJIIZI(moduleContext.LIZIZ, new AObjectS164S0100000_26(this, 139));
        }
    }

    @Override // X.InterfaceC1200350hEU
    public final void LLJJJJLIIL(Fragment lifecycleOwner, AObjectS164S0100000_26 observer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.e.LIZ(lifecycleOwner, observer);
    }

    @Override // X.InterfaceC1200350hEU
    public final void p(Fragment lifecycleOwner, Observer observer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.d.LIZ(lifecycleOwner, observer);
    }

    @Override // X.InterfaceC897020Z0v
    public final void G(LifecycleOwner lifecycleOwner, Observer<C0Z16> observer) {
        C874120YAt c874120YAt;
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (c874120YAt = c0zhlB0.LIZLLL) != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
                obj = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof InterfaceC1197140h9J) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next instanceof InterfaceC1197140h9J) {
                obj = next;
            }
            InterfaceC897020Z0v interfaceC897020Z0v = (InterfaceC897020Z0v) obj;
            if (interfaceC897020Z0v != null) {
                interfaceC897020Z0v.G(lifecycleOwner, observer);
            }
        }
    }

    @Override // X.InterfaceC897020Z0v
    public final void LJJIIZI(LifecycleOwner lifecycleOwner, Observer<C0Z16> observer) {
        C874120YAt c874120YAt;
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (c874120YAt = c0zhlB0.LIZLLL) != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
                obj = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof InterfaceC1197140h9J) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next instanceof InterfaceC1197140h9J) {
                obj = next;
            }
            C0Z4H c0z4h = (C0Z4H) obj;
            if (c0z4h != null) {
                c0z4h.LJJIIZI(lifecycleOwner, observer);
            }
        }
    }

    @Override // X.InterfaceC897020Z0v
    public final void LLJJJ(LifecycleOwner lifecycleOwner, Observer<C0Z16> observer) {
        C874120YAt c874120YAt;
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (c874120YAt = c0zhlB0.LIZLLL) != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
                obj = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof InterfaceC1197140h9J) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next instanceof InterfaceC1197140h9J) {
                obj = next;
            }
            InterfaceC897020Z0v interfaceC897020Z0v = (InterfaceC897020Z0v) obj;
            if (interfaceC897020Z0v != null) {
                interfaceC897020Z0v.LLJJJ(lifecycleOwner, observer);
            }
        }
    }

    @Override // X.InterfaceC1197340h9d
    public final void x0(AiCardClientDataHolder data, String searchSource, Map<String, Object> params, C1172020gUn c1172020gUn) {
        C874120YAt c874120YAt;
        Object next;
        SoftReference<Bitmap> softReference;
        SoftReference<Bitmap> softReference2;
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(searchSource, "searchSource");
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = null;
        this.d.LJIIIIZZ(new C1200340hET(AiRequestState.INIT, data, null, 4));
        data.o = searchSource;
        C1200360hEV c1200360hEV = data.b.LJ;
        if (c1200360hEV != null && c1200360hEV.LIZIZ == null && (softReference = c1200360hEV.LIZ) != null && softReference.get() != null) {
            C1200360hEV c1200360hEV2 = data.b.LJ;
            if (c1200360hEV2 != null && (softReference2 = c1200360hEV2.LIZ) != null && (bitmap = softReference2.get()) != null) {
                this.d.LJIIIIZZ(new C1200340hET(AiRequestState.START, data, null, 4));
                C1200300hEP c1200300hEP = (C1200300hEP) this.f.getValue();
                if (c1200300hEP != null) {
                    c1200300hEP.LIZ(bitmap, new ALambdaS24S1400000_26(data, (AiCardClientDataHolder) this, (SearchAiNetDelegateModule) searchSource, (String) params, (Map<String, Object>) c1172020gUn, (C1172020gUn) 2), new ALambdaS602S0200000_26(this, data, 8));
                    return;
                }
                return;
            }
            return;
        }
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 == null || (c874120YAt = c0zhlB0.LIZLLL) == null) {
            return;
        }
        Iterator<T> it = c874120YAt.LIZIZ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC1197140h9J) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof InterfaceC1197140h9J) {
            obj = next;
        }
        InterfaceC1197340h9d interfaceC1197340h9d = (InterfaceC1197340h9d) obj;
        if (interfaceC1197340h9d == null) {
            return;
        }
        interfaceC1197340h9d.x0(data, searchSource, params, c1172020gUn);
    }
}
