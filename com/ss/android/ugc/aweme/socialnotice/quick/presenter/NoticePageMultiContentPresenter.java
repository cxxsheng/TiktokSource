package com.ss.android.ugc.aweme.socialnotice.quick.presenter;

import X.AnonymousClass1580;
import X.C1365020lW5;
import X.C159Q;
import X.C159U;
import X.C1CUO;
import X.C1CUU;
import X.C2241141Cgv;
import X.C2242051CiO;
import X.C2242061CiP;
import X.InterfaceC1364860lVp;
import X.InterfaceC2242071CiQ;
import Y.AObjectS183S0100000_48;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.dux.tabs.DuxTabLayout;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import com.ss.android.ugc.aweme.notice.api.bean.NotificationIndicator;
import com.ss.android.ugc.aweme.socialnotice.quick.presenter.NoticePageMultiContentPresenter;
import com.ss.android.ugc.aweme.socialnotice.quick.vm.NoticePageMultiContentVM;
import com.ss.android.ugc.aweme.socialnotice.view.diyview.DefaultPositionViewPager;
import com.ss.android.ugc.aweme.socialnotice.view.diyview.InteractiveTabLayout;
import com.ss.android.ugc.aweme.socialnotice.viewmodel.InteractiveNoticeSharedAVM;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes44.dex */
public final class NoticePageMultiContentPresenter extends BaseNoticePresenter<NoticePageMultiContentVM> implements InterfaceC1364860lVp {
    public DefaultPositionViewPager c;
    public InteractiveTabLayout d;
    public final Lazy e;
    public final Lazy f;
    public final C2242051CiO g;
    public final C2242061CiP h;

    @Override // com.ss.android.ugc.aweme.socialnotice.quick.presenter.BaseNoticePresenter
    public final boolean U() {
        return true;
    }

    @Override // X.InterfaceC1364860lVp
    public final ViewPager getViewPager() {
        return this.c;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.1CiO] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.1CiP] */
    public NoticePageMultiContentPresenter() {
        super(NoticePageMultiContentVM.class);
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 529));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 530));
        this.g = new ViewPager.OnPageChangeListener() { // from class: X.1CiO
            public boolean a;

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                if (this.a) {
                    this.b.T().fl1(i, "slide_change_tab", false);
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
                int currentItem;
                if (i != 0) {
                    if (i == 1) {
                        this.a = true;
                    }
                } else {
                    this.a = false;
                }
                NoticePageMultiContentPresenter noticePageMultiContentPresenter = this.b;
                DefaultPositionViewPager defaultPositionViewPager = noticePageMultiContentPresenter.c;
                if (defaultPositionViewPager != null) {
                    currentItem = defaultPositionViewPager.getCurrentItem();
                } else {
                    currentItem = -1;
                }
                InterfaceC2242071CiQ interfaceC2242071CiQX = noticePageMultiContentPresenter.X(currentItem);
                if (interfaceC2242071CiQX != null) {
                    interfaceC2242071CiQX.LLLL(i);
                }
            }
        };
        this.h = new C1CUO() { // from class: X.1CiP
            @Override // X.C1CUO
            public final void LIZ(DuxTabLayout.Tab tab) {
                InterfaceC2242071CiQ interfaceC2242071CiQX = this.LIZ.X(tab.getPosition());
                if (interfaceC2242071CiQX != null) {
                    interfaceC2242071CiQX.d1();
                }
            }

            @Override // X.C1CUO
            public final void LIZIZ(DuxTabLayout.Tab tab) {
                InterfaceC2242071CiQ interfaceC2242071CiQX;
                if (tab != null && (interfaceC2242071CiQX = this.LIZ.X(tab.getPosition())) != null) {
                    interfaceC2242071CiQX.c2();
                }
            }

            @Override // X.C1CUO
            public final void LIZJ(DuxTabLayout.Tab tab) {
                InterfaceC2242071CiQ interfaceC2242071CiQX;
                if (tab != null && (interfaceC2242071CiQX = this.LIZ.X(tab.getPosition())) != null) {
                    interfaceC2242071CiQX.LJLIIL();
                }
            }
        };
    }

    public final void Y() {
        boolean z;
        InteractiveTabLayout interactiveTabLayout = this.d;
        if (interactiveTabLayout != null) {
            Iterator it = ((ArrayList) interactiveTabLayout.c).iterator();
            while (it.hasNext()) {
                C1CUU c1cuu = (C1CUU) it.next();
                int unreadCount = c1cuu.LIZIZ.getUnreadCount();
                C159Q c159q = c1cuu.LIZIZ;
                Iterator<Map.Entry<Integer, Integer>> it2 = c159q.LJ.entrySet().iterator();
                while (true) {
                    z = false;
                    if (!it2.hasNext()) {
                        break;
                    }
                    Map.Entry<Integer, Integer> next = it2.next();
                    int[] iArr = {next.getKey().intValue()};
                    Lazy lazy = NoticeManager.LIZ;
                    c159q.LJ.put(next.getKey(), Integer.valueOf(RangesKt___RangesKt.coerceAtLeast(NoticeManager.LJI(iArr), 0)));
                }
                if (unreadCount != c159q.getUnreadCount()) {
                    int unreadCount2 = c1cuu.LIZIZ.getUnreadCount();
                    DuxBadgeView duxBadgeView = c1cuu.LIZ;
                    if (unreadCount2 > 0) {
                        z = true;
                    }
                    ViewExtensionsKt.LJIIJJI(duxBadgeView, z);
                    duxBadgeView.setText(String.valueOf(unreadCount2));
                }
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onColdLaunchPushClearUnreadEvent(AnonymousClass1580 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Y();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onNotificationIndicatorEvent(NotificationIndicator event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Y();
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.quick.presenter.BaseNoticePresenter
    public final void V(C2241141Cgv nContext) {
        Intrinsics.checkNotNullParameter(nContext, "nContext");
        T().cl1(getQContext().lifecycleOwner(), new AObjectS183S0100000_48(this, 91));
    }

    public final InterfaceC2242071CiQ X(int i) {
        ActivityResultCaller activityResultCaller = (Fragment) ((C159U) this.e.getValue()).b.get(i);
        if (activityResultCaller instanceof InterfaceC2242071CiQ) {
            return (InterfaceC2242071CiQ) activityResultCaller;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.quick.presenter.BaseNoticePresenter
    public final void W(C2241141Cgv nContext) {
        Intrinsics.checkNotNullParameter(nContext, "nContext");
        C1365020lW5.LIZ(this, InterfaceC1364860lVp.class, this);
        this.c = (DefaultPositionViewPager) getQuery().find(R.id.sdn).viewNullable();
        this.d = (InteractiveTabLayout) getQuery().find(R.id.sc0).viewNullable();
        InteractiveNoticeSharedAVM interactiveNoticeSharedAVM = (InteractiveNoticeSharedAVM) this.f.getValue();
        if (interactiveNoticeSharedAVM != null) {
            interactiveNoticeSharedAVM.a = new ALambdaS879S0100000_48(this, 528);
        }
    }
}
