package com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.presenter;

import X.C010A;
import X.C0N72;
import X.C0N74;
import X.C0N75;
import X.C0N79;
import X.C0N7H;
import X.C0N7I;
import X.C508860Jqj;
import X.C592500N5p;
import X.C592830N6w;
import X.C592860N6z;
import X.InterfaceC592420N5h;
import Y.AObjectS152S0100000_14;
import Y.AObserverS244S0100000_14;
import android.database.DataSetObserver;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.hybrid.service.ECAppStateManager;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.android.shopping.api.mall.multitab.EzMallMultiTab;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.event.ECEventActionImpl;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.model.TabItemData;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.opt.MonitorScenes;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.presenter.MultiTabViewPagerPresenter;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.view.ECMallMultiTabFragment;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.view.ECMultiTabViewPager;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import dmt.viewpager.DmtViewPager;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class MultiTabViewPagerPresenter extends QFragmentPresenter implements InterfaceC592420N5h {
    public C592500N5p a;
    public C0N7H b;
    public ECMultiTabViewPager c;
    public C592830N6w d;
    public boolean e;
    public final Map<String, Boolean> f;
    public String g;
    public boolean h;
    public int i;
    public int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public String f9109m;
    public boolean n;
    public final C592860N6z o;

    @Override // X.InterfaceC592420N5h
    public final Fragment L() {
        ECMultiTabViewPager eCMultiTabViewPager;
        Integer numValueOf;
        C0N7H c0n7h = this.b;
        if (c0n7h == null || (eCMultiTabViewPager = this.c) == null || (numValueOf = Integer.valueOf(eCMultiTabViewPager.getCurrentItem())) == null || numValueOf.intValue() < 0) {
            return null;
        }
        return c0n7h.d.get(numValueOf.intValue());
    }

    @Override // X.InterfaceC592420N5h
    public final String nP() {
        ECMultiTabViewPager eCMultiTabViewPager;
        Integer numValueOf;
        C0N7H c0n7h = this.b;
        if (c0n7h == null || (eCMultiTabViewPager = this.c) == null || (numValueOf = Integer.valueOf(eCMultiTabViewPager.getCurrentItem())) == null || numValueOf.intValue() < 0 || numValueOf.intValue() >= ((ArrayList) c0n7h.g).size()) {
            return null;
        }
        return ((TabItemData) ((ArrayList) c0n7h.g).get(numValueOf.intValue())).getTabId();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        List<ViewPager.OnPageChangeListener> list;
        Lifecycle lifecycle;
        super.onUnBind();
        C0N7H c0n7h = this.b;
        if (c0n7h != null) {
            C0N7I c0n7i = c0n7h.i;
            DmtViewPager dmtViewPager = c0n7i.LIZLLL;
            if (dmtViewPager != null) {
                dmtViewPager.LJJIJLIJ(c0n7i.LIZ);
            }
            C0N75 c0n75 = c0n7i.LIZIZ;
            if (c0n75 != null) {
                c0n7i.LJI.unregisterDataSetObserver(c0n75);
            }
            C0N74 c0n74 = c0n7i.LIZJ;
            if (c0n74 != null && (lifecycle = c0n7i.LJI.h) != null) {
                lifecycle.removeObserver(c0n74);
            }
            c0n7i.LIZLLL = null;
        }
        ECMultiTabViewPager eCMultiTabViewPager = this.c;
        if (eCMultiTabViewPager != null && (list = eCMultiTabViewPager.V1) != null) {
            ((ArrayList) list).clear();
        }
        C592830N6w c592830N6w = this.d;
        if (c592830N6w != null) {
            Disposable disposable = c592830N6w.e;
            if (disposable != null) {
                disposable.dispose();
            }
            ECAppStateManager eCAppStateManager = c592830N6w.a.c;
            eCAppStateManager.getClass();
            eCAppStateManager.LIZ.remove(c592830N6w);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v26, types: [X.0N73, androidx.viewpager.widget.ViewPager$OnPageChangeListener] */
    /* JADX WARN: Type inference failed for: r1v11, types: [X.0N75, android.database.DataSetObserver] */
    /* JADX WARN: Type inference failed for: r1v12, types: [X.0N74, androidx.lifecycle.LifecycleObserver] */
    public final void LLJJL() {
        C0N7H c0n7h;
        ECMultiTabViewPager eCMultiTabViewPager;
        C592500N5p c592500N5p = this.a;
        C592500N5p c592500N5p2 = null;
        if (c592500N5p == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c592500N5p = null;
        }
        this.d = new C592830N6w(c592500N5p, getFragment());
        try {
            Fragment fragment = getFragment();
            C592500N5p c592500N5p3 = this.a;
            if (c592500N5p3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                c592500N5p3 = null;
            }
            C0N7H c0n7h2 = new C0N7H(fragment, c592500N5p3, this.d);
            C592500N5p c592500N5p4 = this.a;
            if (c592500N5p4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                c592500N5p4 = null;
            }
            String str = c592500N5p4.l;
            if (str != null && str.length() != 0) {
                C592500N5p c592500N5p5 = this.a;
                if (c592500N5p5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    c592500N5p5 = null;
                }
                int iYk1 = c592500N5p5.Yk1(str);
                if (iYk1 >= 0 && (eCMultiTabViewPager = this.c) != null) {
                    eCMultiTabViewPager.setCurrentItemWithoutScroll(iYk1);
                }
            }
            ((ArrayList) c0n7h2.g).clear();
            ((ArrayList) c0n7h2.g).addAll(c0n7h2.b.k);
            c0n7h2.notifyDataSetChanged();
            this.b = c0n7h2;
            ECMultiTabViewPager eCMultiTabViewPager2 = this.c;
            if (eCMultiTabViewPager2 != null) {
                eCMultiTabViewPager2.setAdapter(c0n7h2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.mul.pre.mul41", "bid", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ECMultiTabPageAdapter init error, ");
            sb.append(e.getMessage());
            EnsureManager.ensureNotReachHere(e, StringBuilderCache.release(sb));
        }
        ECMultiTabViewPager eCMultiTabViewPager3 = this.c;
        if (eCMultiTabViewPager3 != 0 && !C010A.LIZ() && (c0n7h = this.b) != null) {
            final C0N7I c0n7i = c0n7h.i;
            c0n7i.getClass();
            c0n7i.LIZLLL = eCMultiTabViewPager3;
            ?? r0 = new ViewPager.OnPageChangeListener() { // from class: X.0N73
                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrolled(int i, float f, int i2) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageSelected(int i) {
                    c0n7i.LIZ(false);
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrollStateChanged(int i) {
                    C0N7I c0n7i2 = c0n7i;
                    c0n7i2.LJFF = i;
                    c0n7i2.LIZ(false);
                }
            };
            c0n7i.LIZ = r0;
            eCMultiTabViewPager3.LIZJ(r0);
            ?? r1 = new DataSetObserver() { // from class: X.0N75
                @Override // android.database.DataSetObserver
                public final void onChanged() {
                    c0n7i.LIZ(true);
                }
            };
            c0n7i.LIZIZ = r1;
            c0n7i.LJI.registerDataSetObserver(r1);
            ?? r12 = new LifecycleEventObserver() { // from class: X.0N74
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    Intrinsics.checkNotNullParameter(lifecycleOwner, "<unused var>");
                    Intrinsics.checkNotNullParameter(event, "<unused var>");
                    c0n7i.LIZ(false);
                }
            };
            Lifecycle lifecycle = c0n7i.LJI.h;
            if (lifecycle != 0) {
                lifecycle.addObserver(r12);
            }
            c0n7i.LIZJ = r12;
        }
        ECMultiTabViewPager eCMultiTabViewPager4 = this.c;
        if (eCMultiTabViewPager4 != null) {
            eCMultiTabViewPager4.LIZJ(this.o);
        }
        if (ABManager.getInstance().getBooleanValue(true, "mall_multi_tab", 31744, false)) {
            C0N72 c0n72 = new C0N72(MonitorScenes.FPS_SCENE_MALL_MULTI_TAB);
            C592500N5p c592500N5p6 = this.a;
            if (c592500N5p6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                c592500N5p6 = null;
            }
            c0n72.LIZJ = c592500N5p6;
            final ECMultiTabViewPager eCMultiTabViewPager5 = this.c;
            if (eCMultiTabViewPager5 != null) {
                final C0N79 c0n79 = new C0N79(c0n72);
                eCMultiTabViewPager5.LIZJ(new ViewPager.OnPageChangeListener() { // from class: X.0N78
                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageScrolled(int i, float f, int i2) {
                    }

                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageSelected(int i) {
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageScrollStateChanged(int i) {
                        Map<String, Long> map;
                        if (i != 0) {
                            if (i != 1 && i != 2) {
                                return;
                            }
                            C0N79 c0n792 = c0n79;
                            if (c0n792.LIZLLL) {
                                return;
                            }
                            c0n792.LIZIZ.LIZ = eCMultiTabViewPager5.getCurrentItem();
                            c0n79.LIZIZ.LIZIZ = System.currentTimeMillis();
                            c0n79.LIZJ.start();
                            c0n79.LIZLLL = true;
                            return;
                        }
                        c0n79.LIZIZ.LIZJ = eCMultiTabViewPager5.getCurrentItem();
                        c0n79.LIZIZ.LIZLLL = System.currentTimeMillis();
                        C0N79 c0n793 = c0n79;
                        C592500N5p c592500N5p7 = c0n793.LIZ.LIZJ;
                        if (c592500N5p7 != null) {
                            map = c592500N5p7.h;
                        } else {
                            map = null;
                        }
                        if (map != null) {
                            C0N7B c0n7b = c0n793.LIZIZ;
                            c0n7b.getClass();
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            linkedHashMap.putAll(map);
                            c0n7b.LJ.clear();
                            for (Map.Entry entry : linkedHashMap.entrySet()) {
                                long j = c0n7b.LIZIZ + 1;
                                long j2 = c0n7b.LIZLLL;
                                Object value = entry.getValue();
                                Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                                long jLongValue = ((Number) value).longValue();
                                if (j <= jLongValue && jLongValue < j2) {
                                    List<String> list = c0n7b.LJ;
                                    Object key = entry.getKey();
                                    Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                                    list.add(key);
                                }
                            }
                        }
                        c0n79.LIZJ.stop();
                        c0n79.LIZLLL = false;
                    }
                });
            }
        }
        C592500N5p c592500N5p7 = this.a;
        if (c592500N5p7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c592500N5p7 = null;
        }
        c592500N5p7.f1822t.observe(getFragment(), new AObserverS244S0100000_14(this, 7));
        C592500N5p c592500N5p8 = this.a;
        if (c592500N5p8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c592500N5p8 = null;
        }
        c592500N5p8.f1821m.observe(getFragment(), new C508860Jqj(new ALambdaS898S0100000_14(this, 565)));
        C592500N5p c592500N5p9 = this.a;
        if (c592500N5p9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            c592500N5p2 = c592500N5p9;
        }
        c592500N5p2.x.observe(getFragment(), new AObserverS244S0100000_14(this, 8));
    }

    @Override // X.InterfaceC592420N5h
    public final void addOnPageChangeListener(ViewPager.OnPageChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ECMultiTabViewPager eCMultiTabViewPager = this.c;
        if (eCMultiTabViewPager != null) {
            eCMultiTabViewPager.LIZJ(listener);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0N6z] */
    public MultiTabViewPagerPresenter(final Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.f = new LinkedHashMap();
        this.g = "";
        this.i = -1;
        this.j = -1;
        this.l = -1;
        this.f9109m = "";
        this.o = new ViewPager.OnPageChangeListener() { // from class: X.0N6z
            /* JADX WARN: Removed duplicated region for block: B:28:0x0082  */
            /* JADX WARN: Removed duplicated region for block: B:50:0x00ef  */
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onPageSelected(int r27) {
                /*
                    Method dump skipped, instructions count: 253
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C592860N6z.onPageSelected(int):void");
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
                String str;
                SuperMallFragment superMallFragment;
                int currentItem;
                this.a.getClass();
                String str2 = null;
                C592500N5p c592500N5p = null;
                C592500N5p c592500N5p2 = null;
                str2 = null;
                if (i != 0) {
                    if (i != 1) {
                        if (i == 2) {
                            MultiTabViewPagerPresenter multiTabViewPagerPresenter = this.a;
                            multiTabViewPagerPresenter.n = true;
                            if (multiTabViewPagerPresenter.l > multiTabViewPagerPresenter.j) {
                                multiTabViewPagerPresenter.g = "left";
                                C592500N5p c592500N5p3 = multiTabViewPagerPresenter.a;
                                if (c592500N5p3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                } else {
                                    c592500N5p = c592500N5p3;
                                }
                                multiTabViewPagerPresenter.f9109m = c592500N5p.dl1(this.a.l - 1);
                                this.a.i = ScreenUtils.getScreenWidth(fragment.getContext()) - this.a.k;
                            } else {
                                multiTabViewPagerPresenter.g = "right";
                                C592500N5p c592500N5p4 = multiTabViewPagerPresenter.a;
                                if (c592500N5p4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                } else {
                                    c592500N5p2 = c592500N5p4;
                                }
                                multiTabViewPagerPresenter.f9109m = c592500N5p2.dl1(this.a.l + 1);
                                MultiTabViewPagerPresenter multiTabViewPagerPresenter2 = this.a;
                                multiTabViewPagerPresenter2.i = multiTabViewPagerPresenter2.k;
                            }
                        }
                    } else {
                        MultiTabViewPagerPresenter multiTabViewPagerPresenter3 = this.a;
                        multiTabViewPagerPresenter3.i = multiTabViewPagerPresenter3.j;
                        multiTabViewPagerPresenter3.h = false;
                        ECMultiTabViewPager eCMultiTabViewPager = multiTabViewPagerPresenter3.c;
                        if (eCMultiTabViewPager != null) {
                            currentItem = eCMultiTabViewPager.getCurrentItem();
                        } else {
                            currentItem = -1;
                        }
                        multiTabViewPagerPresenter3.l = currentItem;
                    }
                } else {
                    C592500N5p c592500N5p5 = this.a.a;
                    if (c592500N5p5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        c592500N5p5 = null;
                    }
                    String strDl1 = c592500N5p5.dl1(this.a.l);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strDl1);
                    sb.append('_');
                    sb.append(this.a.f9109m);
                    String strRelease = StringBuilderCache.release(sb);
                    MultiTabViewPagerPresenter multiTabViewPagerPresenter4 = this.a;
                    if (multiTabViewPagerPresenter4.n) {
                        int i2 = multiTabViewPagerPresenter4.i;
                        double dDoubleValue = 10.0d;
                        if (C0N70.LIZ == null) {
                            C0N70.LIZ = Double.valueOf(SettingsManager.getInstance().getDoubleValue("iesec_mall_cross_slide_threshold", 10.0d));
                        }
                        Double d = C0N70.LIZ;
                        if (d != null) {
                            dDoubleValue = d.doubleValue();
                        }
                        if (i2 >= UnitUtils.dp2px(dDoubleValue)) {
                            Object obj = ((LinkedHashMap) this.a.f).get(strRelease);
                            Boolean bool = Boolean.TRUE;
                            if (!Intrinsics.areEqual(obj, bool)) {
                                this.a.f.put(strRelease, bool);
                                C592500N5p c592500N5p6 = this.a.a;
                                if (c592500N5p6 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                    c592500N5p6 = null;
                                }
                                ECEventActionImpl eCEventActionImpl = c592500N5p6.a.LIZ;
                                Pair[] pairArr = new Pair[7];
                                pairArr[0] = TuplesKt.to("current_tab_id", strDl1);
                                pairArr[1] = TuplesKt.to("tagert_tab_id", this.a.f9109m);
                                pairArr[2] = TuplesKt.to("direction", this.a.g);
                                pairArr[3] = TuplesKt.to("offset", Integer.valueOf(UnitUtils.px2dp(this.a.i)));
                                if (this.a.h) {
                                    str = ProfileManager.VERSION;
                                } else {
                                    str = "2";
                                }
                                pairArr[4] = TuplesKt.to("status", str);
                                pairArr[5] = TuplesKt.to("enter_method", "slide");
                                Fragment fragment2 = fragment;
                                if ((fragment2 instanceof ECMallMultiTabFragment) && (superMallFragment = (SuperMallFragment) fragment2) != null) {
                                    str2 = superMallFragment.r;
                                }
                                pairArr[6] = TuplesKt.to("enter_from", str2);
                                eCEventActionImpl.LIZJ("mall_tab_cross_slide", "c0.d0", PageFinder.via(this.a.L()), MapsKt__MapsKt.mapOf(pairArr));
                            }
                        }
                    }
                    this.a.n = false;
                }
                C592830N6w c592830N6w = this.a.d;
                if (c592830N6w != null) {
                    if (i != 0) {
                        if (i == 1) {
                            c592830N6w.h = true;
                            return;
                        }
                        return;
                    }
                    c592830N6w.h = false;
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
                MultiTabViewPagerPresenter multiTabViewPagerPresenter = this.a;
                multiTabViewPagerPresenter.j = i;
                multiTabViewPagerPresenter.getClass();
                this.a.k = i2;
            }
        };
    }

    @Override // X.InterfaceC592420N5h
    public final Fragment LJLLL(String str) {
        boolean z;
        Integer numValueOf;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        C592500N5p c592500N5p = this.a;
        if (c592500N5p == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c592500N5p = null;
        }
        int iYk1 = c592500N5p.Yk1(str);
        C0N7H c0n7h = this.b;
        if (c0n7h == null || (numValueOf = Integer.valueOf(iYk1)) == null || numValueOf.intValue() < 0) {
            return null;
        }
        return c0n7h.d.get(numValueOf.intValue());
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        MutableLiveData<Boolean> first;
        this.e = ECUserService.INSTANCE.isLogin();
        this.a = (C592500N5p) getQContext().vmOfFragment(C592500N5p.class);
        this.c = (ECMultiTabViewPager) getQuery().find(R.id.rpc).viewNullable();
        EzMallMultiTab.INSTANCE.getClass();
        EzMallMultiTab.LIZ(InterfaceC592420N5h.class, this);
        if (this.e) {
            LLJJL();
        }
        C592500N5p c592500N5p = this.a;
        if (c592500N5p == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c592500N5p = null;
        }
        Pair<? extends MutableLiveData<Boolean>, ? extends Object> pair = c592500N5p.d;
        if (pair != null && (first = pair.getFirst()) != null) {
            first.observe(getFragment(), new AObjectS152S0100000_14(this, 366));
        }
    }
}
