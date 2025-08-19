package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.mob;

import X.C03ES;
import X.C0KIM;
import X.C0ZHL;
import X.C1200530hEm;
import X.C1201570hGS;
import X.C1202560hI3;
import X.C1203740hJx;
import X.C893550Yuk;
import X.C895680YyB;
import X.C942103fU;
import X.InterfaceC1202750hIM;
import X.InterfaceC891850Ys0;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract;
import com.ss.android.ugc.aweme.flowfeed.utils.w;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchAiPageMobModule extends BaseModule implements InterfaceC1202750hIM {
    public C1201570hGS d;
    public C1200530hEm e;
    public C1203740hJx f;
    public boolean h;
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 742));
    public boolean i = true;

    @Override // X.InterfaceC1202750hIM
    public final void LLLZLL() {
        I0();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onResume() {
        C1203740hJx c1203740hJx;
        boolean zPush = SceneContextTracker.push(this, "onResume", "business");
        super.onResume();
        SceneContextTracker.pop(zPush);
        if (!this.h) {
            boolean z = C942103fU.LIZ;
            if (!C942103fU.LIZ && (c1203740hJx = this.f) != null) {
                c1203740hJx.a = System.currentTimeMillis();
            }
            if (this.i) {
                this.i = false;
                I0();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void I0() {
        /*
            r5 = this;
            X.0hEm r0 = r5.e
            r3 = 0
            if (r0 == 0) goto Lc5
            X.0hI3 r1 = r0.Yk1()
            if (r1 == 0) goto Lc6
            X.0hI1 r0 = r1.LIZIZ
            if (r0 == 0) goto Lc6
            java.lang.String r4 = r0.LIZ
        L11:
            com.ss.android.ugc.aweme.search.component.ui.event.SearchAiPageShowEvent r2 = new com.ss.android.ugc.aweme.search.component.ui.event.SearchAiPageShowEvent
            r2.<init>()
            if (r1 == 0) goto Lc2
            com.ss.android.ugc.aweme.search.ai.EnterMobParams r0 = r1.LIZ
            if (r0 == 0) goto Lc2
            java.lang.String r0 = r0.getEnterFrom()
        L20:
            r2.LJJIJIIJI(r0)
            if (r1 == 0) goto Lbf
            com.ss.android.ugc.aweme.search.ai.EnterMobParams r0 = r1.LIZ
            if (r0 == 0) goto Lbf
            java.lang.String r0 = r0.getEnterMethod()
        L2d:
            r2.LJJJLZIJ(r0)
            if (r1 == 0) goto Lbc
            com.ss.android.ugc.aweme.search.ai.EnterMobParams r0 = r1.LIZ
            if (r0 == 0) goto Lbc
            java.lang.String r0 = r0.getEnterType()
        L3a:
            r2.LJJJZ(r0)
            if (r1 == 0) goto Lba
            com.ss.android.ugc.aweme.search.ai.EnterMobParams r0 = r1.LIZ
            if (r0 == 0) goto Lba
            java.lang.String r0 = r0.getEnterFromSecond()
        L47:
            r2.LJJJLL(r0)
            if (r1 == 0) goto Lb8
            com.ss.android.ugc.aweme.search.ai.EnterMobParams r0 = r1.LIZ
            if (r0 == 0) goto Lb8
            java.lang.String r0 = r0.getGroupId()
        L54:
            r2.LJJIJIL(r0)
            java.lang.String r0 = "ai_chat"
            r2.LJLJLLL(r0)
            if (r1 == 0) goto Lb6
            com.ss.android.ugc.aweme.search.ai.EnterMobParams r0 = r1.LIZ
            if (r0 == 0) goto Lb6
            java.lang.String r0 = r0.getPreSearchId()
        L66:
            r2.LJLL(r0)
            if (r1 == 0) goto Lb4
            com.ss.android.ugc.aweme.search.ai.EnterMobParams r0 = r1.LIZ
            if (r0 == 0) goto Lb4
            java.lang.String r0 = r0.getGroupId()
        L73:
            r2.LJJIJIL(r0)
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r4)
            if (r0 != 0) goto L82
            X.0hGS r0 = r5.d
            if (r0 == 0) goto Lb2
            java.lang.String r4 = r0.c
        L82:
            r2.LJJZ(r4)
            X.0ZHL r0 = r5.B0()
            if (r0 == 0) goto L8d
            androidx.fragment.app.Fragment r3 = r0.LIZIZ
        L8d:
            java.lang.String r0 = "a1128.b91781.c0.d0"
            java.util.Map r0 = X.C897670Z3i.LIZ(r3, r0)
            r2.LJJIIZ(r0)
            if (r1 == 0) goto La2
            com.ss.android.ugc.aweme.search.ai.EnterMobParams r0 = r1.LIZ
            if (r0 == 0) goto La2
            java.lang.String r1 = r0.getEnterFromAiCard()
            if (r1 != 0) goto La4
        La2:
            java.lang.String r1 = ""
        La4:
            java.lang.String r0 = "enter_from_ai_card"
            r2.LJJI(r0, r1)
            java.lang.String r0 = "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.component.ui.event.SearchAiPageEvent"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            r2.post()
            return
        Lb2:
            r4 = r3
            goto L82
        Lb4:
            r0 = r3
            goto L73
        Lb6:
            r0 = r3
            goto L66
        Lb8:
            r0 = r3
            goto L54
        Lba:
            r0 = r3
            goto L47
        Lbc:
            r0 = r3
            goto L3a
        Lbf:
            r0 = r3
            goto L2d
        Lc2:
            r0 = r3
            goto L20
        Lc5:
            r1 = r3
        Lc6:
            r4 = r3
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.mob.SearchAiPageMobModule.I0():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d4  */
    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPause() {
        /*
            r6 = this;
            java.lang.String r1 = "onPause"
            java.lang.String r0 = "business"
            boolean r0 = com.bytedance.timon.scenecontext.SceneContextTracker.push(r6, r1, r0)
            super.onPause()
            com.bytedance.timon.scenecontext.SceneContextTracker.pop(r0)
            boolean r0 = r6.h
            if (r0 != 0) goto Lbb
            X.0hEm r0 = r6.e
            r2 = 0
            if (r0 == 0) goto Ld7
            X.0hI3 r5 = r0.Yk1()
            if (r5 == 0) goto Ld8
            X.0hI1 r0 = r5.LIZIZ
            if (r0 == 0) goto Ld8
            java.lang.String r3 = r0.LIZ
        L23:
            com.ss.android.ugc.aweme.search.component.ui.event.SearchAiPageStayEvent r4 = new com.ss.android.ugc.aweme.search.component.ui.event.SearchAiPageStayEvent
            r4.<init>()
            if (r5 == 0) goto Ld4
            com.ss.android.ugc.aweme.search.ai.EnterMobParams r0 = r5.LIZ
            if (r0 == 0) goto Ld4
            java.lang.String r0 = r0.getEnterFrom()
        L32:
            r4.LJJIJIIJI(r0)
            if (r5 == 0) goto Ld1
            com.ss.android.ugc.aweme.search.ai.EnterMobParams r0 = r5.LIZ
            if (r0 == 0) goto Ld1
            java.lang.String r0 = r0.getEnterMethod()
        L3f:
            r4.LJJJLZIJ(r0)
            if (r5 == 0) goto Lce
            com.ss.android.ugc.aweme.search.ai.EnterMobParams r0 = r5.LIZ
            if (r0 == 0) goto Lce
            java.lang.String r0 = r0.getEnterType()
        L4c:
            r4.LJJJZ(r0)
            if (r5 == 0) goto Lcc
            com.ss.android.ugc.aweme.search.ai.EnterMobParams r0 = r5.LIZ
            if (r0 == 0) goto Lcc
            java.lang.String r0 = r0.getEnterFromSecond()
        L59:
            r4.LJJJLL(r0)
            if (r5 == 0) goto Lca
            com.ss.android.ugc.aweme.search.ai.EnterMobParams r0 = r5.LIZ
            if (r0 == 0) goto Lca
            java.lang.String r0 = r0.getGroupId()
        L66:
            r4.LJJIJIL(r0)
            X.0ZHL r0 = r6.B0()
            if (r0 == 0) goto Lc8
            androidx.fragment.app.Fragment r1 = r0.LIZIZ
        L71:
            java.lang.String r0 = "a1128.b91781.c0.d0"
            r4.LJJIII(r1, r0)
            java.lang.String r0 = "ai_chat"
            r4.LJLJLLL(r0)
            if (r5 == 0) goto Lc6
            com.ss.android.ugc.aweme.search.ai.EnterMobParams r0 = r5.LIZ
            if (r0 == 0) goto Lc6
            java.lang.String r0 = r0.getPreSearchId()
        L85:
            r4.LJLL(r0)
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r3)
            if (r0 == 0) goto Lbf
            r2 = r3
        L8f:
            r4.LJJZ(r2)
            long r2 = java.lang.System.currentTimeMillis()
            X.0hJx r0 = r6.f
            if (r0 == 0) goto Lbc
            long r0 = r0.a
        L9c:
            long r2 = r2 - r0
            r4.LJJJLIIL(r2)
            if (r5 == 0) goto Lac
            com.ss.android.ugc.aweme.search.ai.EnterMobParams r0 = r5.LIZ
            if (r0 == 0) goto Lac
            java.lang.String r1 = r0.getEnterFromAiCard()
            if (r1 != 0) goto Lae
        Lac:
            java.lang.String r1 = ""
        Lae:
            java.lang.String r0 = "enter_from_ai_card"
            r4.LJJI(r0, r1)
            java.lang.String r0 = "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.component.ui.event.SearchAiPageEvent"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r0)
            r4.post()
        Lbb:
            return
        Lbc:
            r0 = 0
            goto L9c
        Lbf:
            X.0hGS r0 = r6.d
            if (r0 == 0) goto L8f
            java.lang.String r2 = r0.c
            goto L8f
        Lc6:
            r0 = r2
            goto L85
        Lc8:
            r1 = r2
            goto L71
        Lca:
            r0 = r2
            goto L66
        Lcc:
            r0 = r2
            goto L59
        Lce:
            r0 = r2
            goto L4c
        Ld1:
            r0 = r2
            goto L3f
        Ld4:
            r0 = r2
            goto L32
        Ld7:
            r5 = r2
        Ld8:
            r3 = r2
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.mob.SearchAiPageMobModule.onPause():void");
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void LJ(boolean z) {
        boolean zPush = SceneContextTracker.push(this, "onHiddenChanged", "business");
        super.LJ(z);
        SceneContextTracker.pop(zPush);
        this.h = z;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object obj;
        Object next;
        RecyclerViewAbstract recyclerViewAbstractE;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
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
        if (interfaceC891850Ys0 != null && (recyclerViewAbstractE = interfaceC891850Ys0.e()) != null) {
            recyclerViewAbstractE.LJIILLIIL(new w() { // from class: X.0hKO
                @Override // com.ss.android.ugc.aweme.flowfeed.utils.w
                public final void LIZIZ(int i, int i2) {
                    C1201890hGy c1201890hGy = (C1201890hGy) this.LIZ.g.getValue();
                    if ((c1201890hGy != null && c1201890hGy.a) || i2 == 0) {
                        return;
                    }
                    C1201890hGy c1201890hGy2 = (C1201890hGy) this.LIZ.g.getValue();
                    if (c1201890hGy2 != null) {
                        c1201890hGy2.a = true;
                    }
                    C1200500hEj.LJI("user scrollY");
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        C1200530hEm c1200530hEm;
        MutableLiveData<C1202560hI3> mutableLiveData;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        this.d = C0KIM.LIZ(moduleContext.LIZJ);
        this.e = C895680YyB.LIZ(moduleContext.LIZJ);
        this.f = C893550Yuk.LIZ(moduleContext.LIZJ);
        if (C942103fU.LIZ && (c1200530hEm = this.e) != null && (mutableLiveData = c1200530hEm.a) != null) {
            mutableLiveData.observe(moduleContext.LIZIZ, new C03ES(new ALambdaS910S0100000_26(this, 367)));
        }
    }
}
