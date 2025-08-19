package com.bytedance.ies.ugc.aweme.photos.detail.flow.page.bar;

import X.AbstractC1071370dsS;
import X.C1071340dsP;
import X.C1071640dst;
import X.C1071660dsv;
import X.C1305904x4;
import X.C1688480tvn;
import X.C964050b5M;
import X.InterfaceC1068150dnG;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.bytedance.ies.ugc.aweme.ab.PhotoDetailPageRelatedRecommendExperiment;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.category.utils.ViewUtilsKt;
import com.bytedance.ies.ugc.aweme.photos.ab.PhotosFlowPageOpenOpt3AB;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.vm.LargeScreenPageVM;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.ies.ugc.aweme.photos.widget.utils.LargeFontStyleHelper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KFunction;

/* loaded from: classes18.dex */
public final class TopOneBarPresenter extends AbstractC1071370dsS {
    public View A;
    public final KFunction<Unit> B;
    public final OwnerViewModelLazy h = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1071660dsv.class), new ALambdaS855S0100000_24(this, 106), null);
    public final OwnerViewModelLazy i = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1071640dst.class), new ALambdaS855S0100000_24((InterfaceC1068150dnG) this, 107), null);
    public final OwnerViewModelLazy j = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(LargeScreenPageVM.class), new ALambdaS855S0100000_24(this, 105), null);
    public final QGroupPresenter k;
    public QGroupPresenter l;

    /* renamed from: m, reason: collision with root package name */
    public View f7766m;
    public View n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public AppBarLayout f7767t;
    public ViewPager u;
    public TabLayout v;
    public View w;
    public DuxTextView x;
    public View y;
    public DuxTextView z;

    public final Set<View> LJJJ() {
        return (Set) this.q.getValue();
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIJ() {
        this.k.unbind();
        QGroupPresenter qGroupPresenter = this.l;
        if (qGroupPresenter != null) {
            qGroupPresenter.unbind();
        }
        AppBarLayout appBarLayout = this.f7767t;
        if (appBarLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appBarLayout");
            appBarLayout = null;
        }
        appBarLayout.removeOnOffsetChangedListener((AppBarLayout.OnOffsetChangedListener) new C1071340dsP((Function2) this.B));
    }

    public TopOneBarPresenter() {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        qGroupPresenter.add(new TopBackPresenter());
        qGroupPresenter.add(new TopSearchPresenter());
        this.k = qGroupPresenter;
        this.o = CommonUtilsKt.LJJIIZ(new ALambdaS855S0100000_24(this, 104));
        this.p = CommonUtilsKt.LJJIIZ(AFLambdaS317S0000000_19.get$arr$(134));
        this.q = CommonUtilsKt.LJJIIZ(AFLambdaS317S0000000_19.get$arr$(133));
        this.r = true;
        this.s = true;
        this.B = new TopOneBarPresenter$onOffsetChangedListener$1(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1077990e38
    public final void LJJIIJZLJL() {
        Object objCreateFailure;
        Activity activity;
        T t2;
        AppBarLayout appBarLayout = null;
        try {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            Context context = getContext();
            if (context instanceof Activity) {
                activity = (Activity) context;
            } else {
                activity = null;
            }
            if (activity != null && PhotosFlowPageOpenOpt3AB.LIZ.getNitaPreloadInflateOpt()) {
                View viewLIZ = C1688480tvn.LIZ(activity, R.layout.__res_0x7f0d27f4, "flow_page_nita_view_constraint2");
                if (viewLIZ != null) {
                    View viewLJJII = LJJII(R.id.szd);
                    t2 = viewLIZ;
                    if (viewLJJII instanceof ViewGroup) {
                        ViewGroup viewGroup = (ViewGroup) viewLJJII;
                        t2 = viewLIZ;
                        if (viewGroup != null) {
                            viewGroup.addView(viewLIZ);
                            viewGroup.setVisibility(0);
                            t2 = viewLIZ;
                        }
                    }
                } else {
                    t2 = 0;
                }
                objectRef.element = t2;
            }
            objCreateFailure = (View) objectRef.element;
            if (objCreateFailure == null) {
                objCreateFailure = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d27f3, (ViewGroup) LJJII(R.id.szd), true);
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.ph.de.flo.pag.bar6.top26", "obi", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1873isSuccessimpl(objCreateFailure)) {
            View view = (View) objCreateFailure;
            this.f7766m = view;
            view.setVisibility(0);
            Intrinsics.checkNotNull(view);
            Context context2 = view.getContext();
            Intrinsics.checkNotNull(context2);
            ViewUtilsKt.LJIIJ(LargeFontStyleHelper.Attr.LJJIJ(context2), view);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_back);
            if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof View)) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                int iLJJIIZI = LargeFontStyleHelper.Attr.LJJIIZI(context2);
                ViewUtilsKt.LJIIJJI(iLJJIIZI, iLJJIIZI, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ka__res_0x7f0a4648);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof View) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                int iLJJIIZI2 = LargeFontStyleHelper.Attr.LJJIIZI(context2);
                ViewUtilsKt.LJIIJJI(iLJJIIZI2, iLJJIIZI2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            }
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        View view2 = (View) objCreateFailure;
        if (view2 == null) {
            return;
        }
        this.k.bind((QModel) LJJI(), view2, LJJIJIIJI());
        this.u = (ViewPager) LJJII(R.id.s___res_0x7f0a7f28);
        this.v = (TabLayout) LJJII(R.id.s_9_res_0x7f0a7f26);
        this.n = LJJII(R.id.a_e_res_0x7f0a0cc6);
        this.w = LJJII(R.id._007_res_0x7f0aafbf);
        this.y = LJJII(R.id.edl);
        this.x = (DuxTextView) LJJII(R.id.edj);
        this.A = LJJII(R.id.vvq);
        this.z = (DuxTextView) LJJII(R.id.vvp);
        this.f7767t = (AppBarLayout) LJJII(R.id.a06);
        ((C1071640dst) this.i.getValue()).a.LIZLLL(getOwner(), new C1305904x4(new ALambdaS908S0100000_24(this, 52)));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._0xy_res_0x7f0aaf3c);
        if (((LargeScreenPageVM) this.j.getValue()).e.getValue() != LargeScreenPageVM.Orientation.HORIZONTAL) {
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
            ViewExtentionKt.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, true);
        }
        ((LargeScreenPageVM) this.j.getValue()).a.LIZLLL(getOwner(), new C1305904x4(new ALambdaS908S0100000_24(view2, 53)));
        ((LargeScreenPageVM) this.j.getValue()).e.LIZLLL(getOwner(), new C1305904x4(new ALambdaS908S0100000_24(view2, 54)));
        if (PhotosService.LIZIZ.LJJJI()) {
            ((C1071660dsv) this.h.getValue()).p.LIZLLL(getOwner(), new C1305904x4(new ALambdaS908S0100000_24(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, 55)));
        }
        if (((Boolean) this.o.getValue()).booleanValue()) {
            DuxTextView duxTextView = this.x;
            if (duxTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("commentTab");
                duxTextView = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS40S0100000_2(this, 1123));
            DuxTextView duxTextView2 = this.z;
            if (duxTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("relatedRecTab");
                duxTextView2 = null;
            }
            duxTextView2.setText(((C964050b5M) PhotoDetailPageRelatedRecommendExperiment.LIZIZ.getValue()).LIZLLL());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView2, new ACListenerS40S0100000_2(this, 1124));
            ViewPager viewPager = this.u;
            if (viewPager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                viewPager = null;
            }
            LJJJI(viewPager.getCurrentItem());
            ((C1071660dsv) this.h.getValue()).B.LIZLLL(getOwner(), new C1305904x4(new ALambdaS886S0100000_2(this, 159)));
            Set set = (Set) this.p.getValue();
            DuxTextView duxTextView3 = this.x;
            if (duxTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("commentTab");
                duxTextView3 = null;
            }
            set.add(duxTextView3);
            Set set2 = (Set) this.p.getValue();
            DuxTextView duxTextView4 = this.z;
            if (duxTextView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("relatedRecTab");
                duxTextView4 = null;
            }
            set2.add(duxTextView4);
            LJJIZ(false, true);
            AppBarLayout appBarLayout2 = this.f7767t;
            if (appBarLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("appBarLayout");
            } else {
                appBarLayout = appBarLayout2;
            }
            appBarLayout.addOnOffsetChangedListener((AppBarLayout.OnOffsetChangedListener) new C1071340dsP((Function2) this.B));
        }
    }

    public final void LJJJI(int i) {
        if (i != 0) {
            if (i == 1) {
                DuxTextView duxTextView = this.z;
                if (duxTextView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("relatedRecTab");
                    duxTextView = null;
                }
                View view = this.A;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("relatedRecTabIndicator");
                    view = null;
                }
                duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView.getContext(), R.color.TextPrimary));
                duxTextView.setTypeface(null, 1);
                if (view != null) {
                    ViewExtensionsKt.LJIIIIZZ(view);
                }
                DuxTextView duxTextView2 = this.x;
                if (duxTextView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("commentTab");
                    duxTextView2 = null;
                }
                View view2 = this.y;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("commentTabIndicator");
                    view2 = null;
                }
                duxTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView2.getContext(), R.color.__res_0x7f060198));
                duxTextView2.setTypeface(null, 0);
                if (view2 != null) {
                    ViewExtensionsKt.makeGone(view2);
                    return;
                }
                return;
            }
            return;
        }
        DuxTextView duxTextView3 = this.x;
        if (duxTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentTab");
            duxTextView3 = null;
        }
        View view3 = this.y;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentTabIndicator");
            view3 = null;
        }
        duxTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView3.getContext(), R.color.TextPrimary));
        duxTextView3.setTypeface(null, 1);
        if (view3 != null) {
            ViewExtensionsKt.LJIIIIZZ(view3);
        }
        DuxTextView duxTextView4 = this.z;
        if (duxTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("relatedRecTab");
            duxTextView4 = null;
        }
        View view4 = this.A;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("relatedRecTabIndicator");
            view4 = null;
        }
        duxTextView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView4.getContext(), R.color.__res_0x7f060198));
        duxTextView4.setTypeface(null, 0);
        if (view4 == null) {
            return;
        }
        ViewExtensionsKt.makeGone(view4);
    }

    public final void LJJIZ(boolean z, boolean z2) {
        if (this.r != z) {
            this.r = z;
            for (View view : (Set) this.p.getValue()) {
                view.setClickable(z);
                view.setEnabled(z);
            }
        }
        if (this.s != z2) {
            this.s = z2;
            for (View view2 : LJJJ()) {
                view2.setClickable(z2);
                view2.setEnabled(z2);
            }
        }
    }
}
