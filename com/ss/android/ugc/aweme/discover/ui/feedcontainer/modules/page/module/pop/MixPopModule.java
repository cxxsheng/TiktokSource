package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.pop;

import X.AbstractC887860YlZ;
import X.C0YZ5;
import X.C0Z2H;
import X.C0Z4H;
import X.C0ZHL;
import X.C16GU;
import X.C898510Z6o;
import X.InterfaceC894620YwT;
import Y.AObjectS159S0100000_21;
import android.view.View;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class MixPopModule extends BaseModule {
    public InterfaceC894620YwT d;
    public C0Z4H<C898510Z6o> e;
    public AbstractC887860YlZ<Object> f;
    public C0YZ5 g;
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 705));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 704));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 706));

    public final View I0() {
        Object value = this.i.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void setUserVisibleHint(boolean z) {
        String str;
        C0Z2H c0z2h;
        PageConfig pageConfig;
        C0Z2H c0z2h2;
        boolean zPush = SceneContextTracker.push(this, "setUserVisibleHint", "business");
        super.setUserVisibleHint(z);
        SceneContextTracker.pop(zPush);
        C0ZHL c0zhlB0 = B0();
        PageConfig pageConfig2 = null;
        str = null;
        String str2 = null;
        if (c0zhlB0 != null && c0zhlB0.LIZJ != null) {
            if (!z) {
                C16GU c16gu = (C16GU) this.h.getValue();
                if (c16gu != null) {
                    C0ZHL c0zhlB02 = B0();
                    if (c0zhlB02 != null) {
                        pageConfig = c0zhlB02.LJ;
                    } else {
                        pageConfig = null;
                    }
                    if ((pageConfig instanceof C0Z2H) && (c0z2h2 = (C0Z2H) pageConfig) != null) {
                        str2 = c0z2h2.LIZLLL;
                    }
                    c16gu.Zk1(str2);
                    return;
                }
                return;
            }
            C16GU c16gu2 = (C16GU) this.h.getValue();
            if (c16gu2 == null) {
                return;
            }
            C0ZHL c0zhlB03 = B0();
            if (c0zhlB03 != null) {
                pageConfig2 = c0zhlB03.LJ;
            }
            if (!(pageConfig2 instanceof C0Z2H) || (c0z2h = (C0Z2H) pageConfig2) == null || (str = c0z2h.LIZLLL) == null) {
                str = "default_type";
            }
            c16gu2.a = str;
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object obj;
        Object next;
        Object next2;
        Object next3;
        Object next4;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next == null || (next instanceof InterfaceC894620YwT)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof InterfaceC894620YwT)) {
            next = null;
        }
        this.d = (InterfaceC894620YwT) next;
        Iterator<T> it2 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 == null || (next2 instanceof C0Z4H)) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if (!(next2 instanceof C0Z4H)) {
            next2 = null;
        }
        this.e = (C0Z4H) next2;
        Iterator<T> it3 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it3.hasNext()) {
                next3 = it3.next();
                if (next3 == null || (next3 instanceof AbstractC887860YlZ)) {
                    break;
                }
            } else {
                next3 = null;
                break;
            }
        }
        if (!(next3 instanceof AbstractC887860YlZ)) {
            next3 = null;
        }
        this.f = (AbstractC887860YlZ) next3;
        Iterator<T> it4 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it4.hasNext()) {
                next4 = it4.next();
                if (next4 == null || (next4 instanceof C0YZ5)) {
                    break;
                }
            } else {
                next4 = null;
                break;
            }
        }
        if (next4 instanceof C0YZ5) {
            obj = next4;
        }
        this.g = (C0YZ5) obj;
        C0Z4H<C898510Z6o> c0z4h = this.e;
        if (c0z4h != null) {
            c0z4h.LJJIIZI(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 294));
        }
    }
}
