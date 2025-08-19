package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.coupon;

import X.AbstractC887860YlZ;
import X.C0Z2H;
import X.C0Z4H;
import X.C0ZHL;
import X.C16GU;
import X.C880410YYy;
import X.C880420YYz;
import X.C898510Z6o;
import X.InterfaceC894620YwT;
import Y.AObjectS159S0100000_21;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.location.RequestLocationModule;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class PoiCouponPopupModule extends BaseModule {
    public InterfaceC894620YwT d;
    public C0Z4H<C898510Z6o> e;
    public AbstractC887860YlZ<Object> f;
    public RequestLocationModule g;
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 653));

    public final String I0() {
        PageConfig pageConfig;
        C0Z2H c0z2h;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null) {
            pageConfig = c0zhlB0.LJ;
        } else {
            pageConfig = null;
        }
        if (!(pageConfig instanceof C0Z2H) || (c0z2h = (C0Z2H) pageConfig) == null) {
            return null;
        }
        return c0z2h.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void setUserVisibleHint(boolean z) {
        boolean zPush = SceneContextTracker.push(this, "setUserVisibleHint", "business");
        super.setUserVisibleHint(z);
        SceneContextTracker.pop(zPush);
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && c0zhlB0.LIZJ != null) {
            if (!z) {
                C16GU c16gu = (C16GU) this.h.getValue();
                if (c16gu != null) {
                    c16gu.Zk1(I0());
                    return;
                }
                return;
            }
            C16GU c16gu2 = (C16GU) this.h.getValue();
            if (c16gu2 == null) {
                return;
            }
            String strI0 = I0();
            if (strI0 == null) {
                strI0 = "default_type";
            }
            c16gu2.a = strI0;
        }
    }

    public final void J0(GlobalDoodleConfig globalDoodleConfig) {
        Fragment fragment;
        String str;
        boolean zL0;
        String str2;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragment = c0zhlB0.LIZIZ) != null) {
            C880420YYz c880420YYzLIZ = C880410YYy.LIZ(fragment);
            Context context = null;
            if (c880420YYzLIZ != null) {
                str = c880420YYzLIZ.a;
            } else {
                str = null;
            }
            String strI0 = I0();
            if (Intrinsics.areEqual(strI0, "general")) {
                if (globalDoodleConfig != null) {
                    str2 = globalDoodleConfig.geoRequestPopup;
                } else {
                    str2 = null;
                }
                if (Intrinsics.areEqual(str2, ProfileManager.VERSION)) {
                    C16GU c16gu = (C16GU) this.h.getValue();
                    if (c16gu != null) {
                        C0ZHL c0zhlB02 = B0();
                        if (c0zhlB02 != null) {
                            context = c0zhlB02.LIZ;
                        }
                        c16gu.al1(context, strI0, globalDoodleConfig, str, true, false);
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
                    context = c0zhlB03.LIZ;
                }
                c16gu2.al1(context, strI0, globalDoodleConfig, str, false, false);
                return;
            }
            C16GU c16gu3 = (C16GU) this.h.getValue();
            if (c16gu3 == null) {
                return;
            }
            C0ZHL c0zhlB04 = B0();
            if (c0zhlB04 != null) {
                context = c0zhlB04.LIZ;
            }
            RequestLocationModule requestLocationModule = this.g;
            if (requestLocationModule != null) {
                zL0 = requestLocationModule.L0();
            } else {
                zL0 = false;
            }
            c16gu3.al1(context, strI0, globalDoodleConfig, str, false, !zL0);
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
                if (next4 == null || (next4 instanceof RequestLocationModule)) {
                    break;
                }
            } else {
                next4 = null;
                break;
            }
        }
        if (next4 instanceof RequestLocationModule) {
            obj = next4;
        }
        this.g = (RequestLocationModule) obj;
        C0Z4H<C898510Z6o> c0z4h = this.e;
        if (c0z4h != null) {
            c0z4h.LJJIIZI(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 257));
        }
    }
}
