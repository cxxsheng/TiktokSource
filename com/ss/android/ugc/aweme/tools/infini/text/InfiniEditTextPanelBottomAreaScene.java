package com.ss.android.ugc.aweme.tools.infini.text;

import X.C0S0N;
import X.C0T2Q;
import X.C1CUO;
import X.C2268221DjV;
import X.C724810SOm;
import X.C738060SqX;
import X.C740630Sug;
import X.C740860Sv3;
import X.C744500T2f;
import X.InterfaceC1229990i0I;
import X.InterfaceC2165008Tl;
import X.InterfaceC680210QfQ;
import X.InterfaceC950403gp;
import Y.ACListenerS258S0000000_2;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.MutableLiveData;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tabs.DuxTabLayout;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelBottomAreaScene;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.view.style.StyleTabLayout;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes10.dex */
public final class InfiniEditTextPanelBottomAreaScene extends UIScene<C0T2Q, C740860Sv3> implements InterfaceC2165008Tl, InterfaceC680210QfQ {
    public boolean A;
    public final ObjectContainer a;
    public final MutableLiveData<Integer> b;
    public boolean c;
    public final Map<Integer, InterfaceC950403gp> d;
    public final Lazy e;
    public final Lazy f;
    public final C738060SqX g;
    public View h;
    public ViewPager i;
    public DuxTabLayout j;
    public DuxTabLayout.Tab k;
    public DuxTabLayout.Tab l;

    /* renamed from: m, reason: collision with root package name */
    public DuxTabLayout.Tab f13533m;
    public DuxTabLayout.Tab n;
    public DuxTabLayout.Tab o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f13534t;
    public final Lazy u;
    public final Lazy v;
    public boolean w;
    public final MutableLiveData<Pair<Integer, Integer>> x;
    public boolean y;
    public boolean z;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final View LLJJIJIL() {
        return (View) this.r.getValue();
    }

    public final StyleTabLayout LLJJJ() {
        Object value = this.u.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (StyleTabLayout) value;
    }

