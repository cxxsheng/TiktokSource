package com.ss.android.ugc.aweme.searcharticle.detail.presenter;

import X.AbstractC21647719h2;
import X.AbstractC2377509De;
import X.C1068460dnl;
import X.C1174804bv;
import X.C19512111Fk;
import X.C2177108Yc;
import X.C2209211BRs;
import X.C2209381BSj;
import X.C565630M0g;
import X.C858690Xfc;
import X.C858740Xfh;
import X.InterfaceC2209461BSr;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import dmt.viewpager.DmtViewPager;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS300S0300000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class ArticleProfilePageSwitchPresenter extends AbstractC2377509De implements InterfaceC2209461BSr {
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1162));
    public final ArticleProfilePageSwitchPresenter$subFragmentLifecycleCallbacks$1 c = new FragmentManager.FragmentLifecycleCallbacks() { // from class: com.ss.android.ugc.aweme.searcharticle.detail.presenter.ArticleProfilePageSwitchPresenter$subFragmentLifecycleCallbacks$1
        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
        public final void onFragmentViewCreated(FragmentManager fm, Fragment f, View v, Bundle bundle) {
            ArticleProfilePageSwitchPresenter articleProfilePageSwitchPresenter;
            C2177108Yc c2177108Yc;
            Aweme aweme;
            Intrinsics.checkNotNullParameter(fm, "fm");
            Intrinsics.checkNotNullParameter(f, "f");
            Intrinsics.checkNotNullParameter(v, "v");
            if (Intrinsics.areEqual(f.getClass(), C19512111Fk.LIZIZ.getProfilePageClass()) && (c2177108Yc = (articleProfilePageSwitchPresenter = this.a).a) != null && (aweme = c2177108Yc.b) != null) {
                ALambdaS300S0300000_26 aLambdaS300S0300000_26 = new ALambdaS300S0300000_26(articleProfilePageSwitchPresenter, aweme, this, 18);
                if (Intrinsics.areEqual(((C1068460dnl) this.a.b.getValue()).f2887m.getValue(), Boolean.TRUE)) {
                    aLambdaS300S0300000_26.invoke();
                } else {
                    ((C1068460dnl) this.a.b.getValue()).f2887m.observe(this.a.getFragment(), new C1174804bv(new ALambdaS896S0100000_12((Function0) aLambdaS300S0300000_26, (Function0<Unit>) 764)));
                }
            }
        }
    };

    @Override // X.InterfaceC2209461BSr
    public final boolean V6(int i, Bundle args) {
        Intrinsics.checkNotNullParameter(args, "args");
        return false;
    }

    @Override // X.InterfaceC2209461BSr
    public final String zg() {
        return null;
    }

    @Override // X.AbstractC2377409Dd
    public final void U() {
        FragmentManager childFragmentManager;
        C2209381BSj c2209381BSj = C2209211BRs.LIZ(getQContext().activity()).g;
        c2209381BSj.LIZ("page_root");
        c2209381BSj.LIZIZ(0, "page_root", "page_feed", true, true);
        c2209381BSj.LIZIZ(1, "page_root", "page_profile", true, false);
        c2209381BSj.LJ("page_root", this);
        Fragment fragment = getQContext().getFragment();
        if (fragment != null && (childFragmentManager = fragment.getChildFragmentManager()) != null) {
            childFragmentManager.registerFragmentLifecycleCallbacks(this.c, false);
        }
    }

    @Override // X.InterfaceC2209461BSr
    public final boolean Da(Bundle args, String to) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(to, "to");
        Intrinsics.checkNotNullParameter(args, "args");
        FragmentActivity fragmentActivityActivity = getQContext().activity();
        int i = 0;
        boolean z = args.getBoolean("checkShowing", false);
        boolean z2 = args.getBoolean("smoothScroll", false);
        AbstractC21647719h2.w.getClass();
        AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(fragmentActivityActivity);
        if (z) {
            if (abstractC21647719h2LIZ.isCurrentPager(to)) {
                return false;
            }
            ArrayList<C858740Xfh> arrayList = ((C858690Xfc) W(C858690Xfc.class)).a;
            int size = arrayList.size();
            int i2 = 0;
            while (true) {
                if (i2 < size) {
                    if (Intrinsics.areEqual(arrayList.get(i2).LIZIZ, to)) {
                        break;
                    }
                    i2++;
                } else {
                    abstractC21647719h2LIZ.setShowPage(to);
                    break;
                }
            }
        }
        ArrayList<C858740Xfh> arrayList2 = ((C858690Xfc) W(C858690Xfc.class)).a;
        int size2 = arrayList2.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size2) {
                break;
            }
            if (Intrinsics.areEqual(arrayList2.get(i3).LIZIZ, to)) {
                i = i3;
                break;
            }
            i3++;
        }
        if (z2) {
            ((DmtViewPager) getQuery().find(R.id.a41).view()).LJJJ(i, z2);
            return true;
        }
        ((DmtViewPager) getQuery().find(R.id.a41).view()).setCurrentItem(i);
        return true;
    }
}
