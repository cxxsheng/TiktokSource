package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.history;

import X.C0ZHL;
import X.C874120YAt;
import X.C898510Z6o;
import X.InterfaceC1202590hI6;
import X.InterfaceC887880Ylb;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;

/* loaded from: classes20.dex */
public final class AiKeepLiveModule extends BaseModule implements InterfaceC1202590hI6 {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 718));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 717));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 719));

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void onDetach() {
        FragmentActivity fragmentActivity;
        super.onDetach();
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragmentActivity = c0zhlB0.LIZJ) != null && !fragmentActivity.isFinishing()) {
            LLIIL();
        }
    }

    public final C898510Z6o I0() {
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

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onPause() {
        FragmentActivity fragmentActivity;
        boolean zPush = SceneContextTracker.push(this, "onPause", "business");
        super.onPause();
        SceneContextTracker.pop(zPush);
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragmentActivity = c0zhlB0.LIZJ) != null && fragmentActivity.isFinishing()) {
            LLIIL();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0127  */
    @Override // X.InterfaceC1202590hI6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLIIL() {
        /*
            Method dump skipped, instructions count: 496
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.history.AiKeepLiveModule.LLIIL():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x0113  */
    @Override // X.InterfaceC1202590hI6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f0() {
        /*
            Method dump skipped, instructions count: 289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.history.AiKeepLiveModule.f0():void");
    }
}
