package com.ss.android.ugc.aweme.movie.bottomsheet;

import X.C04EG;
import X.C1333890khs;
import X.C1342060kv3;
import X.C1342110kv8;
import X.C1342130kvA;
import X.C1342200kvH;
import X.C1342240kvL;
import X.C1342300kvR;
import X.C693750R3a;
import X.InterfaceC1228820hyP;
import X.InterfaceC1330820kcv;
import X.InterfaceC1331770keS;
import X.InterfaceC1342410kvc;
import X.InterfaceC1342960kwV;
import Y.AObjectS165S0100000_28;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.widget.bottomsheet.widget.BottomSheetPanelBehavior;
import com.ss.android.ugc.aweme.movie.presenter.MovieDetailViewModel;
import com.ss.android.ugc.aweme.movie.view.MovieDetailFragment;
import com.ss.android.ugc.aweme.movie.widget.DefaultMovieHeaderWidget;
import com.ss.android.ugc.aweme.tools_detail.common.bottomsheet.BottomSheetController;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class BottomSheetMovieDetailFragment extends MovieDetailFragment implements InterfaceC1342960kwV, InterfaceC1331770keS {
    public Map<Integer, View> V = new LinkedHashMap();
    public final Lazy W = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 422));

    @Override // X.InterfaceC1342960kwV
    public final void LLJZIJLIL() {
    }

    @Override // com.ss.android.ugc.aweme.movie.view.MovieDetailFragment, X.AbstractC1330750kco
    public final int getResId() {
        return R.layout.__res_0x7f0d3726;
    }

    @Override // com.ss.android.ugc.aweme.movie.view.MovieDetailFragment, com.ss.android.ugc.aweme.challenge.ui.BaseDetailFragment, X.AbstractC1330750kco, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/movie/bottomsheet/BottomSheetMovieDetailFragment";
    }

    @Override // com.ss.android.ugc.aweme.movie.view.MovieDetailFragment, com.ss.android.ugc.aweme.challenge.ui.BaseDetailFragment, X.AbstractC1330750kco, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "BottomSheetMovieDetailFragment";
    }

    @Override // X.InterfaceC1331770keS
    public final /* synthetic */ void onFirstLoadCount(int i) {
    }

    @Override // X.InterfaceC1342960kwV
    public final View D2() {
        return _$_findCachedViewById(R.id.hte);
    }

    @Override // com.ss.android.ugc.aweme.movie.view.MovieDetailFragment
    public final void _$_clearFindViewByIdCache() {
        this.V.clear();
    }

    @Override // com.ss.android.ugc.aweme.movie.view.MovieDetailFragment, X.AbstractC1330750kco, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // X.InterfaceC1342960kwV
    public final AppBarLayout i2() {
        return (AppBarLayout) _$_findCachedViewById(R.id._81_res_0x7f0a05cc);
    }

    public final BottomSheetController xV() {
        return (BottomSheetController) this.W.getValue();
    }

    @Override // com.ss.android.ugc.aweme.movie.view.MovieDetailFragment
    public final DmtStatusView.Builder createStatusViewBuilder() {
        return xV().pa(null, null, new ALambdaS859S0100000_28(this, 423));
    }

    @Override // com.ss.android.ugc.aweme.movie.view.MovieDetailFragment
    public final void refresh() {
        InterfaceC1342410kvc interfaceC1342410kvcLIZ;
        super.refresh();
        if (!this.p && (interfaceC1342410kvcLIZ = xV().LIZ()) != null) {
            interfaceC1342410kvcLIZ.setBottomViewEnable(false);
        }
    }

    @Override // X.InterfaceC1342960kwV
    public final View H() {
        Object obj;
        Object next;
        Iterator<T> it = getWidgetInstaller().A5().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof C693750R3a) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof C693750R3a) {
            obj = next;
        }
        C1342240kvL c1342240kvL = (C1342240kvL) obj;
        Intrinsics.checkNotNull(c1342240kvL);
        return c1342240kvL.a;
    }

    @Override // com.ss.android.ugc.aweme.movie.view.MovieDetailFragment
    public final void installWidgets() {
        InterfaceC1342410kvc interfaceC1342410kvcLIZ = xV().LIZ();
        if (interfaceC1342410kvcLIZ != null) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            Lifecycle lifecycle = getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
            C1342060kv3 c1342060kv3 = new C1342060kv3(activity, lifecycle);
            ViewGroup viewGroup = (ViewGroup) _$_findCachedViewById(R.id._0l9_res_0x7f0aad51);
            MutableLiveData<C1342200kvH> mutableLiveData = this.K;
            Lifecycle lifecycle2 = c1342060kv3.b;
            MovieDetailViewModel viewModel = getViewModel();
            Integer num = this.g;
            if (num != null) {
                num.intValue();
            }
            C693750R3a c693750R3a = new C693750R3a(lifecycle2, viewModel, new C04EG(c1342060kv3.a, null, 14));
            C1342300kvR.LIZ(c1342060kv3, viewGroup, c693750R3a);
            mutableLiveData.observe(c1342060kv3, new AObjectS165S0100000_28(c693750R3a, 243));
            ViewGroup viewGroup2 = (ViewGroup) _$_findCachedViewById(R.id.hte);
            MutableLiveData<C1342200kvH> mutableLiveData2 = this.K;
            final FragmentActivity activity2 = getActivity();
            Intrinsics.checkNotNull(activity2);
            final Lifecycle lifecycle3 = c1342060kv3.b;
            final MovieDetailViewModel viewModel2 = getViewModel();
            String str = this.e;
            if (str == null) {
                str = "";
            }
            final Integer num2 = this.g;
            final String str2 = this.v;
            final String str3 = this.f11359t;
            final String str4 = str;
            DefaultMovieHeaderWidget defaultMovieHeaderWidget = new DefaultMovieHeaderWidget(activity2, lifecycle3, viewModel2, str4, num2, str2, str3) { // from class: X.0kv6
                @Override // com.ss.android.ugc.aweme.movie.widget.DefaultMovieHeaderWidget
                public final int LJ() {
                    return R.layout.__res_0x7f0d3717;
                }

                @Override // com.ss.android.ugc.aweme.movie.widget.DefaultMovieHeaderWidget
                public final int LJFF(boolean z) {
                    return z ? R.drawable.__res_0x7f083093 : R.drawable.__res_0x7f0831bd;
                }

                @Override // com.ss.android.ugc.aweme.movie.widget.DefaultMovieHeaderWidget, X.InterfaceC1342490kvk
                public final void LIZ(ViewGroup container) throws Throwable {
                    Intrinsics.checkNotNullParameter(container, "container");
                    super.LIZ(container);
                    ViewGroup viewGroup3 = this.i;
                    DmtTextView dmtTextView = null;
                    if (viewGroup3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("headerLayout");
                        viewGroup3 = null;
                    }
                    ViewGroup.LayoutParams layoutParams = viewGroup3.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = 0;
                    DmtTextView dmtTextView2 = this.k;
                    if (dmtTextView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("titleTv");
                        dmtTextView2 = null;
                    }
                    dmtTextView2.setTextColor(C1340540ksb.LIZJ(R.color.TextReverse, this.a));
                    DmtTextView dmtTextView3 = this.l;
                    if (dmtTextView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("subTitle");
                        dmtTextView3 = null;
                    }
                    dmtTextView3.setTextColor(C1340540ksb.LIZJ(R.color.TextReverse3, this.a));
                    TextView textView = this.n;
                    if (textView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mAuthorNickname");
                        textView = null;
                    }
                    textView.setTextColor(C1340540ksb.LIZJ(R.color.TextReverse2, this.a));
                    LJI().setBackgroundResource(R.drawable.__res_0x7f080d3c);
                    DmtTextView dmtTextView4 = this.q;
                    if (dmtTextView4 != null) {
                        dmtTextView = dmtTextView4;
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("mCollectTxt");
                    }
                    dmtTextView.setTextColor(C1340540ksb.LIZJ(R.color.TextReverse, this.a));
                    ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id.a3_)).setImageResource(R.drawable.__res_0x7f083101);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(activity2, lifecycle3, viewModel2, str4, num2, str2, str3, Boolean.FALSE);
                    Intrinsics.checkNotNullParameter(activity2, "context");
                    Intrinsics.checkNotNullParameter(lifecycle3, "lifecycle");
                    Intrinsics.checkNotNullParameter(viewModel2, "viewModel");
                    Intrinsics.checkNotNullParameter(str4, "mvId");
                }
            };
            C1342300kvR.LIZ(c1342060kv3, viewGroup2, defaultMovieHeaderWidget);
            mutableLiveData2.observe(c1342060kv3, new AObjectS165S0100000_28(defaultMovieHeaderWidget, 243));
            C1342300kvR.LIZ(c1342060kv3, interfaceC1342410kvcLIZ.bottomView(), new C1342110kv8(new ALambdaS912S0100000_28(this, 236)));
            this.L = c1342060kv3;
            return;
        }
        super.installWidgets();
    }

    @Override // com.ss.android.ugc.aweme.movie.view.MovieDetailFragment, X.AbstractC1330750kco
    public final InterfaceC1330820kcv createAnimator(ViewGroup viewGroup) {
        FrameLayout frameLayoutBottomView;
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        InterfaceC1342410kvc interfaceC1342410kvcLIZ = xV().LIZ();
        if (interfaceC1342410kvcLIZ != null && (frameLayoutBottomView = interfaceC1342410kvcLIZ.bottomView()) != null) {
            return new C1333890khs(frameLayoutBottomView, Boolean.FALSE);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.movie.view.MovieDetailFragment, X.InterfaceC433040Grj
    public final void onLoadMovieFailed(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        super.onLoadMovieFailed(e);
        InterfaceC1342410kvc interfaceC1342410kvcLIZ = xV().LIZ();
        if (interfaceC1342410kvcLIZ != null) {
            interfaceC1342410kvcLIZ.setBottomViewEnable(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.movie.view.MovieDetailFragment
    public final View _$_findCachedViewById(int i) {
        if (this.V == null) {
            this.V = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.V.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.V.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        final BottomSheetController bottomSheetControllerXV = xV();
        InterfaceC1342410kvc interfaceC1342410kvcLIZ = bottomSheetControllerXV.LIZ();
        if (interfaceC1342410kvcLIZ != null) {
            interfaceC1342410kvcLIZ.setBottomSheetExpandable(false);
        }
        InterfaceC1342410kvc interfaceC1342410kvcLIZ2 = bottomSheetControllerXV.LIZ();
        if (interfaceC1342410kvcLIZ2 != null) {
            AppBarLayout appBarLayoutI2 = bottomSheetControllerXV.b.i2();
            BottomSheetPanelBehavior<View> bottomSheetPanelBehaviorBottomSheetBehavior = interfaceC1342410kvcLIZ2.bottomSheetBehavior();
            Intrinsics.checkNotNull(bottomSheetPanelBehaviorBottomSheetBehavior);
            appBarLayoutI2.addOnOffsetChangedListener((AppBarLayout.OnOffsetChangedListener) bottomSheetControllerXV);
            InterfaceC1228820hyP interfaceC1228820hyP = new InterfaceC1228820hyP() { // from class: X.0kva
                @Override // X.InterfaceC1228820hyP
                public final boolean LIZ(float f, MotionEvent event, boolean z) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (f > 0.0f) {
                        if (!bottomSheetControllerXV.c) {
                            return true;
                        }
                        return false;
                    }
                    return z;
                }
            };
            bottomSheetPanelBehaviorBottomSheetBehavior.getClass();
            bottomSheetPanelBehaviorBottomSheetBehavior.A = interfaceC1228820hyP;
            interfaceC1342410kvcLIZ2.addBottomSheetStateChangedListener(bottomSheetControllerXV.r);
        }
        bottomSheetControllerXV.b.i2().addOnOffsetChangedListener((AppBarLayout.OnOffsetChangedListener) bottomSheetControllerXV);
        getMHotFragment().v = this;
        BottomSheetController bottomSheetControllerXV2 = xV();
        String str = this.e;
        if (str == null) {
            str = "";
        }
        bottomSheetControllerXV2.getClass();
        bottomSheetControllerXV2.j = "mv";
        bottomSheetControllerXV2.k = "mv_id";
        bottomSheetControllerXV2.l = str;
        bottomSheetControllerXV2.f13628m = "mv_page";
    }

    @Override // com.ss.android.ugc.aweme.movie.view.MovieDetailFragment, X.InterfaceC433040Grj
    public final void onLoadMovieSuccess(C1342130kvA mvDetailModel) {
        Object next;
        Intrinsics.checkNotNullParameter(mvDetailModel, "mvDetailModel");
        super.onLoadMovieSuccess(mvDetailModel);
        InterfaceC1342410kvc interfaceC1342410kvcLIZ = xV().LIZ();
        if (interfaceC1342410kvcLIZ != null) {
            interfaceC1342410kvcLIZ.setBottomViewEnable(true);
        }
        Iterator<T> it = getWidgetInstaller().A5().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof C1342110kv8) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof C1342110kv8)) {
            next = null;
        }
        C1342110kv8 c1342110kv8 = (C1342110kv8) next;
        if (c1342110kv8 != null) {
            View view = c1342110kv8.f;
            if (view != null) {
                view.setClickable(true);
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("startRecordView");
            }
        }
    }

    @Override // X.InterfaceC1331770keS
    public final void onLoadResult(boolean z, int i) {
        InterfaceC1342410kvc interfaceC1342410kvcLIZ;
        if (i == 0 && (interfaceC1342410kvcLIZ = xV().LIZ()) != null) {
            interfaceC1342410kvcLIZ.setBottomSheetExpandable(true);
        }
    }
}