    public final ViewPager LLJJJIL() {
        Object value = this.f13534t.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ViewPager) value;
    }

    @Override // X.InterfaceC2165008Tl
    public final List<C740630Sug> getTabList() {
        return getUiStates().getState().LIZ;
    }

    public final int LLJJIJIIJIL() {
        List<String> list = C0S0N.LIZ;
        List<String> listQ0 = null;
        CreationData creationData = (CreationData) this.a.LJIILIIL(null, CreationData.class);
        if (creationData != null) {
            listQ0 = CreationReviewerExtKt.q0(creationData);
        }
        return C0S0N.LIZ("KEYBOARD", listQ0);
    }

    public final Context getContext() {
        Activity activity = getActivity();
        if (activity == null) {
            Context applicationContext = C2268221DjV.LIZIZ().getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            return applicationContext;
        }
        return activity;
    }

    public final void LLJLIL() {
        View view;
        if (Intrinsics.areEqual(getUiStates().getState().LJIIJ, Boolean.TRUE)) {
            return;
        }
        getUiActions().LJII.invoke(Boolean.FALSE);
        View view2 = this.h;
        if ((view2 != null && view2.getVisibility() == 0) || (view = this.h) == null) {
            return;
        }
        view.setVisibility(0);
    }

    public final void LLJJL(int i) {
        View view;
        if (i == LLJJIJIIJIL()) {
            if (getUiActions().LJI.invoke().booleanValue()) {
                Boolean bool = getUiStates().getState().LJIIJ;
                Boolean bool2 = Boolean.TRUE;
                if (!Intrinsics.areEqual(bool, bool2)) {
                    getUiActions().LJII.invoke(bool2);
                    View view2 = this.h;
                    if (view2 != null && view2.getVisibility() == 0 && (view = this.h) != null) {
                        view.setVisibility(8);
                    }
                    getUiActions().LJIILLIIL.invoke();
                }
            } else {
                LLJLIL();
            }
            getUiActions().LIZJ.invoke();
            return;
        }
        LLJLIL();
        getUiActions().LIZLLL.invoke();
    }

    public InfiniEditTextPanelBottomAreaScene(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = new MutableLiveData<>();
        this.d = new HashMap();
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 835));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 834));
        this.g = new C738060SqX();
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 437));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 829));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 830));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 439));
        this.f13534t = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 833));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 832));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 831));
        this.x = new MutableLiveData<>(new Pair(-1, -1));
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        List<String> listQ0;
        List<String> listQ02;
        List<String> listQ03;
        List<String> listQ04;
        ArrayList arrayList;
        DuxTabLayout.Tab tab;
        List<String> listQ05;
        List<String> listQ06;
        List<String> listQ07;
        DuxTabLayout.Tab tab2;
        TextView textView;
        View customView;
        ImageView imageView;
        TextView textView2;
        View customView2;
        ImageView imageView2;
        TextView textView3;
        View customView3;
        ImageView imageView3;
        TextView textView4;
        View customView4;
        ImageView imageView4;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ((HashMap) this.d).clear();
        ((HashMap) this.d).put(Integer.valueOf(LLJJIJIIJIL()), new InterfaceC950403gp() { // from class: X.0T2X
            @Override // X.InterfaceC950403gp
            public final View createView(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return (View) this.LIZ.p.getValue();
            }
        });
        Map<Integer, InterfaceC950403gp> map = this.d;
        List<String> list = C0S0N.LIZ;
        CreationData creationData = (CreationData) this.a.LJIILIIL(null, CreationData.class);
        if (creationData != null) {
            listQ0 = CreationReviewerExtKt.q0(creationData);
        } else {
            listQ0 = null;
        }
        ((HashMap) map).put(Integer.valueOf(C0S0N.LIZ("TEXT_TEMPLATE", listQ0)), new InterfaceC950403gp() { // from class: X.0T2T
            @Override // X.InterfaceC950403gp
            public final View createView(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                List<C740630Sug> list2 = this.LIZ.getUiStates().getState().LIZ;
                if (list2 == null || list2.isEmpty()) {
                    this.LIZ.getUiActions().LIZ.invoke();
                }
                return (View) this.LIZ.s.getValue();
            }
        });
        Map<Integer, InterfaceC950403gp> map2 = this.d;
        CreationData creationData2 = (CreationData) this.a.LJIILIIL(null, CreationData.class);
        if (creationData2 != null) {
            listQ02 = CreationReviewerExtKt.q0(creationData2);
        } else {
            listQ02 = null;
        }
        ((HashMap) map2).put(Integer.valueOf(C0S0N.LIZ("STYLE", listQ02)), new InterfaceC950403gp() { // from class: X.0T2Z
            @Override // X.InterfaceC950403gp
            public final View createView(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return this.LIZ.LLJJIJIL();
            }
        });
        Map<Integer, InterfaceC950403gp> map3 = this.d;
        CreationData creationData3 = (CreationData) this.a.LJIILIIL(null, CreationData.class);
        if (creationData3 != null) {
            listQ03 = CreationReviewerExtKt.q0(creationData3);
        } else {
            listQ03 = null;
        }
        ((HashMap) map3).put(Integer.valueOf(C0S0N.LIZ("FONT", listQ03)), new InterfaceC950403gp() { // from class: X.0T2Y
            @Override // X.InterfaceC950403gp
            public final View createView(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return (View) this.LIZ.q.getValue();
            }
        });
        ViewPager viewPager = (ViewPager) findViewById(R.id.b4d);
        this.i = viewPager;
        if (viewPager != null) {
            viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0T2V
                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrollStateChanged(int i) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrolled(int i, float f, int i2) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageSelected(int i) {
                    InfiniEditTextPanelBottomAreaScene infiniEditTextPanelBottomAreaScene = this.a;
                    DuxTabLayout duxTabLayout = infiniEditTextPanelBottomAreaScene.j;
                    if (duxTabLayout != null) {
                        DuxTabLayout.Tab tabLJIIJ = duxTabLayout.LJIIJ(i);
                        if (!Intrinsics.areEqual(infiniEditTextPanelBottomAreaScene.o, tabLJIIJ) && tabLJIIJ != null) {
                            tabLJIIJ.LIZ();
                        }
                        if (infiniEditTextPanelBottomAreaScene.c) {
                            infiniEditTextPanelBottomAreaScene.LLJJL(i);
                        }
                    }
                }
            });
        }
        ViewPager viewPager2 = this.i;
        if (viewPager2 != null) {
            final Map<Integer, InterfaceC950403gp> map4 = this.d;
            viewPager2.setAdapter(new PagerAdapter(map4) { // from class: X.03go
                public final Map<Integer, InterfaceC950403gp> a;
                public final HashMap<Integer, View> b;

                @Override // androidx.viewpager.widget.PagerAdapter
                public final boolean isViewFromObject(View view2, Object object) {
                    Intrinsics.checkNotNullParameter(view2, "view");
                    Intrinsics.checkNotNullParameter(object, "object");
                    return view2 == object;
                }

                @Override // androidx.viewpager.widget.PagerAdapter
                public final int getCount() {
                    return this.a.size();
                }

                {
                    Intrinsics.checkNotNullParameter(map4, "viewsCreator");
                    this.a = map4;
                    this.b = new HashMap<>();
                }

                @Override // androidx.viewpager.widget.PagerAdapter
                public final Object instantiateItem(ViewGroup container, int i) {
                    ViewParent parent;
                    ViewGroup viewGroup;
                    Intrinsics.checkNotNullParameter(container, "container");
                    View viewCreateView = null;
                    if (this.b.get(Integer.valueOf(i)) != null) {
                        viewCreateView = this.b.get(Integer.valueOf(i));
                    } else {
                        InterfaceC950403gp interfaceC950403gp = this.a.get(Integer.valueOf(i));
                        if (interfaceC950403gp != null) {
                            Context context = container.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            viewCreateView = interfaceC950403gp.createView(context);
                        }
                        Integer numValueOf = Integer.valueOf(i);
                        HashMap<Integer, View> map5 = this.b;
                        Intrinsics.checkNotNull(viewCreateView);
                        map5.put(numValueOf, viewCreateView);
                    }
                    if (viewCreateView != null && (parent = viewCreateView.getParent()) != null && (parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewCreateView);
                    }
                    container.addView(viewCreateView);
                    Intrinsics.checkNotNull(viewCreateView);
                    return viewCreateView;
                }

                @Override // androidx.viewpager.widget.PagerAdapter
                public final void destroyItem(ViewGroup container, int i, Object object) {
                    Intrinsics.checkNotNullParameter(container, "container");
                    Intrinsics.checkNotNullParameter(object, "object");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(container, (View) object);
                }
            });
        }
        this.h = findViewById(R.id.b4f);
        View view2 = getView();
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS258S0000000_2(11));
        }
        DuxTabLayout duxTabLayout = (DuxTabLayout) findViewById(R.id.icf);
        this.j = duxTabLayout;
        if (duxTabLayout != null) {
            duxTabLayout.setTabTextSize(UIUtils.dip2Px(getView().getContext(), 14.0f));
            DuxTabLayout.Tab tabLJIIJJI = duxTabLayout.LJIIJJI(R.layout.__res_0x7f0d35c6);
            tabLJIIJJI.LIZIZ(R.string.__res_0x7f118af0);
            Context sceneContext = getSceneContext();
            if (sceneContext != null && (customView4 = tabLJIIJJI.getCustomView()) != null && (imageView4 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView4, R.id._0d9_res_0x7f0aac0d)) != null) {
                imageView4.setImageDrawable(ContextCompat.getDrawable(sceneContext, R.drawable.__res_0x7f080729));
            }
            if (C2268221DjV.LIZ().LJJLIIIJLJLI().enableFontScaleModeInCamera()) {
                View customView5 = tabLJIIJJI.getCustomView();
                if (customView5 != null && (textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView5, android.R.id.text1)) != null) {
                    textView4.setTextSize(1, 17.25f);
                }
                C2268221DjV.LIZ().LJJLIIIJLJLI().LJFF(tabLJIIJJI.getView(), "NO_ZOOM_ALL");
            }
            this.k = tabLJIIJJI;
            DuxTabLayout.Tab tabLJIIJJI2 = duxTabLayout.LJIIJJI(R.layout.__res_0x7f0d35c6);
            tabLJIIJJI2.LIZIZ(R.string.__res_0x7f118afb);
            Context sceneContext2 = getSceneContext();
            if (sceneContext2 != null && (customView3 = tabLJIIJJI2.getCustomView()) != null && (imageView3 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView3, R.id._0d9_res_0x7f0aac0d)) != null) {
                imageView3.setImageDrawable(ContextCompat.getDrawable(sceneContext2, R.drawable.__res_0x7f08072b));
            }
            if (C2268221DjV.LIZ().LJJLIIIJLJLI().enableFontScaleModeInCamera()) {
                View customView6 = tabLJIIJJI2.getCustomView();
                if (customView6 != null && (textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView6, android.R.id.text1)) != null) {
                    textView3.setTextSize(1, 17.25f);
                }
                C2268221DjV.LIZ().LJJLIIIJLJLI().LJFF(tabLJIIJJI2.getView(), "NO_ZOOM_ALL");
            }
            this.l = tabLJIIJJI2;
            DuxTabLayout.Tab tabLJIIJJI3 = duxTabLayout.LJIIJJI(R.layout.__res_0x7f0d35c6);
            tabLJIIJJI3.LIZIZ(R.string.__res_0x7f118aeb);
            Context sceneContext3 = getSceneContext();
            if (sceneContext3 != null && (customView2 = tabLJIIJJI3.getCustomView()) != null && (imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView2, R.id._0d9_res_0x7f0aac0d)) != null) {
                imageView2.setImageDrawable(ContextCompat.getDrawable(sceneContext3, R.drawable.__res_0x7f080728));
            }
            if (C2268221DjV.LIZ().LJJLIIIJLJLI().enableFontScaleModeInCamera()) {
                View customView7 = tabLJIIJJI3.getCustomView();
                if (customView7 != null && (textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView7, android.R.id.text1)) != null) {
                    textView2.setTextSize(1, 17.25f);
                }
                C2268221DjV.LIZ().LJJLIIIJLJLI().LJFF(tabLJIIJJI3.getView(), "NO_ZOOM_ALL");
            }
            this.n = tabLJIIJJI3;
            duxTabLayout.setOnTabClickListener(new InterfaceC1229990i0I() { // from class: X.0T2W
                @Override // X.InterfaceC1229990i0I
                public final void LIZ(DuxTabLayout.Tab tab3) {
                    if (!Intrinsics.areEqual(this.LIZ.o, tab3) && tab3 != null) {
                        tab3.LIZ();
                    }
                }
            });
            DuxTabLayout.Tab tabLJIIJJI4 = duxTabLayout.LJIIJJI(R.layout.__res_0x7f0d35c6);
            tabLJIIJJI4.LIZIZ(R.string.__res_0x7f118afa);
            Context sceneContext4 = getSceneContext();
            if (sceneContext4 != null && (customView = tabLJIIJJI4.getCustomView()) != null && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView, R.id._0d9_res_0x7f0aac0d)) != null) {
                imageView.setImageDrawable(ContextCompat.getDrawable(sceneContext4, R.drawable.__res_0x7f08072a));
            }
            if (C2268221DjV.LIZ().LJJLIIIJLJLI().enableFontScaleModeInCamera()) {
                View customView8 = tabLJIIJJI4.getCustomView();
                if (customView8 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView8, android.R.id.text1)) != null) {
                    textView.setTextSize(1, 17.25f);
                }
                C2268221DjV.LIZ().LJJLIIIJLJLI().LJFF(tabLJIIJJI4.getView(), "NO_ZOOM_ALL");
            }
            this.f13533m = tabLJIIJJI4;
            CreationData creationData4 = (CreationData) this.a.LJIILIIL(null, CreationData.class);
            if (creationData4 != null) {
                listQ04 = CreationReviewerExtKt.q0(creationData4);
            } else {
                listQ04 = null;
            }
            List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"KEYBOARD", "TEXT_TEMPLATE", "FONT", "STYLE"});
            if (listQ04 != null) {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listQ04, 10));
                Iterator<T> it = listQ04.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(C0S0N.LIZ((String) it.next(), listQ04)));
                }
            } else {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10));
                Iterator it2 = listListOf.iterator();
                while (it2.hasNext()) {
                    arrayList.add(Integer.valueOf(C0S0N.LIZ((String) it2.next(), null)));
                }
            }
            Iterator it3 = CollectionsKt___CollectionsKt.sorted(arrayList).iterator();
            while (it3.hasNext()) {
                int iIntValue = ((Number) it3.next()).intValue();
                if (iIntValue == LLJJIJIIJIL()) {
                    DuxTabLayout.Tab tab3 = this.k;
                    if (tab3 != null) {
                        duxTabLayout.LIZLLL(tab3, true);
                    }
                } else {
                    List<String> list2 = C0S0N.LIZ;
                    CreationData creationData5 = (CreationData) this.a.LJIILIIL(null, CreationData.class);
                    if (creationData5 != null) {
                        listQ05 = CreationReviewerExtKt.q0(creationData5);
                    } else {
                        listQ05 = null;
                    }
                    if (iIntValue == C0S0N.LIZ("TEXT_TEMPLATE", listQ05)) {
                        DuxTabLayout.Tab tab4 = this.l;
                        if (tab4 != null) {
                            duxTabLayout.LIZLLL(tab4, false);
                        }
                    } else {
                        CreationData creationData6 = (CreationData) this.a.LJIILIIL(null, CreationData.class);
                        if (creationData6 != null) {
                            listQ06 = CreationReviewerExtKt.q0(creationData6);
                        } else {
                            listQ06 = null;
                        }
                        if (iIntValue == C0S0N.LIZ("FONT", listQ06)) {
                            DuxTabLayout.Tab tab5 = this.n;
                            if (tab5 != null) {
                                duxTabLayout.LIZLLL(tab5, false);
                            }
                        } else {
                            CreationData creationData7 = (CreationData) this.a.LJIILIIL(null, CreationData.class);
                            if (creationData7 != null) {
                                listQ07 = CreationReviewerExtKt.q0(creationData7);
                            } else {
                                listQ07 = null;
                            }
                            if (iIntValue == C0S0N.LIZ("STYLE", listQ07) && (tab2 = this.f13533m) != null) {
                                duxTabLayout.LIZLLL(tab2, false);
                            }
                        }
                    }
                }
            }
            duxTabLayout.LIZIZ(new C1CUO() { // from class: X.0T2G
                @Override // X.C1CUO
                public final void LIZ(DuxTabLayout.Tab tab6) {
                    Intrinsics.checkNotNullParameter(tab6, "tab");
                }

                @Override // X.C1CUO
                public final void LIZIZ(DuxTabLayout.Tab tab6) {
                    Intrinsics.checkNotNullParameter(tab6, "tab");
                }

                @Override // X.C1CUO
                public final void LIZJ(DuxTabLayout.Tab tab6) throws Resources.NotFoundException {
                    Collection collection;
                    Intrinsics.checkNotNullParameter(tab6, "tab");
                    InfiniEditTextPanelBottomAreaScene infiniEditTextPanelBottomAreaScene = this.LIZ;
                    infiniEditTextPanelBottomAreaScene.o = tab6;
                    infiniEditTextPanelBottomAreaScene.b.setValue(Integer.valueOf(tab6.getPosition()));
                    ViewPager viewPager3 = infiniEditTextPanelBottomAreaScene.i;
                    if (viewPager3 != null) {
                        viewPager3.setCurrentItem(tab6.getPosition());
                    }
                    if (Intrinsics.areEqual(tab6, infiniEditTextPanelBottomAreaScene.k)) {
                        infiniEditTextPanelBottomAreaScene.getUiActions().LJIIL.invoke();
                        return;
                    }
                    if (Intrinsics.areEqual(tab6, infiniEditTextPanelBottomAreaScene.l)) {
                        if (C724810SOm.LIZ() && ((collection = (Collection) infiniEditTextPanelBottomAreaScene.getUiStates().get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelBottomAreaScene$switchTab$1
                            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                            public Object get(Object obj) {
                                return ((C0T2Q) obj).LIZ;
                            }
                        }).getValue()) == null || collection.isEmpty())) {
                            infiniEditTextPanelBottomAreaScene.getUiActions().LIZ.invoke();
                        }
                        infiniEditTextPanelBottomAreaScene.getUiActions().LJIIJJI.invoke();
                        return;
                    }
                    if (Intrinsics.areEqual(tab6, infiniEditTextPanelBottomAreaScene.f13533m)) {
                        infiniEditTextPanelBottomAreaScene.getUiActions().LJIIJ.invoke();
                        return;
                    }
                    if (!Intrinsics.areEqual(tab6, infiniEditTextPanelBottomAreaScene.n)) {
                        return;
                    }
                    infiniEditTextPanelBottomAreaScene.getUiActions().LJIIIZ.invoke();
                    if (C0T36.LJIIIIZZ().LJIIL(0)) {
                        ((C1371290lgC) infiniEditTextPanelBottomAreaScene.q.getValue()).LJ();
                    } else if (infiniEditTextPanelBottomAreaScene.A) {
                        ((C1371290lgC) infiniEditTextPanelBottomAreaScene.q.getValue()).LJFF();
                        infiniEditTextPanelBottomAreaScene.A = false;
                    }
                    if (!C2252381Cz3.LIZIZ.LIZIZ().LJIIL()) {
                        return;
                    }
                    ((C1371290lgC) infiniEditTextPanelBottomAreaScene.q.getValue()).LIZJ(C0T36.LJIIIIZZ().LJI());
                }
            });
            this.o = this.k;
            this.b.setValue(Integer.valueOf(LLJJIJIIJIL()));
            if (C724810SOm.LIZ() && (tab = this.o) != null) {
                tab.LIZ();
            }
        }
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelBottomAreaScene$initEvent$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0T2Q) obj).LJFF;
            }
        }, null, new ALambdaS901S0100000_17(this, 717), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelBottomAreaScene$initEvent$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0T2Q) obj).LIZJ;
            }
        }, null, new ALambdaS901S0100000_17(this, 718), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelBottomAreaScene$initEvent$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0T2Q) obj).LIZLLL;
            }
        }, null, new ALambdaS901S0100000_17(this, 719), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelBottomAreaScene$initEvent$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0T2Q) obj).LJ;
            }
        }, null, new ALambdaS901S0100000_17(this, OpenOptimizeTakePhotoMaxW.OPTION_W), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelBottomAreaScene$initEvent$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0T2Q) obj).LIZ;
            }
        }, null, new ALambdaS901S0100000_17(this, 710), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelBottomAreaScene$initEvent$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0T2Q) obj).LIZIZ;
            }
        }, null, new ALambdaS901S0100000_17(this, 711), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelBottomAreaScene$initEvent$13
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0T2Q) obj).LJI;
            }
        }, null, new ALambdaS901S0100000_17(this, 712), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelBottomAreaScene$initEvent$15
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0T2Q) obj).LJII;
            }
        }, null, AFLambdaS373S0000000_17.get$arr$(253), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelBottomAreaScene$initEvent$17
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0T2Q) obj).LJIIIIZZ;
            }
        }, null, new ALambdaS901S0100000_17(this, 713), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelBottomAreaScene$initEvent$19
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0T2Q) obj).LJIIIZ;
            }
        }, null, new ALambdaS901S0100000_17(this, 714), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelBottomAreaScene$initEvent$21
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0T2Q) obj).LJIIJJI;
            }
        }, null, new ALambdaS901S0100000_17(this, 715), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelBottomAreaScene$initEvent$23
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0T2Q) obj).LJIIL;
            }
        }, null, new ALambdaS901S0100000_17(this, 716), 2, null);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0309, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // X.InterfaceC2165008Tl
    public final void LJIJJLI(Effect effect, int i, int i2, C744500T2f itemLoadingListener) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(itemLoadingListener, "itemLoadingListener");
        getUiActions().LJ.invoke(effect, Integer.valueOf(i), Integer.valueOf(i2), itemLoadingListener);
    }
}
