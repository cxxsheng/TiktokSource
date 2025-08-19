package com.ss.android.ugc.aweme.detail.ultra.component.arch;

import X.AbstractC21647719h2;
import X.AbstractC551380Ld7;
import X.C0LNH;
import X.C0LOB;
import X.C0LPA;
import X.C0LPN;
import X.C1259950imc;
import X.C1296570jjg;
import X.C1339660krB;
import X.C1672040tVH;
import X.C1968807gh;
import X.C1BQP;
import X.C21538219Ar;
import X.C21615819bt;
import X.C549580LaD;
import X.C551300Lcz;
import X.C858740Xfh;
import X.C858760Xfj;
import X.C997103oM;
import X.InterfaceC1296730jjw;
import X.InterfaceC551280Lcx;
import X.InterfaceC551310Ld0;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.ScrollableViewPager;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.detail.ultra.component.base.lifecycle.LifecycleOwnerType;
import com.ss.android.ugc.aweme.detail.ultra.ui.DetailContainerFragment;
import com.ss.android.ugc.aweme.feed.adapter.FeedRecallHelper;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class ViewPagerFragmentComponent extends C0LOB implements InterfaceC551280Lcx {
    public DetailContainerFragment b;
    public InterfaceC1296730jjw c;
    public List<C858740Xfh> d = new ArrayList();
    public C858760Xfj e;
    public ScrollableViewPager f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final C0LPA k;

    @Override // X.C0LOB
    public final boolean LJIILJJIL() {
        return true;
    }

    @Override // X.InterfaceC551280Lcx
    public final void finish() {
    }

    @Override // X.InterfaceC551280Lcx
    public final void onWindowFocusChanged(boolean z) {
    }

    public final AbstractC21647719h2 LJIL() {
        return (AbstractC21647719h2) this.g.getValue();
    }

    @Override // X.C0LOB
    public final void LJIIZILJ() {
        InterfaceC1296730jjw interfaceC1296730jjwLIZ = C0LNH.LIZ(LJIILL().getActivity());
        if (interfaceC1296730jjwLIZ != null) {
            interfaceC1296730jjwLIZ.addOnPageChangeListener(this.k);
        }
    }

    @Override // X.InterfaceC551280Lcx
    public final boolean onBackPressed() {
        if (LJIL().isCurrentPager("page_profile")) {
            InterfaceC1296730jjw interfaceC1296730jjw = this.c;
            if (interfaceC1296730jjw != null) {
                interfaceC1296730jjw.d(null, C1BQP.LIZ());
                return true;
            }
            return true;
        }
        return false;
    }

    public final boolean LJIJJ() {
        if (BulletHolderManager.LJIIIZ(LJIILL().Iw().LJIJJ(), C549580LaD.LIZ(LJIILL()))) {
            return true;
        }
        return LJJI();
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.0LPA] */
    public ViewPagerFragmentComponent() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.g = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 196));
        this.h = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS875S0100000_44(this, 271));
        this.i = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS875S0100000_44(this, 272));
        this.j = CommonUtilsKt.LJJIIZ(new ALambdaS844S0100000_13(this, 193));
        this.k = new ViewPager.SimpleOnPageChangeListener() { // from class: X.0LPA
            @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                Fragment fragment = this.a.LJIILL().getFragment();
                if (fragment != null && fragment.isAdded() && i == 0) {
                    Aweme awemeLJIJJ = this.a.LJIILL().Iw().LJIJJ();
                    if (Intrinsics.areEqual(awemeLJIJJ, C2002107m4.al1(this.a.LJIILL().getActivity()))) {
                        return;
                    }
                    C2002107m4.cl1(this.a.LJIILL().getActivity(), awemeLJIJJ);
                }
            }
        };
    }

    public final void LJJ() {
        DetailContainerFragment detailContainerFragment = (DetailContainerFragment) LJIILL().getActivity().getSupportFragmentManager().findFragmentByTag("DetailContainerFragment");
        FragmentTransaction fragmentTransactionBeginTransaction = LJIILL().getActivity().getSupportFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        if (detailContainerFragment != null) {
            this.b = detailContainerFragment;
        } else {
            DetailContainerFragment detailContainerFragment2 = new DetailContainerFragment();
            this.b = detailContainerFragment2;
            Bundle extras = LJIILL().getActivity().getIntent().getExtras();
            if (extras == null) {
                extras = new Bundle();
            }
            detailContainerFragment2.setArguments(extras);
            DetailContainerFragment detailContainerFragment3 = this.b;
            if (detailContainerFragment3 != null) {
                if (C1296570jjg.LIZ(LJIILL().getActivity())) {
                    fragmentTransactionBeginTransaction.add(R.id.hkp, detailContainerFragment3, "DetailContainerFragment");
                } else {
                    fragmentTransactionBeginTransaction.replace(R.id.hkp, detailContainerFragment3, "DetailContainerFragment");
                }
            }
        }
        DetailContainerFragment detailContainerFragment4 = this.b;
        if (detailContainerFragment4 != null) {
            C0LPN.LIZ(LJIILL().getActivity().getParent(), detailContainerFragment4);
            fragmentTransactionBeginTransaction.show(detailContainerFragment4);
            fragmentTransactionBeginTransaction.commit();
        }
    }

    public final boolean LJJI() {
        User author;
        if ((!Intrinsics.areEqual("from_profile_self", LJIILL().Iw().LJJI()) && !Intrinsics.areEqual("from_profile_other", LJIILL().Iw().LJJI()) && !TextUtils.equals("from_user_state_tab", LJIILL().Iw().LJJI()) && !TextUtils.equals("personal_detail_playlet_tab", LJIILL().LJJIL().getPlayletEntrance())) || LJIILL().Iw().LJIJJ() == null) {
            return false;
        }
        Aweme awemeLJIJJ = LJIILL().Iw().LJIJJ();
        String uid = null;
        if (awemeLJIJJ == null || awemeLJIJJ.getAuthor() == null) {
            return false;
        }
        Aweme awemeLJIJJ2 = LJIILL().Iw().LJIJJ();
        if (awemeLJIJJ2 != null && (author = awemeLJIJJ2.getAuthor()) != null) {
            uid = author.getUid();
        }
        if (!TextUtils.equals(uid, LJIILL().LJJIL().getUid())) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC551500LdJ
    public final void LIZJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJI(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIZ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551280Lcx
    public final void dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
    }

    @Override // X.InterfaceC551280Lcx
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
    }

    @Override // X.InterfaceC551280Lcx
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIIZZ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        InterfaceC1296730jjw interfaceC1296730jjwLIZ = C0LNH.LIZ(LJIILL().getActivity());
        if (interfaceC1296730jjwLIZ != null) {
            interfaceC1296730jjwLIZ.removeOnPageChangeListener(this.k);
        }
    }

    public final void LJIJJLI(boolean z) {
        C21538219Ar c21538219Ar;
        AbstractC21647719h2 abstractC21647719h2LJIL = LJIL();
        if (z) {
            c21538219Ar = (C21538219Ar) this.h.getValue();
        } else {
            c21538219Ar = (C21538219Ar) this.i.getValue();
        }
        abstractC21647719h2LJIL.Pl1(c21538219Ar);
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIL(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        InterfaceC551310Ld0 interfaceC551310Ld0 = LJIILL().getConfig().LIZ.LJII;
        if (!(interfaceC551310Ld0 instanceof C551300Lcz) || !(((C551300Lcz) interfaceC551310Ld0).a instanceof AbstractC551380Ld7)) {
            LJJ();
        }
    }

    @Override // X.C0LOB
    public final void LJIJI(String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        EventBusWrapper.post(new C1968807gh(LJIL().isCurrentPager("page_feed")));
        if (Intrinsics.areEqual(pageName, "page_profile")) {
            EventBusWrapper.post(new C21615819bt());
        }
        if (TextUtils.isEmpty(C1339660krB.LIZIZ)) {
            C1339660krB.LIZ = pageName;
        }
        if (!TextUtils.equals(pageName, "page_feed")) {
            C1259950imc c1259950imc = C997103oM.LIZ;
            c1259950imc.LJ = false;
            c1259950imc.LJII = false;
        }
    }

    @Override // X.C0LOB
    public final void LJIILLIIL(Aweme aweme) {
        final Aweme awemeLJIJJ;
        VerticalViewPager verticalViewPagerLJIL;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (aweme.getAuthor() != null && (awemeLJIJJ = LJIILL().Iw().LJIJJ()) != null) {
            if (!awemeLJIJJ.isCanPlay() || awemeLJIJJ.isDelete()) {
                FeedRecallHelper feedRecallHelper = FeedRecallHelper.LIZ;
                String aid = awemeLJIJJ.getAid();
                feedRecallHelper.getClass();
                if (!FeedRecallHelper.LIZIZ(aid)) {
                    LJIJJLI(false);
                    if (!awemeLJIJJ.isCanPlay() && (verticalViewPagerLJIL = LJIILL().kV().LJIL()) != null) {
                        TimonTransmit.android_view_View_post(verticalViewPagerLJIL, new Runnable() { // from class: X.0k9t
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                if (C2026907q4.LIZIZ(awemeLJIJJ)) {
                                    DmtToast.makeNeutralToast(this.LJIILL().getActivity(), C2026907q4.LIZ(R.string.__res_0x7f11b77c, awemeLJIJJ)).show();
                                } else if (awemeLJIJJ.isImage()) {
                                    DmtToast.makeNegativeToast(this.LJIILL().getActivity(), R.string.__res_0x7f114dd9).show();
                                } else {
                                    if (TextUtils.equals(awemeLJIJJ.getAid(), "auto_expired_story")) {
                                        return;
                                    }
                                    DmtToast.makeNegativeToast(this.LJIILL().getActivity(), R.string.__res_0x7f11b77c).show();
                                }
                            }
                        });
                        return;
                    }
                    return;
                }
            }
            if (!LJIILL().getConfig().LIZ.LIZ.LIZ) {
                return;
            }
            if (!LJIJJ() && LJIILL().getConfig().LIZ.LIZ.LIZIZ) {
                return;
            }
            LJIJJLI(false);
        }
    }

    @Subscribe
    public final void onScrollToProfileEvent(C1672040tVH c1672040tVH) {
        InterfaceC1296730jjw interfaceC1296730jjw;
        if (c1672040tVH != null && this.c != null && c1672040tVH.LIZ == LJIILL().getActivity().hashCode()) {
            Aweme awemeLJIJJ = LJIILL().Iw().LJIJJ();
            if (awemeLJIJJ != null && awemeLJIJJ.isAd()) {
                return;
            }
            if (!LJJI() && !c1672040tVH.LIZLLL && !TextUtils.equals(LJIILL().Iw().LJJI(), "personal_homepage_tab")) {
                if (!LJIJJ() && (interfaceC1296730jjw = this.c) != null) {
                    interfaceC1296730jjw.f(LJIILL().Iw().LJIJJ(), c1672040tVH.LIZJ);
                    return;
                }
                return;
            }
            LJIILL().getActivity().finish();
        }
    }
}
