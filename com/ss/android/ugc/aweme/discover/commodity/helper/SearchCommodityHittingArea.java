package com.ss.android.ugc.aweme.discover.commodity.helper;

import X.AbstractC881790Ybm;
import X.C0Y8V;
import X.C0YVV;
import X.C164300dK;
import X.C873350Y7u;
import X.C880600YZr;
import X.C881650YbY;
import X.C881700Ybd;
import X.InterfaceC873720Y9f;
import X.InterfaceC875410YFs;
import X.InterfaceC880610YZs;
import X.InterfaceC880620YZt;
import X.InterfaceC881830Ybq;
import android.graphics.Rect;
import android.os.Message;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.components.media.SearchAutoPlayScrollStateObserver;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;
import java.util.TreeSet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class SearchCommodityHittingArea implements IHittingArea, InterfaceC873720Y9f, WeakHandler.IHandler, C0Y8V, C0YVV {
    public final FragmentActivity a;
    public final View b;
    public final Fragment c;
    public final Lazy d;
    public final boolean e;
    public final Lazy f;
    public final Rect g;
    public SearchCommodityAutoPlayConfig h;
    public boolean i;
    public final Lazy j;
    public final Lazy k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public ScrollStateObserver f9360m;
    public ScrollStateObserver n;
    public final Queue<ScrollStateObserver> o;
    public Function1<? super Aweme, Integer> p;
    public int q;
    public int r;
    public AbstractC881790Ybm s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f9361t;

    public /* synthetic */ SearchCommodityHittingArea() {
        throw null;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea
    public final void LIZLLL() {
    }

    public boolean LJII() {
        return !(this instanceof C881650YbY);
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea
    public final boolean LJIIIIZZ(Rect other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return false;
    }

    @Override // X.C0YVV
    public final void LJIIIZ() {
    }

    public boolean LJIIJ(Queue<ScrollStateObserver> observers) {
        Intrinsics.checkNotNullParameter(observers, "observers");
        return true;
    }

    @Override // X.C0YVV
    public final int LJIIJJI() {
        return -1;
    }

    @Override // X.C0YVV
    public final Aweme LJIIL() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea
    public final boolean LJIILIIL(Rect other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return false;
    }

    public boolean LJIILL(ScrollStateObserver scrollStateObserver, ScrollStateObserver scrollStateObserver2) {
        return true;
    }

    public void LJJIFFI(Set<? extends ScrollStateObserver> observers) {
        Intrinsics.checkNotNullParameter(observers, "observers");
    }

    @Override // X.C0Y8V, X.C0YJ2
    public final void onResume() {
    }

    @Override // X.C0YJ2
    public final void onStop() {
    }

    public int LJIILLIIL() {
        return this.q;
    }

    public boolean LJIJI() {
        return this.e;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea
    public final int getOrientation() {
        return this.l;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea
    public final boolean LIZJ() {
        boolean z = C164300dK.LIZ;
        return !C164300dK.LIZ;
    }

    public final WeakHandler LJIJJ() {
        return (WeakHandler) this.k.getValue();
    }

    public final int[] LJIJJLI() {
        return (int[]) this.f.getValue();
    }

    @Override // X.C0Y8V, X.C0YJ2
    public final void onDestroy() {
        ScrollStateObserver scrollStateObserver = this.f9360m;
        if (scrollStateObserver != null) {
            scrollStateObserver.LJIJ();
        }
        this.f9360m = null;
        LIZIZ();
        this.n = null;
    }

    @Override // X.C0Y8V, X.C0YJ2
    public final void onPause() {
        ScrollStateObserver scrollStateObserver = this.f9360m;
        if (scrollStateObserver != null) {
            scrollStateObserver.LJIJ();
        }
        this.f9360m = null;
        LIZIZ();
        this.n = null;
    }

    @Override // X.InterfaceC873720Y9f
    public final void LIZIZ() {
        QmiHandler.removeMessages2(LJIJJ(), 555);
        QmiHandler.removeMessages2(LJIJJ(), 16);
    }

    public final void LJJIIZ() {
        QmiHandler.removeMessages2(LJIJJ(), 555);
        Message messageObtain = Message.obtain();
        messageObtain.what = 555;
        LJIJJ().sendMessageDelayed(messageObtain, this.h.getAutoPlaySession());
    }

    public boolean LJIL() {
        NextLiveData<Integer> nextLiveDataYl1;
        Integer value;
        SearchIntermediateViewModel searchIntermediateViewModel = (SearchIntermediateViewModel) this.j.getValue();
        if (searchIntermediateViewModel == null || (nextLiveDataYl1 = searchIntermediateViewModel.yl1()) == null || (value = nextLiveDataYl1.getValue()) == null || value.intValue() != 0) {
            return false;
        }
        return true;
    }

    public void LJI() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.b, LJIJJLI());
        this.g.left = LJIJJLI()[0];
        Rect rect = this.g;
        int i = LJIJJLI()[1];
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        rect.top = i + ((int) UIUtils.dip2Px(appContextManager.getApplicationContext(), this.h.getFocusAreaTop()));
        this.g.right = LJIJJLI()[0] + this.b.getWidth();
        this.g.bottom = (LJIJJLI()[1] + this.b.getHeight()) - ((int) UIUtils.dip2Px(appContextManager.getApplicationContext(), this.h.getFocusAreaBottom()));
    }

    @Override // X.C0YVV
    public final void LJFF(int i) {
        this.r = i;
    }

    public void LJJIIJ(int i) {
        this.q = i;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea
    public final void setOrientation(int i) {
        this.l = i;
    }

    public final void LJJIIJZLJL(SearchCommodityAutoPlayConfig searchCommodityAutoPlayConfig) {
        Intrinsics.checkNotNullParameter(searchCommodityAutoPlayConfig, "<set-?>");
        this.h = searchCommodityAutoPlayConfig;
    }

    @Override // X.InterfaceC873720Y9f
    public final void LJ(FeedStructModel structModel) {
        Intrinsics.checkNotNullParameter(structModel, "structModel");
        AbstractC881790Ybm abstractC881790Ybm = this.s;
        if (abstractC881790Ybm != null) {
            abstractC881790Ybm.LIZ = structModel;
        }
    }

    public final void LJJIIZI(long j) {
        QmiHandler.removeMessages2(LJIJJ(), 555);
        Message messageObtain = Message.obtain();
        messageObtain.what = 555;
        LJIJJ().sendMessageDelayed(messageObtain, j);
    }

    public void handleMsg(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg.what == 555) {
            LJJII(0L);
        }
    }

    public Set<ScrollStateObserver> LJIIZILJ(Set<? extends ScrollStateObserver> observers) {
        Intrinsics.checkNotNullParameter(observers, "observers");
        TreeSet treeSet = new TreeSet(new Comparator() { // from class: X.0Ybg
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int iLJIIJJI;
                ScrollStateObserver scrollStateObserver = (ScrollStateObserver) obj;
                ScrollStateObserver scrollStateObserver2 = (ScrollStateObserver) obj2;
                int iLJIIJJI2 = 0;
                if (scrollStateObserver != null) {
                    iLJIIJJI = scrollStateObserver.LJIIJJI();
                } else {
                    iLJIIJJI = 0;
                }
                if (scrollStateObserver2 != null) {
                    iLJIIJJI2 = scrollStateObserver2.LJIIJJI();
                }
                return iLJIIJJI - iLJIIJJI2;
            }
        });
        for (ScrollStateObserver scrollStateObserver : observers) {
            if (LJJ(scrollStateObserver)) {
                treeSet.add(scrollStateObserver);
            }
        }
        return treeSet;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Integer LJIJ(ScrollStateObserver scrollStateObserver) {
        Aweme awemeInvoke = null;
        if (scrollStateObserver instanceof InterfaceC880610YZs) {
            Function1<? super Aweme, Integer> function1 = this.p;
            if (function1 == null) {
                return null;
            }
            Function0<Aweme> function0LJII = ((InterfaceC880610YZs) scrollStateObserver).LJII();
            if (function0LJII != null) {
                awemeInvoke = function0LJII.invoke();
            }
            return function1.invoke(awemeInvoke);
        }
        if (scrollStateObserver instanceof C873350Y7u) {
            Function1<? super Aweme, Integer> function12 = this.p;
            if (function12 == null) {
                return null;
            }
            return function12.invoke(((C873350Y7u) scrollStateObserver).n);
        }
        return Integer.valueOf(scrollStateObserver.LJIIJJI());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean LJJI(ScrollStateObserver scrollStateObserver) {
        if (scrollStateObserver != 0) {
            int i = scrollStateObserver.getLocation().top;
            int i2 = scrollStateObserver.getLocation().bottom;
            int i3 = i2 - i;
            if (scrollStateObserver instanceof InterfaceC880610YZs) {
                InterfaceC880610YZs interfaceC880610YZs = (InterfaceC880610YZs) scrollStateObserver;
                if (interfaceC880610YZs.LJFF() != null) {
                    InterfaceC880620YZt interfaceC880620YZtLJFF = interfaceC880610YZs.LJFF();
                    Intrinsics.checkNotNull(interfaceC880620YZtLJFF);
                    if (interfaceC880620YZtLJFF.LIZ(interfaceC880610YZs)) {
                        return false;
                    }
                }
            }
            Rect rect = this.g;
            if (i < rect.top) {
                if (i3 * this.h.getRollOutAreaPercent() <= i2 - this.g.top) {
                    return false;
                }
                return true;
            }
            if (rect.bottom < i2 && i3 * this.h.getRollOutAreaPercent() > this.g.bottom - i) {
                return true;
            }
        }
        return false;
    }

    public void LJJII(long j) {
        ScrollStateObserver scrollStateObserver;
        LJJIIJ(-1);
        this.f9361t = false;
        this.r = -1;
        AbstractC881790Ybm abstractC881790Ybm = this.s;
        if (abstractC881790Ybm != null) {
            abstractC881790Ybm.LIZ = null;
            abstractC881790Ybm.LIZIZ = false;
        }
        while (true) {
            if (((LinkedList) this.o).peek() != null) {
                scrollStateObserver = (ScrollStateObserver) ((LinkedList) this.o).poll();
                if (!LJJ(scrollStateObserver)) {
                    continue;
                }
            } else {
                scrollStateObserver = null;
            }
            if (!Intrinsics.areEqual(scrollStateObserver, this.f9360m) || scrollStateObserver == null) {
                break;
            }
        }
        ScrollStateObserver scrollStateObserver2 = this.f9360m;
        if (scrollStateObserver2 != null) {
            scrollStateObserver2.LJIJ();
        }
        this.f9360m = null;
        LIZIZ();
        this.n = null;
        if (scrollStateObserver != null && LJIL()) {
            this.f9360m = scrollStateObserver;
            LJJIJ(scrollStateObserver);
            if (scrollStateObserver instanceof SearchAutoPlayScrollStateObserver) {
                if (j > 0) {
                    ((SearchAutoPlayScrollStateObserver) scrollStateObserver).LJJIIZ(0, j);
                    return;
                } else {
                    scrollStateObserver.LJIL(0);
                    return;
                }
            }
            scrollStateObserver.LJIJJLI(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void LJJIJ(final ScrollStateObserver scrollStateObserver) {
        if (scrollStateObserver == 0) {
            return;
        }
        if (scrollStateObserver instanceof InterfaceC881830Ybq) {
            InterfaceC881830Ybq interfaceC881830Ybq = (InterfaceC881830Ybq) scrollStateObserver;
            if (interfaceC881830Ybq.LIZ()) {
                LJJIIZI(this.h.getLivePlaySession());
                return;
            }
            if (this.h.getVideoPlaySession() > 0) {
                LJJIIZI(this.h.getVideoPlaySession());
                return;
            } else {
                if (Intrinsics.areEqual(scrollStateObserver, this.n)) {
                    return;
                }
                this.n = scrollStateObserver;
                interfaceC881830Ybq.LJI(new Runnable() { // from class: X.0Ybj
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC881830Ybq) scrollStateObserver).LIZLLL();
                        this.LJJII(0L);
                    }
                });
                return;
            }
        }
        LJJIIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean LJJ(ScrollStateObserver scrollStateObserver) {
        if (scrollStateObserver != 0) {
            int i = scrollStateObserver.getLocation().top;
            int i2 = scrollStateObserver.getLocation().bottom;
            int i3 = i2 - i;
            boolean z = scrollStateObserver instanceof InterfaceC880610YZs;
            if (z) {
                InterfaceC880610YZs interfaceC880610YZs = (InterfaceC880610YZs) scrollStateObserver;
                if (interfaceC880610YZs.LJFF() != null) {
                    InterfaceC880620YZt interfaceC880620YZtLJFF = interfaceC880610YZs.LJFF();
                    Intrinsics.checkNotNull(interfaceC880620YZtLJFF);
                    if (interfaceC880620YZtLJFF.LIZ(interfaceC880610YZs)) {
                        return true;
                    }
                }
            }
            if ((scrollStateObserver instanceof InterfaceC875410YFs) && z && ((C880600YZr) this.d.getValue()).LIZ((InterfaceC880610YZs) scrollStateObserver)) {
                return true;
            }
            float floatValue = ABManager.getInstance().getFloatValue(true, "ecom_column_goods_play_active_ratio", 31744, 0.0f);
            if (floatValue <= 0.0f) {
                floatValue = -1.0f;
            }
            Float activeDisplayRatio = this.h.getActiveDisplayRatio();
            if (activeDisplayRatio != null) {
                floatValue = activeDisplayRatio.floatValue();
            }
            Rect rect = this.g;
            int i4 = rect.top;
            if (i4 <= i && rect.bottom >= i2) {
                if (floatValue > 0.0f) {
                    Rect rect2 = new Rect(0, 0, 0, 0);
                    View viewLJIILIIL = scrollStateObserver.LJIILIIL();
                    if (viewLJIILIIL != null) {
                        viewLJIILIIL.getGlobalVisibleRect(rect2);
                    }
                    if (i3 * floatValue >= rect2.height()) {
                        return false;
                    }
                }
                if (this.i && i < 0) {
                    return false;
                }
                return true;
            }
            if (i < i4) {
                if (i3 * this.h.getRollInAreaPercent() >= i2 - this.g.top) {
                    return false;
                }
                return true;
            }
            if (rect.bottom < i2 && i3 * this.h.getRollInAreaPercent() < this.g.bottom - i) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0188  */
    @Override // com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver LJIILJJIL(java.util.Set<? extends com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver> r13) {
        /*
            Method dump skipped, instructions count: 785
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.commodity.helper.SearchCommodityHittingArea.LJIILJJIL(java.util.Set):com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver");
    }

    @Override // X.C0YVV
    public final void LIZ(int i, Aweme aweme) {
        LJJIIJ(i);
    }

    public SearchCommodityHittingArea(FragmentActivity fragmentActivity, View view, a0 manager, Fragment fragment) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.a = fragmentActivity;
        this.b = view;
        this.c = fragment;
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(183));
        this.e = true;
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(184));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 205));
        this.g = new Rect(0, 0, 0, 0);
        this.h = C881700Ybd.LIZ();
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 204));
        this.o = new LinkedList();
        this.q = -1;
        this.r = -1;
    }
}
