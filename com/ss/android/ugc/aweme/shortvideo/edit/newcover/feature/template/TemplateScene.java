package com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.template;

import X.AbstractC770800U5j;
import X.C0R66;
import X.C0RSX;
import X.C0U1Q;
import X.C0U50;
import X.C0U52;
import X.C0U5C;
import X.C1343790kxq;
import X.C1369710lde;
import X.C1374850llw;
import X.C1H2L;
import X.C2268221DjV;
import X.C515300K2r;
import X.C680150QfK;
import X.C680170QfM;
import X.C769580U0r;
import X.C770630U4s;
import X.C770690U4y;
import X.C770840U5n;
import X.InterfaceC2221108gI;
import X.InterfaceC744600T2p;
import X.InterfaceC770570U4m;
import X.InterfaceC770670U4w;
import Y.ACListenerS545S0100000_18;
import Y.ACallableS405S0100000_18;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.CoverToolsExperienceOpt;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.template.TemplateScene;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.model.NewTemplateViewModel;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.PreviewApiComponent;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.ratio.AspectRatio;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.utils.NewCoverMob;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.view.style.StyleImageView;
import com.ss.android.ugc.tools.view.style.StyleTabLayout;
import com.ss.ugc.aweme.creative.NleCoverEditDraftModel;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes11.dex */
public final class TemplateScene extends AbstractC770800U5j implements InterfaceC2221108gI, View.OnClickListener {
    public static final /* synthetic */ KProperty<Object>[] D;
    public int A;
    public final C0U1Q B;
    public boolean C;
    public final C680150QfK b;
    public final C680150QfK c;
    public NewTemplateViewModel d;
    public FrameLayout e;
    public ViewGroup f;
    public ViewPager g;
    public StyleTabLayout h;
    public C770630U4s i;
    public View j;
    public DmtStatusView k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public StyleImageView f12443m;
    public StyleImageView n;
    public Button o;
    public View p;
    public SimpleDraweeView q;
    public AvatarImageWithVerify r;
    public TextView s;

    /* renamed from: t, reason: collision with root package name */
    public NleCoverEditDraftModel f12444t;
    public Pair<Integer, Integer> u;
    public AspectRatio v;
    public boolean w;
    public boolean x;
    public String y;
    public boolean z;

    public final PreviewApiComponent LLJJJ() {
        return (PreviewApiComponent) this.b.getValue(this, D[0]);
    }

