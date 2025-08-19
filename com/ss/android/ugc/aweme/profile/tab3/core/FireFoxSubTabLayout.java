package com.ss.android.ugc.aweme.profile.tab3.core;

import X.AbstractC19287710Rc;
import X.C018S;
import X.C0XNL;
import X.C10OS;
import X.C10P5;
import X.C10TZ;
import X.C1175404c1;
import X.C19281510Os;
import X.C19281610Ot;
import X.C19288310Ri;
import X.C19291410Sn;
import X.InterfaceC19282010Ox;
import X.InterfaceC19287510Ra;
import X.InterfaceC19415310qq;
import X.InterfaceC2262671DaY;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.panda.titlebar.moles.MoleQuickTop;
import com.ss.android.ugc.aweme.profile.subtab.FlexibleSpacingTabLayout;
import com.ss.android.ugc.aweme.profile.tab3.core.FireFoxSubTabLayout;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileSubTabVisibleListener;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FireFoxSubTabLayout extends FrameLayout {
    public Map<Integer, View> a;
    public C19281510Os b;
    public int c;
    public Integer d;
    public boolean e;

    public final C19281510Os getMProfileSubTabManager() {
        return this.b;
    }

    public final boolean getNeedShowCount() {
        return this.e;
    }

    public final Integer getPageFrom() {
        return this.d;
    }

    public final View LIZ() {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.a).get(Integer.valueOf(R.id.wn6));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.wn6);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(R.id.wn6), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void setMProfileSubTabManager(C19281510Os c19281510Os) {
        this.b = c19281510Os;
    }

    public final void setNeedShowCount(boolean z) {
        this.e = z;
    }

    public final void setPageFrom(Integer num) {
        this.d = num;
    }

    public final void setUpLandingType(int i) {
        this.c = i;
    }

    public final InterfaceC19282010Ox LIZIZ(Integer num) {
        Map<Integer, C19281610Ot> map;
        C19281610Ot c19281610Ot;
        C19281510Os c19281510Os = this.b;
        if (c19281510Os != null && (map = c19281510Os.LIZLLL) != null && (c19281610Ot = (C19281610Ot) ((LinkedHashMap) map).get(num)) != null) {
            return c19281610Ot.LJFF;
        }
        return null;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab5.co.FireFoxSubTabLayout", "com_ss_android_ugc_aweme_profile_tab3_core_FireFoxSubTabLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setTabSelected(int i) {
        MutableLiveData<List<C19281610Ot>> mutableLiveData;
        List<C19281610Ot> value;
        TabLayout.Tab tabAt;
        C19281510Os c19281510Os = this.b;
        if (c19281510Os != null && (mutableLiveData = c19281510Os.LIZJ) != null && (value = mutableLiveData.getValue()) != null) {
            Iterator<C19281610Ot> it = value.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                if (it.next().LIZ.getTabType() == i) {
                    if (i2 >= 0 && (tabAt = ((TabLayout) LIZ()).getTabAt(i2)) != null) {
                        tabAt.select();
                        return;
                    }
                    return;
                }
                i2++;
            }
        }
    }

    public final void setUpWithSubTabManager(C19281510Os c19281510Os) {
        if (c19281510Os != null && (getContext() instanceof LifecycleOwner)) {
            this.b = c19281510Os;
            MutableLiveData<List<C19281610Ot>> mutableLiveData = c19281510Os.LIZJ;
            if (mutableLiveData != null) {
                Object context = getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                mutableLiveData.observe((LifecycleOwner) context, new C1175404c1(new ALambdaS922S0100000_38(this, 758)));
            }
            ((TabLayout) LIZ()).addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() { // from class: X.10Ov
                @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
                public final void onTabReselected(TabLayout.Tab tab) throws IllegalAccessException, InstantiationException {
                    Object tag;
                    this.a.LIZJ(tab);
                    FireFoxSubTabLayout fireFoxSubTabLayout = this.a;
                    if (tab != null) {
                        tag = tab.getTag();
                    } else {
                        tag = null;
                    }
                    Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.Int");
                    InterfaceC19282010Ox interfaceC19282010OxLIZIZ = fireFoxSubTabLayout.LIZIZ((Integer) tag);
                    if (interfaceC19282010OxLIZIZ != null) {
                        interfaceC19282010OxLIZIZ.LJJZZI();
                    }
                }

                @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
                public final void onTabSelected(TabLayout.Tab tab) throws IllegalAccessException, InstantiationException {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    DuxTextView duxTextView;
                    View customView;
                    this.a.LIZJ(tab);
                    Object tag = null;
                    if (tab != null && (customView = tab.getCustomView()) != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView, R.id.f1f);
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                    }
                    if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof DuxTextView) && (duxTextView = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
                        duxTextView.setAlpha(1.0f);
                        duxTextView.setTypeface(Typeface.defaultFromStyle(1));
                    }
                    FireFoxSubTabLayout fireFoxSubTabLayout = this.a;
                    if (tab != null) {
                        tag = tab.getTag();
                    }
                    Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.Int");
                    InterfaceC19282010Ox interfaceC19282010OxLIZIZ = fireFoxSubTabLayout.LIZIZ((Integer) tag);
                    if (interfaceC19282010OxLIZIZ != null) {
                        interfaceC19282010OxLIZIZ.onTabSelected();
                    }
                }

                @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
                public final void onTabUnselected(TabLayout.Tab tab) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    DuxTextView duxTextView;
                    View customView;
                    Object tag = null;
                    if (tab != null && (customView = tab.getCustomView()) != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView, R.id.f1f);
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                    }
                    if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof DuxTextView) && (duxTextView = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
                        duxTextView.setAlpha(0.4f);
                        duxTextView.setTypeface(Typeface.defaultFromStyle(0));
                    }
                    FireFoxSubTabLayout fireFoxSubTabLayout = this.a;
                    if (tab != null) {
                        tag = tab.getTag();
                    }
                    Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.Int");
                    InterfaceC19282010Ox interfaceC19282010OxLIZIZ = fireFoxSubTabLayout.LIZIZ((Integer) tag);
                    if (interfaceC19282010OxLIZIZ != null) {
                        interfaceC19282010OxLIZIZ.LLJJI();
                    }
                }
            });
            FlexibleSpacingTabLayout flexibleSpacingTabLayout = (FlexibleSpacingTabLayout) LIZ();
            if (flexibleSpacingTabLayout != null) {
                flexibleSpacingTabLayout.setMScrollChangeListener(new InterfaceC19415310qq() { // from class: X.10Ow
                    @Override // X.InterfaceC19415310qq
                    public final void LIZ() {
                    }

                    @Override // X.InterfaceC19415310qq
                    public final void LIZJ() {
                    }

                    @Override // X.InterfaceC19415310qq
                    public final void LIZIZ(int i, int i2) {
                        TabLayout.Tab tabAt;
                        C19281510Os mProfileSubTabManager;
                        MutableLiveData<List<C19281610Ot>> mutableLiveData2;
                        List<C19281610Ot> value;
                        if (i > i2) {
                            return;
                        }
                        while (true) {
                            TabLayout tabLayout = (TabLayout) this.LIZ.LIZ();
                            if (tabLayout != null && (tabAt = tabLayout.getTabAt(i)) != null && tabAt.getCustomView() != null && (mProfileSubTabManager = this.LIZ.getMProfileSubTabManager()) != null && (mutableLiveData2 = mProfileSubTabManager.LIZJ) != null && (value = mutableLiveData2.getValue()) != null && value.get(i) != null && i != i2) {
                                i++;
                            } else {
                                return;
                            }
                        }
                    }

                    @Override // X.InterfaceC19415310qq
                    public final void LIZLLL(int i, FlexibleSpacingTabLayout.TabVisibility oldVisibility, FlexibleSpacingTabLayout.TabVisibility newVisibility, boolean z) {
                        Intrinsics.checkNotNullParameter(oldVisibility, "oldVisibility");
                        Intrinsics.checkNotNullParameter(newVisibility, "newVisibility");
                    }
                });
            }
        }
    }

    public final void LIZJ(TabLayout.Tab tab) throws IllegalAccessException, InstantiationException {
        Object tag;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        DuxTextView duxTextView;
        String tag2;
        Bundle bundle;
        AbstractC19287710Rc abstractC19287710Rc;
        C10TZ c10tz;
        MoleQuickTop moleQuickTopLJIIIZ;
        IProfileSubTabVisibleListener iProfileSubTabVisibleListener;
        IProfileSubTabVisibleListener iProfileSubTabVisibleListener2;
        C10P5 c10p5;
        C10OS c10os;
        Class<? extends Fragment> cls;
        Bundle bundle2;
        Fragment fragment;
        String tag3;
        InterfaceC2262671DaY interfaceC2262671DaY = null;
        if (tab != null) {
            tag = tab.getTag();
        } else {
            tag = null;
        }
        if (tag instanceof Integer) {
            View customView = tab.getCustomView();
            if (customView != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView, R.id.f1f);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof DuxTextView) {
                duxTextView = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            } else {
                duxTextView = null;
            }
            boolean z = true;
            if (duxTextView != null) {
                duxTextView.setAlpha(1.0f);
                duxTextView.setTypeface(Typeface.defaultFromStyle(1));
            }
            C19281510Os c19281510Os = this.b;
            if (c19281510Os != null) {
                Object tag4 = tab.getTag();
                Intrinsics.checkNotNull(tag4, "null cannot be cast to non-null type kotlin.Int");
                int iIntValue = ((Integer) tag4).intValue();
                FragmentManager fragmentManager = c19281510Os.LJI;
                if (fragmentManager != null) {
                    Intrinsics.checkNotNull(fragmentManager);
                    if (!fragmentManager.isDestroyed()) {
                        Fragment fragment2 = c19281510Os.LJ;
                        if (fragment2 != null) {
                            tag2 = fragment2.getTag();
                        } else {
                            tag2 = null;
                        }
                        if (tag2 != null && (fragment = c19281510Os.LJ) != null && (tag3 = fragment.getTag()) != null && Integer.parseInt(tag3) == iIntValue) {
                            FragmentManager fragmentManager2 = c19281510Os.LJI;
                            if (fragmentManager2 != null) {
                                Intrinsics.checkNotNull(fragmentManager2);
                                if (!fragmentManager2.isDestroyed() && c19281510Os.LJ != null) {
                                    FragmentManager fragmentManager3 = c19281510Os.LJI;
                                    Intrinsics.checkNotNull(fragmentManager3);
                                    fragmentManager3.executePendingTransactions();
                                    FragmentManager fragmentManager4 = c19281510Os.LJI;
                                    Intrinsics.checkNotNull(fragmentManager4);
                                    FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager4.beginTransaction();
                                    Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
                                    Fragment fragment3 = c19281510Os.LJ;
                                    Intrinsics.checkNotNull(fragment3);
                                    fragmentTransactionBeginTransaction.show(fragment3);
                                    fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        FragmentManager fragmentManager5 = c19281510Os.LJI;
                        Intrinsics.checkNotNull(fragmentManager5);
                        fragmentManager5.executePendingTransactions();
                        FragmentManager fragmentManager6 = c19281510Os.LJI;
                        Intrinsics.checkNotNull(fragmentManager6);
                        Fragment fragmentFindFragmentByTag = fragmentManager6.findFragmentByTag(String.valueOf(iIntValue));
                        FragmentManager fragmentManager7 = c19281510Os.LJI;
                        Intrinsics.checkNotNull(fragmentManager7);
                        FragmentTransaction fragmentTransactionBeginTransaction2 = fragmentManager7.beginTransaction();
                        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction2, "beginTransaction(...)");
                        if (c19281510Os.LJFF == null) {
                            bundle = new Bundle();
                        } else {
                            bundle = new Bundle(c19281510Os.LJFF);
                        }
                        C19281610Ot c19281610Ot = (C19281610Ot) ((LinkedHashMap) c19281510Os.LIZLLL).get(Integer.valueOf(iIntValue));
                        if (c19281610Ot != null && (bundle2 = c19281610Ot.LIZJ) != null) {
                            bundle.putAll(bundle2);
                        }
                        if (fragmentFindFragmentByTag == null) {
                            C19281610Ot c19281610Ot2 = (C19281610Ot) ((LinkedHashMap) c19281510Os.LIZLLL).get(Integer.valueOf(iIntValue));
                            if (c19281610Ot2 != null && (cls = c19281610Ot2.LIZIZ) != null) {
                                fragmentFindFragmentByTag = cls.newInstance();
                            } else {
                                fragmentFindFragmentByTag = null;
                            }
                            C19281610Ot c19281610Ot3 = (C19281610Ot) ((LinkedHashMap) c19281510Os.LIZLLL).get(Integer.valueOf(iIntValue));
                            if (c19281610Ot3 != null) {
                                if (fragmentFindFragmentByTag instanceof C10OS) {
                                    c10os = (C10OS) fragmentFindFragmentByTag;
                                } else {
                                    c10os = null;
                                }
                                c19281610Ot3.LJI = c10os;
                            }
                            if (fragmentFindFragmentByTag instanceof FireFoxAwemeListFragment) {
                                FireFoxAwemeListFragment fireFoxAwemeListFragment = (FireFoxAwemeListFragment) fragmentFindFragmentByTag;
                                C19281610Ot c19281610Ot4 = (C19281610Ot) ((LinkedHashMap) c19281510Os.LIZLLL).get(Integer.valueOf(iIntValue));
                                if (c19281610Ot4 != null) {
                                    interfaceC2262671DaY = c19281610Ot4.LJ;
                                }
                                fireFoxAwemeListFragment.x = interfaceC2262671DaY;
                            }
                            if (fragmentFindFragmentByTag instanceof AbstractC19287710Rc) {
                                AbstractC19287710Rc abstractC19287710Rc2 = (AbstractC19287710Rc) fragmentFindFragmentByTag;
                                InterfaceC19287510Ra interfaceC19287510Ra = c19281510Os.LIZIZ;
                                abstractC19287710Rc2.getClass();
                                abstractC19287710Rc2.k = new WeakReference<>(interfaceC19287510Ra);
                            }
                            if (fragmentFindFragmentByTag == null) {
                                return;
                            }
                            if ((fragmentFindFragmentByTag instanceof AbstractC19287710Rc) && C018S.LIZ && (c10p5 = c19281510Os.LJIIIZ) != null) {
                                ((AbstractC19287710Rc) fragmentFindFragmentByTag).vV(c10p5, true, iIntValue);
                            }
                            if (fragmentFindFragmentByTag.getArguments() == null) {
                                fragmentFindFragmentByTag.setArguments(bundle);
                            } else {
                                Bundle arguments = fragmentFindFragmentByTag.getArguments();
                                if (arguments != null) {
                                    arguments.putAll(bundle);
                                }
                            }
                            fragmentTransactionBeginTransaction2.add(R.id.i7z, fragmentFindFragmentByTag, String.valueOf(iIntValue));
                        } else {
                            C10P5 c10p52 = c19281510Os.LJIIIZ;
                            if (c10p52 != null && (fragmentFindFragmentByTag instanceof AbstractC19287710Rc) && (abstractC19287710Rc = (AbstractC19287710Rc) fragmentFindFragmentByTag) != null) {
                                abstractC19287710Rc.vV(c10p52, false, iIntValue);
                            }
                            z = false;
                        }
                        Fragment fragment4 = c19281510Os.LJ;
                        if (fragment4 != null) {
                            Intrinsics.checkNotNull(fragment4);
                            fragmentTransactionBeginTransaction2.hide(fragment4);
                        }
                        if (!z) {
                            if (fragmentFindFragmentByTag.getArguments() == null) {
                                fragmentFindFragmentByTag.setArguments(bundle);
                            } else {
                                Bundle arguments2 = fragmentFindFragmentByTag.getArguments();
                                if (arguments2 != null) {
                                    arguments2.putAll(bundle);
                                }
                            }
                        }
                        fragmentTransactionBeginTransaction2.show(fragmentFindFragmentByTag);
                        fragmentTransactionBeginTransaction2.commitAllowingStateLoss();
                        ActivityResultCaller activityResultCaller = c19281510Os.LJ;
                        if ((activityResultCaller instanceof IProfileSubTabVisibleListener) && (iProfileSubTabVisibleListener2 = (IProfileSubTabVisibleListener) activityResultCaller) != null) {
                            iProfileSubTabVisibleListener2.Bf(false, IProfileSubTabVisibleListener.VisibleChangeType.TAB_SWITCH_CHANGE);
                        }
                        c19281510Os.LJ = fragmentFindFragmentByTag;
                        if ((fragmentFindFragmentByTag instanceof IProfileSubTabVisibleListener) && (iProfileSubTabVisibleListener = (IProfileSubTabVisibleListener) fragmentFindFragmentByTag) != null) {
                            iProfileSubTabVisibleListener.Bf(c19281510Os.LJIIIIZZ, IProfileSubTabVisibleListener.VisibleChangeType.TAB_SWITCH_CHANGE);
                        }
                        c19281510Os.LIZJ();
                        C19291410Sn c19291410SnLIZLLL = C19288310Ri.LIZLLL(fragmentFindFragmentByTag);
                        if (c19291410SnLIZLLL == null || (c10tz = c19291410SnLIZLLL.a) == null || (moleQuickTopLJIIIZ = c10tz.LJIIIZ()) == null) {
                            return;
                        }
                        moleQuickTopLJIIIZ.LJJ(fragmentFindFragmentByTag);
                    }
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FireFoxSubTabLayout(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        this.c = -1;
        this.e = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2be6, this, true);
    }
}
