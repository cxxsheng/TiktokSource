package com.bytedance.ies.ugc.aweme.hangout.feed.c2.presenter;

import X.C0ME3;
import X.C14M0;
import X.C14M1;
import X.C20293114Lu;
import X.C20293314Lw;
import Y.AObjectS177S0100000_40;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.ugc.aweme.hangout.feed.context.PageContext;
import com.bytedance.ies.ugc.aweme.hangout.feed.vm.StaggeredFeedRequestVM;
import com.bytedance.ies.ugc.aweme.hangout.service.HangoutRouteService;
import com.ss.android.ugc.aweme.homepage.land.router.IHomePageRouteService;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class RouteGroupPresenter implements QIPresenter, C14M1 {
    public final Lazy a;
    public final Lazy b;
    public final Fragment c;
    public final ArrayList<C14M0> d;
    public boolean e;
    public boolean f;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter
    public final boolean hasBind() {
        return this.e;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter
    public final void unbind() {
        if (this.e) {
            if (this.f) {
                HangoutRouteService hangoutRouteService = HangoutRouteService.a;
                ((CopyOnWriteArrayList) HangoutRouteService.c.getValue()).remove(this);
                this.f = false;
            }
            Iterator<C14M0> it = this.d.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                C14M0 next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                next.unbind();
            }
            HangoutRouteService hangoutRouteService2 = HangoutRouteService.a;
            if (HangoutRouteService.d) {
                ((IHomePageRouteService) HangoutRouteService.b.getValue()).removeRouteListener(hangoutRouteService2);
                HangoutRouteService.d = false;
            }
            HangoutRouteService.e = new C20293314Lw();
            ((CopyOnWriteArrayList) HangoutRouteService.c.getValue()).clear();
            this.e = false;
        }
    }

    @Override // X.C14M1
    public final void LIZ(C20293314Lw params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ((StaggeredFeedRequestVM) this.b.getValue()).b.getAndSet(params);
        Iterator<C14M0> it = this.d.iterator();
        while (it.hasNext()) {
            C14M0 next = it.next();
            if (next.LLJZ(false, params)) {
                next.LLJZIJLIL(false, params);
            }
        }
    }

    public RouteGroupPresenter(PageContext pageContext, C0ME3 c2Context) {
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        Intrinsics.checkNotNullParameter(c2Context, "c2Context");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.a = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS871S0100000_40(this, 36));
        this.b = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS871S0100000_40(this, 37));
        this.c = pageContext.LIZIZ;
        ArrayList<C14M0> arrayList = new ArrayList<>();
        this.d = arrayList;
        arrayList.add(new LandInLabelPresenter(pageContext));
        arrayList.add(new BackHotGuidePresenter(pageContext, c2Context));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter
    public final void bind(QModel qModel, View view, QUIManager qUIManager) {
        Intrinsics.checkNotNullParameter(view, "view");
        HangoutRouteService hangoutRouteService = HangoutRouteService.a;
        C20293314Lw c20293314Lw = HangoutRouteService.e;
        ((StaggeredFeedRequestVM) this.b.getValue()).b.getAndSet(c20293314Lw);
        Iterator<C14M0> it = this.d.iterator();
        while (it.hasNext()) {
            C14M0 next = it.next();
            next.bind(qModel, view, qUIManager);
            if (next.LLJZ(true, c20293314Lw)) {
                next.LLJZIJLIL(true, c20293314Lw);
            }
        }
        C20293114Lu c20293114Lu = (C20293114Lu) this.a.getValue();
        Fragment owner = this.c;
        AObjectS177S0100000_40 aObjectS177S0100000_40 = new AObjectS177S0100000_40(this, 20);
        c20293114Lu.getClass();
        Intrinsics.checkNotNullParameter(owner, "owner");
        c20293114Lu.c.observe(owner, aObjectS177S0100000_40);
        ((C20293114Lu) this.a.getValue()).bl1(this.c, new AObjectS177S0100000_40(this, 21));
        this.e = true;
    }
}