    public final NewCoverMob LLJJJIL() {
        return (NewCoverMob) this.c.getValue(this, D[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(TemplateScene.class, "mPreviewApi", "getMPreviewApi()Lcom/ss/android/ugc/aweme/shortvideo/edit/newcover/preview/PreviewApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(TemplateScene.class, "mobHelper", "getMobHelper()Lcom/ss/android/ugc/aweme/shortvideo/edit/newcover/utils/NewCoverMob;", 0);
        Reflection.property1(propertyReference1Impl2);
        D = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public final void LLJJIJIL() {
        View view = this.l;
        DmtStatusView dmtStatusView = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorView");
            view = null;
        }
        view.setVisibility(0);
        ViewGroup viewGroup = this.f;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("templateContent");
            viewGroup = null;
        }
        viewGroup.setVisibility(8);
        View view2 = this.j;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
            view2 = null;
        }
        view2.setVisibility(8);
        DmtStatusView dmtStatusView2 = this.k;
        if (dmtStatusView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingIconView");
        } else {
            dmtStatusView = dmtStatusView2;
        }
        dmtStatusView.reset();
    }

    public final void LLJLLL() {
        View view = this.j;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
            view = null;
        }
        if (view.getVisibility() == 0) {
            return;
        }
        View view3 = this.j;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
            view3 = null;
        }
        view3.setVisibility(0);
        DmtStatusView dmtStatusView = this.k;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingIconView");
            dmtStatusView = null;
        }
        DmtStatusView.Builder builder = new DmtStatusView.Builder(onGetSceneContext());
        builder.useDefaultLoadingView();
        dmtStatusView.setBuilder(builder);
        DmtStatusView dmtStatusView2 = this.k;
        if (dmtStatusView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingIconView");
            dmtStatusView2 = null;
        }
        dmtStatusView2.showLoading();
        ViewGroup viewGroup = this.f;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("templateContent");
            viewGroup = null;
        }
        viewGroup.setVisibility(8);
        View view4 = this.l;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorView");
        } else {
            view2 = view4;
        }
        view2.setVisibility(8);
    }

    public final void LLJZIJLIL() {
        Integer numLJ;
        int iIntValue;
        String str;
        String strLIZIZ;
        C770840U5n c770840U5nLIZJ;
        C1343790kxq c1343790kxqLIZ;
        NewTemplateViewModel newTemplateViewModel = this.d;
        View view = null;
        NewTemplateViewModel newTemplateViewModel2 = null;
        if (newTemplateViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            newTemplateViewModel = null;
        }
        if (newTemplateViewModel.el1()) {
            StyleImageView styleImageView = this.f12443m;
            if (styleImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clearTemplateBtn");
                styleImageView = null;
            }
            styleImageView.setImageResource(R.drawable.__res_0x7f0832ec);
            View view2 = this.p;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("templateActorInfo");
                view2 = null;
            }
            view2.setVisibility(0);
            NewTemplateViewModel newTemplateViewModel3 = this.d;
            if (newTemplateViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                newTemplateViewModel3 = null;
            }
            C0U52 c0u52 = newTemplateViewModel3.i.LIZLLL;
            if (c0u52 != null) {
                numLJ = c0u52.LJ();
            } else {
                numLJ = null;
            }
            InterfaceC770570U4m interfaceC770570U4mLJLJJL = C2268221DjV.LIZ().LJLJJL();
            if (numLJ != null) {
                iIntValue = numLJ.intValue();
            } else {
                iIntValue = -1;
            }
            C770690U4y c770690U4yLJIIJJI = interfaceC770570U4mLJLJJL.LJIIJJI(iIntValue);
            if (numLJ != null && numLJ.intValue() == 1) {
                SimpleDraweeView simpleDraweeView = this.q;
                if (simpleDraweeView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("templateActorPlatformIcon");
                    simpleDraweeView = null;
                }
                AVFrescoHelper.bindDrawableResource(simpleDraweeView, R.drawable.__res_0x7f0832f0);
            } else if (c770690U4yLJIIJJI != null && (str = c770690U4yLJIIJJI.LIZJ) != null && str.length() > 0) {
                SimpleDraweeView simpleDraweeView2 = this.q;
                if (simpleDraweeView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("templateActorPlatformIcon");
                    simpleDraweeView2 = null;
                }
                AVFrescoHelper.bindImage(simpleDraweeView2, str);
            }
            TextView textView = this.s;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("templateActorName");
                textView = null;
            }
            NewTemplateViewModel newTemplateViewModel4 = this.d;
            if (newTemplateViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                newTemplateViewModel2 = newTemplateViewModel4;
            }
            C0U52 c0u522 = newTemplateViewModel2.i.LIZLLL;
            if (c0u522 == null || (c770840U5nLIZJ = c0u522.LIZJ()) == null || (c1343790kxqLIZ = c770840U5nLIZJ.LIZ()) == null || (strLIZIZ = c1343790kxqLIZ.LIZIZ()) == null) {
                strLIZIZ = "";
            }
            textView.setText(strLIZIZ);
            return;
        }
        StyleImageView styleImageView2 = this.f12443m;
        if (styleImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clearTemplateBtn");
            styleImageView2 = null;
        }
        styleImageView2.setImageResource(R.drawable.__res_0x7f08344a);
        View view3 = this.p;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("templateActorInfo");
        } else {
            view = view3;
        }
        view.setVisibility(8);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.0U4o] */
    public final void F21() {
        this.z = false;
        ViewGroup viewGroup = this.f;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("templateContent");
            viewGroup = null;
        }
        viewGroup.setVisibility(0);
        View view = this.l;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorView");
            view = null;
        }
        view.setVisibility(8);
        View view2 = this.j;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
            view2 = null;
        }
        view2.setVisibility(8);
        ?? r1 = new InterfaceC770670U4w() { // from class: X.0U4o
            @Override // X.InterfaceC770670U4w
            public final void LIZ(int i, long j) {
                String strLIZIZ;
                StyleTabLayout styleTabLayout = this.LIZ.h;
                StyleTabLayout styleTabLayout2 = null;
                if (styleTabLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                    styleTabLayout = null;
                }
                C1374850llw curSelectedTab = styleTabLayout.getCurSelectedTab();
                int i2 = 0;
                if (curSelectedTab != null && i == curSelectedTab.LIZLLL) {
                    NewTemplateViewModel newTemplateViewModel = this.LIZ.d;
                    if (newTemplateViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        newTemplateViewModel = null;
                    }
                    TemplateScene templateScene = this.LIZ;
                    ArrayList<C0U5C> arrayList = newTemplateViewModel.i.LIZ;
                    StyleTabLayout styleTabLayout3 = templateScene.h;
                    if (styleTabLayout3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                    } else {
                        styleTabLayout2 = styleTabLayout3;
                    }
                    C1374850llw curSelectedTab2 = styleTabLayout2.getCurSelectedTab();
                    if (curSelectedTab2 != null) {
                        i2 = curSelectedTab2.LIZLLL;
                    }
                    C0U5C c0u5c = (C0U5C) CollectionsKt___CollectionsKt.getOrNull(arrayList, i2);
                    if (c0u5c == null || (strLIZIZ = c0u5c.LIZIZ()) == null) {
                        strLIZIZ = "";
                    }
                    this.LIZ.LLJJJIL().LJIILLIIL(j, strLIZIZ, this.LIZ.y);
                }
            }
        };
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentActivity fragmentActivity = (FragmentActivity) activity;
        NewTemplateViewModel newTemplateViewModel = this.d;
        if (newTemplateViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            newTemplateViewModel = null;
        }
        final C0U50 c0u50 = new C0U50(fragmentActivity, this, this, newTemplateViewModel, r1);
        c0u50.g = this.w;
        ViewPager viewPager = this.g;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager = null;
        }
        viewPager.setAdapter(c0u50);
        ViewPager viewPager2 = this.g;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager2 = null;
        }
        viewPager2.setCurrentItem(this.A);
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        ViewPager viewPager3 = this.g;
        if (viewPager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager3 = null;
        }
        viewPager3.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0U4p
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                Ref.BooleanRef booleanRef2 = booleanRef;
                StyleTabLayout styleTabLayout = this.h;
                StyleTabLayout styleTabLayout2 = null;
                if (styleTabLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                    styleTabLayout = null;
                }
                C1374850llw curSelectedTab = styleTabLayout.getCurSelectedTab();
                boolean z = false;
                if (curSelectedTab != null && curSelectedTab.LIZLLL == i) {
                    z = true;
                }
                booleanRef2.element = z;
                TemplateScene templateScene = this;
                if (templateScene.z) {
                    StyleTabLayout styleTabLayout3 = templateScene.h;
                    if (styleTabLayout3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                        styleTabLayout3 = null;
                    }
                    StyleTabLayout styleTabLayout4 = this.h;
                    if (styleTabLayout4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                    } else {
                        styleTabLayout2 = styleTabLayout4;
                    }
                    styleTabLayout3.selectTab(styleTabLayout2.getTabAt(i));
                }
                if (CoverToolsExperienceOpt.INSTANCE.enable()) {
                    this.LLJJL(i);
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
                int i2;
                String strLIZIZ;
                String str;
                List<C0U52> list;
                long jLongValue;
                Long lLJFF;
                if (i == 0) {
                    NewTemplateViewModel newTemplateViewModel2 = this.d;
                    StyleTabLayout styleTabLayout = null;
                    if (newTemplateViewModel2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        newTemplateViewModel2 = null;
                    }
                    TemplateScene templateScene = this;
                    ArrayList<C0U5C> arrayList = newTemplateViewModel2.i.LIZ;
                    StyleTabLayout styleTabLayout2 = templateScene.h;
                    if (styleTabLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                        styleTabLayout2 = null;
                    }
                    C1374850llw curSelectedTab = styleTabLayout2.getCurSelectedTab();
                    if (curSelectedTab != null) {
                        i2 = curSelectedTab.LIZLLL;
                    } else {
                        i2 = 0;
                    }
                    C0U5C c0u5c = (C0U5C) CollectionsKt___CollectionsKt.getOrNull(arrayList, i2);
                    if (c0u5c == null || (strLIZIZ = c0u5c.LIZIZ()) == null) {
                        strLIZIZ = "";
                    }
                    TemplateScene templateScene2 = this;
                    if (!templateScene2.x && booleanRef.element) {
                        str = "click";
                    } else {
                        str = "slide";
                    }
                    templateScene2.y = str;
                    templateScene2.x = false;
                    templateScene2.LLJJJIL().LJIL(strLIZIZ, this.y);
                    StyleTabLayout styleTabLayout3 = this.h;
                    if (styleTabLayout3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                    } else {
                        styleTabLayout = styleTabLayout3;
                    }
                    C1374850llw curSelectedTab2 = styleTabLayout.getCurSelectedTab();
                    if (curSelectedTab2 != null) {
                        int i3 = curSelectedTab2.LIZLLL;
                        C0U50 c0u502 = c0u50;
                        RecyclerView recyclerView = c0u502.f.get(Integer.valueOf(i3));
                        if (recyclerView != null) {
                            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
                            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                            int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
                            Object orNull = CollectionsKt___CollectionsKt.getOrNull(c0u502.d.i.LIZ, i3);
                            if (orNull != null) {
                                if (c0u502.g) {
                                    list = c0u502.d.i.LIZIZ.get(orNull);
                                } else {
                                    list = c0u502.d.i.LIZJ.get(orNull);
                                }
                                if (list == null || list.isEmpty() || iFindFirstVisibleItemPosition > iFindLastVisibleItemPosition) {
                                    return;
                                }
                                while (true) {
                                    InterfaceC770670U4w interfaceC770670U4w = c0u502.e;
                                    C0U52 c0u52 = (C0U52) CollectionsKt___CollectionsKt.getOrNull(list, iFindFirstVisibleItemPosition);
                                    if (c0u52 != null && (lLJFF = c0u52.LJFF()) != null) {
                                        jLongValue = lLJFF.longValue();
                                    } else {
                                        jLongValue = -1;
                                    }
                                    interfaceC770670U4w.LIZ(i3, jLongValue);
                                    if (iFindFirstVisibleItemPosition != iFindLastVisibleItemPosition) {
                                        iFindFirstVisibleItemPosition++;
                                    } else {
                                        return;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        });
        if (CoverToolsExperienceOpt.INSTANCE.enable()) {
            ViewPager viewPager4 = this.g;
            if (viewPager4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                viewPager4 = null;
            }
            TimonTransmit.android_view_View_post(viewPager4, new Runnable() { // from class: X.0U4v
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LLJJL(0);
                }
            });
        }
        NewTemplateViewModel newTemplateViewModel2 = this.d;
        if (newTemplateViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            newTemplateViewModel2 = null;
        }
        if (newTemplateViewModel2.el1()) {
            ViewPager viewPager5 = this.g;
            if (viewPager5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                viewPager5 = null;
            }
            TimonTransmit.android_view_View_post(viewPager5, new Runnable() { // from class: X.0U1S
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Resources.NotFoundException {
                    C0U50 c0u502;
                    HashMap<Integer, RecyclerView> map;
                    ViewPager viewPager6 = this.a.g;
                    NewTemplateViewModel newTemplateViewModel3 = null;
                    if (viewPager6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                        viewPager6 = null;
                    }
                    NewTemplateViewModel newTemplateViewModel4 = this.a.d;
                    if (newTemplateViewModel4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        newTemplateViewModel4 = null;
                    }
                    viewPager6.setCurrentItem(newTemplateViewModel4.al1().getFirst().intValue(), true);
                    ViewPager viewPager7 = this.a.g;
                    if (viewPager7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                        viewPager7 = null;
                    }
                    PagerAdapter adapter = viewPager7.getAdapter();
                    if ((adapter instanceof C0U50) && (c0u502 = (C0U50) adapter) != null && (map = c0u502.f) != null) {
                        NewTemplateViewModel newTemplateViewModel5 = this.a.d;
                        if (newTemplateViewModel5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            newTemplateViewModel5 = null;
                        }
                        RecyclerView recyclerView = map.get(newTemplateViewModel5.al1().getFirst());
                        if (recyclerView != null) {
                            NewTemplateViewModel newTemplateViewModel6 = this.a.d;
                            if (newTemplateViewModel6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            } else {
                                newTemplateViewModel3 = newTemplateViewModel6;
                            }
                            recyclerView.smoothScrollToPosition(newTemplateViewModel3.al1().getSecond().intValue());
                        }
                    }
                }
            });
        }
        NewTemplateViewModel newTemplateViewModel3 = this.d;
        if (newTemplateViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            newTemplateViewModel3 = null;
        }
        if (newTemplateViewModel3.i.LIZ.size() > 0) {
            StyleTabLayout styleTabLayout = this.h;
            if (styleTabLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                styleTabLayout = null;
            }
            styleTabLayout.removeAllTabs();
            NewTemplateViewModel newTemplateViewModel4 = this.d;
            if (newTemplateViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                newTemplateViewModel4 = null;
            }
            int size = newTemplateViewModel4.i.LIZ.size();
            for (int i = 0; i < size; i++) {
                NewTemplateViewModel newTemplateViewModel5 = this.d;
                if (newTemplateViewModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    newTemplateViewModel5 = null;
                }
                if (Intrinsics.areEqual(newTemplateViewModel5.i.LIZ.get(i).LIZJ(), Boolean.TRUE)) {
                    this.A = i;
                }
                StyleTabLayout styleTabLayout2 = this.h;
                if (styleTabLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                    styleTabLayout2 = null;
                }
                StyleTabLayout styleTabLayout3 = this.h;
                if (styleTabLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                    styleTabLayout3 = null;
                }
                C1374850llw c1374850llwNewTab = styleTabLayout3.newTab();
                Context contextOnGetSceneContext = onGetSceneContext();
                Intrinsics.checkNotNullExpressionValue(contextOnGetSceneContext, "onGetSceneContext(...)");
                C1369710lde c1369710lde = new C1369710lde(contextOnGetSceneContext, 0);
                NewTemplateViewModel newTemplateViewModel6 = this.d;
                if (newTemplateViewModel6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    newTemplateViewModel6 = null;
                }
                c1369710lde.setText(newTemplateViewModel6.i.LIZ.get(i).LIZIZ());
                float fFontScale = 14.0f / C2268221DjV.LIZ().LJJLIIIJLJLI().fontScale();
                c1369710lde.f = fFontScale;
                c1369710lde.g = fFontScale;
                C2268221DjV.LIZ().LJJLIIIJLJLI().LJFF(c1369710lde, "NO_ZOOM_ALL");
                c1374850llwNewTab.LJ = c1369710lde;
                c1374850llwNewTab.LIZJ();
                styleTabLayout2.addTab(c1374850llwNewTab, false);
            }
            StyleTabLayout styleTabLayout4 = this.h;
            if (styleTabLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                styleTabLayout4 = null;
            }
            InterfaceC744600T2p interfaceC744600T2p = new InterfaceC744600T2p() { // from class: X.0U4u
                @Override // X.InterfaceC744600T2p
                public final void LIZIZ(C1374850llw c1374850llw) {
                }

                @Override // X.InterfaceC744600T2p
                public final void LIZJ(C1374850llw c1374850llw) {
                }

                @Override // X.InterfaceC744600T2p
                public final void LIZ(C1374850llw c1374850llw, boolean z) throws Resources.NotFoundException {
                    int i2;
                    ViewPager viewPager6 = this.LIZ.g;
                    if (viewPager6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                        viewPager6 = null;
                    }
                    if (c1374850llw != null) {
                        i2 = c1374850llw.LIZLLL;
                    } else {
                        i2 = 0;
                    }
                    viewPager6.setCurrentItem(i2);
                }
            };
            styleTabLayout4.getClass();
            styleTabLayout4.a = interfaceC744600T2p;
            ThreadExtensionKt.postOnUIThread(0L, new ALambdaS849S0100000_18(this, 49));
            this.y = "default";
            LLJZIJLIL();
            this.z = true;
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LLJJIJIIJIL(this, view);
        } else {
            OperateMonitor.onClick(view, TemplateScene.class.getName());
            LLJJIJIIJIL(this, view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0U1Q] */
    public TemplateScene(ObjectContainer objectContainer) {
        super(objectContainer);
        Intrinsics.checkNotNullParameter(objectContainer, "objectContainer");
        this.b = C680170QfM.LIZ(this.a, PreviewApiComponent.class);
        this.c = C680170QfM.LIZ(this.a, NewCoverMob.class);
        this.u = new Pair<>(-1, -1);
        this.w = true;
        this.y = "default";
        this.B = new C1H2L() { // from class: X.0U1Q
            @Override // X.C1H2L
            public final void LIZIZ() {
            }

            @Override // X.C1H2L
            public final void LJ() {
            }

            @Override // X.C1H2L
            public final void LJFF() {
            }

            @Override // X.C1H2L
            public final void onRenderComplete() {
            }

            @Override // X.C1H2L
            public final boolean LIZJ(String layerId) {
                Intrinsics.checkNotNullParameter(layerId, "layerId");
                return false;
            }

            @Override // X.C1H2L
            public final void LIZLLL(boolean z, NleCoverEditDraftModel nleCoverTemplateDraftModel) {
                Intrinsics.checkNotNullParameter(nleCoverTemplateDraftModel, "nleCoverTemplateDraftModel");
            }

            @Override // X.C1H2L
            public final void LIZ(int i, Object obj, String str) {
                Activity activity;
                if (i == 1002 && (activity = this.LIZ.getActivity()) != null) {
                    final TemplateScene templateScene = this.LIZ;
                    NewTemplateViewModel newTemplateViewModel = templateScene.d;
                    NewTemplateViewModel newTemplateViewModel2 = null;
                    if (newTemplateViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        newTemplateViewModel = null;
                    }
                    final int iIntValue = newTemplateViewModel.al1().getFirst().intValue();
                    NewTemplateViewModel newTemplateViewModel3 = templateScene.d;
                    if (newTemplateViewModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    } else {
                        newTemplateViewModel2 = newTemplateViewModel3;
                    }
                    final int iIntValue2 = newTemplateViewModel2.al1().getSecond().intValue();
                    C1DRD c1drd = new C1DRD();
                    c1drd.LIZ.LIZIZ = activity.getString(R.string.__res_0x7f11717c);
                    c1drd.LIZ(activity.getString(R.string.__res_0x7f11717b), new ACListenerS545S0100000_18(templateScene, 3));
                    c1drd.LIZIZ(activity.getString(R.string.__res_0x7f11717d), new DialogInterface.OnClickListener() { // from class: X.0U1R
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i2) {
                            TemplateScene templateScene2 = templateScene;
                            templateScene2.LLJLLIL(templateScene2.u.getFirst().intValue(), templateScene.u.getSecond().intValue());
                            TemplateScene.LLJLIL(templateScene, iIntValue, iIntValue2, false, false, null, false, 60);
                        }
                    });
                    c1drd.LIZ.LJIILL = false;
                    CreativeStyleDialogFactory.LIZ(activity, 1902, c1drd).show();
                }
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0U4s, androidx.recyclerview.widget.RecyclerView$OnScrollListener, java.lang.Object] */
    public final void LLJJL(final int i) {
        C0U50 c0u50;
        HashMap<Integer, RecyclerView> map;
        ViewPager viewPager = this.g;
        RecyclerView recyclerView = 0;
        recyclerView = 0;
        recyclerView = 0;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager = null;
        }
        PagerAdapter adapter = viewPager.getAdapter();
        if ((adapter instanceof C0U50) && (c0u50 = (C0U50) adapter) != null && (map = c0u50.f) != null) {
            recyclerView = map.get(Integer.valueOf(i));
        }
        C770630U4s c770630U4s = this.i;
        if (c770630U4s != null && recyclerView != 0) {
            Intrinsics.checkNotNull(c770630U4s);
            recyclerView.removeOnScrollListener(c770630U4s);
        }
        ?? r1 = new RecyclerView.OnScrollListener() { // from class: X.0U4s
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrollStateChanged(final RecyclerView recyclerView2, final int i2) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                super.onScrollStateChanged(recyclerView2, i2);
                final int i3 = i;
                final TemplateScene templateScene = this;
                TimonTransmit.android_view_View_postDelayed(recyclerView2, new Runnable() { // from class: X.0U4t
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (!recyclerView2.canScrollVertically(1) && i2 == 1) {
                            int i4 = i3;
                            StyleTabLayout styleTabLayout = templateScene.h;
                            StyleTabLayout styleTabLayout2 = null;
                            if (styleTabLayout == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                                styleTabLayout = null;
                            }
                            if (i4 < styleTabLayout.getTabCount() - 1) {
                                TemplateScene templateScene2 = templateScene;
                                templateScene2.x = true;
                                StyleTabLayout styleTabLayout3 = templateScene2.h;
                                if (styleTabLayout3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                                    styleTabLayout3 = null;
                                }
                                StyleTabLayout styleTabLayout4 = templateScene.h;
                                if (styleTabLayout4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                                } else {
                                    styleTabLayout2 = styleTabLayout4;
                                }
                                styleTabLayout3.selectTab(styleTabLayout2.getTabAt(i3 + 1));
                            }
                        }
                    }
                }, 20L);
            }
        };
        this.i = r1;
        if (recyclerView != 0) {
            Intrinsics.checkNotNull(r1, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.OnScrollListener");
            recyclerView.addOnScrollListener(r1);
        }
    }

    public final void LLJLLIL(int i, int i2) {
        NewTemplateViewModel newTemplateViewModel = this.d;
        C0U52 c0u52 = null;
        if (newTemplateViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            newTemplateViewModel = null;
        }
        newTemplateViewModel.i.LJ.setValue(new Pair<>(Integer.valueOf(i), Integer.valueOf(i2)));
        NewTemplateViewModel newTemplateViewModel2 = this.d;
        if (newTemplateViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            newTemplateViewModel2 = null;
        }
        if (i2 != -1) {
            NewTemplateViewModel newTemplateViewModel3 = this.d;
            if (newTemplateViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                newTemplateViewModel3 = null;
            }
            boolean z = this.w;
            NewTemplateViewModel newTemplateViewModel4 = this.d;
            if (newTemplateViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                newTemplateViewModel4 = null;
            }
            C0U5C c0u5c = newTemplateViewModel4.i.LIZ.get(i);
            Intrinsics.checkNotNullExpressionValue(c0u5c, "get(...)");
            List<C0U52> listDl1 = newTemplateViewModel3.dl1(z, c0u5c);
            if (listDl1 != null) {
                c0u52 = listDl1.get(i2);
            }
        }
        newTemplateViewModel2.i.LIZLLL = c0u52;
    }

    @Override // X.InterfaceC2221108gI
    public final void LJIJJ(int i, int i2) {
        C0U52 c0u52;
        NewTemplateViewModel newTemplateViewModel = this.d;
        Long lLJFF = null;
        if (newTemplateViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            newTemplateViewModel = null;
        }
        if (i == newTemplateViewModel.al1().getFirst().intValue()) {
            NewTemplateViewModel newTemplateViewModel2 = this.d;
            if (newTemplateViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                newTemplateViewModel2 = null;
            }
            if (i2 == newTemplateViewModel2.al1().getSecond().intValue()) {
                return;
            }
        }
        LLJJJIL().getClass();
        CreativeMonitorExperiment.LJ("photo_mv_click");
        LLJLIL(this, i, i2, false, false, null, false, 60);
        NewTemplateViewModel newTemplateViewModel3 = this.d;
        if (newTemplateViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            newTemplateViewModel3 = null;
        }
        boolean z = this.w;
        NewTemplateViewModel newTemplateViewModel4 = this.d;
        if (newTemplateViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            newTemplateViewModel4 = null;
        }
        C0U5C c0u5c = newTemplateViewModel4.i.LIZ.get(i);
        Intrinsics.checkNotNullExpressionValue(c0u5c, "get(...)");
        List<C0U52> listDl1 = newTemplateViewModel3.dl1(z, c0u5c);
        if (listDl1 != null) {
            c0u52 = listDl1.get(i2);
        } else {
            c0u52 = null;
        }
        NewTemplateViewModel newTemplateViewModel5 = this.d;
        if (newTemplateViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            newTemplateViewModel5 = null;
        }
        if (c0u52 != null) {
            lLJFF = c0u52.LJFF();
        }
        newTemplateViewModel5.cl1(String.valueOf(lLJFF));
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00e7 A[PHI: r7
      0x00e7: PHI (r7v2 java.lang.String) = (r7v0 java.lang.String), (r7v3 java.lang.String) binds: [B:38:0x00ce, B:36:0x00c2] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LLJJIJIIJIL(final com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.template.TemplateScene r11, android.view.View r12) {
        /*
            Method dump skipped, instructions count: 325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.template.TemplateScene.LLJJIJIIJIL(com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.template.TemplateScene, android.view.View):void");
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ComponentActivity componentActivity;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewRequireViewById = requireViewById(R.id.z_5_res_0x7f0aab3e);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        this.e = (FrameLayout) viewRequireViewById;
        View viewRequireViewById2 = requireViewById(R.id.z_p_res_0x7f0aab2e);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById2, "requireViewById(...)");
        this.f = (ViewGroup) viewRequireViewById2;
        Intrinsics.checkNotNullExpressionValue(requireViewById(R.id.zt9), "requireViewById(...)");
        View viewRequireViewById3 = requireViewById(R.id.z_y_res_0x7f0aab37);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById3, "requireViewById(...)");
        this.h = (StyleTabLayout) viewRequireViewById3;
        View viewRequireViewById4 = requireViewById(R.id.z_z_res_0x7f0aab38);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById4, "requireViewById(...)");
        this.g = (ViewPager) viewRequireViewById4;
        View viewRequireViewById5 = requireViewById(R.id.z_s_res_0x7f0aab31);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById5, "requireViewById(...)");
        this.j = viewRequireViewById5;
        View viewRequireViewById6 = requireViewById(R.id.z_u_res_0x7f0aab33);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById6, "requireViewById(...)");
        this.k = (DmtStatusView) viewRequireViewById6;
        View viewRequireViewById7 = requireViewById(R.id.z_r_res_0x7f0aab30);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById7, "requireViewById(...)");
        this.l = viewRequireViewById7;
        View viewRequireViewById8 = requireViewById(R.id.z_x_res_0x7f0aab36);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById8, "requireViewById(...)");
        this.o = (Button) viewRequireViewById8;
        View viewRequireViewById9 = requireViewById(R.id.z___res_0x7f0aab1d);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById9, "requireViewById(...)");
        this.f12443m = (StyleImageView) viewRequireViewById9;
        View viewRequireViewById10 = requireViewById(R.id.z_a_res_0x7f0aab1f);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById10, "requireViewById(...)");
        this.n = (StyleImageView) viewRequireViewById10;
        View viewRequireViewById11 = requireViewById(R.id.z_0);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById11, "requireViewById(...)");
        this.p = viewRequireViewById11;
        View viewRequireViewById12 = requireViewById(R.id.z_2);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById12, "requireViewById(...)");
        this.q = (SimpleDraweeView) viewRequireViewById12;
        View viewRequireViewById13 = requireViewById(R.id.z_z);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById13, "requireViewById(...)");
        this.r = (AvatarImageWithVerify) viewRequireViewById13;
        View viewRequireViewById14 = requireViewById(R.id.z_1);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById14, "requireViewById(...)");
        TextView textView = (TextView) viewRequireViewById14;
        this.s = textView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("templateActorName");
            textView = null;
        }
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        if (CoverToolsExperienceOpt.INSTANCE.enable()) {
            AvatarImageWithVerify avatarImageWithVerify = this.r;
            if (avatarImageWithVerify == null) {
                Intrinsics.throwUninitializedPropertyAccessException("templateActorIcon");
                avatarImageWithVerify = null;
            }
            if (avatarImageWithVerify != null && avatarImageWithVerify.getVisibility() != 8) {
                avatarImageWithVerify.setVisibility(8);
            }
            if (marginLayoutParams != null) {
                marginLayoutParams.setMarginStart(0);
                TextView textView2 = this.s;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("templateActorName");
                    textView2 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, marginLayoutParams);
            }
        } else if (marginLayoutParams != null) {
            marginLayoutParams.setMarginStart(4);
            TextView textView3 = this.s;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("templateActorName");
                textView3 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView3, marginLayoutParams);
        }
        FrameLayout frameLayout = this.e;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("templateRoot");
            frameLayout = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new View.OnClickListener() { // from class: X.04ju
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, ViewOnClickListenerC1224304ju.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(ViewOnClickListenerC1224304ju viewOnClickListenerC1224304ju, View view2) {
                String simpleName;
                viewOnClickListenerC1224304ju.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1224304ju.toString());
                        sb.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.new4.fea.tem.TemplateScene$initView$1", "com_ss_android_ugc_aweme_shortvideo_edit_newcover_feature_template_TemplateScene$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        C0RSX c0rsxLJJLIIIJLJLI = C2268221DjV.LIZ().LJJLIIIJLJLI();
        FrameLayout frameLayout2 = this.e;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("templateRoot");
            frameLayout2 = null;
        }
        c0rsxLJJLIIIJLJLI.LJFF(frameLayout2, "NO_VIEW_ZOOM");
        C0RSX c0rsxLJJLIIIJLJLI2 = C2268221DjV.LIZ().LJJLIIIJLJLI();
        ViewPager viewPager = this.g;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager = null;
        }
        c0rsxLJJLIIIJLJLI2.LJFF(viewPager, "NO_VIEW_ZOOM");
        Button button = this.o;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("retryBtn");
            button = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, this);
        StyleImageView styleImageView = this.f12443m;
        if (styleImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clearTemplateBtn");
            styleImageView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(styleImageView, this);
        View view2 = this.p;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("templateActorInfo");
            view2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, this);
        StyleImageView styleImageView2 = this.n;
        if (styleImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmTemplateBtn");
            styleImageView2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(styleImageView2, this);
        StyleImageView styleImageView3 = this.n;
        if (styleImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmTemplateBtn");
            styleImageView3 = null;
        }
        styleImageView3.setVisibility(8);
        Activity activity = getActivity();
        if ((activity instanceof AppCompatActivity) && (componentActivity = (ComponentActivity) activity) != null) {
            LLJJJ().Yc().observe(C0R66.LJIIIZ(this, componentActivity), new C515300K2r(new ALambdaS902S0100000_18(this, 110)));
        }
        LLJJJ().lx().LJFF(this.B);
        LLJLLL();
        LLJJJ().Bv0().observe(this, new C515300K2r(new ALambdaS902S0100000_18(this, 111)));
        Task.callInBackground(new ACallableS405S0100000_18(this, 1));
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        NewTemplateViewModel newTemplateViewModelLIZ = C769580U0r.LIZ((FragmentActivity) activity, this);
        this.d = newTemplateViewModelLIZ;
        if (newTemplateViewModelLIZ == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            newTemplateViewModelLIZ = null;
        }
        newTemplateViewModelLIZ.getClass();
        newTemplateViewModelLIZ.b = this;
        Activity activity2 = getActivity();
        Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        C0R66.LJIIIZ(this, (ComponentActivity) activity2).getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0U4r
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                NewTemplateViewModel newTemplateViewModel = this.a.d;
                if (newTemplateViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    newTemplateViewModel = null;
                }
                newTemplateViewModel.getClass();
                Disposable disposable = newTemplateViewModel.d;
                if (disposable != null) {
                    disposable.dispose();
                }
                newTemplateViewModel.d = null;
                Disposable disposable2 = newTemplateViewModel.e;
                if (disposable2 != null) {
                    disposable2.dispose();
                }
                newTemplateViewModel.e = null;
                Disposable disposable3 = newTemplateViewModel.f;
                if (disposable3 != null) {
                    disposable3.dispose();
                }
                newTemplateViewModel.f = null;
            }
        });
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d012d, container, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00ed A[PHI: r18
      0x00ed: PHI (r18v3 java.lang.String) = (r18v0 java.lang.String), (r18v4 java.lang.String) binds: [B:59:0x00eb, B:57:0x00e7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00f9 A[PHI: r18
      0x00f9: PHI (r18v1 java.lang.String) = (r18v0 java.lang.String), (r18v3 java.lang.String), (r18v3 java.lang.String) binds: [B:59:0x00eb, B:61:0x00f1, B:63:0x00f7] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LLJLIL(final com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.template.TemplateScene r21, final int r22, final int r23, boolean r24, boolean r25, java.util.List r26, boolean r27, int r28) {
        /*
            Method dump skipped, instructions count: 300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.template.TemplateScene.LLJLIL(com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.template.TemplateScene, int, int, boolean, boolean, java.util.List, boolean, int):void");
    }
}
