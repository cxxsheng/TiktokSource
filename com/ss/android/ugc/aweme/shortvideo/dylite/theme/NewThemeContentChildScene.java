package com.ss.android.ugc.aweme.shortvideo.dylite.theme;

import X.C0R2F;
import X.C0R2L;
import X.C0R2T;
import X.C0R2U;
import X.C0R2Y;
import X.C0R2Z;
import X.C693520R2d;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.dylite.theme.adapter.CenterLinearLayoutManager;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import java.util.List;
import kotlin.jvm.internal.ALambdaS18S1101000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class NewThemeContentChildScene extends C0R2L {
    public RecyclerView s;

    /* renamed from: t, reason: collision with root package name */
    public C0R2Y f12400t;
    public C0R2Z u;
    public RecyclerView v;

    @Override // X.C0R2L
    public final int LLJJIJIL() {
        return R.layout.__res_0x7f0d4453;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0R2L
    public final void LLJJJIL(List<? extends Object> list) {
        String name;
        C693520R2d c693520R2d;
        EffectCategoryModel effectCategoryModel;
        C0R2Y c0r2y = this.f12400t;
        C0R2Z c0r2z = null;
        if (c0r2y == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabAdapter");
            c0r2y = null;
        }
        c0r2y.d = list;
        c0r2y.notifyDataSetChanged();
        C0R2Z c0r2z2 = this.u;
        if (c0r2z2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleAdapter");
            c0r2z2 = null;
        }
        c0r2z2.c = list;
        c0r2z2.LLLLIL(0);
        c0r2z2.notifyDataSetChanged();
        ShortVideoContext shortVideoContext = getShortVideoContext();
        C0R2Z c0r2z3 = this.u;
        if (c0r2z3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleAdapter");
            c0r2z3 = null;
        }
        List<C693520R2d> list2 = c0r2z3.c;
        if (list2 != null && (c693520R2d = list2.get(0)) != null && (effectCategoryModel = c693520R2d.LIZ) != null) {
            name = effectCategoryModel.getName();
        } else {
            name = null;
        }
        ThemeMobHelper.LIZLLL(shortVideoContext, 0, name);
        C0R2Z c0r2z4 = this.u;
        if (c0r2z4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleAdapter");
        } else {
            c0r2z = c0r2z4;
        }
        c0r2z.d = new ALambdaS900S0100000_16(this, 458);
    }

    @Override // X.C0R2L
    public final void LLJJJ(ViewGroup view) {
        Intrinsics.checkNotNullParameter(view, "view");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0f__res_0x7f0aac5f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.s = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(requireActivity(), 0, false);
        RecyclerView recyclerView = this.s;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("themeTabRv");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(linearLayoutManager);
        PagerSnapHelper pagerSnapHelper = new PagerSnapHelper();
        RecyclerView recyclerView2 = this.s;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("themeTabRv");
            recyclerView2 = null;
        }
        pagerSnapHelper.attachToRecyclerView(recyclerView2);
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.f12400t = new C0R2Y((FragmentActivity) activity, this.b, getShortVideoContext());
        RecyclerView recyclerView3 = this.s;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("themeTabRv");
            recyclerView3 = null;
        }
        C0R2Y c0r2y = this.f12400t;
        if (c0r2y == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabAdapter");
            c0r2y = null;
        }
        recyclerView3.setAdapter(c0r2y);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0ge_res_0x7f0aac67);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.v = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Activity activity2 = getActivity();
        Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.u = new C0R2Z(this.b, (FragmentActivity) activity2);
        CenterLinearLayoutManager centerLinearLayoutManager = new CenterLinearLayoutManager(requireActivity());
        centerLinearLayoutManager.setOrientation(0);
        RecyclerView recyclerView4 = this.v;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("themeTitleRv");
            recyclerView4 = null;
        }
        recyclerView4.setLayoutManager(centerLinearLayoutManager);
        RecyclerView recyclerView5 = this.v;
        if (recyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("themeTitleRv");
            recyclerView5 = null;
        }
        C0R2Z c0r2z = this.u;
        if (c0r2z == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleAdapter");
            c0r2z = null;
        }
        recyclerView5.setAdapter(c0r2z);
        C0R2T c0r2t = new C0R2T();
        RecyclerView recyclerView6 = this.v;
        if (recyclerView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("themeTitleRv");
        } else {
            recyclerView6.addOnScrollListener(c0r2t.LIZLLL);
        }
        c0r2t.LIZJ = new C0R2U() { // from class: X.0R2b
            @Override // X.C0R2U
            public final void LIZ() {
            }

            @Override // X.C0R2U
            public final void LIZIZ(int i) {
                C693520R2d c693520R2d;
                EffectCategoryModel effectCategoryModel;
                C0R2Z c0r2z2 = this.LIZ.u;
                String name = null;
                if (c0r2z2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("titleAdapter");
                    c0r2z2 = null;
                }
                List<C693520R2d> list = c0r2z2.c;
                if (list != null && !list.isEmpty()) {
                    C0R2Z c0r2z3 = this.LIZ.u;
                    if (c0r2z3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("titleAdapter");
                        c0r2z3 = null;
                    }
                    List<C693520R2d> list2 = c0r2z3.c;
                    Intrinsics.checkNotNull(list2);
                    if (list2.size() <= i) {
                        return;
                    }
                    ShortVideoContext shortVideoContext = this.LIZ.getShortVideoContext();
                    C0R2Z c0r2z4 = this.LIZ.u;
                    if (c0r2z4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("titleAdapter");
                        c0r2z4 = null;
                    }
                    List<C693520R2d> list3 = c0r2z4.c;
                    if (list3 != null && (c693520R2d = list3.get(i)) != null && (effectCategoryModel = c693520R2d.LIZ) != null) {
                        name = effectCategoryModel.getName();
                    }
                    Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                    CreativeMonitorExperiment.LJII("show_concept", new ALambdaS18S1101000_16(shortVideoContext, i, name, 6));
                }
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewThemeContentChildScene(C0R2F backPressedListener, ObjectContainer diContainer) {
        super(backPressedListener, diContainer);
        Intrinsics.checkNotNullParameter(backPressedListener, "backPressedListener");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
    }
}
