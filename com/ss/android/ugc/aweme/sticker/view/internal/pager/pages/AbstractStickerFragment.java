package com.ss.android.ugc.aweme.sticker.view.internal.pager.pages;

import X.C0OC2;
import X.C0RSW;
import X.C1825260xUP;
import X.C1827240xXb;
import X.C2314321Fbf;
import X.C703340Rbd;
import X.InterfaceC1826730xWm;
import X.InterfaceC21119517e2;
import X.InterfaceC691960QyN;
import X.InterfaceC700130RRo;
import X.InterfaceC708930Rke;
import Y.ASListenerS24S0100000_36;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.StickerAdapter;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import com.vivo.push.BuildConfig;
import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public abstract class AbstractStickerFragment<ADAPTER extends StickerAdapter<Effect>> extends Fragment implements InterfaceC1826730xWm<Fragment>, SceneInterface {
    public RecyclerView c;
    public LinearLayoutManager d;
    public InterfaceC21119517e2<CommonUiState> e;
    public ADAPTER f;
    public int g;
    public RecyclerView.RecycledViewPool h;
    public InterfaceC700130RRo j;
    public C1825260xUP k;
    public C0RSW l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f12859m;
    public boolean n;
    public final PublishSubject<Integer> o;

    @Override // X.InterfaceC1826730xWm
    public final Fragment asView() {
        return this;
    }

    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/sticker/view/internal/pager/pages/AbstractStickerFragment";
    }

    public String getSceneSimpleName() {
        return "AbstractStickerFragment";
    }

    public void wV() {
    }

    public abstract void xV();

    public final int getPosition() {
        return this.g;
    }

    public final InterfaceC691960QyN getClickController() {
        return getRequiredDependency().LIZIZ;
    }

    public final InterfaceC708930Rke getTagHandler() {
        return getRequiredDependency().LJ;
    }

    public final boolean vV() {
        if (this.j != null) {
            return true;
        }
        return false;
    }

    public AbstractStickerFragment() {
        PublishSubject<Integer> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.o = publishSubjectCreate;
    }

    @Override // X.C0RS6
    public final Observable<Integer> LLLLZI() {
        Observable<Integer> observableHide = this.o.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    public final C1825260xUP getOptionalDependency() {
        C1825260xUP c1825260xUP = this.k;
        if (c1825260xUP != null) {
            return c1825260xUP;
        }
        Intrinsics.throwUninitializedPropertyAccessException("optionalDependency");
        return null;
    }

    public final RecyclerView getRecyclerView() {
        RecyclerView recyclerView = this.c;
        if (recyclerView != null) {
            return recyclerView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
        return null;
    }

    public final C0RSW getRequiredDependency() {
        C0RSW c0rsw = this.l;
        if (c0rsw != null) {
            return c0rsw;
        }
        Intrinsics.throwUninitializedPropertyAccessException("requiredDependency");
        return null;
    }

    public final InterfaceC700130RRo getStickerDataManager() {
        InterfaceC700130RRo interfaceC700130RRo = this.j;
        if (interfaceC700130RRo != null) {
            return interfaceC700130RRo;
        }
        "Required value was null.".toString();
        throw new IllegalArgumentException("Required value was null.");
    }

    public final InterfaceC21119517e2<CommonUiState> uV() {
        InterfaceC21119517e2<CommonUiState> interfaceC21119517e2 = this.e;
        if (interfaceC21119517e2 != null) {
            return interfaceC21119517e2;
        }
        Intrinsics.throwUninitializedPropertyAccessException("statusView");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        if (!vV()) {
            return;
        }
        getRecyclerView().clearOnScrollListeners();
        getRecyclerView().clearOnChildAttachStateChangeListeners();
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        this.f12859m = z;
        if (this.n) {
            wV();
        }
    }

    public RecyclerView AV(View root) {
        int i;
        Intrinsics.checkNotNullParameter(root, "root");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.y4r);
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (!vV()) {
            i = 5;
        } else {
            i = getRequiredDependency().LJFF.LIZIZ;
        }
        recyclerView.setItemViewCacheSize(i);
        recyclerView.setRecycledViewPool(this.h);
        recyclerView.setHasFixedSize(C2314321Fbf.LIZIZ.LJII());
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "apply(...)");
        return recyclerView;
    }

    public GridLayoutManager zV(View root) {
        int i;
        Intrinsics.checkNotNullParameter(root, "root");
        if (!vV()) {
            i = 5;
        } else {
            i = getRequiredDependency().LJFF.LIZ;
        }
        return new GridLayoutManager(root.getContext(), i, 1, false);
    }

    public C703340Rbd BV(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to(CommonUiState.LOADING, new ALambdaS920S0100000_36(this, (AbstractStickerFragment<StickerAdapter<Effect>>) 502)), TuplesKt.to(CommonUiState.EMPTY, new ALambdaS920S0100000_36(this, (AbstractStickerFragment<StickerAdapter<Effect>>) 503)), TuplesKt.to(CommonUiState.ERROR, new ALambdaS920S0100000_36(this, (AbstractStickerFragment<StickerAdapter<Effect>>) BuildConfig.VERSION_CODE)));
        Context context = root.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C703340Rbd c703340Rbd = new C703340Rbd(context, mapMapOf, CommonUiState.NONE);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c703340Rbd, layoutParams);
        View view = getView();
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) view).addView(c703340Rbd);
        return c703340Rbd;
    }

    @Override // X.C0RS6
    public final void l(int i, boolean z) {
        if (this.f == null) {
            return;
        }
        if (z) {
            getRecyclerView().smoothScrollToPosition(0);
        } else {
            getRecyclerView().scrollToPosition(0);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C1827240xXb c1827240xXb;
        SpeedRecyclerView speedRecyclerView;
        float f;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        GridLayoutManager gridLayoutManagerZV = zV(view);
        Intrinsics.checkNotNullParameter(gridLayoutManagerZV, "<set-?>");
        this.d = gridLayoutManagerZV;
        RecyclerView recyclerViewAV = AV(view);
        if (this.l != null) {
            c1827240xXb = getRequiredDependency().LJFF.LJII;
        } else {
            c1827240xXb = null;
        }
        LinearLayoutManager linearLayoutManager = this.d;
        if (linearLayoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
            linearLayoutManager = null;
        }
        recyclerViewAV.setLayoutManager(linearLayoutManager);
        recyclerViewAV.addOnScrollListener(new ASListenerS24S0100000_36(this, 8));
        if (c1827240xXb != null && c1827240xXb.LJJIZ && getRequiredDependency().LJFF.LIZ == 4 && recyclerViewAV.getItemDecorationCount() == 0) {
            recyclerViewAV.addItemDecoration(new C0OC2());
            recyclerViewAV.setVerticalFadingEdgeEnabled(true);
            recyclerViewAV.setFadingEdgeLength(20);
        }
        this.c = recyclerViewAV;
        RecyclerView recyclerView = getRecyclerView();
        if ((recyclerView instanceof SpeedRecyclerView) && (speedRecyclerView = (SpeedRecyclerView) recyclerView) != null) {
            if (!vV()) {
                f = 1.0f;
            } else {
                f = getRequiredDependency().LJFF.LIZJ;
            }
            speedRecyclerView.setFlingYRatio(f);
        }
        C703340Rbd c703340RbdBV = BV(view);
        Intrinsics.checkNotNullParameter(c703340RbdBV, "<set-?>");
        this.e = c703340RbdBV;
        this.n = true;
        if (this.f12859m) {
            wV();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1e1b, viewGroup, false);
    }

    public void setData(int i, C0RSW requiredDependency, C1825260xUP optionalDependency, RecyclerView.RecycledViewPool recycledViewPool) {
        Intrinsics.checkNotNullParameter(requiredDependency, "requiredDependency");
        Intrinsics.checkNotNullParameter(optionalDependency, "optionalDependency");
        this.g = i;
        this.j = requiredDependency.LIZ;
        this.l = requiredDependency;
        this.k = optionalDependency;
        this.h = recycledViewPool;
    }
}
