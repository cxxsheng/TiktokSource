package com.bytedance.android.window.shop.holder;

import X.C0NJS;
import X.C0NJT;
import X.C0NJY;
import X.C0NOU;
import X.C0NPE;
import X.C596050NJg;
import X.C596250NKa;
import android.graphics.Rect;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.android.ec.core.widget.RoundedFrameLayout;
import com.bytedance.android.ec.hybrid.card.api.ECLynxCardErrorType;
import com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle;
import com.bytedance.android.ec.hybrid.card.util.ECLynxCardPerfSession;
import com.bytedance.android.ec.window.base.product.lynxcard.ECLynxCardEvent;
import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import com.bytedance.lynx.service.model.LynxServiceError;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowLynxHolder extends C0NOU<C0NJY> implements IECLynxCardLifeCycle {
    public WindowLayoutType A;
    public C0NJY B;
    public final Lazy C;
    public final Fragment w;
    public final Function2<C0NJY, ECLynxCardEvent, Unit> x;
    public final boolean y;
    public float z;

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onRealSuccess() {
    }

    @Override // X.C0NOU
    public final boolean r2() {
        return false;
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onDestroy() {
        IECLynxCardLifeCycle.DefaultImpls.onDestroy(this);
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onFirstScreen() {
        IECLynxCardLifeCycle.DefaultImpls.onFirstScreen(this);
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onLoadStart() {
        IECLynxCardLifeCycle.DefaultImpls.onLoadStart(this);
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onLoadSuccess() {
        IECLynxCardLifeCycle.DefaultImpls.onLoadSuccess(this);
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onRuntimeReady() {
        IECLynxCardLifeCycle.DefaultImpls.onRuntimeReady(this);
    }

    @Override // X.C0NL6
    public final boolean o2() {
        boolean zAreEqual;
        C0NJS c0njs;
        C0NJY c0njy = this.B;
        if (c0njy != null && (c0njs = c0njy.k) != null) {
            zAreEqual = Intrinsics.areEqual(c0njs.LIZIZ(), Boolean.FALSE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual) {
            if (this.z <= 0.5f) {
                return false;
            }
            return true;
        }
        if (this.A != WindowLayoutType.SINGLECOLUMN) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void createViewDuration(long j) {
        IECLynxCardLifeCycle.DefaultImpls.createViewDuration(this, j);
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onCreateKitViewEnd(long j) {
        IECLynxCardLifeCycle.DefaultImpls.onCreateKitViewEnd(this, j);
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onPreCreateView(boolean z) {
        IECLynxCardLifeCycle.DefaultImpls.onPreCreateView(this, z);
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onReceivedError(LynxServiceError lynxServiceError) {
        IECLynxCardLifeCycle.DefaultImpls.onReceivedError(this, lynxServiceError);
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onTimingSetup(Map<String, ? extends Object> map) {
        IECLynxCardLifeCycle.DefaultImpls.onTimingSetup(this, map);
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onTimingSetupPref(ECLynxCardPerfSession eCLynxCardPerfSession) {
        IECLynxCardLifeCycle.DefaultImpls.onTimingSetupPref(this, eCLynxCardPerfSession);
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onTimingUpdatePref(ECLynxCardPerfSession eCLynxCardPerfSession) {
        IECLynxCardLifeCycle.DefaultImpls.onTimingUpdatePref(this, eCLynxCardPerfSession);
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void useCache(String str) {
        IECLynxCardLifeCycle.DefaultImpls.useCache(this, str);
    }

    @Override // X.C0NOU, X.C0NL6
    public final void l2(C0NPE c0npe) {
        C0NJY vo = (C0NJY) c0npe;
        Intrinsics.checkNotNullParameter(vo, "vo");
        C0NJS c0njs = vo.k;
        if (c0njs != null) {
            this.z = c0njs.LIZLLL();
        }
        this.B = vo;
        super.l2(vo);
    }

    @Override // X.C0NOU
    public final QIPresenter q2(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        qGroupPresenter.add((QPresenter) this.C.getValue());
        if (this.y) {
            qGroupPresenter.add(new C596050NJg());
        }
        return qGroupPresenter;
    }

    @Override // X.C0NL6
    public final Rect m2(int i) {
        boolean zAreEqual;
        C0NJS c0njs;
        C0NJS c0njs2;
        C0NJT c0njtLIZ;
        C0NJY c0njy = this.B;
        if (c0njy != null && (c0njs2 = c0njy.k) != null && (c0njtLIZ = c0njs2.LIZ()) != null) {
            return new Rect(C596250NKa.LIZ(Integer.valueOf(c0njtLIZ.LIZIZ())), C596250NKa.LIZ(Integer.valueOf(c0njtLIZ.LJ())), C596250NKa.LIZ(Integer.valueOf(c0njtLIZ.LIZLLL())), C596250NKa.LIZ(Integer.valueOf(c0njtLIZ.LIZ())));
        }
        ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
        int spanIndex = ((StaggeredGridLayoutManager.LayoutParams) layoutParams).getSpanIndex();
        C0NJY c0njy2 = this.B;
        if (c0njy2 != null && (c0njs = c0njy2.k) != null) {
            zAreEqual = Intrinsics.areEqual(c0njs.LIZIZ(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (!zAreEqual) {
            if (this.z > 0.5f) {
                return new Rect(C596250NKa.LIZ(12), C596250NKa.LIZ(8), C596250NKa.LIZ(12), C596250NKa.LIZ(8));
            }
            if (spanIndex % 2 == 1) {
                return new Rect(C596250NKa.LIZ(Double.valueOf(4.5d)), 0, C596250NKa.LIZ(12), C596250NKa.LIZ(9));
            }
            return new Rect(C596250NKa.LIZ(12), 0, C596250NKa.LIZ(Double.valueOf(4.5d)), C596250NKa.LIZ(9));
        }
        if (this.A == WindowLayoutType.DOUBLECOLUMN) {
            if (spanIndex % 2 == 1) {
                return new Rect(C596250NKa.LIZ(Double.valueOf(4.5d)), 0, C596250NKa.LIZ(12), C596250NKa.LIZ(9));
            }
            return new Rect(C596250NKa.LIZ(12), 0, C596250NKa.LIZ(Double.valueOf(4.5d)), C596250NKa.LIZ(9));
        }
        return new Rect(C596250NKa.LIZ(12), 0, C596250NKa.LIZ(12), C596250NKa.LIZ(8));
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onTransDataTime(long j, long j2) {
        IECLynxCardLifeCycle.DefaultImpls.onTransDataTime(this, j, j2);
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onLoadFailed(ECLynxCardErrorType eCLynxCardErrorType, Integer num, String str) {
        IECLynxCardLifeCycle.DefaultImpls.onLoadFailed(this, eCLynxCardErrorType, num, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WindowLynxHolder(Fragment fragment, Function2<? super C0NJY, ? super ECLynxCardEvent, Unit> callback, boolean z) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(callback, "callback");
        RoundedFrameLayout roundedFrameLayout = new RoundedFrameLayout(fragment.getContext());
        roundedFrameLayout.setId(R.id.g5s);
        SceneContextHookUtil.setViewInvokePoint(roundedFrameLayout, "com.bytedance.android.window.shop.holder.WindowLynxHolder.<init>()");
        roundedFrameLayout.setMinimumHeight(5);
        super(fragment, roundedFrameLayout);
        this.w = fragment;
        this.x = callback;
        this.y = z;
        this.z = 1.0f;
        this.A = WindowLayoutType.DOUBLECOLUMN;
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 569));
    }
}
