package com.bytedance.android.livesdk.livecommerce.livereplay.presenter;

import X.C0OEQ;
import X.C0OHB;
import X.C0OHC;
import X.C0OHI;
import X.C0OHN;
import X.C0OHP;
import X.C2308241FGp;
import X.C2330211G3c;
import Y.AObjectS152S0100000_14;
import Y.ASListenerS7S0100000_14;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.livesdk.livecommerce.livereplay.viewmodel.AbsECScrollProductCardBaseVideModel;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import kotlin.jvm.internal.ALambdaS237S0300000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes7.dex */
public final class ECContainerUIPresenter extends QPresenter {
    public static final /* synthetic */ int c = 0;
    public final String a;
    public final ViewModelProvider.Factory b;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        C0OHB c0ohb;
        AbsECScrollProductCardBaseVideModel absECScrollProductCardBaseVideModelLIZ = C0OEQ.LIZ(getQContext(), this.a, this.b);
        if (absECScrollProductCardBaseVideModelLIZ == null) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) getQuery().view();
        if (recyclerView.getAdapter() == null) {
            recyclerView.setAdapter(new C0OHB(new C0OHC(absECScrollProductCardBaseVideModelLIZ.i, absECScrollProductCardBaseVideModelLIZ.e, absECScrollProductCardBaseVideModelLIZ.n, absECScrollProductCardBaseVideModelLIZ.f, absECScrollProductCardBaseVideModelLIZ.j, absECScrollProductCardBaseVideModelLIZ.l, absECScrollProductCardBaseVideModelLIZ.al1(), this.a, absECScrollProductCardBaseVideModelLIZ.k, this.b), recyclerView));
            recyclerView.addOnScrollListener(new ASListenerS7S0100000_14(absECScrollProductCardBaseVideModelLIZ, 3));
        }
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        LinearLayoutManager linearLayoutManager = null;
        if (adapter instanceof C0OHB) {
            c0ohb = (C0OHB) adapter;
        } else {
            c0ohb = null;
        }
        C2330211G3c.LIZJ(absECScrollProductCardBaseVideModelLIZ, getQContext().lifecycleOwner(), Reflection.getOrCreateKotlinClass(C0OHP.class), new ALambdaS898S0100000_14(c0ohb, 66));
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            linearLayoutManager = (LinearLayoutManager) layoutManager;
        }
        C2308241FGp.LIZ(absECScrollProductCardBaseVideModelLIZ, getQContext().lifecycleOwner(), new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.livereplay.presenter.ECContainerUIPresenter.onBind.3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0OHI) obj).LIZIZ;
            }
        }, new ALambdaS237S0300000_14(c0ohb, this, linearLayoutManager, 10));
        C2330211G3c.LIZJ(absECScrollProductCardBaseVideModelLIZ, getQContext().lifecycleOwner(), Reflection.getOrCreateKotlinClass(C0OHN.class), new ALambdaS237S0300000_14(this, c0ohb, linearLayoutManager, 11));
        absECScrollProductCardBaseVideModelLIZ.bl1().observe(getQContext().lifecycleOwner(), new AObjectS152S0100000_14(c0ohb, 3));
    }

    public ECContainerUIPresenter(String enterFrom, ViewModelProvider.Factory factory) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(factory, "factory");
        this.a = enterFrom;
        this.b = factory;
    }

    public final void T(C0OHB c0ohb, C0OHN c0ohn, LinearLayoutManager linearLayoutManager, final int i) {
        int itemCount;
        if (c0ohb != null) {
            itemCount = c0ohb.getItemCount();
        } else {
            itemCount = -1;
        }
        int i2 = c0ohn.LIZ;
        if (i2 >= 0 && i2 < itemCount) {
            if (c0ohn.LIZIZ) {
                if (linearLayoutManager != null) {
                    final Context context = getQContext().context();
                    int i3 = c0ohn.LIZ;
                    LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(context) { // from class: X.0OHV
                        @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.SmoothScroller
                        public final void onTargetFound(View targetView, RecyclerView.State state, RecyclerView.SmoothScroller.Action action) {
                            Intrinsics.checkNotNullParameter(targetView, "targetView");
                            Intrinsics.checkNotNullParameter(state, "state");
                            Intrinsics.checkNotNullParameter(action, "action");
                            super.onTargetFound(targetView, state, action);
                            int iCalculateDxToMakeVisible = calculateDxToMakeVisible(targetView, -1);
                            int iCalculateDyToMakeVisible = calculateDyToMakeVisible(targetView, getVerticalSnapPreference());
                            int iCalculateTimeForDeceleration = calculateTimeForDeceleration((int) Math.sqrt((iCalculateDxToMakeVisible * iCalculateDxToMakeVisible) + (iCalculateDyToMakeVisible * iCalculateDyToMakeVisible)));
                            if (iCalculateTimeForDeceleration > 0) {
                                action.update((-iCalculateDxToMakeVisible) - i, -iCalculateDyToMakeVisible, iCalculateTimeForDeceleration, this.mDecelerateInterpolator);
                            }
                        }
                    };
                    linearSmoothScroller.setTargetPosition(i3);
                    linearLayoutManager.startSmoothScroll(linearSmoothScroller);
                    return;
                }
                return;
            }
            if (linearLayoutManager == null) {
                return;
            }
            linearLayoutManager.scrollToPositionWithOffset(i2, i);
        }
    }
}
