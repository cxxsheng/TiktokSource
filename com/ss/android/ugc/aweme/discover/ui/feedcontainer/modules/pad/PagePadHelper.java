package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.pad;

import X.C03MM;
import X.C0YZ5;
import X.C0ZHL;
import X.C1I11;
import X.C1IUN;
import X.C877210YMq;
import X.C899050Z8q;
import X.InterfaceC891850Ys0;
import X.InterfaceC899590ZAs;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig;
import com.ss.android.ugc.aweme.framework.ITabFeed;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAiFoldExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAiPadExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAutoMultiColumnExperiment;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class PagePadHelper {
    public final ITabFeed LIZ;
    public final C0ZHL LIZIZ;
    public InterfaceC891850Ys0<?> LIZJ;
    public View LIZLLL;
    public View LJ;
    public Observer<C1I11> LJFF;
    public boolean LJI;
    public final Lazy LJII;

    public final void LIZJ() {
        String str;
        Object next;
        NextLiveData<Integer> nextLiveDataLJJJJIZL;
        Iterator<T> it = this.LIZIZ.LIZLLL.LIZIZ().iterator();
        while (true) {
            str = null;
            if (it.hasNext()) {
                next = it.next();
                if (next == null || (next instanceof InterfaceC891850Ys0)) {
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
        this.LIZJ = (InterfaceC891850Ys0) next;
        if (((Boolean) this.LJII.getValue()).booleanValue() && SearchAutoMultiColumnExperiment.LIZ()) {
            TabFeedModel tabFeedModelIg = this.LIZ.Ig();
            if (tabFeedModelIg != null) {
                str = tabFeedModelIg.tabType;
            }
            if (Intrinsics.areEqual(str, "general")) {
                ISearchBusinessService.LIZ.getClass();
                ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
                if (iSearchBusinessServiceLIZIZ != null && (nextLiveDataLJJJJIZL = iSearchBusinessServiceLIZIZ.LJJJJIZL(this.LIZIZ.LIZJ)) != null) {
                    nextLiveDataLJJJJIZL.observe(this.LIZIZ.LIZIZ, new C03MM(new ALambdaS905S0100000_21(this, 85)));
                }
            }
        }
    }

    public final void LIZIZ(int i) {
        if (i == 1) {
            DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
            FragmentActivity fragmentActivity = this.LIZIZ.LIZJ;
            duxWindowAdaptManager.getClass();
            AvailableWindowSize availableWindowSizeLJII = DuxWindowAdaptManager.LJII(fragmentActivity);
            LIZ((int) availableWindowSizeLJII.getWidth(), this.LIZIZ.LIZIZ.getView(), Integer.valueOf(availableWindowSizeLJII.LIZJ));
            return;
        }
        View view = this.LIZIZ.LIZIZ.getView();
        if (!C899050Z8q.LIZ) {
            return;
        }
        View feedView = null;
        if ((view instanceof FrameLayout) && view != null) {
            View view2 = this.LIZLLL;
            if (view2 != null) {
                UIUtils.setViewVisibility(view2, 8);
            }
            View view3 = this.LJ;
            if (view3 != null) {
                UIUtils.setViewVisibility(view3, 8);
            }
        }
        InterfaceC891850Ys0<?> interfaceC891850Ys0 = this.LIZJ;
        if (interfaceC891850Ys0 != null) {
            feedView = interfaceC891850Ys0.getFeedView();
        }
        C1IUN.LIZJ.LLIIJI(view, feedView);
    }

    public PagePadHelper(ITabFeed tabFeed, C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(tabFeed, "tabFeed");
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        this.LIZ = tabFeed;
        this.LIZIZ = moduleContext;
        this.LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(314));
    }

    public final void LIZ(int i, View view, Integer num) {
        String str;
        PageConfig pageConfig;
        String str2;
        Object next;
        AppBarLayout appBarLayoutLJIILL;
        Object next2;
        ViewGroup viewGroupU;
        ViewGroup viewGroup;
        NextLiveData<Integer> nextLiveDataLJJJJIZL;
        Integer value;
        if (view == null) {
            return;
        }
        View feedView = null;
        if (((Boolean) SearchAiFoldExperiment.LIZ.getValue()).booleanValue() || ((Boolean) SearchAiPadExperiment.LIZ.getValue()).booleanValue()) {
            C0ZHL c0zhl = this.LIZIZ;
            if (c0zhl != null && (pageConfig = c0zhl.LJ) != null) {
                str = pageConfig.LIZ;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual("ai_chat", str)) {
                return;
            }
        }
        TabFeedModel tabFeedModelIg = this.LIZ.Ig();
        if (tabFeedModelIg != null) {
            str2 = tabFeedModelIg.tabType;
        } else {
            str2 = null;
        }
        if (Intrinsics.areEqual(str2, "general")) {
            ISearchBusinessService.LIZ.getClass();
            ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
            if ((iSearchBusinessServiceLIZIZ == null || (nextLiveDataLJJJJIZL = iSearchBusinessServiceLIZIZ.LJJJJIZL(this.LIZIZ.LIZJ)) == null || (value = nextLiveDataLJJJJIZL.getValue()) == null || value.intValue() != 1) && ((Boolean) this.LJII.getValue()).booleanValue() && SearchAutoMultiColumnExperiment.LIZ()) {
                return;
            }
        }
        if (C899050Z8q.LIZ) {
            View view2 = this.LIZLLL;
            if (view2 == null && this.LJ == null) {
                View view3 = new View(view.getContext());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, new FrameLayout.LayoutParams(0, -1, 3));
                this.LIZLLL = view3;
                View view4 = new View(view.getContext());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, new FrameLayout.LayoutParams(0, -1, 5));
                this.LJ = view4;
                if ((view instanceof FrameLayout) && (viewGroup = (ViewGroup) view) != null) {
                    viewGroup.addView(this.LIZLLL, 0);
                    viewGroup.addView(this.LJ, 0);
                }
            } else {
                UIUtils.setViewVisibility(view2, 0);
                UIUtils.setViewVisibility(this.LJ, 0);
            }
            Iterator<T> it = this.LIZIZ.LIZLLL.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof InterfaceC899590ZAs) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (!(next instanceof InterfaceC899590ZAs)) {
                next = null;
            }
            InterfaceC899590ZAs interfaceC899590ZAs = (InterfaceC899590ZAs) next;
            if (interfaceC899590ZAs != null) {
                appBarLayoutLJIILL = interfaceC899590ZAs.LJIILL();
            } else {
                appBarLayoutLJIILL = null;
            }
            Iterator<T> it2 = this.LIZIZ.LIZLLL.LIZIZ().iterator();
            while (true) {
                if (it2.hasNext()) {
                    next2 = it2.next();
                    if (next2 instanceof C0YZ5) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            if (!(next2 instanceof C0YZ5)) {
                next2 = null;
            }
            C0YZ5 c0yz5 = (C0YZ5) next2;
            if (c0yz5 != null) {
                viewGroupU = c0yz5.U();
            } else {
                viewGroupU = null;
            }
            InterfaceC891850Ys0<?> interfaceC891850Ys0 = this.LIZJ;
            if (interfaceC891850Ys0 != null) {
                feedView = interfaceC891850Ys0.getFeedView();
            }
            if (num != null) {
                C1IUN.LIZJ.LLJJJJLIIL(num.intValue(), view, feedView, this.LIZLLL, this.LJ, appBarLayoutLJIILL, viewGroupU, this.LIZIZ.LIZIZ);
            } else {
                C1IUN.LIZJ.LLLLIIL(i, view, feedView, this.LIZLLL, this.LJ, appBarLayoutLJIILL, viewGroupU, this.LIZIZ.LIZIZ);
            }
        }
    }
}
