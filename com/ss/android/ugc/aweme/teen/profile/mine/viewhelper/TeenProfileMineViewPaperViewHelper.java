package com.ss.android.ugc.aweme.teen.profile.mine.viewhelper;

import X.AbstractC1307870k1u;
import X.C0XUE;
import X.C1298460jmj;
import X.C1304940jxB;
import X.C1305620jyH;
import X.C1307780k1l;
import X.C1307790k1m;
import X.C1307800k1n;
import X.C1307820k1p;
import X.C1323910kRm;
import X.C14HE;
import X.C920003bv;
import X.InterfaceC1303900jvV;
import X.InterfaceC1307850k1s;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.base.ui.DampScrollableLayout;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.creation.api.TeenCreationPublishABTest;
import com.ss.android.ugc.aweme.teen.profile.api.model.TeenUserSelf;
import com.ss.android.ugc.aweme.teen.profile.awemelist.TeenAwemeListFragment;
import com.ss.android.ugc.aweme.teen.profile.awemelist.collection.ui.TeenCollectTabFragment;
import com.ss.android.ugc.aweme.teen.profile.awemelist.favorite.TeenLikeAwemeListFragment;
import com.ss.android.ugc.aweme.teen.profile.mine.TeenProfileMineViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenProfileMineViewPaperViewHelper extends AbstractC1307870k1u implements ViewPager.OnPageChangeListener, InterfaceC1303900jvV {
    public C1307780k1l d;
    public final Lazy e = C0XUE.LIZJ(C1304940jxB.class, new ALambdaS859S0100000_28(this, 855));

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
    }

    @Override // X.AbstractC1307870k1u, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1303900jvV
    public final void scrollToTop() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view;
        TeenAmeBaseFragment teenAmeBaseFragment = this.a;
        if (teenAmeBaseFragment != null && (view = teenAmeBaseFragment.getView()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z5a);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        DampScrollableLayout dampScrollableLayout = (DampScrollableLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (dampScrollableLayout != null) {
            dampScrollableLayout.LJJIIJZLJL(false);
        }
    }

    public final void LIZLLL() {
        View viewLJJI;
        RecyclerView recyclerView;
        RecyclerView.LayoutManager layoutManager;
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        MutableLiveData<Integer> mutableLiveData;
        Integer value;
        FragmentActivity activity;
        View view2;
        TeenAwemeListFragment teenAwemeListFragmentYk1;
        TeenAwemeListFragment teenAwemeListFragmentYk12;
        View view3;
        TeenProfileMineViewModel teenProfileMineViewModel = this.c;
        if (teenProfileMineViewModel != null) {
            TeenAwemeListFragment teenAwemeListFragmentYk13 = teenProfileMineViewModel.Yk1();
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
            if (teenAwemeListFragmentYk13 != null) {
                viewLJJI = teenAwemeListFragmentYk13.LJJI();
            } else {
                viewLJJI = null;
            }
            if ((viewLJJI instanceof RecyclerView) && (recyclerView = (RecyclerView) viewLJJI) != null && (layoutManager = recyclerView.getLayoutManager()) != null) {
                if (layoutManager.getChildCount() == 0) {
                    TeenAmeBaseFragment teenAmeBaseFragment = this.a;
                    if (teenAmeBaseFragment != null && (view3 = teenAmeBaseFragment.getView()) != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.z5a);
                    }
                    DampScrollableLayout dampScrollableLayout = (DampScrollableLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                    if (dampScrollableLayout != null) {
                        dampScrollableLayout.LIZJ(new InterfaceC1307850k1s() { // from class: X.0k1r
                            @Override // X.InterfaceC1307850k1s
                            public final void LIZ() {
                            }
                        });
                    }
                    TeenProfileMineViewModel teenProfileMineViewModel2 = this.c;
                    if (teenProfileMineViewModel2 != null && (teenAwemeListFragmentYk12 = teenProfileMineViewModel2.Yk1()) != null) {
                        teenAwemeListFragmentYk12.KV(true);
                        return;
                    }
                    return;
                }
                View childAt = layoutManager.getChildAt(layoutManager.getChildCount() - 1);
                if (childAt == null) {
                    return;
                }
                int bottom = childAt.getBottom();
                TeenAmeBaseFragment teenAmeBaseFragment2 = this.a;
                if (teenAmeBaseFragment2 == null || (view = teenAmeBaseFragment2.getView()) == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z4__res_0x7f0aaa02)) == null) {
                    return;
                }
                int height = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight();
                TeenProfileMineViewModel teenProfileMineViewModel3 = this.c;
                if (teenProfileMineViewModel3 == null || (mutableLiveData = teenProfileMineViewModel3.b) == null || (value = mutableLiveData.getValue()) == null) {
                    return;
                }
                int iIntValue = value.intValue();
                int i = C14HE.LJIIL;
                C14HE c14he = C920003bv.LIZ;
                TeenProfileMineViewModel teenProfileMineViewModel4 = this.c;
                if (teenProfileMineViewModel4 != null && (teenAwemeListFragmentYk1 = teenProfileMineViewModel4.Yk1()) != null) {
                    activity = teenAwemeListFragmentYk1.getActivity();
                } else {
                    activity = null;
                }
                c14he.getClass();
                if ((((bottom + height) + C14HE.LJ(activity)) - UiExtKt.LJIIL()) - iIntValue > 0) {
                    return;
                }
                TeenAmeBaseFragment teenAmeBaseFragment3 = this.a;
                if (teenAmeBaseFragment3 != null && (view2 = teenAmeBaseFragment3.getView()) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.z5a);
                }
                DampScrollableLayout dampScrollableLayout2 = (DampScrollableLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                if (dampScrollableLayout2 == null) {
                    return;
                }
                dampScrollableLayout2.LIZJ(new InterfaceC1307850k1s() { // from class: X.0k1o
                    @Override // X.InterfaceC1307850k1s
                    public final void LIZ() {
                        List<C1307820k1p> list;
                        TeenProfileMineViewModel teenProfileMineViewModel5 = this.LIZ.c;
                        if (teenProfileMineViewModel5 != null && (list = teenProfileMineViewModel5.c) != null) {
                            Iterator<C1307820k1p> it = list.iterator();
                            while (it.hasNext()) {
                                it.next().LIZ.KV(false);
                            }
                        }
                    }
                });
            }
        }
    }

    @Override // X.InterfaceC1303900jvV
    public final void SB(Aweme enterAweme) {
        Intrinsics.checkNotNullParameter(enterAweme, "enterAweme");
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        if (i == 0) {
            LIZLLL();
        }
    }

    @Override // X.AbstractC1307870k1u
    public final void LIZIZ(TeenProfileMineViewModel teenProfileMineViewModel) {
        Intrinsics.checkNotNullParameter(teenProfileMineViewModel, "<this>");
        LIZJ(teenProfileMineViewModel.e, new ALambdaS912S0100000_28(this, 537));
    }

    public final void LJ(int i) throws Resources.NotFoundException {
        View view;
        TeenProfileMineViewModel teenProfileMineViewModel = this.c;
        if (teenProfileMineViewModel != null) {
            Iterator it = ((ArrayList) teenProfileMineViewModel.c).iterator();
            int i2 = 0;
            while (true) {
                if (it.hasNext()) {
                    if (((C1307820k1p) it.next()).LIZIZ.LIZIZ == i) {
                        break;
                    } else {
                        i2++;
                    }
                } else {
                    i2 = -1;
                    break;
                }
            }
            Integer numValueOf = Integer.valueOf(i2);
            if (numValueOf.intValue() >= 0) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                if (1 != 0) {
                    int iIntValue = numValueOf.intValue();
                    TeenAmeBaseFragment teenAmeBaseFragment = this.a;
                    if (teenAmeBaseFragment != null && (view = teenAmeBaseFragment.getView()) != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z5c);
                    }
                    ViewPager viewPager = (ViewPager) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    if (viewPager != null) {
                        viewPager.setCurrentItem(iIntValue);
                    }
                }
            }
        }
    }

    @Override // X.AbstractC1307870k1u
    public final void LIZ(TeenAmeBaseFragment teenAmeBaseFragment) throws IllegalAccessException, Resources.NotFoundException, InstantiationException {
        int iIntValue;
        MutableLiveData<Integer> mutableLiveData;
        Integer value;
        Fragment fragmentFindFragmentByTag;
        Fragment fragment;
        TeenAwemeListFragment teenAwemeListFragmentNewInstance;
        FragmentManager childFragmentManager;
        List<Fragment> fragments;
        FragmentManager childFragmentManager2;
        Intrinsics.checkNotNullParameter(teenAmeBaseFragment, "<this>");
        TeenProfileMineViewModel teenProfileMineViewModel = this.c;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if (teenProfileMineViewModel != null) {
            ((ArrayList) teenProfileMineViewModel.c).clear();
            Iterator it = ((ArrayList) C1307790k1m.LIZ()).iterator();
            int i = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C1307800k1n c1307800k1n = (C1307800k1n) next;
                String strValueOf = String.valueOf(c1307800k1n.LIZIZ);
                Class<? extends TeenAwemeListFragment> cls = c1307800k1n.LIZ;
                String str = c1307800k1n.LIZJ;
                TeenAmeBaseFragment teenAmeBaseFragment2 = this.a;
                if (teenAmeBaseFragment2 != null && (childFragmentManager2 = teenAmeBaseFragment2.getChildFragmentManager()) != null) {
                    fragmentFindFragmentByTag = childFragmentManager2.findFragmentByTag(strValueOf);
                } else {
                    fragmentFindFragmentByTag = null;
                }
                if (!(fragmentFindFragmentByTag instanceof TeenAwemeListFragment) || (teenAwemeListFragmentNewInstance = (TeenAwemeListFragment) fragmentFindFragmentByTag) == null) {
                    TeenAmeBaseFragment teenAmeBaseFragment3 = this.a;
                    if (teenAmeBaseFragment3 != null && (childFragmentManager = teenAmeBaseFragment3.getChildFragmentManager()) != null && (fragments = childFragmentManager.getFragments()) != null) {
                        fragment = (Fragment) CollectionsKt___CollectionsKt.getOrNull(fragments, i);
                    } else {
                        fragment = null;
                    }
                    if (!(fragment instanceof TeenAwemeListFragment) || (teenAwemeListFragmentNewInstance = (TeenAwemeListFragment) fragment) == null) {
                        teenAwemeListFragmentNewInstance = cls.newInstance();
                    }
                }
                Bundle bundle = new Bundle();
                bundle.putString("enter_from", str);
                teenAwemeListFragmentNewInstance.setArguments(bundle);
                teenAwemeListFragmentNewInstance.j = this;
                List<C1307820k1p> list = teenProfileMineViewModel.c;
                Intrinsics.checkNotNull(teenAwemeListFragmentNewInstance);
                ((ArrayList) list).add(new C1307820k1p(teenAwemeListFragmentNewInstance, c1307800k1n));
                i = i2;
            }
        }
        TeenProfileMineViewModel teenProfileMineViewModel2 = this.c;
        if (teenProfileMineViewModel2 != null) {
            FragmentManager childFragmentManager3 = teenAmeBaseFragment.getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager3, "getChildFragmentManager(...)");
            C1307780k1l c1307780k1l = new C1307780k1l(childFragmentManager3, teenProfileMineViewModel2.c);
            this.d = c1307780k1l;
            c1307780k1l.b = C1305620jyH.LIZIZ.getCurUser();
        }
        View view = teenAmeBaseFragment.getView();
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z5c);
        }
        ViewPager viewPager = (ViewPager) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewPager != null) {
            viewPager.setAdapter(this.d);
            viewPager.addOnPageChangeListener(this);
            viewPager.setOffscreenPageLimit(4);
            UiExtKt.LJ(viewPager, new ALambdaS912S0100000_28(teenAmeBaseFragment, 536));
            C1304940jxB c1304940jxB = (C1304940jxB) this.e.getValue();
            if (c1304940jxB != null && (mutableLiveData = c1304940jxB.a) != null && (value = mutableLiveData.getValue()) != null) {
                iIntValue = value.intValue();
            } else {
                int value2 = TeenCreationPublishABTest.INSTANCE.getValue();
                if (value2 != 0 && value2 == 1) {
                    iIntValue = 1;
                } else {
                    iIntValue = 2;
                }
            }
            LJ(iIntValue);
            onPageSelected(viewPager.getCurrentItem());
        }
        C1304940jxB c1304940jxB2 = (C1304940jxB) this.e.getValue();
        if (c1304940jxB2 != null) {
            LIZJ(c1304940jxB2.a, new TeenProfileMineViewPaperViewHelper$initViewModel$1(this));
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewLJIIL;
        ImageView imageView;
        View view;
        View view2;
        String secUid;
        boolean z;
        C1307820k1p c1307820k1p;
        C1304940jxB c1304940jxB;
        MutableLiveData<Integer> mutableLiveData;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        TeenCollectTabFragment teenCollectTabFragment;
        int i2;
        int i3;
        C1323910kRm helper;
        View view3;
        MutableLiveData<Integer> mutableLiveData2;
        Integer value;
        TeenProfileMineViewModel teenProfileMineViewModel = this.c;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        int tabCount = 0;
        if (teenProfileMineViewModel != null && (c1307820k1p = (C1307820k1p) CollectionsKt___CollectionsKt.getOrNull(teenProfileMineViewModel.c, i)) != null) {
            TeenAwemeListFragment teenAwemeListFragment = c1307820k1p.LIZ;
            int i4 = c1307820k1p.LIZIZ.LIZIZ;
            C1304940jxB c1304940jxB2 = (C1304940jxB) this.e.getValue();
            if ((c1304940jxB2 == null || (mutableLiveData2 = c1304940jxB2.b) == null || (value = mutableLiveData2.getValue()) == null || value.intValue() != i4) && (c1304940jxB = (C1304940jxB) this.e.getValue()) != null && (mutableLiveData = c1304940jxB.b) != null) {
                mutableLiveData.setValue(Integer.valueOf(i4));
            }
            teenProfileMineViewModel.d = i;
            TeenAmeBaseFragment teenAmeBaseFragment = this.a;
            if (teenAmeBaseFragment != null && (view3 = teenAmeBaseFragment.getView()) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.z5a);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
            }
            DampScrollableLayout dampScrollableLayout = (DampScrollableLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            if (dampScrollableLayout != null && (helper = dampScrollableLayout.getHelper()) != null) {
                Intrinsics.checkNotNull(teenAwemeListFragment, "null cannot be cast to non-null type com.ss.android.ugc.aweme.teen.base.ui.ScrollableHelper.ScrollableContainer");
                helper.LIZ = teenAwemeListFragment;
            }
            if (teenAwemeListFragment instanceof TeenLikeAwemeListFragment) {
                C1298460jmj.LIZ.onEvent("teen_personal_homepage_like_show", new LinkedHashMap());
            } else if ((teenAwemeListFragment instanceof TeenCollectTabFragment) && (teenCollectTabFragment = (TeenCollectTabFragment) teenAwemeListFragment) != null) {
                if (teenCollectTabFragment.x != -2 && teenCollectTabFragment.y != -2) {
                    C1298460jmj c1298460jmj = C1298460jmj.LIZ;
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    if (teenCollectTabFragment.y == 0) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    eventMapBuilderNewBuilder.appendParam("if_any_favourite_album", i2);
                    if (teenCollectTabFragment.x == 0) {
                        i3 = 1;
                    } else {
                        i3 = 0;
                    }
                    eventMapBuilderNewBuilder.appendParam("if_any_favourite_video", i3);
                    Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                    Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                    c1298460jmj.onEvent("teen_personal_homepage_favourite_show", mapBuilder);
                } else {
                    C1298460jmj c1298460jmj2 = C1298460jmj.LIZ;
                    EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder2.appendParam("if_any_favourite_album", 0);
                    eventMapBuilderNewBuilder2.appendParam("if_any_favourite_video", 0);
                    Map<String, String> mapBuilder2 = eventMapBuilderNewBuilder2.builder();
                    Intrinsics.checkNotNullExpressionValue(mapBuilder2, "builder(...)");
                    c1298460jmj2.onEvent("teen_personal_homepage_favourite_show", mapBuilder2);
                }
            }
        }
        C1307780k1l c1307780k1l = this.d;
        if (c1307780k1l != null) {
            int count = c1307780k1l.getCount();
            for (int i5 = 0; i5 < count; i5++) {
                C1307780k1l c1307780k1l2 = this.d;
                if (c1307780k1l2 != null) {
                    TeenAwemeListFragment teenAwemeListFragment2 = c1307780k1l2.a.get(i5).LIZ;
                    TeenUserSelf teenUserSelf = c1307780k1l2.b;
                    if (teenUserSelf != null) {
                        secUid = teenUserSelf.getSecUid();
                    } else {
                        secUid = null;
                    }
                    teenAwemeListFragment2.MV(secUid);
                    if (i5 == i) {
                        z = true;
                    } else {
                        z = false;
                    }
                    teenAwemeListFragment2.setUserVisibleHint(z);
                }
            }
        }
        LIZLLL();
        TeenAmeBaseFragment teenAmeBaseFragment2 = this.a;
        if (teenAmeBaseFragment2 != null && (view2 = teenAmeBaseFragment2.getView()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.z4_);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        DmtTabLayout dmtTabLayout = (DmtTabLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (dmtTabLayout != null) {
            tabCount = dmtTabLayout.getTabCount();
        }
        if (i == tabCount - 1) {
            TeenAmeBaseFragment teenAmeBaseFragment3 = this.a;
            if (teenAmeBaseFragment3 != null && (view = teenAmeBaseFragment3.getView()) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z4_);
            }
            DmtTabLayout dmtTabLayout2 = (DmtTabLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            if (dmtTabLayout2 != null && (viewLJIIL = dmtTabLayout2.LJIIL(i)) != null && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIIL, R.id.red_dot)) != null && imageView.getVisibility() == 0) {
                imageView.setVisibility(8);
                Keva.getRepo("collect_tab_red_dot").storeBoolean("has_clicked_dot", true);
            }
        }
    }
}
