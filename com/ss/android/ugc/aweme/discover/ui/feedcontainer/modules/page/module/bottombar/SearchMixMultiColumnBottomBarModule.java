package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.bottombar;

import X.AbstractC887860YlZ;
import X.C03FZ;
import X.C0Z4H;
import X.C0Z7F;
import X.C0ZHL;
import X.C898070Z4w;
import X.C898510Z6o;
import X.C900590ZEo;
import X.InterfaceC883520YeZ;
import X.InterfaceC883590Yeg;
import X.InterfaceC884120YfX;
import X.InterfaceC891850Ys0;
import X.InterfaceC899220Z9h;
import Y.AObjectS159S0100000_21;
import android.view.KeyEvent;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.discover.absettings.SearchMixMultiSwitchBottomBarExperiment;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.bottombar.SearchMixMultiColumnBottomBarModule;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchMixMultiColumnBottomBarModule extends BaseModule implements InterfaceC883520YeZ {
    public InterfaceC899220Z9h d;
    public C0Z4H<C898510Z6o> e;
    public final Set<CachalotCard<?>> f = new LinkedHashSet();
    public boolean g;
    public boolean h;
    public AbstractC887860YlZ<Object> i;
    public int j;
    public InterfaceC891850Ys0<?> k;

    @Override // X.InterfaceC883520YeZ
    public final View LLLLIILL() {
        InterfaceC899220Z9h interfaceC899220Z9h = this.d;
        if (interfaceC899220Z9h != null) {
            return interfaceC899220Z9h.getView();
        }
        return null;
    }

    @Override // X.InterfaceC883520YeZ
    public final Map<String, String> getBottomBarMobMap() {
        InterfaceC899220Z9h interfaceC899220Z9h = this.d;
        if (interfaceC899220Z9h != null) {
            return interfaceC899220Z9h.getBottomBarMobMap();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void onDetach() {
        super.onDetach();
        this.f.clear();
        this.g = false;
        this.h = false;
        InterfaceC899220Z9h interfaceC899220Z9h = this.d;
        if (interfaceC899220Z9h != null) {
            interfaceC899220Z9h.onDetach();
        }
        this.d = null;
    }

    public final boolean I0() {
        GlobalDoodleConfig globalDoodleConfigLJFF;
        if (!SearchMixMultiSwitchBottomBarExperiment.LIZ().enable() || !this.g || this.h) {
            return false;
        }
        if (!SearchMixMultiSwitchBottomBarExperiment.LIZ().needVerifyServerType()) {
            return true;
        }
        AbstractC887860YlZ<Object> abstractC887860YlZ = this.i;
        C898510Z6o c898510Z6oH = null;
        if (abstractC887860YlZ != null) {
            c898510Z6oH = abstractC887860YlZ.h();
        }
        if (!(c898510Z6oH instanceof C898510Z6o) || c898510Z6oH == null || (globalDoodleConfigLJFF = C898070Z4w.LJFF(c898510Z6oH)) == null || globalDoodleConfigLJFF.getDoubleColumnButtonStyle() != 2) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0035  */
    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void u(X.C0ZHL r4) {
        /*
            r3 = this;
            java.lang.String r0 = "moduleContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            super.u(r4)
            com.ss.android.ugc.aweme.discover.absettings.SearchMixMultiSwitchBottomBarConfig r0 = com.ss.android.ugc.aweme.discover.absettings.SearchMixMultiSwitchBottomBarExperiment.LIZ()
            boolean r0 = r0.enable()
            if (r0 == 0) goto L35
            com.ss.android.ugc.aweme.discover.absettings.SearchMixMultiSwitchBottomBarConfig r0 = com.ss.android.ugc.aweme.discover.absettings.SearchMixMultiSwitchBottomBarExperiment.LIZ()
            int r1 = r0.getDoubleColumnStyle()
            if (r1 == 0) goto L2b
            r0 = 1
            if (r1 != r0) goto L35
            X.0ZBk r2 = new X.0ZBk
            android.content.Context r1 = r4.LIZ
            androidx.fragment.app.Fragment r0 = r4.LIZIZ
            r2.<init>(r1, r0)
        L28:
            r3.d = r2
            return
        L2b:
            X.0ZBj r2 = new X.0ZBj
            android.content.Context r1 = r4.LIZ
            androidx.fragment.app.Fragment r0 = r4.LIZIZ
            r2.<init>(r1, r0)
            goto L28
        L35:
            r2 = 0
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.bottombar.SearchMixMultiColumnBottomBarModule.u(X.0ZHL):void");
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object obj;
        Object next;
        Object next2;
        Object next3;
        KeyEvent.Callback callbackLJJIJL;
        Object next4;
        InterfaceC884120YfX interfaceC884120YfXLJJLIIIJJIZ;
        InterfaceC883590Yeg interfaceC883590Yeg;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        FragmentActivity fragmentActivity = moduleContext.LIZJ;
        SearchIntermediateViewModel.Companion.getClass();
        SearchIntermediateViewModel.Companion.LIZIZ(fragmentActivity).yl1().observe(fragmentActivity, new C03FZ(new ALambdaS905S0100000_21(this, 91)));
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next == null || (next instanceof C0Z4H)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof C0Z4H)) {
            next = null;
        }
        this.e = (C0Z4H) next;
        Iterator<T> it2 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 == null || (next2 instanceof AbstractC887860YlZ)) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if (!(next2 instanceof AbstractC887860YlZ)) {
            next2 = null;
        }
        this.i = (AbstractC887860YlZ) next2;
        Iterator<T> it3 = moduleContext.LIZLLL.LIZIZ().iterator();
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
        if (!(next3 instanceof InterfaceC891850Ys0)) {
            next3 = null;
        }
        this.k = (InterfaceC891850Ys0) next3;
        C0Z4H<C898510Z6o> c0z4h = this.e;
        if (c0z4h != null) {
            c0z4h.LJJIIZI(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 254));
        }
        InterfaceC891850Ys0<?> interfaceC891850Ys0 = this.k;
        if (interfaceC891850Ys0 != null) {
            callbackLJJIJL = interfaceC891850Ys0.LJJIJL();
        } else {
            callbackLJJIJL = null;
        }
        if ((callbackLJJIJL instanceof InterfaceC883590Yeg) && (interfaceC883590Yeg = (InterfaceC883590Yeg) callbackLJJIJL) != null) {
            interfaceC883590Yeg.LIZIZ(new C0Z7F() { // from class: X.0Z9g
                @Override // X.C0Z7F
                public final void LIZ(RecyclerView.ViewHolder holder) {
                    C896500YzV c896500YzV;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    if ((holder instanceof C896500YzV) && (c896500YzV = (C896500YzV) holder) != null) {
                        SearchMixMultiColumnBottomBarModule searchMixMultiColumnBottomBarModule = this.LIZ;
                        CachalotCard<?> cachalotCard = c896500YzV.b;
                        searchMixMultiColumnBottomBarModule.getClass();
                        Integer layoutType = cachalotCard.getModel().getLayoutType();
                        if ((layoutType == null || layoutType.intValue() != 1) && this.LIZ.f.remove(c896500YzV.b) && this.LIZ.f.isEmpty()) {
                            SearchMixMultiColumnBottomBarModule searchMixMultiColumnBottomBarModule2 = this.LIZ;
                            if (!searchMixMultiColumnBottomBarModule2.h) {
                                searchMixMultiColumnBottomBarModule2.g = false;
                                searchMixMultiColumnBottomBarModule2.h = true;
                                InterfaceC899220Z9h interfaceC899220Z9h = searchMixMultiColumnBottomBarModule2.d;
                                if (interfaceC899220Z9h != null) {
                                    interfaceC899220Z9h.LIZ(false);
                                }
                            }
                        }
                    }
                }

                @Override // X.C0Z7F
                public final void LIZIZ(RecyclerView.ViewHolder holder) {
                    C896500YzV c896500YzV;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    if ((holder instanceof C896500YzV) && (c896500YzV = (C896500YzV) holder) != null) {
                        SearchMixMultiColumnBottomBarModule searchMixMultiColumnBottomBarModule = this.LIZ;
                        CachalotCard<?> cachalotCard = c896500YzV.b;
                        searchMixMultiColumnBottomBarModule.getClass();
                        Integer layoutType = cachalotCard.getModel().getLayoutType();
                        if (layoutType == null || layoutType.intValue() != 1) {
                            SearchMixMultiColumnBottomBarModule searchMixMultiColumnBottomBarModule2 = this.LIZ;
                            if (searchMixMultiColumnBottomBarModule2.j != 2) {
                                if (searchMixMultiColumnBottomBarModule2.f.size() == 0) {
                                    SearchMixMultiColumnBottomBarModule searchMixMultiColumnBottomBarModule3 = this.LIZ;
                                    if (!searchMixMultiColumnBottomBarModule3.g) {
                                        searchMixMultiColumnBottomBarModule3.g = true;
                                        searchMixMultiColumnBottomBarModule3.h = false;
                                        if (searchMixMultiColumnBottomBarModule3.I0()) {
                                            InterfaceC899220Z9h interfaceC899220Z9h = searchMixMultiColumnBottomBarModule3.d;
                                            if (interfaceC899220Z9h != null) {
                                                interfaceC899220Z9h.LIZ(true);
                                            }
                                        } else {
                                            InterfaceC899220Z9h interfaceC899220Z9h2 = searchMixMultiColumnBottomBarModule3.d;
                                            if (interfaceC899220Z9h2 != null) {
                                                interfaceC899220Z9h2.LIZ(false);
                                            }
                                        }
                                    }
                                }
                                this.LIZ.f.add(c896500YzV.b);
                            }
                        }
                    }
                }
            });
        }
        InterfaceC891850Ys0<?> interfaceC891850Ys02 = this.k;
        if (interfaceC891850Ys02 != null && (interfaceC884120YfXLJJLIIIJJIZ = interfaceC891850Ys02.LJJLIIIJJIZ()) != null) {
            interfaceC884120YfXLJJLIIIJJIZ.LJIIIIZZ(new C900590ZEo() { // from class: X.0Z9i
                @Override // X.C900590ZEo, X.C0ZFA
                public final void onScrollStateChanged(int i) {
                    InterfaceC899220Z9h interfaceC899220Z9h;
                    if (this.b.I0() && (interfaceC899220Z9h = this.b.d) != null) {
                        interfaceC899220Z9h.LIZIZ(i);
                    }
                }
            });
        }
        Iterator<T> it4 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it4.hasNext()) {
                next4 = it4.next();
                if (next4 == null || (next4 instanceof C0Z4H)) {
                    break;
                }
            } else {
                next4 = null;
                break;
            }
        }
        if (next4 instanceof C0Z4H) {
            obj = next4;
        }
        C0Z4H c0z4h2 = (C0Z4H) obj;
        if (c0z4h2 != null) {
            c0z4h2.LJJJJJ(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 255));
        }
    }
}
