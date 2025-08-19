package com.ss.android.ugc.aweme.openplatform.cardmanagement.tab;

import X.C0B5U;
import X.C0BOB;
import X.C0BOG;
import X.C1017930cUG;
import X.C19517211Hj;
import X.C2258008mF;
import X.C290550BKg;
import X.C682030QiM;
import X.InterfaceC1017920cUF;
import Y.ACListenerS40S0100000_2;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.vacant.DuxVacantView;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.scene.Scene;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.openplatform.cardmanagement.ProductionViewModel;
import com.ss.android.ugc.aweme.openplatform.cardmanagement.model.OpenVideoListModel;
import com.ss.android.ugc.aweme.openplatform.cardmanagement.peview.PreviewRootScene;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public class BaseOpenVideoLoadMoreFragment extends Fragment implements SceneInterface {
    public View d;
    public RecyclerView f;
    public C0BOB g;
    public Scene h;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 193));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 195));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 191));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, BuildConfig.VERSION_CODE));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 192));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f11476m = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 367));
    public final int n = 3;
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 313));
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 194));
    public final Lazy q = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 312));
    public final int r = R.layout.__res_0x7f0d2736;

    public void BV() {
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/openplatform/cardmanagement/tab/BaseOpenVideoLoadMoreFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseOpenVideoLoadMoreFragment";
    }

    public void refresh() {
    }

    public void zV() {
    }

    public C19517211Hj vV() {
        return new C19517211Hj(null);
    }

    public final View getRootView() {
        View view = this.d;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rootView");
        return null;
    }

    public final DmtStatusView getStatusView() {
        return (DmtStatusView) this.e.getValue();
    }

    public final BaseListPresenter<OpenVideoListModel> uV() {
        return (BaseListPresenter) this.f11476m.getValue();
    }

    public final C290550BKg wV() {
        return (C290550BKg) this.p.getValue();
    }

    public final ProductionViewModel xV() {
        return (ProductionViewModel) this.o.getValue();
    }

    public void AV() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id.slh).setVisibility(8);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        BV();
    }

    public final void EV(List<C0BOG> list) {
        if (list != null && !list.isEmpty()) {
            C0BOB c0bob = this.g;
            if (c0bob != null) {
                c0bob.setData(list);
                return;
            }
            return;
        }
        C0BOB c0bob2 = this.g;
        if (c0bob2 != null) {
            c0bob2.setData(null);
        }
    }

    public final void CV(C0BOG previewVideo) {
        Intrinsics.checkNotNullParameter(previewVideo, "previewVideo");
        Iterator it = ((ArrayList) xV().Yk1().f).iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (Intrinsics.areEqual(((C0BOG) next).LIZ(), previewVideo.LIZ())) {
                xV().s.setValue(Integer.valueOf(i));
                Scene scene = this.h;
                if (scene != null) {
                    C682030QiM.LIZIZ(scene).LLLILZJ(PreviewRootScene.class, null, null);
                    return;
                }
                return;
            }
            i = i2;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id._4ih_res_0x7f0ac600);
        this.f = recyclerView;
        if (recyclerView != null) {
            GridLayoutManager gridLayoutManager = new GridLayoutManager(requireActivity(), this.n);
            gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.1EJ4
                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public final int getSpanSize(int i) {
                    Integer numValueOf;
                    C0BOB c0bob = this.LIZ.g;
                    if (c0bob != null && (numValueOf = Integer.valueOf(c0bob.getItemViewType(i))) != null && numValueOf.intValue() == 1) {
                        return 1;
                    }
                    return this.LIZ.n;
                }
            });
            recyclerView.setLayoutManager(gridLayoutManager);
        }
        RecyclerView recyclerView2 = this.f;
        if (recyclerView2 != null) {
            final int i = this.n;
            final int iIntValue = ((Number) this.q.getValue()).intValue();
            recyclerView2.addItemDecoration(new RecyclerView.ItemDecoration(i, iIntValue) { // from class: X.05SJ
                public final int a;
                public final int b;
                public final boolean c = false;

                {
                    this.a = i;
                    this.b = iIntValue;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view2, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    int childAdapterPosition = parent.getChildAdapterPosition(view2);
                    int i2 = this.a;
                    int i3 = childAdapterPosition % i2;
                    if (this.c) {
                        int i4 = this.b;
                        outRect.left = i4 - ((i3 * i4) / i2);
                        outRect.right = ((i3 + 1) * i4) / i2;
                        if (childAdapterPosition < i2) {
                            outRect.top = i4;
                        }
                        outRect.bottom = i4;
                    } else {
                        int i5 = this.b;
                        outRect.left = (i3 * i5) / i2;
                        outRect.right = i5 - (((i3 + 1) * i5) / i2);
                        if (childAdapterPosition >= i2) {
                            outRect.top = i5;
                        }
                    }
                    if (parent.getAdapter() != null) {
                        RecyclerView.Adapter adapter = parent.getAdapter();
                        Intrinsics.checkNotNull(adapter);
                        adapter.getItemCount();
                    }
                }
            });
        }
        RecyclerView recyclerView3 = this.f;
        if (recyclerView3 != null) {
            recyclerView3.setOnFlingListener(new C1017930cUG(recyclerView3, (InterfaceC1017920cUF) this.j.getValue()));
        }
        C0BOB c0bob = new C0BOB(xV().al1());
        this.g = c0bob;
        c0bob.y = new C0B5U() { // from class: X.1EJ5
            @Override // X.C0B5U
            public final void LIZ(C0BOG openVideo) {
                Intrinsics.checkNotNullParameter(openVideo, "openVideo");
                this.LIZ.CV(openVideo);
            }
        };
        RecyclerView recyclerView4 = this.f;
        if (recyclerView4 != null) {
            recyclerView4.setAdapter(c0bob);
        }
        AV();
        DmtDefaultStatus dmtDefaultStatusLIZIZ = C2258008mF.LIZIZ(getContext(), new ACListenerS40S0100000_2(this, 3294));
        DmtDefaultView dmtDefaultView = new DmtDefaultView(getContext(), null);
        dmtDefaultView.setSupportDelayVisible(true);
        dmtDefaultView.setStatus(dmtDefaultStatusLIZIZ);
        DmtStatusView statusView = getStatusView();
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(requireActivity());
        builderCreateDefaultBuilder.setErrorView(dmtDefaultView);
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        DuxVacantView duxVacantView = new DuxVacantView(fragmentActivityRequireActivity, null, null, 14);
        String string = duxVacantView.getContext().getString(R.string.__res_0x7f116544);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        duxVacantView.setTitle(string);
        String string2 = duxVacantView.getContext().getString(R.string.__res_0x7f116543);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        duxVacantView.setDesc(string2);
        ViewExtensionsKt.makeGone(duxVacantView.getBtnView());
        ViewExtensionsKt.makeGone(duxVacantView.getSolutionEntranceView());
        duxVacantView.setStatusImageSize(DuxVacantView.StatusImageSize.STANDARD);
        duxVacantView.disableAutoFitImageSize();
        Drawable drawable = ContextCompat.getDrawable(requireActivity(), R.drawable.__res_0x7f084af1);
        Intrinsics.checkNotNull(drawable);
        duxVacantView.setStatusImage(drawable);
        duxVacantView.setAlignment(DuxVacantView.Alignment.CENTER);
        builderCreateDefaultBuilder.setEmptyView(duxVacantView);
        statusView.setBuilder(builderCreateDefaultBuilder);
        getStatusView().setUseScreenHeight(getResources().getDimensionPixelSize(R.dimen.__res_0x7f07070c));
        zV();
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, this.r, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return getRootView();
    }
}
