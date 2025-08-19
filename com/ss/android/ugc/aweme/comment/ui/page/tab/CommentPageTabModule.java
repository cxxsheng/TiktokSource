package com.ss.android.ugc.aweme.comment.ui.page.tab;

import X.AbstractC1060640db9;
import X.C03QN;
import X.C03WC;
import X.C081800Cf;
import X.C1035330cwK;
import X.C1038510d1S;
import X.C1038650d1g;
import X.C1041280d5v;
import X.C1041290d5w;
import X.C1046610dEW;
import X.C1048340dHJ;
import X.C1048400dHP;
import X.C1052020dNF;
import X.C1053000dOp;
import X.C1053070dOw;
import X.C1054070dQY;
import X.C1056400dUJ;
import X.C1056980dVF;
import X.C1057070dVO;
import X.C1057450dW0;
import X.C1057710dWQ;
import X.C1057720dWR;
import X.C1058010dWu;
import X.C1058840dYF;
import X.C1059960da3;
import X.C1064340dh7;
import X.C1065170diS;
import X.C21629419e5;
import X.InterfaceC1035130cw0;
import X.InterfaceC1048380dHN;
import X.InterfaceC1056080dTn;
import X.InterfaceC1056560dUZ;
import X.InterfaceC1057810dWa;
import X.InterfaceC1058000dWt;
import X.InterfaceC1060040daB;
import X.InterfaceC1214170ham;
import X.InterfaceC2238708j8;
import X.RunnableC1057880dWh;
import Y.AConsumerS111S0100000_24;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.view.View;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.category.utils.ViewUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.list.ICommentListPageContainer;
import com.ss.android.ugc.aweme.comment.logger.CommentLoggerBuilder;
import com.ss.android.ugc.aweme.comment.model.AudioCommentPlayStateModel;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.popview.OnCommentListShowTrigger;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.ui.CommentListFragment;
import com.ss.android.ugc.aweme.comment.ui.page.tab.CommentPageTabModule;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentColorViewModel;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentOrientationViewModel;
import com.ss.android.ugc.aweme.comment.widget.FixedCommentViewPager;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForTabMob;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.log.ReportType;
import com.ss.android.ugc.aweme.page.impl.PageConfig;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.functions.Functions;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsJvmKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class CommentPageTabModule extends C1038650d1g<C1048400dHP, C1056980dVF> implements InterfaceC1048380dHN {
    public final C1057070dVO e;
    public final C1057720dWR f;
    public final PageConfig g;
    public ViewPager h;
    public DmtTabLayout i;
    public View j;
    public View k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC2238708j8<C21629419e5> f9021m;
    public C1057710dWQ n;
    public boolean o;
    public boolean p;
    public boolean q;
    public int r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final RunnableC1057880dWh f9022t;
    public final ArrayList<Integer> u;
    public volatile String v;
    public boolean w;
    public boolean x;
    public final StringBuilder y;

    @Override // X.InterfaceC1048380dHN
    public final int GS0() {
        return this.f.LIZLLL();
    }

    @Override // X.InterfaceC1048380dHN
    public final int Gf0() {
        return this.f.LJFF(1);
    }

    @Override // X.InterfaceC1048380dHN
    public final Fragment getCommentListFragment() {
        return this.f.LIZJ(1);
    }

    @Override // X.InterfaceC1048380dHN
    public final ViewPager getViewPager() {
        ViewPager viewPager = this.h;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            return null;
        }
        return viewPager;
    }

    @Override // X.InterfaceC1048380dHN
    public final DmtTabLayout o6() {
        DmtTabLayout dmtTabLayout = this.i;
        if (dmtTabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            return null;
        }
        return dmtTabLayout;
    }

    @Override // X.InterfaceC1048380dHN
    public final View LJJI() {
        AbstractC1060640db9 abstractC1060640db9;
        InterfaceC1057810dWa interfaceC1057810dWa;
        RecyclerView recyclerViewProvideScrollView;
        ViewPager viewPager = this.h;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager = null;
        }
        int currentItem = viewPager.getCurrentItem();
        ActivityResultCaller activityResultCallerLIZIZ = this.f.LIZIZ(currentItem);
        if ((activityResultCallerLIZIZ instanceof InterfaceC1057810dWa) && (interfaceC1057810dWa = (InterfaceC1057810dWa) activityResultCallerLIZIZ) != null && (recyclerViewProvideScrollView = interfaceC1057810dWa.provideScrollView()) != null) {
            return recyclerViewProvideScrollView;
        }
        Fragment fragmentLIZIZ = this.f.LIZIZ(currentItem);
        if (!(fragmentLIZIZ instanceof AbstractC1060640db9) || (abstractC1060640db9 = (AbstractC1060640db9) fragmentLIZIZ) == null) {
            return null;
        }
        return abstractC1060640db9.wV();
    }

    public final void LJJIJ() {
        ViewPager viewPager = this.h;
        ViewPager viewPager2 = null;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager = null;
        }
        if (viewPager.getChildCount() <= 1) {
            return;
        }
        ViewPager viewPager3 = this.h;
        if (viewPager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
        } else {
            viewPager2 = viewPager3;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewPager2, 1);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft() == 0) {
            C1053000dOp.LJ(LJJIIJ("tryFixCommentPageUiProblem"));
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.requestLayout();
        }
    }

    public final void LJJIJIIJI() {
        if (this.f.LIZ.size() > 1 && !this.s) {
            DmtTabLayout dmtTabLayout = this.i;
            ViewPager viewPager = null;
            if (dmtTabLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                dmtTabLayout = null;
            }
            ViewPager viewPager2 = this.h;
            if (viewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            } else {
                viewPager = viewPager2;
            }
            dmtTabLayout.setupWithViewPager(viewPager);
            this.s = true;
        }
    }

    @Override // X.InterfaceC1048380dHN
    public final void jM() {
        if (PopViewManager.LJI(OnCommentListShowTrigger.LIZ).isEmpty()) {
            int iLIZLLL = this.f.LIZLLL();
            for (int i = 0; i < iLIZLLL; i++) {
                InterfaceC1058000dWt interfaceC1058000dWt = (InterfaceC1058000dWt) ((LinkedHashMap) this.g.LIZJ).get(Integer.valueOf(this.f.LJ(i)));
                if (interfaceC1058000dWt != null && interfaceC1058000dWt.LIZIZ()) {
                    if (this.e.LIZJ != null) {
                        DmtTabLayout dmtTabLayout = this.i;
                        if (dmtTabLayout == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                            dmtTabLayout = null;
                        }
                        dmtTabLayout.LJIIL(i);
                        interfaceC1058000dWt.LIZ();
                        return;
                    }
                    return;
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJIL() {
        CommentColorMode commentColorModeYk1;
        CommentColorViewModel commentColorViewModelLIZIZ;
        FragmentActivity fragmentActivity = this.e.LIZJ;
        if (fragmentActivity == null || (commentColorViewModelLIZIZ = C1041280d5v.LIZIZ(fragmentActivity)) == null || (commentColorModeYk1 = commentColorViewModelLIZIZ.Yk1()) == null) {
            commentColorModeYk1 = CommentColorMode.MODE_LIGHT;
        }
        DmtTabLayout dmtTabLayout = this.i;
        View view = null;
        if (dmtTabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            dmtTabLayout = null;
        }
        View view2 = this.j;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vwDivider");
        } else {
            view = view2;
        }
        Context context = dmtTabLayout.getContext();
        if (C1041280d5v.LJ(commentColorModeYk1)) {
            dmtTabLayout.setSelectedTabIndicatorColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextReverse));
            dmtTabLayout.LJIJJLI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f06094a), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextReverse));
            if (view != null) {
                view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1F161823"));
                return;
            }
            return;
        }
        if (C1041280d5v.LJFF(commentColorModeYk1)) {
            dmtTabLayout.setSelectedTabIndicatorColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.Primary2));
            dmtTabLayout.LJIJJLI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary));
            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0600f2));
        } else {
            if (!C1041280d5v.LIZLLL(commentColorModeYk1)) {
                return;
            }
            dmtTabLayout.setSelectedTabIndicatorColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.Primary2));
            dmtTabLayout.LJIJJLI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060097), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060095));
            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f06009d));
        }
    }

    @Override // X.InterfaceC1048380dHN
    public final void onShow() {
        ViewPager viewPager;
        InterfaceC1057810dWa interfaceC1057810dWa;
        String strLJJIIJ = LJJIIJ("onShow");
        C1053000dOp.LIZ.getClass();
        C1053000dOp.LIZLLL(3, strLJJIIJ);
        this.r = -1;
        if (this.f.LJI()) {
            return;
        }
        Iterator<Fragment> it = this.f.LIZ.iterator();
        while (true) {
            viewPager = null;
            if (!it.hasNext()) {
                break;
            }
            ActivityResultCaller activityResultCaller = (Fragment) it.next();
            if ((activityResultCaller instanceof InterfaceC1057810dWa) && (interfaceC1057810dWa = (InterfaceC1057810dWa) activityResultCaller) != null) {
                FragmentActivity fragmentActivity = this.e.LIZJ;
                C1057720dWR c1057720dWR = this.f;
                ViewPager viewPager2 = this.h;
                if (viewPager2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                } else {
                    viewPager = viewPager2;
                }
                interfaceC1057810dWa.onCommentPageShow(fragmentActivity, Integer.valueOf(c1057720dWR.LJ(viewPager.getCurrentItem())));
            }
        }
        C1057720dWR c1057720dWR2 = this.f;
        ViewPager viewPager3 = this.h;
        if (viewPager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager3 = null;
        }
        EventBusWrapper.post(new C1058010dWu(this.e.LIZIZ.getEnterFrom(), C1052020dNF.LIZIZ(this.e.LIZ), c1057720dWR2.LJ(viewPager3.getCurrentItem())));
        ViewPager viewPager4 = this.h;
        if (viewPager4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager4 = null;
        }
        if (viewPager4.getChildCount() <= 0) {
            ViewPager viewPager5 = this.h;
            if (viewPager5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            } else {
                viewPager = viewPager5;
            }
            TimonTransmit.android_view_View_post(viewPager, this.f9022t);
            return;
        }
        LJJIJ();
    }

    @Override // X.InterfaceC1048380dHN
    public final Fragment Cd(int i) {
        return this.f.LIZJ(i);
    }

    @Override // X.InterfaceC1048380dHN
    public final int YJ0(int i) {
        return this.f.LJ(i);
    }

    @Override // X.InterfaceC1048380dHN
    public final int LB0(InterfaceC1057810dWa pageItem) {
        Intrinsics.checkNotNullParameter(pageItem, "pageItem");
        C1057720dWR c1057720dWR = this.f;
        c1057720dWR.getClass();
        int iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends InterfaceC1057810dWa>) c1057720dWR.LIZ, pageItem);
        if (iIndexOf < 0) {
            return -1;
        }
        return YJ0(iIndexOf);
    }

    public final void LJJIIJZLJL(int i) {
        if (i >= 0 && i < this.f.LIZLLL()) {
            final int iLJ = this.f.LJ(i);
            final String str = this.v;
            final boolean z = this.o;
            Task.call(new Callable() { // from class: X.0dWS
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Aweme awemeLIZIZ;
                    String str2;
                    int i2 = iLJ;
                    CommentRoot<?> commentRoot = this.e.LIZ;
                    if (commentRoot != null) {
                        awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
                    } else {
                        awemeLIZIZ = null;
                    }
                    String strLIZ = C1065170diS.LIZ(i2, awemeLIZIZ);
                    this.v = strLIZ;
                    int i3 = 1;
                    if (z) {
                        str2 = "click";
                    } else if (this.e.LIZIZ.getLocatePageType() > 1) {
                        str2 = "landing";
                    } else {
                        str2 = "slide";
                    }
                    String enterFrom = this.e.LIZIZ.getEnterFrom();
                    String str3 = "";
                    if (enterFrom == null) {
                        enterFrom = "";
                    }
                    String groupId = this.e.LIZIZ.getGroupId();
                    if (groupId == null) {
                        groupId = "";
                    }
                    String authorUid = this.e.LIZIZ.getAuthorUid();
                    if (authorUid != null) {
                        str3 = authorUid;
                    }
                    CommentRoot<?> commentRoot2 = this.e.LIZ;
                    if (commentRoot2 == null || !commentRoot2.LJ()) {
                        i3 = 0;
                    }
                    C1057780dWX c1057780dWX = new C1057780dWX(enterFrom, str2, groupId, str3, i3, str, strLIZ);
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", c1057780dWX.LIZ);
                    eventMapBuilderNewBuilder.appendParam("enter_method", c1057780dWX.LIZIZ);
                    eventMapBuilderNewBuilder.appendParam("group_id", c1057780dWX.LIZJ);
                    eventMapBuilderNewBuilder.appendParam("author_id", c1057780dWX.LIZLLL);
                    eventMapBuilderNewBuilder.appendParam("is_author", c1057780dWX.LJ);
                    eventMapBuilderNewBuilder.appendParam("from_tab_name", c1057780dWX.LJFF);
                    eventMapBuilderNewBuilder.appendParam("to_tab_name", c1057780dWX.LJI);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_2tab_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentTabStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentTabStatistics", "mobCommentTabClick", "(Lcom/ss/android/ugc/aweme/comment/ui/page/tab/CommentTabMobClickParams;)V", "0");
                    return Unit.INSTANCE;
                }
            }, ThreadPoolHelper.getBackgroundExecutor());
        }
    }

    public final void LJJIJIL(int i) {
        MutableLiveData<Integer> mutableLiveData;
        DmtTabLayout dmtTabLayout = this.i;
        View view = null;
        if (dmtTabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            dmtTabLayout = null;
        }
        dmtTabLayout.setVisibility(i);
        View view2 = this.j;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vwDivider");
        } else {
            view = view2;
        }
        view.setVisibility(i);
        C1048340dHJ c1048340dHJLIZIZ = C1041290d5w.LIZIZ(this.e.LIZJ);
        if (c1048340dHJLIZIZ != null && (mutableLiveData = c1048340dHJLIZIZ.b) != null) {
            mutableLiveData.setValue(Integer.valueOf(i));
        }
    }

    public final String LJJIIJ(String str) {
        this.y.setLength(0);
        this.y.append("CommentListPageFragment ");
        this.y.append(str);
        this.y.append(" => ");
        this.y.append("mFragmentLists.size: ");
        this.y.append(GS0());
        this.y.append(", ");
        this.y.append("ViewPager.scrollX: ");
        StringBuilder sb = this.y;
        ViewPager viewPager = this.h;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager = null;
        }
        sb.append(viewPager.getScrollX());
        this.y.append(": ");
        ViewPager viewPager2 = this.h;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager2 = null;
        }
        int childCount = viewPager2.getChildCount();
        for (int i = 0; i < childCount; i++) {
            ViewPager viewPager3 = this.h;
            if (viewPager3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                viewPager3 = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewPager3, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                this.y.append("child_");
                this.y.append(i);
                this.y.append("(");
                this.y.append(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft());
                this.y.append(", ");
                this.y.append(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop());
                this.y.append(", ");
                this.y.append(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getRight());
                this.y.append(", ");
                this.y.append(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getBottom());
                this.y.append(") ");
            }
        }
        String string = this.y.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void LJJIIZI(VideoCommentPageParam videoCommentPageParam) throws Resources.NotFoundException {
        if (videoCommentPageParam != null && videoCommentPageParam.getLocatePageType() >= 0) {
            ViewPager viewPager = null;
            if (this.f.LJI()) {
                C1053000dOp.LIZ.getClass();
                C1053000dOp.LIZLLL(3, "PageManager: setCurrentItemByParams() => mPageSupplier is empty");
                C1057710dWQ c1057710dWQ = this.n;
                if (c1057710dWQ == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    c1057710dWQ = null;
                }
                if (c1057710dWQ.getCount() > 0) {
                    ViewPager viewPager2 = this.h;
                    if (viewPager2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                    } else {
                        viewPager = viewPager2;
                    }
                    viewPager.setCurrentItem(0, false);
                    return;
                }
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PageManager: setCurrentItemByParams() => mAdapter.getCount() = ");
            C1057710dWQ c1057710dWQ2 = this.n;
            if (c1057710dWQ2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                c1057710dWQ2 = null;
            }
            sb.append(c1057710dWQ2.getCount());
            sb.append(" locatePageType = ");
            sb.append(videoCommentPageParam.getLocatePageType());
            String strRelease = StringBuilderCache.release(sb);
            C1053000dOp.LIZ.getClass();
            C1053000dOp.LIZLLL(3, strRelease);
            int locatePageType = videoCommentPageParam.getLocatePageType();
            int iLJFF = this.f.LJFF(locatePageType);
            if (iLJFF >= 0) {
                if (locatePageType > 1) {
                    this.p = true;
                }
                this.q = false;
                ViewPager viewPager3 = this.h;
                if (viewPager3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                } else {
                    viewPager = viewPager3;
                }
                viewPager.setCurrentItem(iLJFF, false);
                C1048340dHJ c1048340dHJLIZIZ = C1041290d5w.LIZIZ(this.e.LIZJ);
                if (c1048340dHJLIZIZ != null) {
                    c1048340dHJLIZIZ.c = this.f.LJ(iLJFF);
                }
            }
        }
    }

    public final void LJJIJIIJIL(Boolean bool) throws Resources.NotFoundException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentListPageFragment: adjustTabLayout() => mFragmentLists.size() = ");
        sb.append(this.f.LIZLLL());
        String strRelease = StringBuilderCache.release(sb);
        C1053000dOp.LIZ.getClass();
        C1053000dOp.LIZLLL(3, strRelease);
        final boolean z = true;
        ViewPager viewPager = null;
        if (!Intrinsics.areEqual(bool, Boolean.TRUE) && this.f.LIZLLL() > 1) {
            DmtTabLayout dmtTabLayout = this.i;
            if (dmtTabLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                dmtTabLayout = null;
            }
            int tabCount = dmtTabLayout.getTabCount();
            final boolean z2 = false;
            for (int i = 0; i < tabCount; i++) {
                DmtTabLayout dmtTabLayout2 = this.i;
                if (dmtTabLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                    dmtTabLayout2 = null;
                }
                DmtTabLayout.Tab tabAt = dmtTabLayout2.getTabAt(i);
                if (tabAt != null) {
                    if (tabAt.LIZ()) {
                        tabAt.LJII.getTextView().setTypeface(Typeface.defaultFromStyle(1));
                    } else {
                        tabAt.LJII.getTextView().setTypeface(Typeface.defaultFromStyle(0));
                    }
                }
            }
            LJJIJIL(0);
            DmtTabLayout dmtTabLayout3 = this.i;
            if (dmtTabLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                dmtTabLayout3 = null;
            }
            dmtTabLayout3.setSelectedTabIndicatorHeight(UnitUtils.dp2px(2.0d));
            Fragment fragmentLIZJ = this.f.LIZJ(1);
            if (fragmentLIZJ instanceof CommentListFragment) {
                final CommentListFragment commentListFragment = (CommentListFragment) fragmentLIZJ;
                if (!commentListFragment.e) {
                    commentListFragment.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0dQm
                        @Override // androidx.lifecycle.LifecycleEventObserver
                        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                            if (event == Lifecycle.Event.ON_RESUME) {
                                onResume();
                            }
                        }

                        @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
                        public final void onResume() {
                            CommentListFragment commentListFragment2 = commentListFragment;
                            commentListFragment2.u = z2;
                            commentListFragment2.EV(z2);
                            commentListFragment.getLifecycle().removeObserver(this);
                        }
                    });
                } else {
                    commentListFragment.u = false;
                    commentListFragment.EV(false);
                }
            }
            CommentOrientationViewModel commentOrientationViewModel = this.e.LJI;
            if (commentOrientationViewModel != null) {
                ViewPager viewPager2 = this.h;
                if (viewPager2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                    viewPager2 = null;
                }
                Context context = viewPager2.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                ViewPager viewPager3 = this.h;
                if (viewPager3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                } else {
                    viewPager = viewPager3;
                }
                commentOrientationViewModel.ll1(context, viewPager, false);
            }
            AwemeAdRankUtilsKt.runOnUIThread(new ALambdaS855S0100000_24(this, 384));
            return;
        }
        LJJIJIL(8);
        CommentOrientationViewModel commentOrientationViewModel2 = this.e.LJI;
        if (commentOrientationViewModel2 != null) {
            ViewPager viewPager4 = this.h;
            if (viewPager4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                viewPager4 = null;
            }
            Context context2 = viewPager4.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            ViewPager viewPager5 = this.h;
            if (viewPager5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            } else {
                viewPager = viewPager5;
            }
            commentOrientationViewModel2.ll1(context2, viewPager, true);
        }
        Fragment fragmentLIZJ2 = this.f.LIZJ(1);
        if (fragmentLIZJ2 instanceof CommentListFragment) {
            final CommentListFragment commentListFragment2 = (CommentListFragment) fragmentLIZJ2;
            if (!commentListFragment2.e) {
                commentListFragment2.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0dQm
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        if (event == Lifecycle.Event.ON_RESUME) {
                            onResume();
                        }
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
                    public final void onResume() {
                        CommentListFragment commentListFragment22 = commentListFragment2;
                        commentListFragment22.u = z;
                        commentListFragment22.EV(z);
                        commentListFragment2.getLifecycle().removeObserver(this);
                    }
                });
            } else {
                commentListFragment2.u = true;
                commentListFragment2.EV(true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [androidx.fragment.app.Fragment] */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v8, types: [androidx.fragment.app.Fragment] */
    @Override // X.InterfaceC1048380dHN
    public final void IC(Boolean bool) throws Resources.NotFoundException {
        int i;
        InterfaceC1057810dWa interfaceC1057810dWa;
        ICommentListPageContainer iCommentListPageContainer;
        ActivityResultCaller activityResultCallerLIZJ;
        FixedCommentViewPager fixedCommentViewPager;
        Integer withStingType;
        InterfaceC1057810dWa interfaceC1057810dWa2;
        InterfaceC1057810dWa interfaceC1057810dWa3;
        ICommentListPageContainer iCommentListPageContainer2;
        InterfaceC1057810dWa interfaceC1057810dWa4;
        int iIntValue = -1;
        if (this.e.LIZIZ.getWithStingType() != null) {
            C1057720dWR c1057720dWR = this.f;
            Integer withStingType2 = this.e.LIZIZ.getWithStingType();
            if (withStingType2 != null) {
                iIntValue = withStingType2.intValue();
            }
            if ((!c1057720dWR.LIZIZ.contains(Integer.valueOf(iIntValue)) || this.f.LIZLLL() != 1) && (withStingType = this.e.LIZIZ.getWithStingType()) != null) {
                int iIntValue2 = withStingType.intValue();
                if (C081800Cf.LIZ) {
                    Fragment fragmentLIZJ = this.f.LIZJ(iIntValue2);
                    Fragment fragmentLIZLLL = fragmentLIZJ;
                    if (fragmentLIZJ == null) {
                        InterfaceC1035130cw0 interfaceC1035130cw0 = this.g.LIZ.get(Integer.valueOf(iIntValue2));
                        if (interfaceC1035130cw0 != null) {
                            C1057070dVO c1057070dVO = this.e;
                            fragmentLIZLLL = interfaceC1035130cw0.LIZLLL(c1057070dVO.LIZ, c1057070dVO.LIZIZ, null);
                        } else {
                            fragmentLIZLLL = null;
                        }
                    }
                    C1057720dWR c1057720dWR2 = this.f;
                    c1057720dWR2.LIZ.clear();
                    c1057720dWR2.LIZIZ.clear();
                    interfaceC1057810dWa2 = fragmentLIZLLL;
                    if (fragmentLIZLLL != null) {
                        this.f.LIZ(iIntValue2, fragmentLIZLLL);
                        interfaceC1057810dWa2 = fragmentLIZLLL;
                    }
                } else {
                    C1057720dWR c1057720dWR3 = this.f;
                    c1057720dWR3.LIZ.clear();
                    c1057720dWR3.LIZIZ.clear();
                    InterfaceC1035130cw0 interfaceC1035130cw02 = this.g.LIZ.get(Integer.valueOf(iIntValue2));
                    if (interfaceC1035130cw02 != null) {
                        C1057070dVO c1057070dVO2 = this.e;
                        Fragment fragmentLIZLLL2 = interfaceC1035130cw02.LIZLLL(c1057070dVO2.LIZ, c1057070dVO2.LIZIZ, null);
                        interfaceC1057810dWa2 = fragmentLIZLLL2;
                        if (fragmentLIZLLL2 != null) {
                            this.f.LIZ(iIntValue2, fragmentLIZLLL2);
                            interfaceC1057810dWa2 = fragmentLIZLLL2;
                        }
                    } else {
                        interfaceC1057810dWa2 = 0;
                    }
                }
                InterfaceC1060040daB interfaceC1060040daB = this.e.LIZLLL;
                if ((interfaceC1060040daB instanceof ICommentListPageContainer) && (iCommentListPageContainer2 = (ICommentListPageContainer) interfaceC1060040daB) != null && (interfaceC1057810dWa2 instanceof InterfaceC1057810dWa) && (interfaceC1057810dWa4 = interfaceC1057810dWa2) != null) {
                    interfaceC1057810dWa4.setCommentListPageContainer(iCommentListPageContainer2);
                }
                boolean z = interfaceC1057810dWa2 instanceof InterfaceC1057810dWa;
                if (z) {
                    InterfaceC1057810dWa interfaceC1057810dWa5 = interfaceC1057810dWa2;
                    if (interfaceC1057810dWa5 != null) {
                        interfaceC1057810dWa5.onCommentRootChange(this.e.LIZ);
                    }
                    if (z && (interfaceC1057810dWa3 = interfaceC1057810dWa2) != null) {
                        C1035330cwK.LIZ(LB0(interfaceC1057810dWa3), interfaceC1057810dWa2);
                    }
                }
                C1057710dWQ c1057710dWQ = this.n;
                if (c1057710dWQ == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    c1057710dWQ = null;
                }
                c1057710dWQ.notifyDataSetChanged();
                LJJIJIIJIL(null);
                return;
            }
            return;
        }
        if (bool != null) {
            LJJIJIIJIL(bool);
            ViewPager viewPager = this.h;
            if (viewPager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                viewPager = null;
            }
            if ((viewPager instanceof FixedCommentViewPager) && (fixedCommentViewPager = (FixedCommentViewPager) viewPager) != null) {
                fixedCommentViewPager.setScrollEnable(!bool.booleanValue());
                return;
            }
            return;
        }
        List listReversed = CollectionsKt___CollectionsKt.reversed((List) this.g.LIZLLL.getValue());
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it = listReversed.iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            InterfaceC1035130cw0 interfaceC1035130cw03 = (InterfaceC1035130cw0) it.next();
            if (this.e.LIZ() && !this.e.LJ) {
                i = 1;
            }
            C1057070dVO c1057070dVO3 = this.e;
            if (interfaceC1035130cw03.LIZ(c1057070dVO3.LIZ, c1057070dVO3.LIZIZ, null) && (interfaceC1035130cw03.LIZIZ() || i == 0)) {
                if (this.f.LIZIZ.contains(Integer.valueOf(interfaceC1035130cw03.getPageType()))) {
                    activityResultCallerLIZJ = this.f.LIZJ(interfaceC1035130cw03.getPageType());
                    if (activityResultCallerLIZJ != null) {
                        arrayList.add(activityResultCallerLIZJ);
                        arrayList3.add(Integer.valueOf(interfaceC1035130cw03.getPageType()));
                    }
                } else {
                    if (interfaceC1035130cw03.getPageType() == 1) {
                        HashMap map = new HashMap();
                        map.put("CommentPage_isShowTitleKey", Boolean.valueOf(arrayList.isEmpty()));
                        C1057070dVO c1057070dVO4 = this.e;
                        activityResultCallerLIZJ = interfaceC1035130cw03.LIZLLL(c1057070dVO4.LIZ, c1057070dVO4.LIZIZ, map);
                        if (activityResultCallerLIZJ != null) {
                            InterfaceC2238708j8<C21629419e5> interfaceC2238708j8 = this.f9021m;
                            if (interfaceC2238708j8 != null) {
                                ((InterfaceC1056080dTn) activityResultCallerLIZJ).QP(interfaceC2238708j8);
                            }
                            arrayList2.add(activityResultCallerLIZJ);
                        }
                    } else {
                        C1057070dVO c1057070dVO5 = this.e;
                        activityResultCallerLIZJ = interfaceC1035130cw03.LIZLLL(c1057070dVO5.LIZ, c1057070dVO5.LIZIZ, null);
                        if (activityResultCallerLIZJ != null) {
                            arrayList2.add(activityResultCallerLIZJ);
                        }
                    }
                    arrayList.add(activityResultCallerLIZJ);
                    arrayList3.add(Integer.valueOf(interfaceC1035130cw03.getPageType()));
                }
            }
        }
        this.u.clear();
        this.u.addAll(arrayList3);
        C03QN.LIZ(this.u, AFLambdaS353S0000000_1.get$arr$(BuildConfig.VERSION_CODE));
        CollectionsKt___CollectionsJvmKt.reverse(arrayList);
        CollectionsKt___CollectionsJvmKt.reverse(arrayList3);
        if (arrayList.size() == this.f.LIZLLL()) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (this.f.LIZIZ(i2) == arrayList.get(i2)) {
                }
            }
            return;
        }
        C1057720dWR c1057720dWR4 = this.f;
        c1057720dWR4.LIZ.clear();
        c1057720dWR4.LIZIZ.clear();
        this.r = -1;
        int size2 = arrayList.size();
        while (i < size2) {
            C1057720dWR c1057720dWR5 = this.f;
            Object obj = arrayList.get(i);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            Object obj2 = arrayList3.get(i);
            Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
            c1057720dWR5.LIZ(((Number) obj2).intValue(), (Fragment) obj);
            i++;
        }
        Iterator it2 = arrayList2.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            Object next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            ?? r3 = (Fragment) next;
            if ((r3 instanceof InterfaceC1057810dWa) && (interfaceC1057810dWa = (InterfaceC1057810dWa) r3) != null) {
                InterfaceC1060040daB interfaceC1060040daB2 = this.e.LIZLLL;
                if ((interfaceC1060040daB2 instanceof ICommentListPageContainer) && (iCommentListPageContainer = (ICommentListPageContainer) interfaceC1060040daB2) != null) {
                    interfaceC1057810dWa.setCommentListPageContainer(iCommentListPageContainer);
                }
                interfaceC1057810dWa.onCommentRootChange(this.e.LIZ);
                C1035330cwK.LIZ(LB0((InterfaceC1057810dWa) r3), r3);
            }
        }
        C1057710dWQ c1057710dWQ2 = this.n;
        if (c1057710dWQ2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            c1057710dWQ2 = null;
        }
        c1057710dWQ2.notifyDataSetChanged();
        LJJIJIIJIL(null);
    }

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJJII(View rootView) throws Resources.NotFoundException {
        boolean z;
        float specialDipSize;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.LJJII(rootView);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.wee);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.h = (ViewPager) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.wn6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        DmtTabLayout dmtTabLayout = (DmtTabLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.i = dmtTabLayout;
        Aweme awemeLIZIZ = null;
        if (dmtTabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            dmtTabLayout = null;
        }
        dmtTabLayout.setTabMargin(12);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._47n_res_0x7f0ac9fa);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.back_btn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.jnn);
        FragmentManager childFragmentManager = this.e.LIZLLL.getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        this.n = new C1057710dWQ(childFragmentManager, this.f);
        C1057070dVO c1057070dVO = this.e;
        FragmentActivity fragmentActivity = c1057070dVO.LIZJ;
        if (fragmentActivity != null) {
            C1058840dYF c1058840dYF = c1057070dVO.LIZLLL;
            Iterator it = ((List) this.g.LIZLLL.getValue()).iterator();
            while (it.hasNext()) {
                ((InterfaceC1035130cw0) it.next()).LIZJ(fragmentActivity, c1058840dYF);
            }
        }
        IC(null);
        ViewPager viewPager = this.h;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager = null;
        }
        C1057710dWQ c1057710dWQ = this.n;
        if (c1057710dWQ == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            c1057710dWQ = null;
        }
        viewPager.setAdapter(c1057710dWQ);
        ViewPager viewPager2 = this.h;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager2 = null;
        }
        viewPager2.setOffscreenPageLimit(this.g.LIZ.size());
        LJJIJIIJI();
        LJJIJIIJIL(null);
        int i = C1038510d1S.LIZ;
        if (i == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            specialDipSize = C1038510d1S.LIZIZ(14.0f, 1.15f);
        } else if (i == 2) {
            specialDipSize = C1038510d1S.LIZIZ(14.0f, 1.3f);
        } else {
            specialDipSize = LargeFontModeService.LIZ().getSpecialDipSize(14.0f, UGCMonitor.EVENT_COMMENT);
        }
        DmtTabLayout dmtTabLayout2 = this.i;
        if (dmtTabLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            dmtTabLayout2 = null;
        }
        dmtTabLayout2.setTabTextSize(ViewUtilsKt.LIZ(specialDipSize));
        DmtTabLayout dmtTabLayout3 = this.i;
        if (dmtTabLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            dmtTabLayout3 = null;
        }
        dmtTabLayout3.addOnTabSelectedListener(new DmtTabLayout.OnTabSelectedListener() { // from class: X.0dWP
            @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.OnTabSelectedListener
            public final void onTabReselected(DmtTabLayout.Tab tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
            }

            @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.OnTabSelectedListener
            public final void onTabUnselected(DmtTabLayout.Tab tab) {
                FragmentActivity fragmentActivity2;
                AbstractC1060640db9 abstractC1060640db9;
                Intrinsics.checkNotNullParameter(tab, "tab");
                tab.LJII.getTextView().setTypeface(Typeface.defaultFromStyle(0));
                Fragment fragmentLIZIZ = this.a.f.LIZIZ(tab.getPosition());
                if ((fragmentLIZIZ instanceof AbstractC1060640db9) && (abstractC1060640db9 = (AbstractC1060640db9) fragmentLIZIZ) != null) {
                    abstractC1060640db9.onTabUnSelected();
                }
                if ((this.a.f.LIZIZ(tab.getPosition()) instanceof CommentListFragment) && (fragmentActivity2 = this.a.e.LIZJ) != null) {
                    CommentService.LIZ.getClass();
                    CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
                    AudioCommentPlayStateModel audioCommentPlayStateModel = new AudioCommentPlayStateModel(1, null, null);
                    audioCommentPlayStateModel.LJIIIZ("jump_other_page");
                    commentServiceLLLL.LLJJIJIL(fragmentActivity2, audioCommentPlayStateModel);
                }
            }

            @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.OnTabSelectedListener
            public final void onTabSelected(DmtTabLayout.Tab tab) {
                InterfaceC1057810dWa interfaceC1057810dWa;
                String str;
                Object objLJIILL;
                String strLIZ;
                String str2;
                Intrinsics.checkNotNullParameter(tab, "tab");
                CommentPageTabModule commentPageTabModule = this.a;
                Aweme awemeLIZIZ2 = null;
                String enterMethod = "click_tab";
                if (commentPageTabModule.q) {
                    boolean z2 = commentPageTabModule.o;
                    int position = tab.getPosition();
                    int i2 = this.a.r;
                    EventMapBuilder eventMapBuilder = new EventMapBuilder();
                    eventMapBuilder.appendParam("enter_from", "personal_homepage");
                    if (z2) {
                        str = "click_tab";
                    } else {
                        str = "slide";
                    }
                    eventMapBuilder.appendParam("enter_method", str);
                    eventMapBuilder.appendParam("enter_from", UGCMonitor.EVENT_COMMENT);
                    eventMapBuilder.appendParam("previous_page", commentPageTabModule.e.LIZIZ.getEventType());
                    eventMapBuilder.appendParam("group_id", commentPageTabModule.e.LIZIZ.getGroupId());
                    C1065180diT c1065180diT = InterfaceC1057900dWj.LIZ;
                    int iLJ = commentPageTabModule.f.LJ(position);
                    c1065180diT.getClass();
                    eventMapBuilder.appendParam("tab_name", C1065180diT.LIZ(iLJ));
                    CommentRoot<?> commentRoot = commentPageTabModule.e.LIZ;
                    if (commentRoot != null && C1052020dNF.LIZIZ(commentRoot) != null) {
                        CommentRoot<?> commentRoot2 = commentPageTabModule.e.LIZ;
                        if (commentRoot2 != null) {
                            awemeLIZIZ2 = C1052020dNF.LIZIZ(commentRoot2);
                        }
                        Intrinsics.checkNotNull(awemeLIZIZ2);
                        objLJIILL = C16EO.LJIILL(awemeLIZIZ2);
                    } else {
                        objLJIILL = Boolean.FALSE;
                    }
                    eventMapBuilder.appendParam("is_author", objLJIILL);
                    String str3 = "";
                    if (i2 < 0 || i2 >= commentPageTabModule.f.LIZLLL()) {
                        strLIZ = "";
                    } else {
                        strLIZ = C1065180diT.LIZ(commentPageTabModule.f.LJ(i2));
                    }
                    eventMapBuilder.appendParam("from_tab_name", strLIZ);
                    CommentRoot<?> commentRoot3 = commentPageTabModule.e.LIZ;
                    if (commentRoot3 != null && (str2 = commentRoot3.LIZ) != null) {
                        str3 = str2;
                    }
                    eventMapBuilder.appendParam("item_id", str3);
                    eventMapBuilder.appendParam("author_id", commentPageTabModule.e.LIZIZ.getAuthorUid());
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("change_tab_comment_panel", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.comment.ui.page.tab.CommentPageTabModule", "com.ss.android.ugc.aweme.comment.ui.page.tab.CommentPageTabModule", "mobEnterCommentPage", "(ZII)V", "0");
                }
                this.a.r = tab.getPosition();
                CommentPageTabModule commentPageTabModule2 = this.a;
                if (commentPageTabModule2.p) {
                    String enterMethod2 = commentPageTabModule2.e.LIZIZ.getEnterMethod();
                    if (!Intrinsics.areEqual(enterMethod2, "click_interaction_play_tag") && !Intrinsics.areEqual(enterMethod2, "click_interaction_like_tag")) {
                        enterMethod = "click_label";
                    } else {
                        enterMethod = this.a.e.LIZIZ.getEnterMethod();
                    }
                } else if (!commentPageTabModule2.o) {
                    enterMethod = "slide";
                }
                ActivityResultCaller activityResultCallerLIZIZ = this.a.f.LIZIZ(tab.getPosition());
                if ((activityResultCallerLIZIZ instanceof InterfaceC1057810dWa) && (interfaceC1057810dWa = (InterfaceC1057810dWa) activityResultCallerLIZIZ) != null) {
                    interfaceC1057810dWa.onTabSelected(enterMethod);
                }
                CommentPageTabModule commentPageTabModule3 = this.a;
                EventBusWrapper.post(new C1058010dWu(commentPageTabModule3.e.LIZIZ.getEnterFrom(), C1052020dNF.LIZIZ(commentPageTabModule3.e.LIZ), commentPageTabModule3.f.LJ(tab.getPosition())));
                if (((Boolean) CommentFeatureSettingsForTabMob.LIZ.getValue()).booleanValue()) {
                    this.a.LJJIIJZLJL(tab.getPosition());
                }
                CommentPageTabModule commentPageTabModule4 = this.a;
                commentPageTabModule4.p = false;
                commentPageTabModule4.o = false;
                commentPageTabModule4.q = true;
                tab.LJII.getTextView().setTypeface(Typeface.defaultFromStyle(1));
            }
        });
        DmtTabLayout dmtTabLayout4 = this.i;
        if (dmtTabLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            dmtTabLayout4 = null;
        }
        dmtTabLayout4.setOnTabClickListener(new InterfaceC1214170ham() { // from class: X.0dWi
            @Override // X.InterfaceC1214170ham
            public final void LIZ(DmtTabLayout.Tab tab) {
                this.a.o = true;
                tab.LIZIZ();
            }
        });
        ViewPager viewPager3 = this.h;
        if (viewPager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager3 = null;
        }
        viewPager3.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0dWO
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i2, float f, int i3) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i2) {
                if (i2 == 0) {
                    this.a.LJJIJ();
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i2) {
                Fragment commentListFragment;
                C1057710dWQ c1057710dWQ2;
                C1057720dWR c1057720dWR;
                CommentPageTabModule commentPageTabModule = this.a;
                ViewPager viewPager4 = commentPageTabModule.h;
                if (viewPager4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                    viewPager4 = null;
                }
                if (viewPager4.getAdapter() instanceof C1057710dWQ) {
                    ViewPager viewPager5 = commentPageTabModule.h;
                    if (viewPager5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                        viewPager5 = null;
                    }
                    PagerAdapter adapter = viewPager5.getAdapter();
                    if (((adapter instanceof C1057710dWQ) && (c1057710dWQ2 = (C1057710dWQ) adapter) != null && (c1057720dWR = c1057710dWQ2.b) != null && c1057720dWR.LJ(i2) == 1) || (commentListFragment = commentPageTabModule.getCommentListFragment()) == null || !C1044620dBJ.LJJJJJ(commentListFragment)) {
                        return;
                    }
                    C1037980d0b.LIZ(commentListFragment).f2846t.setValue(Boolean.FALSE);
                }
            }
        });
        LJJIIZI(this.e.LIZIZ);
        VM vm = this.a;
        InterfaceC1056560dUZ interfaceC1056560dUZ = new InterfaceC1056560dUZ() { // from class: X.0dWN
            @Override // X.InterfaceC1056560dUZ
            public void onEventReceive(C08TW event) throws Resources.NotFoundException {
                InterfaceC1057810dWa interfaceC1057810dWa;
                Intrinsics.checkNotNullParameter(event, "event");
                if (event instanceof C1047940dGf) {
                    CommentPageTabModule commentPageTabModule = this.LIZ;
                    CommentRoot<?> commentRoot = ((C1047940dGf) event).LIZ;
                    if (!commentPageTabModule.f.LJI()) {
                        Iterator<Fragment> it2 = commentPageTabModule.f.LIZ.iterator();
                        while (it2.hasNext()) {
                            ActivityResultCaller activityResultCaller = (Fragment) it2.next();
                            if (activityResultCaller instanceof InterfaceC1057810dWa) {
                                ((InterfaceC1057810dWa) activityResultCaller).onCommentRootChange(commentRoot);
                            }
                        }
                        return;
                    }
                    return;
                }
                if (event instanceof C1056940dVB) {
                    CommentPageTabModule commentPageTabModule2 = this.LIZ;
                    InterfaceC2238708j8<C21629419e5> interfaceC2238708j8 = ((C1056940dVB) event).LIZ;
                    commentPageTabModule2.f9021m = interfaceC2238708j8;
                    if (!commentPageTabModule2.f.LJI() && interfaceC2238708j8 != null) {
                        Iterator<Fragment> it3 = commentPageTabModule2.f.LIZ.iterator();
                        while (it3.hasNext()) {
                            ActivityResultCaller activityResultCaller2 = (Fragment) it3.next();
                            if (activityResultCaller2 instanceof InterfaceC1056080dTn) {
                                ((InterfaceC1056080dTn) activityResultCaller2).QP(interfaceC2238708j8);
                            }
                        }
                        return;
                    }
                    return;
                }
                if (event instanceof C1057160dVX) {
                    CommentPageTabModule commentPageTabModule3 = this.LIZ;
                    Boolean boolValueOf = Boolean.valueOf(((C1057160dVX) event).LIZ);
                    commentPageTabModule3.getClass();
                    if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                        commentPageTabModule3.IC(Boolean.FALSE);
                        return;
                    }
                    return;
                }
                DmtTabLayout dmtTabLayout5 = null;
                if (event instanceof C1056850dV2) {
                    CommentPageTabModule commentPageTabModule4 = this.LIZ;
                    String str = ((C1056850dV2) event).LIZ;
                    if (!commentPageTabModule4.f.LJI()) {
                        C1048340dHJ c1048340dHJLIZIZ = C1041290d5w.LIZIZ(commentPageTabModule4.e.LIZJ);
                        if (c1048340dHJLIZIZ != null) {
                            c1048340dHJLIZIZ.c = 0;
                        }
                        Iterator<Fragment> it4 = commentPageTabModule4.f.LIZ.iterator();
                        while (it4.hasNext()) {
                            ActivityResultCaller activityResultCaller3 = (Fragment) it4.next();
                            if ((activityResultCaller3 instanceof InterfaceC1057810dWa) && (interfaceC1057810dWa = (InterfaceC1057810dWa) activityResultCaller3) != null) {
                                interfaceC1057810dWa.onCommentPageDismiss(commentPageTabModule4.e.LIZJ, str);
                            }
                        }
                        return;
                    }
                    return;
                }
                if (event instanceof C1056820dUz) {
                    C1056820dUz c1056820dUz = (C1056820dUz) event;
                    if (this.LIZ.LB0(c1056820dUz.LIZ) != 1) {
                        CommentPageTabModule commentPageTabModule5 = this.LIZ;
                        InterfaceC1057810dWa fragment = c1056820dUz.LIZ;
                        C1057720dWR c1057720dWR = commentPageTabModule5.f;
                        c1057720dWR.getClass();
                        Intrinsics.checkNotNullParameter(fragment, "fragment");
                        int iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends InterfaceC1057810dWa>) c1057720dWR.LIZ, fragment);
                        if (iIndexOf >= 0 && commentPageTabModule5.f.LJ(iIndexOf) != 1) {
                            DmtTabLayout dmtTabLayout6 = commentPageTabModule5.i;
                            if (dmtTabLayout6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                            } else {
                                dmtTabLayout5 = dmtTabLayout6;
                            }
                            DmtTabLayout.Tab tabAt = dmtTabLayout5.getTabAt(iIndexOf);
                            if (tabAt != null) {
                                tabAt.LIZJ(fragment.getTabDisplayTitle());
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (event instanceof C1056960dVD) {
                    C1056960dVD c1056960dVD = (C1056960dVD) event;
                    Iterator<Fragment> it5 = this.LIZ.f.LIZ.iterator();
                    while (it5.hasNext()) {
                        ActivityResultCaller activityResultCaller4 = (Fragment) it5.next();
                        if (activityResultCaller4 instanceof InterfaceC1057810dWa) {
                            ((InterfaceC1057810dWa) activityResultCaller4).onCommentPageScreenStateChange(c1056960dVD.LIZ);
                        }
                    }
                }
            }
        };
        vm.getClass();
        vm.e = interfaceC1056560dUZ;
        if (((Boolean) CommentFeatureSettingsForTabMob.LIZ.getValue()).booleanValue()) {
            int locatePageType = this.e.LIZIZ.getLocatePageType();
            if (locatePageType == 1) {
                CommentRoot<?> commentRoot = this.e.LIZ;
                if (commentRoot != null) {
                    awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
                }
                this.v = C1065170diS.LIZ(locatePageType, awemeLIZIZ);
            } else if (this.e.LIZIZ.getLocatePageType() > 1) {
                int iLJFF = this.f.LJFF(this.e.LIZIZ.getLocatePageType());
                if (iLJFF >= 0) {
                    LJJIIJZLJL(iLJFF);
                } else {
                    CommentLoggerBuilder commentLoggerBuilderLIZIZ = C1053070dOw.LIZIZ("mobTabSelect position error");
                    commentLoggerBuilderLIZIZ.LIZ("locatePageType", String.valueOf(this.e.LIZIZ.getLocatePageType()));
                    commentLoggerBuilderLIZIZ.LIZ("position", String.valueOf(iLJFF));
                    commentLoggerBuilderLIZIZ.LJ("CommentPageTabModule", "initView");
                    commentLoggerBuilderLIZIZ.LIZLLL();
                }
            }
            Observable<Boolean> appEnterBackgroundOb = AppMonitor.INSTANCE.getAppEnterBackgroundOb();
            final AFLambdaS382S0000000_24 aFLambdaS382S0000000_24 = AFLambdaS382S0000000_24.get$arr$(58);
            Disposable disposableSubscribe = appEnterBackgroundOb.filter(new Predicate(aFLambdaS382S0000000_24) { // from class: X.0dWg
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(aFLambdaS382S0000000_24, "function");
                    this.a = aFLambdaS382S0000000_24;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            }).subscribe(new AConsumerS111S0100000_24(new ALambdaS908S0100000_24(this, 286), 18), Functions.LIZLLL);
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            C03WC.LIZIZ(disposableSubscribe, this.e.LIZLLL);
            C1059960da3.LIZIZ(this.e.LIZLLL, C1057450dW0.class, new ALambdaS908S0100000_24(this, 287));
            C1059960da3.LJ(this.e.LIZLLL, C1054070dQY.class, new ALambdaS908S0100000_24(this, 288));
        }
    }

    @Override // X.InterfaceC1048380dHN
    public final int oM(VideoCommentPageParam videoCommentPageParam, CommentRoot commentRoot) {
        Intrinsics.checkNotNullParameter(videoCommentPageParam, "videoCommentPageParam");
        List list = (List) this.g.LIZLLL.getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((InterfaceC1035130cw0) obj).LIZ(commentRoot, videoCommentPageParam, null)) {
                arrayList.add(obj);
            }
        }
        return arrayList.size();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0dWh] */
    public CommentPageTabModule(C1057070dVO cmtContext, C1056980dVF viewModel) {
        super(viewModel);
        Intrinsics.checkNotNullParameter(cmtContext, "cmtContext");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.e = cmtContext;
        this.f = new C1057720dWR();
        this.g = new PageConfig();
        this.r = -1;
        this.f9022t = new Runnable() { // from class: X.0dWh
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJJIJ();
            }
        };
        this.u = new ArrayList<>();
        this.v = "";
        this.x = true;
        C1056400dUJ.LIZLLL(InterfaceC1048380dHN.class, this, cmtContext.LIZLLL);
        this.y = new StringBuilder();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1048380dHN
    public final void KA(VideoCommentPageParam videoCommentPageParam, boolean z) throws Resources.NotFoundException {
        InterfaceC1057810dWa interfaceC1057810dWa;
        InterfaceC1057810dWa interfaceC1057810dWa2;
        if (videoCommentPageParam == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentListPageFragment: resetPageParam() => differentAweme = ");
        sb.append(z);
        C1053000dOp.LJ(StringBuilderCache.release(sb));
        C1046610dEW c1046610dEW = new C1046610dEW("CommentListPageFragment: resetPageParam()", videoCommentPageParam.getGroupId());
        c1046610dEW.LIZ.put("differentAweme", String.valueOf(z));
        C1064340dh7.LIZIZ.LIZIZ("commentlog_panel_show", c1046610dEW, ReportType.NORMAL);
        if (!z) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("CommentListPageFragment: resetPageParam() => differentAweme = false, new aid = ");
            sb2.append(videoCommentPageParam.getGroupId());
            C1053000dOp.LJ(StringBuilderCache.release(sb2));
            ViewPager viewPager = this.h;
            if (viewPager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                viewPager = null;
            }
            if (viewPager.getCurrentItem() == this.f.LJFF(videoCommentPageParam.getLocatePageType())) {
                videoCommentPageParam.getExtra().put("should_send_mob_when_same_aweme", Integer.valueOf(videoCommentPageParam.getLocatePageType()));
            }
            if (!this.f.LJI()) {
                Iterator<Fragment> it = this.f.LIZ.iterator();
                while (it.hasNext()) {
                    Fragment fragment = it.next();
                    C1057720dWR c1057720dWR = this.f;
                    c1057720dWR.getClass();
                    Intrinsics.checkNotNullParameter(fragment, "fragment");
                    int iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends Fragment>) c1057720dWR.LIZ, fragment);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("pageSupplier ");
                    sb3.append(fragment);
                    sb3.append(" isAdded  ");
                    sb3.append(fragment.isAdded());
                    sb3.append(" isDetached ");
                    sb3.append(fragment.isDetached());
                    sb3.append(" index ");
                    sb3.append(iIndexOf);
                    sb3.append(' ');
                    sb3.append(this.f.LJ(iIndexOf));
                    C1053000dOp.LJII(StringBuilderCache.release(sb3));
                    if ((fragment instanceof InterfaceC1057810dWa) && (interfaceC1057810dWa2 = (InterfaceC1057810dWa) fragment) != null) {
                        interfaceC1057810dWa2.onPageParamChange(videoCommentPageParam, false);
                    }
                }
            }
            ViewPager viewPager2 = this.h;
            if (viewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                viewPager2 = null;
            }
            if (viewPager2.getCurrentItem() != this.f.LJFF(videoCommentPageParam.getLocatePageType())) {
                if (!this.f.LIZIZ.contains(Integer.valueOf(videoCommentPageParam.getLocatePageType()))) {
                    IC(null);
                }
                LJJIIZI(videoCommentPageParam);
                return;
            }
            return;
        }
        IC(null);
        LJJIJIIJI();
        if (this.e.LIZIZ.getLocatePageType() < 0) {
            this.e.LIZIZ.setLocatePageType(1);
        }
        if (!this.f.LJI()) {
            Iterator<Fragment> it2 = this.f.LIZ.iterator();
            while (it2.hasNext()) {
                ActivityResultCaller activityResultCaller = (Fragment) it2.next();
                if ((activityResultCaller instanceof InterfaceC1057810dWa) && (interfaceC1057810dWa = (InterfaceC1057810dWa) activityResultCaller) != null) {
                    interfaceC1057810dWa.onPageParamChange(videoCommentPageParam, true);
                }
            }
        }
        LJJIIZI(this.e.LIZIZ);
    }
}
