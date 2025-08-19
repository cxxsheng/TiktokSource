package com.ss.android.ugc.aweme.homepage.tab.top;

import X.AbstractC21647719h2;
import X.C1BN7;
import X.C1BTA;
import X.C1BTG;
import X.C1BV4;
import X.C1BVV;
import X.C2207911BMs;
import X.C2209671BTm;
import X.C565630M0g;
import X.InterfaceC790530Usy;
import android.os.Looper;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.homepage.tab.monitor.stat.IBusinessEnterEventConsumer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import kotlin.jvm.internal.ALambdaS188S0101000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MFTopTabComponent$pageChangeListener$1 implements ViewPager.OnPageChangeListener {
    public boolean a = true;
    public boolean b = true;
    public Boolean c;
    public Boolean d;
    public final /* synthetic */ MFTopTabComponent e;

    public MFTopTabComponent$pageChangeListener$1(MFTopTabComponent mFTopTabComponent) {
        this.e = mFTopTabComponent;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        MFTopTabComponent mFTopTabComponent = this.e;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageSelected-");
        sb.append(i);
        mFTopTabComponent.LLIIJI(StringBuilderCache.release(sb), new ALambdaS188S0101000_46(this, i, 0));
        MFTopTabComponent mFTopTabComponent2 = this.e;
        C2207911BMs c2207911BMs = mFTopTabComponent2.d;
        if (c2207911BMs.LIZLLL == null && !mFTopTabComponent2.E && i < ((ArrayList) c2207911BMs.LIZJ).size()) {
            C2207911BMs c2207911BMs2 = this.e.d;
            c2207911BMs2.LIZLLL = (C2207911BMs) ((ArrayList) c2207911BMs2.LIZJ).get(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        String str;
        LifecycleOwner viewLifecycleOwner;
        float fLIZLLL;
        if (i == 0) {
            C1BTG c1btg = C1BTG.LIZIZ;
            c1btg.LIZLLL("MFTopTabComponent", "onPageScrollStateChanged: idle");
            this.e.v.set(false);
            MFTopTabComponent mFTopTabComponent = this.e;
            mFTopTabComponent.u = false;
            C2207911BMs c2207911BMs = mFTopTabComponent.d.LIZLLL;
            if (c2207911BMs != null && (str = c2207911BMs.LIZ) != null) {
                C1BV4 c1bv4 = mFTopTabComponent.f;
                if (c1bv4 != null) {
                    c1bv4.LJFF(str);
                }
                InterfaceC790530Usy interfaceC790530Usy = mFTopTabComponent.k;
                if (interfaceC790530Usy != null) {
                    interfaceC790530Usy.LIZ(51, str);
                }
                IBusinessEnterEventConsumer.Companion companion = IBusinessEnterEventConsumer.j1;
                Fragment fragment = mFTopTabComponent.getFragment();
                Boolean bool = null;
                if (fragment != null) {
                    viewLifecycleOwner = fragment.getViewLifecycleOwner();
                } else {
                    viewLifecycleOwner = null;
                }
                companion.getClass();
                IBusinessEnterEventConsumer.Companion.LIZ(viewLifecycleOwner).onCustomEvent(str, IBusinessEnterEventConsumer.Event.SCROLL_END);
                Boolean bool2 = this.c;
                Boolean bool3 = this.d;
                if (bool2 != null && bool3 != null) {
                    IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                    if (bottomTabAbility != null) {
                        C1BVV c1bvv = this.e.g;
                        if (c1bvv != null) {
                            bool = c1bvv.LJIIIIZZ;
                            fLIZLLL = c1bvv.LIZLLL();
                        } else {
                            fLIZLLL = 0.0f;
                        }
                        if (!Intrinsics.areEqual(bool2, ((C2209671BTm) this.e.getViewModel()).b.getValue()) || ((bool != null && !Intrinsics.areEqual(bool, bool2)) || fLIZLLL < 1.0f || !bottomTabAbility.gI0(bool3.booleanValue()))) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("checkThemeMode invalid, expectDarkMode: ");
                            sb.append(bool2);
                            sb.append(", isDarkMode: ");
                            sb.append(((C2209671BTm) this.e.getViewModel()).b.getValue());
                            sb.append(", topTabRealShowingDarkMode: ");
                            sb.append(bool);
                            sb.append("; topTabAlpha: ");
                            sb.append(fLIZLLL);
                            sb.append("; expectBottomDarkMode: ");
                            sb.append(bool3);
                            sb.append(", isBottomDarkModeExpect: ");
                            sb.append(bottomTabAbility.gI0(bool3.booleanValue()));
                            c1btg.LIZ("MFTopTabComponent", StringBuilderCache.release(sb));
                        } else {
                            return;
                        }
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onPageScrollStateChanged: ");
                    sb2.append(i);
                    sb2.append(", checkThemeMode invalid refreshDarkMode.");
                    c1btg.LIZLLL("MFTopTabComponent", StringBuilderCache.release(sb2));
                    C1BTA.LIZIZ.LJIILL(Boolean.TRUE, str);
                    return;
                }
                return;
            }
            return;
        }
        C1BTG.LIZIZ.LIZLLL("MFTopTabComponent", "onPageScrollStateChanged: scrolling");
        this.e.u = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(boolean z, boolean z2, C1BN7 c1bn7) {
        String strTitle;
        C1BTG c1btg = C1BTG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleDarkModeChanged, isDarkMode: ");
        sb.append(z);
        sb.append(", isBottomDarkMode: ");
        sb.append(z2);
        sb.append(", homeTab: ");
        if (c1bn7 == null || (strTitle = c1bn7.title()) == null) {
            strTitle = "homeTab is null";
        }
        sb.append(strTitle);
        c1btg.LIZLLL("MFTopTabComponent", StringBuilderCache.release(sb));
        ((C2209671BTm) this.e.getViewModel()).b.setValue(Boolean.valueOf(z));
        C565630M0g c565630M0g = AbstractC21647719h2.w;
        FragmentActivity activity = this.e.getActivity();
        c565630M0g.getClass();
        AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(activity);
        if (abstractC21647719h2LIZ != null && Intrinsics.areEqual("HOME", abstractC21647719h2LIZ.j)) {
            if (MFTopTabComponent.K && Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                final MFTopTabComponent mFTopTabComponent = this.e;
                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0cWf
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String str;
                        C565630M0g c565630M0g2 = AbstractC21647719h2.w;
                        FragmentActivity activity2 = mFTopTabComponent.getActivity();
                        c565630M0g2.getClass();
                        AbstractC21647719h2 abstractC21647719h2LIZ2 = C565630M0g.LIZ(activity2);
                        if (abstractC21647719h2LIZ2 != null) {
                            str = abstractC21647719h2LIZ2.j;
                        } else {
                            str = null;
                        }
                        if (Intrinsics.areEqual("HOME", str)) {
                            mFTopTabComponent.refreshTheme(Boolean.FALSE);
                            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                            if (bottomTabAbility != null) {
                                bottomTabAbility.e31();
                            }
                        }
                    }
                });
            } else {
                this.e.refreshTheme(Boolean.FALSE);
                IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                if (bottomTabAbility != null) {
                    bottomTabAbility.e31();
                }
            }
            MFTopTabComponent.K = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:200:? A[RETURN, SYNTHETIC] */
    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPageScrolled(int r24, float r25, int r26) {
        /*
            Method dump skipped, instructions count: 901
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent$pageChangeListener$1.onPageScrolled(int, float, int):void");
    }
}
