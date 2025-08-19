package com.ss.android.ugc.aweme.socialnotice.quick.presenter.header;

import X.AnonymousClass1580;
import X.C1364790lVi;
import X.C1364900lVt;
import X.C1364910lVu;
import X.C2241141Cgv;
import X.InterfaceC1364890lVs;
import X.InterfaceC2241951CiE;
import Y.AObjectS166S0100000_29;
import android.animation.ObjectAnimator;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.indicator.IndicatorExternalsKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.kiwi.extension.QIManagerBindListener;
import com.ss.android.ugc.aweme.notice.api.bean.NotificationIndicator;
import com.ss.android.ugc.aweme.socialnotice.quick.manager.NoticeFilterPopUIManager;
import com.ss.android.ugc.aweme.socialnotice.quick.presenter.BaseNoticePresenter;
import com.ss.android.ugc.aweme.socialnotice.quick.presenter.header.NoticePageHeaderCompositeTabPresenter;
import com.ss.android.ugc.aweme.socialnotice.quick.vm.header.NoticeCompositeIndicatorVM;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes24.dex */
public final class NoticePageHeaderCompositeTabPresenter extends BaseNoticePresenter<NoticeCompositeIndicatorVM> {
    public static final /* synthetic */ KProperty<Object>[] h;
    public C1364790lVi c;
    public final NoticeFilterPopUIManager d;
    public final C1364900lVt e;
    public final C1364910lVu f;
    public final Lazy g;

    @Override // com.ss.android.ugc.aweme.socialnotice.quick.presenter.BaseNoticePresenter
    public final boolean U() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.quick.presenter.BaseNoticePresenter, com.ss.android.ugc.aweme.kiwi.presenter.lifecycle.QLifecyclePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        C1364790lVi c1364790lVi = this.c;
        if (c1364790lVi != null) {
            ViewPager viewPager = c1364790lVi.c;
            if (viewPager != null) {
                viewPager.removeOnPageChangeListener(c1364790lVi.f);
            }
            c1364790lVi.c = null;
            c1364790lVi.a = null;
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(NoticePageHeaderCompositeTabPresenter.class, "multiContentApi", "getMultiContentApi()Lcom/ss/android/ugc/aweme/socialnotice/quick/exposeapi/NoticePageMultiContentApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(NoticePageHeaderCompositeTabPresenter.class, "pageRootApi", "getPageRootApi()Lcom/ss/android/ugc/aweme/socialnotice/quick/exposeapi/NoticePageRootApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        h = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public NoticePageHeaderCompositeTabPresenter() {
        super(NoticeCompositeIndicatorVM.class);
        this.d = new NoticeFilterPopUIManager();
        this.e = new C1364900lVt(this);
        this.f = new C1364910lVu(this);
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 734));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onColdLaunchPushClearUnreadEvent(AnonymousClass1580 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C1364790lVi c1364790lVi = this.c;
        if (c1364790lVi != null) {
            c1364790lVi.LIZIZ();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onNotificationIndicatorEvent(NotificationIndicator event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C1364790lVi c1364790lVi = this.c;
        if (c1364790lVi != null) {
            c1364790lVi.LIZIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.quick.presenter.BaseNoticePresenter
    public final void V(C2241141Cgv nContext) {
        Intrinsics.checkNotNullParameter(nContext, "nContext");
        T().cl1(getQContext().lifecycleOwner(), new AObjectS166S0100000_29(this, 207));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0lVr] */
    @Override // com.ss.android.ugc.aweme.socialnotice.quick.presenter.BaseNoticePresenter
    public final void W(C2241141Cgv nContext) {
        Intrinsics.checkNotNullParameter(nContext, "nContext");
        this.c = (C1364790lVi) getQuery().viewNullable();
        InterfaceC1364890lVs interfaceC1364890lVs = (InterfaceC1364890lVs) this.f.getValue(this, h[1]);
        if (interfaceC1364890lVs != 0) {
            interfaceC1364890lVs.T90(new QIManagerBindListener() { // from class: X.0lVr
                @Override // com.ss.android.ugc.aweme.kiwi.extension.QIManagerBindListener
                public final void onBindInnerFinish() {
                    ViewPager viewPager;
                    NoticePageHeaderCompositeTabPresenter noticePageHeaderCompositeTabPresenter = this.LIZ;
                    noticePageHeaderCompositeTabPresenter.getClass();
                    C20277214Fr.LIZJ("NoticePageHeaderPresenter#onBindInnerFinish");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("multiContentApi ");
                    InterfaceC1364860lVp interfaceC1364860lVp = (InterfaceC1364860lVp) noticePageHeaderCompositeTabPresenter.e.getValue(noticePageHeaderCompositeTabPresenter, NoticePageHeaderCompositeTabPresenter.h[0]);
                    if (interfaceC1364860lVp != null) {
                        viewPager = interfaceC1364860lVp.getViewPager();
                    } else {
                        viewPager = null;
                    }
                    sb.append(viewPager);
                    C20277214Fr.LIZJ(StringBuilderCache.release(sb));
                    ((NoticeCompositeIndicatorVM) noticePageHeaderCompositeTabPresenter.g.getValue()).hl1();
                }
            });
        }
        this.d.LIZIZ(getQContext(), new InterfaceC2241951CiE() { // from class: X.0lVo
            @Override // X.InterfaceC2241951CiE
            public final void onDismiss() {
                C1364790lVi c1364790lVi = this.LIZ.c;
                if (c1364790lVi != null) {
                    Iterator it = ((ArrayList) c1364790lVi.e).iterator();
                    while (it.hasNext()) {
                        C1364830lVm c1364830lVm = ((C1364810lVk) it.next()).LIZIZ;
                        DuxImageView duxImageView = c1364830lVm.f;
                        if (duxImageView != null && c1364830lVm.getVisibility() == 0 && c1364830lVm.k) {
                            c1364830lVm.k = false;
                            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(duxImageView, "rotation", 180.0f, 0.0f);
                            objectAnimatorOfFloat.setDuration(200L);
                            objectAnimatorOfFloat.start();
                        }
                    }
                }
            }

            @Override // X.InterfaceC2241951CiE
            public final void LIZ(C1365050lW8 event) {
                Intrinsics.checkNotNullParameter(event, "event");
                this.LIZ.T().gl1(event);
            }

            @Override // X.InterfaceC2241951CiE
            public final void LIZIZ(String title, C1364990lW2 event) {
                Object next;
                C1364830lVm c1364830lVm;
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(event, "event");
                C1364790lVi c1364790lVi = this.LIZ.c;
                if (c1364790lVi != null) {
                    int i = event.LIZJ;
                    Iterator it = ((ArrayList) c1364790lVi.e).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (((C1364810lVk) next).LIZ.LIZ == i) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    C1364810lVk c1364810lVk = (C1364810lVk) next;
                    if (c1364810lVk != null && (c1364830lVm = c1364810lVk.LIZIZ) != null) {
                        DmtTextView dmtTextView = c1364830lVm.c;
                        if (dmtTextView != null) {
                            dmtTextView.setText(title);
                        }
                        ConstraintLayout constraintLayout = c1364830lVm.i;
                        if (constraintLayout != null) {
                            IndicatorExternalsKt.LIZ(constraintLayout, UnitUtils.dp2px((title.length() * 17) + 40));
                        }
                    }
                    c1364790lVi.LIZLLL(-1);
                }
            }
        });
    }
}
