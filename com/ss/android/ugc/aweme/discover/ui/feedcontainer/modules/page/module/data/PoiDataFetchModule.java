package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data;

import X.C0Z4H;
import X.C0ZHL;
import X.C1172020gUn;
import X.C1186910gso;
import X.C1193130h2q;
import X.C1211390hWI;
import X.C898510Z6o;
import X.InterfaceC1187200gtH;
import X.InterfaceC887880Ylb;
import X.InterfaceC891850Ys0;
import Y.AObjectS159S0100000_21;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.SearchRequestTrigger;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class PoiDataFetchModule extends DataFetchModule {
    public boolean k;
    public InterfaceC887880Ylb<?, C898510Z6o> l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC891850Ys0<FeedModel> f9519m;
    public boolean j = true;
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 169));

    public PoiDataFetchModule() {
        Map<String, InterfaceC1187200gtH> map = C1186910gso.LIZ;
        new HashMap(C1186910gso.LIZ);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onDestroy() {
        boolean zPush = SceneContextTracker.push(this, "onDestroy", "business");
        super.onDestroy();
        SceneContextTracker.pop(zPush);
        C1193130h2q.a.getClass();
        C1193130h2q.LJIIJ();
        C1211390hWI.LIZJ(null);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data.DataFetchModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object obj;
        Object next;
        Object next2;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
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
        this.l = (InterfaceC887880Ylb) next;
        Iterator<T> it2 = moduleContext.LIZLLL.LIZIZ().iterator();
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
        if (next2 instanceof InterfaceC891850Ys0) {
            obj = next2;
        }
        this.f9519m = (InterfaceC891850Ys0) obj;
        C0Z4H<Object> c0z4hI0 = I0();
        if (c0z4hI0 != null) {
            c0z4hI0.LJJIIZI(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 261));
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data.DataFetchModule, X.C0Z12
    public final void LJLJLLL(HashMap<String, Object> params, C1172020gUn requestEnv) {
        C0Z4H<Object> c0z4hI0;
        C898510Z6o c898510Z6oH;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(requestEnv, "requestEnv");
        if (requestEnv.LIZ != SearchRequestTrigger.EXPAND_LOAD_MORE) {
            if (this.k) {
                return;
            }
            InterfaceC887880Ylb<?, C898510Z6o> interfaceC887880Ylb = this.l;
            if (interfaceC887880Ylb != null && (c898510Z6oH = interfaceC887880Ylb.h()) != null && !c898510Z6oH.hasMore()) {
                InterfaceC891850Ys0<FeedModel> interfaceC891850Ys0 = this.f9519m;
                if (interfaceC891850Ys0 != null) {
                    interfaceC891850Ys0.LJJJJL();
                    return;
                }
                return;
            }
        } else if (this.k && (c0z4hI0 = I0()) != null) {
            c0z4hI0.cancelAll();
        }
        super.LJLJLLL(params, requestEnv);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0138  */
    /* JADX WARN: Type inference failed for: r0v69, types: [T, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v3, types: [T, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v1, types: [T, com.ss.android.ugc.aweme.discover.lynx.DataResponse] */
    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data.DataFetchModule, X.C0Z12
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(java.util.HashMap<java.lang.String, java.lang.Object> r15, X.C1172020gUn r16) {
        /*
            Method dump skipped, instructions count: 810
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data.PoiDataFetchModule.c(java.util.HashMap, X.0gUn):void");
    }
}
