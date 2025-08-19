package com.bytedance.ies.ugc.aweme.photos.detail.flow.page;

import X.AbstractC1075090dyS;
import X.AbstractC21647719h2;
import X.C0LNI;
import X.C1071660dsv;
import X.C1072130dtg;
import X.C19512111Fk;
import X.C1BQP;
import X.C2002107m4;
import X.C2209211BRs;
import X.C2209221BRt;
import X.C2209371BSi;
import X.C2209381BSj;
import X.C506650JnA;
import X.C565630M0g;
import X.C858730Xfg;
import X.C858740Xfh;
import X.C858760Xfj;
import X.C895710YyE;
import X.InterfaceC1296730jjw;
import X.InterfaceC21538819Ax;
import X.InterfaceC2209461BSr;
import X.InterfaceC858750Xfi;
import Y.AObjectS170S0100000_33;
import Y.AObserverS256S0100000_26;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.ies.qcomponent.lifecycle.ChainLifecycleOwner;
import com.bytedance.ies.ugc.aweme.photos.detail.slides.ui.PadDetailScrollableViewPager;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesDetailParams;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.CommonPageFragment;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.BusinessComponentServiceUtils;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.ALambdaS970S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes28.dex */
public final class PhotosDetailContainerFragment extends AbstractC1075090dyS implements C0LNI, InterfaceC2209461BSr {
    public PadDetailScrollableViewPager f;
    public C858760Xfj g;
    public InterfaceC1296730jjw h;
    public AbstractC21647719h2 k;
    public boolean l;
    public final Lazy e = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(C1071660dsv.class), new ALambdaS838S0100000_7((Fragment) this, 1048), null);
    public List<? extends C858740Xfh> j = CollectionsKt__CollectionsKt.emptyList();

    /* renamed from: m, reason: collision with root package name */
    public final AObjectS170S0100000_33 f7760m = new AObjectS170S0100000_33(this, 22);

    @Override // X.InterfaceC2209461BSr
    public final boolean V6(int i, Bundle args) {
        Intrinsics.checkNotNullParameter(args, "args");
        return false;
    }

    @Override // X.AbstractC1075090dyS
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d27dc;
    }

    @Override // X.AbstractC1075090dyS, com.bytedance.ies.ugc.aweme.category.component.fragment.ChainLifecycleFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/ies/ugc/aweme/photos/detail/flow/page/PhotosDetailContainerFragment";
    }

    @Override // X.AbstractC1075090dyS, com.bytedance.ies.ugc.aweme.category.component.fragment.ChainLifecycleFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PhotosDetailContainerFragment";
    }

    @Override // X.AbstractC1075090dyS
    public final C895710YyE vV() {
        return null;
    }

    @Override // X.InterfaceC2209461BSr
    public final String zg() {
        return null;
    }

    @Override // X.C0LNI
    public final InterfaceC1296730jjw getHelper() {
        return this.h;
    }

    @Override // com.bytedance.ies.ugc.aweme.category.component.fragment.ChainLifecycleFragment, com.bytedance.ies.qcomponent.lifecycle.ChainLifecycleOwner
    public final ChainLifecycleOwner SR() {
        KeyEventDispatcher.Component activity = getActivity();
        if (activity instanceof ChainLifecycleOwner) {
            return (ChainLifecycleOwner) activity;
        }
        return null;
    }

    public final C1071660dsv wV() {
        return (C1071660dsv) this.e.getValue();
    }

    @Override // X.InterfaceC2209461BSr
    public final boolean Da(Bundle args, String to) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(to, "to");
        Intrinsics.checkNotNullParameter(args, "args");
        if (args.getBoolean("checkShowing", false)) {
            AbstractC21647719h2 abstractC21647719h2 = this.k;
            if (abstractC21647719h2 == null || abstractC21647719h2.isCurrentPager(to)) {
                return false;
            }
            int size = this.j.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    if (Intrinsics.areEqual(this.j.get(i).LIZIZ, to)) {
                        break;
                    }
                    i++;
                } else {
                    abstractC21647719h2.setShowPage(to);
                    break;
                }
            }
        }
        PadDetailScrollableViewPager padDetailScrollableViewPager = this.f;
        if (padDetailScrollableViewPager == null) {
            return false;
        }
        int size2 = this.j.size();
        int i2 = 0;
        while (true) {
            if (i2 < size2) {
                if (Intrinsics.areEqual(this.j.get(i2).LIZIZ, to)) {
                    break;
                }
                i2++;
            } else {
                i2 = 0;
                break;
            }
        }
        padDetailScrollableViewPager.LJJJ(i2, args.getBoolean("smoothScroll", false));
        return true;
    }

    @Override // X.AbstractC1075090dyS, com.bytedance.ies.ugc.aweme.category.component.fragment.ChainLifecycleFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws NoSuchMethodException, Resources.NotFoundException, SecurityException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            final C2209221BRt c2209221BRtLIZ = C2209211BRs.LIZ(activity);
            AbstractC21647719h2.w.getClass();
            final AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(activity);
            this.k = abstractC21647719h2LIZ;
            abstractC21647719h2LIZ.zl1(activity, new AObserverS256S0100000_26(this, 0));
            final PadDetailScrollableViewPager padDetailScrollableViewPager = (PadDetailScrollableViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.znt);
            this.f = padDetailScrollableViewPager;
            if (padDetailScrollableViewPager != null) {
                FragmentActivity fragmentActivityRequireActivity = requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                C2209381BSj c2209381BSj = C2209211BRs.LIZ(fragmentActivityRequireActivity).g;
                c2209381BSj.LIZ("page_root");
                c2209381BSj.LJ("page_root", this);
                c2209381BSj.LIZIZ(0, "page_root", "page_feed", true, true);
                C858730Xfg c858730Xfg = new C858730Xfg();
                c858730Xfg.LIZIZ(PhotosPageFragment.class, "page_feed", 0, 1.0f, getArguments());
                Aweme aweme = wV().a.LIZIZ;
                if (CommonAdDataBaseUtils.LJJLIIIJ(aweme)) {
                    c2209381BSj.LIZIZ(1, "page_root", "page_profile", true, false);
                    Bundle bundle2 = new Bundle();
                    SlidesDetailParams slidesDetailParams = wV().a.LIZ;
                    bundle2.putString("related_gid", aweme.getAid());
                    bundle2.putString("BUNDLE_KEY_EVENT_TYPE", slidesDetailParams.getEventType());
                    bundle2.putInt("follow_from_type_pre", slidesDetailParams.getFollowFromPre());
                    bundle2.putString("from_page", "graphic_minidetail");
                    c858730Xfg.LIZ(bundle2, "page_profile", C19512111Fk.LIZIZ.getProfilePageClass());
                }
                c858730Xfg.LIZIZ = new InterfaceC858750Xfi() { // from class: X.0uFz
                    @Override // X.InterfaceC858750Xfi
                    public final void LIZ() {
                    }

                    @Override // X.InterfaceC858750Xfi
                    public final void LIZJ(HashMap<Integer, CommonPageFragment> fragments) {
                        Intrinsics.checkNotNullParameter(fragments, "fragments");
                    }

                    @Override // X.InterfaceC858750Xfi
                    public final void LIZIZ(List<? extends C858740Xfh> mainPages) {
                        Intrinsics.checkNotNullParameter(mainPages, "mainPages");
                        this.LIZ.j = mainPages;
                    }
                };
                C858760Xfj c858760XfjLIZJ = c858730Xfg.LIZJ(getFragmentManager());
                this.g = c858760XfjLIZJ;
                this.h = BusinessComponentServiceUtils.newScrollSwitchHelper(getActivity(), padDetailScrollableViewPager, c858760XfjLIZJ);
                padDetailScrollableViewPager.setAdapter(c858760XfjLIZJ);
                c858760XfjLIZJ.notifyDataSetChanged();
                if (PhotosService.LIZIZ.LJJJI()) {
                    padDetailScrollableViewPager.z4 = new InterfaceC21538819Ax() { // from class: X.0uG0
                        public final boolean LIZJ(int i) {
                            if (i == -1 && PhotosService.LIZIZ.LJFF(padDetailScrollableViewPager.F4)) {
                                return false;
                            }
                            return true;
                        }

                        @Override // X.InterfaceC21538819Ax
                        public final boolean LIZ(int i, boolean z) {
                            return LIZJ(i);
                        }

                        @Override // X.InterfaceC21538819Ax
                        public final boolean LIZIZ(float f, float f2) {
                            if (Math.abs(f) > padDetailScrollableViewPager.V3 && Math.abs(f) > Math.abs(f2)) {
                                return true;
                            }
                            return false;
                        }
                    };
                    padDetailScrollableViewPager.H4 = new ALambdaS864S0100000_33(this, 87);
                    padDetailScrollableViewPager.I4 = new ALambdaS970S0100000_33(this, 6);
                }
                padDetailScrollableViewPager.LIZJ(new ViewPager.OnPageChangeListener() { // from class: com.bytedance.ies.ugc.aweme.photos.detail.flow.page.PhotosDetailContainerFragment$initViewPager$4
                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageScrollStateChanged(int i) {
                        abstractC21647719h2LIZ.Nl1(i);
                    }

                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageSelected(int i) {
                        boolean z;
                        C2209371BSi.LJ(c2209221BRtLIZ.f, "page_root", i);
                        C1071660dsv c1071660dsvWV = this.a.wV();
                        if (i == 0) {
                            this.a.wV().i.removeObserver(this.a.f7760m);
                            z = false;
                        } else {
                            C1072130dtg<Pair<Integer, KeyEvent>> c1072130dtg = this.a.wV().i;
                            PhotosDetailContainerFragment photosDetailContainerFragment = this.a;
                            c1072130dtg.LJI(photosDetailContainerFragment, AFLambdaS355S0000000_3.get$arr$(672), photosDetailContainerFragment.f7760m);
                            z = true;
                        }
                        c1071660dsvWV.j = z;
                    }

                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageScrolled(int i, float f, int i2) {
                        PhotosDetailContainerFragment photosDetailContainerFragment = this.a;
                        if (photosDetailContainerFragment.l) {
                            return;
                        }
                        photosDetailContainerFragment.l = true;
                        FragmentActivity activity2 = photosDetailContainerFragment.getActivity();
                        if (activity2 == null) {
                            return;
                        }
                        C2002107m4.cl1(activity2, this.a.wV().a.LIZIZ);
                        abstractC21647719h2LIZ.Ml1(f, i, i2);
                    }
                });
                abstractC21647719h2LIZ.Hl1(C1BQP.LIZ(), "page_feed", false);
            }
        }
        wV().C.LJFF(this, new C506650JnA(new ALambdaS917S0100000_33(this, 77)));
    }
}
