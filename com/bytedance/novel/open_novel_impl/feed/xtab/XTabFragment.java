package com.bytedance.novel.open_novel_impl.feed.xtab;

import X.C0XNL;
import X.C14HE;
import X.C920003bv;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.novelapi.NovelPluginUtil;
import com.bytedance.novel.open_novel_api.feed.INovelTab;
import com.bytedance.novel.open_novel_api.feed.INovelXTab;
import com.bytedance.novel.open_novel_impl.feed.BaseBulletFragment;
import com.bytedance.novel.open_novel_impl.feed.BaseTabFragment;
import com.bytedance.novel.open_novel_impl.feed.NovelBulletFragment;
import com.bytedance.novel.open_novel_impl.feed.NovelTabLifecycleRegistry;
import com.bytedance.novel.open_novel_impl.feed.XTabUtil;
import com.bytedance.novel.open_novel_impl.feed.xtab.adapter.XTabFragmentAdapter;
import com.bytedance.novel.open_novel_impl.feed.xtab.data.TabID;
import com.bytedance.novel.open_novel_impl.feed.xtab.data.XTabConfig;
import com.bytedance.novel.open_novel_impl.feed.xtab.data.XTabItem;
import com.bytedance.novel.open_novel_impl.feed.xtab.tab.TabItemView;
import com.bytedance.novel.open_novel_impl.report.NovelTabReport;
import com.bytedance.novel.open_novel_impl.report.NovelXTabReporter;
import com.bytedance.novel.open_novel_impl.service.NovelHomepageServiceDefault;
import com.bytedance.novel.open_novel_impl.setting.NovelXTabVisibleConfig;
import com.bytedance.novel.open_novel_impl.setting.NovelXTabVisibleSetting;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.ALambdaS100S0100100_49;
import kotlin.jvm.internal.ALambdaS70S0100100_49;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public class XTabFragment extends BaseTabFragment implements INovelXTab {
    public static final Companion N = new Companion(0);

    /* renamed from: O, reason: collision with root package name */
    public static final Lazy<String> f8088O = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(59));
    public ViewPager2 A;
    public FrameLayout B;
    public LinearLayout C;
    public XTabFragmentAdapter D;
    public XTabConfig G;
    public long H;
    public int M;
    public long y;
    public TabItemView z;
    public int E = -1;
    public int F = -1;
    public boolean I = true;

    /* renamed from: J, reason: collision with root package name */
    public final AtomicBoolean f8089J = new AtomicBoolean(false);
    public final XTabFragment$pageChangeCallback$1 K = new ViewPager2.OnPageChangeCallback() { // from class: com.bytedance.novel.open_novel_impl.feed.xtab.XTabFragment$pageChangeCallback$1
        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public final void onPageSelected(int i) throws JSONException {
            XTabFragmentAdapter xTabFragmentAdapter;
            XTabFragmentAdapter xTabFragmentAdapter2;
            super.onPageSelected(i);
            XTabFragment xTabFragment = this.a;
            xTabFragment.E = xTabFragment.F;
            xTabFragment.F = i;
            TabItemView tabItemView = xTabFragment.z;
            if (tabItemView != null) {
                if (!TabItemView.d) {
                    TabItemView.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55");
                    TabItemView.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823");
                    TabItemView.g = ResourcesCompat.getDrawable(tabItemView.getContext().getResources(), R.drawable.__res_0x7f0875be, null);
                    TabItemView.h = ResourcesCompat.getDrawable(tabItemView.getContext().getResources(), R.drawable.__res_0x7f0875bf, null);
                    TabItemView.d = true;
                }
                if (i >= 0 && i < 2) {
                    int i2 = 0;
                    do {
                        TextView textView = tabItemView.a.get(i2);
                        Intrinsics.checkNotNullExpressionValue(textView, "get(...)");
                        TextView textView2 = textView;
                        boolean zBooleanValue = tabItemView.b[i2].booleanValue();
                        if (i2 == i) {
                            if (!zBooleanValue) {
                                textView2.setTextColor(TabItemView.e);
                                textView2.setBackground(TabItemView.g);
                                textView2.invalidate();
                            }
                            tabItemView.b[i2] = Boolean.TRUE;
                        } else {
                            if (zBooleanValue) {
                                textView2.setTextColor(TabItemView.f);
                                textView2.setBackground(TabItemView.h);
                                textView2.invalidate();
                            }
                            tabItemView.b[i2] = Boolean.FALSE;
                        }
                        i2++;
                    } while (i2 < 2);
                }
            }
            XTabFragmentAdapter xTabFragmentAdapter3 = this.a.D;
            if (xTabFragmentAdapter3 != null) {
                NovelBulletFragment novelBulletFragmentLLLLIL = xTabFragmentAdapter3.LLLLIL(i);
                BaseBulletFragment.Companion companion = BaseBulletFragment.k;
                novelBulletFragmentLLLLIL.uV(false);
            }
            this.a.HV("page_init");
            NovelXTabVisibleSetting.LIZ.getClass();
            if (((NovelXTabVisibleConfig) NovelXTabVisibleSetting.LIZJ.getValue()).LIZ()) {
                if (this.a.BV() && !this.a.GV()) {
                    XTabFragment xTabFragment2 = this.a;
                    int i3 = xTabFragment2.E;
                    if (i3 != -1 && (xTabFragmentAdapter2 = xTabFragment2.D) != null) {
                        NovelBulletFragment novelBulletFragmentLLLLIL2 = xTabFragmentAdapter2.LLLLIL(i3);
                        NovelTabLifecycleRegistry novelTabLifecycleRegistry = novelBulletFragmentLLLLIL2.p;
                        if (novelTabLifecycleRegistry != null) {
                            novelTabLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
                        }
                        novelBulletFragmentLLLLIL2.f8082m.set(false);
                        novelBulletFragmentLLLLIL2.vV("viewDisappeared", new JSONObject());
                        NovelTabReport novelTabReport = NovelTabReport.LIZ;
                        Bundle arguments = novelBulletFragmentLLLLIL2.getArguments();
                        novelTabReport.getClass();
                        if (arguments != null) {
                            arguments.putBoolean("is_always_on_current_page", false);
                        }
                    }
                    XTabFragment xTabFragment3 = this.a;
                    XTabFragmentAdapter xTabFragmentAdapter4 = xTabFragment3.D;
                    if (xTabFragmentAdapter4 != null) {
                        NovelBulletFragment novelBulletFragmentLLLLIL3 = xTabFragmentAdapter4.LLLLIL(xTabFragment3.F);
                        NovelTabLifecycleRegistry novelTabLifecycleRegistry2 = novelBulletFragmentLLLLIL3.p;
                        if (novelTabLifecycleRegistry2 != null) {
                            novelTabLifecycleRegistry2.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
                        }
                        novelBulletFragmentLLLLIL3.xV();
                        return;
                    }
                    return;
                }
                return;
            }
            XTabFragment xTabFragment4 = this.a;
            int i4 = xTabFragment4.E;
            if (i4 != -1 && (xTabFragmentAdapter = xTabFragment4.D) != null) {
                NovelBulletFragment novelBulletFragmentLLLLIL4 = xTabFragmentAdapter.LLLLIL(i4);
                NovelTabLifecycleRegistry novelTabLifecycleRegistry3 = novelBulletFragmentLLLLIL4.p;
                if (novelTabLifecycleRegistry3 != null) {
                    novelTabLifecycleRegistry3.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
                }
                novelBulletFragmentLLLLIL4.f8082m.set(false);
                novelBulletFragmentLLLLIL4.vV("viewDisappeared", new JSONObject());
                NovelTabReport novelTabReport2 = NovelTabReport.LIZ;
                Bundle arguments2 = novelBulletFragmentLLLLIL4.getArguments();
                novelTabReport2.getClass();
                if (arguments2 != null) {
                    arguments2.putBoolean("is_always_on_current_page", false);
                }
            }
            XTabFragment xTabFragment5 = this.a;
            XTabFragmentAdapter xTabFragmentAdapter5 = xTabFragment5.D;
            if (xTabFragmentAdapter5 == null) {
                return;
            }
            NovelBulletFragment novelBulletFragmentLLLLIL5 = xTabFragmentAdapter5.LLLLIL(xTabFragment5.F);
            NovelTabLifecycleRegistry novelTabLifecycleRegistry4 = novelBulletFragmentLLLLIL5.p;
            if (novelTabLifecycleRegistry4 != null) {
                novelTabLifecycleRegistry4.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
            }
            novelBulletFragmentLLLLIL5.xV();
        }
    };
    public int L = 1;

    @Override // com.bytedance.novel.open_novel_api.feed.INovelTab
    public final /* bridge */ /* synthetic */ Lifecycle getLifeCycle() {
        return null;
    }

    @Override // com.bytedance.novel.open_novel_api.feed.INovelTab
    public final /* bridge */ /* synthetic */ FrameLayout getRootView() {
        return null;
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/novel/open_novel_impl/feed/xtab/XTabFragment";
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "XTabFragment";
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    @Override // com.bytedance.novel.open_novel_api.container.INovelContainer
    public final ComponentActivity getContainerActivity() {
        return getActivity();
    }

    @Override // com.bytedance.novel.open_novel_api.feed.INovelTab
    public final LifecycleOwner getLifecycleOwner() {
        return getActivity();
    }

    public final boolean GV() {
        return GoldBoosterDowngradeImpl.LIZ().isTaskTabPageVisible();
    }

    @Override // com.bytedance.novel.open_novel_impl.feed.BaseTabFragment, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        ViewPager2 viewPager2 = this.A;
        if (viewPager2 != null) {
            viewPager2.unregisterOnPageChangeCallback(this.K);
        }
    }

    @Override // com.bytedance.novel.open_novel_impl.feed.BaseTabFragment
    public final void FV() {
        IV();
        this.y = SystemClock.elapsedRealtime();
        N.getClass();
        ALog.i(f8088O.getValue(), "[onTabResume]");
        ViewPager2 viewPager2 = this.A;
        if (viewPager2 != null) {
            int currentItem = viewPager2.getCurrentItem();
            XTabFragmentAdapter xTabFragmentAdapter = this.D;
            if (xTabFragmentAdapter != null) {
                NovelBulletFragment novelBulletFragmentLLLLIL = xTabFragmentAdapter.LLLLIL(currentItem);
                NovelTabLifecycleRegistry novelTabLifecycleRegistry = novelBulletFragmentLLLLIL.p;
                if (novelTabLifecycleRegistry != null) {
                    novelTabLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
                }
                novelBulletFragmentLLLLIL.xV();
            }
        }
    }

    public final void IV() {
        if (BV() && !GV() && !this.f8089J.get()) {
            NovelXTabReporter.LIZ.getClass();
            NovelTabReport novelTabReport = NovelTabReport.LIZ;
            JSONObject jSONObject = new JSONObject();
            novelTabReport.getClass();
            NovelTabReport.LJIIIIZZ("homepage_xtab_show", jSONObject);
            this.f8089J.set(true);
        }
    }

    @Override // com.bytedance.novel.open_novel_api.feed.INovelXTab
    public final INovelTab getCurrentTab() {
        Integer numLIZJ;
        XTabConfig xTabConfig = this.G;
        if (xTabConfig != null) {
            Iterator<XTabItem> it = xTabConfig.LIZIZ().iterator();
            while (it.hasNext()) {
                XTabItem next = it.next();
                if (Intrinsics.areEqual(next.LIZIZ(), TabID.AUDIO.getValue()) && (numLIZJ = next.LIZJ()) != null) {
                    int iIntValue = numLIZJ.intValue();
                    XTabFragmentAdapter xTabFragmentAdapter = this.D;
                    if (xTabFragmentAdapter != null) {
                        return xTabFragmentAdapter.LLLLIL(iIntValue);
                    }
                    return null;
                }
            }
            return null;
        }
        return null;
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() throws JSONException {
        ViewPager2 viewPager2;
        ViewPager2 viewPager22;
        super.onResume();
        IV();
        HV("on_resume");
        NovelXTabVisibleSetting.LIZ.getClass();
        if (((NovelXTabVisibleConfig) NovelXTabVisibleSetting.LIZJ.getValue()).LIZJ()) {
            if (!GV() && BV() && (viewPager22 = this.A) != null) {
                int currentItem = viewPager22.getCurrentItem();
                XTabFragmentAdapter xTabFragmentAdapter = this.D;
                if (xTabFragmentAdapter != null) {
                    xTabFragmentAdapter.LLLLIL(currentItem).xV();
                    return;
                }
                return;
            }
            return;
        }
        if (GV() || (viewPager2 = this.A) == null) {
            return;
        }
        int currentItem2 = viewPager2.getCurrentItem();
        XTabFragmentAdapter xTabFragmentAdapter2 = this.D;
        if (xTabFragmentAdapter2 == null) {
            return;
        }
        xTabFragmentAdapter2.LLLLIL(currentItem2).xV();
    }

    @Override // com.bytedance.novel.open_novel_impl.feed.BaseTabFragment
    public final void EV() {
        long jElapsedRealtime;
        N.getClass();
        ALog.i(f8088O.getValue(), "[onTabPause]");
        boolean z = false;
        this.I = false;
        ViewPager2 viewPager2 = this.A;
        if (viewPager2 != null) {
            int currentItem = viewPager2.getCurrentItem();
            XTabFragmentAdapter xTabFragmentAdapter = this.D;
            if (xTabFragmentAdapter != null) {
                NovelBulletFragment novelBulletFragmentLLLLIL = xTabFragmentAdapter.LLLLIL(currentItem);
                NovelTabLifecycleRegistry novelTabLifecycleRegistry = novelBulletFragmentLLLLIL.p;
                if (novelTabLifecycleRegistry != null) {
                    novelTabLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
                }
                novelBulletFragmentLLLLIL.f8082m.set(false);
                novelBulletFragmentLLLLIL.vV("viewDisappeared", new JSONObject());
                NovelTabReport novelTabReport = NovelTabReport.LIZ;
                Bundle arguments = novelBulletFragmentLLLLIL.getArguments();
                novelTabReport.getClass();
                if (arguments != null) {
                    arguments.putBoolean("is_always_on_current_page", false);
                }
            }
        }
        this.M++;
        NovelXTabReporter novelXTabReporter = NovelXTabReporter.LIZ;
        if (this.H == 0) {
            jElapsedRealtime = -1;
        } else {
            jElapsedRealtime = SystemClock.elapsedRealtime() - this.H;
        }
        int i = this.M;
        novelXTabReporter.getClass();
        NovelXTabReporter.LIZLLL(i, jElapsedRealtime, "from_tab_change", 0L);
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        NovelTabReport novelTabReport2 = NovelTabReport.LIZ;
        if (jElapsedRealtime2 - this.y <= NovelHomepageServiceDefault.LIZ().getPageOutTimeThreshold()) {
            z = true;
        }
        novelTabReport2.getClass();
        NovelTabReport.LIZIZ("novel_xtab", z);
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() throws JSONException {
        super.onPause();
        this.I = false;
        HV("on_pause");
        NovelXTabVisibleSetting.LIZ.getClass();
        long jElapsedRealtime = -1;
        if (((NovelXTabVisibleConfig) NovelXTabVisibleSetting.LIZJ.getValue()).LIZIZ()) {
            if (!GV() && BV()) {
                ViewPager2 viewPager2 = this.A;
                if (viewPager2 != null) {
                    int currentItem = viewPager2.getCurrentItem();
                    XTabFragmentAdapter xTabFragmentAdapter = this.D;
                    if (xTabFragmentAdapter != null) {
                        NovelBulletFragment novelBulletFragmentLLLLIL = xTabFragmentAdapter.LLLLIL(currentItem);
                        novelBulletFragmentLLLLIL.f8082m.set(false);
                        novelBulletFragmentLLLLIL.vV("viewDisappeared", new JSONObject());
                        NovelTabReport novelTabReport = NovelTabReport.LIZ;
                        Bundle arguments = novelBulletFragmentLLLLIL.getArguments();
                        novelTabReport.getClass();
                        if (arguments != null) {
                            arguments.putBoolean("is_always_on_current_page", false);
                        }
                    }
                }
                this.M++;
                NovelXTabReporter novelXTabReporter = NovelXTabReporter.LIZ;
                if (this.H != 0) {
                    jElapsedRealtime = SystemClock.elapsedRealtime() - this.H;
                }
                int i = this.M;
                novelXTabReporter.getClass();
                NovelXTabReporter.LIZLLL(i, jElapsedRealtime, "from_activity", 0L);
                return;
            }
            return;
        }
        if (GV()) {
            return;
        }
        ViewPager2 viewPager22 = this.A;
        if (viewPager22 != null) {
            int currentItem2 = viewPager22.getCurrentItem();
            XTabFragmentAdapter xTabFragmentAdapter2 = this.D;
            if (xTabFragmentAdapter2 != null) {
                NovelBulletFragment novelBulletFragmentLLLLIL2 = xTabFragmentAdapter2.LLLLIL(currentItem2);
                novelBulletFragmentLLLLIL2.f8082m.set(false);
                novelBulletFragmentLLLLIL2.vV("viewDisappeared", new JSONObject());
                NovelTabReport novelTabReport2 = NovelTabReport.LIZ;
                Bundle arguments2 = novelBulletFragmentLLLLIL2.getArguments();
                novelTabReport2.getClass();
                if (arguments2 != null) {
                    arguments2.putBoolean("is_always_on_current_page", false);
                }
            }
        }
        this.M++;
        NovelXTabReporter novelXTabReporter2 = NovelXTabReporter.LIZ;
        if (this.H != 0) {
            jElapsedRealtime = SystemClock.elapsedRealtime() - this.H;
        }
        int i2 = this.M;
        novelXTabReporter2.getClass();
        NovelXTabReporter.LIZLLL(i2, jElapsedRealtime, "from_activity", 0L);
    }

    @Override // com.bytedance.novel.open_novel_impl.feed.BaseTabFragment
    public final void initView() throws Resources.NotFoundException {
        super.initView();
        this.H = SystemClock.elapsedRealtime();
        Context context = getContext();
        if (context != null) {
            Drawable lightDrawable = ThemeHelperKt.getLightDrawable(context, R.drawable.__res_0x7f0840bf);
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(context);
            builder.placeHolderDrawable(lightDrawable);
            builder.title(R.string.__res_0x7f11b48d);
            builder.desc(R.string.__res_0x7f11b489);
            builder.needLimitedRefreshWhenFestival();
            builder.button(ButtonStyle.BORDER, R.string.__res_0x7f11b495, new View.OnClickListener() { // from class: com.bytedance.novel.open_novel_impl.feed.xtab.XTabFragment$initLoadingStatusView$1$errorStatus$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, XTabFragment$initLoadingStatusView$1$errorStatus$1.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(XTabFragment$initLoadingStatusView$1$errorStatus$1 xTabFragment$initLoadingStatusView$1$errorStatus$1, View view) {
                    String simpleName;
                    BulletContainerView bulletContainerView;
                    ViewPager2 viewPager2 = xTabFragment$initLoadingStatusView$1$errorStatus$1.a.A;
                    if (viewPager2 != null) {
                        int currentItem = viewPager2.getCurrentItem();
                        XTabFragmentAdapter xTabFragmentAdapter = xTabFragment$initLoadingStatusView$1$errorStatus$1.a.D;
                        if (xTabFragmentAdapter != null) {
                            NovelBulletFragment novelBulletFragmentLLLLIL = xTabFragmentAdapter.LLLLIL(currentItem);
                            if (novelBulletFragmentLLLLIL.getSchema().length() > 0 && (bulletContainerView = novelBulletFragmentLLLLIL.c) != null) {
                                bulletContainerView.reLoadUri();
                            }
                        }
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(xTabFragment$initLoadingStatusView$1$errorStatus$1.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.nov.ope17.f.xt.XTabFragment$initLoadingStatusView$1$errorStatus$1", "com_bytedance_novel_open_novel_impl_feed_xtab_XTabFragment$initLoadingStatusView$1$errorStatus$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(context);
            builderCreateDefaultBuilder.setColorMode(0);
            builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusBuild);
            builderCreateDefaultBuilder.setEmptyViewStatus(dmtDefaultStatusBuild);
            DmtStatusView dmtStatusView = this.o;
            if (dmtStatusView != null) {
                dmtStatusView.setBuilder(builderCreateDefaultBuilder);
            }
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.__res_0x7f07070c);
            DmtStatusView dmtStatusView2 = this.o;
            if (dmtStatusView2 != null) {
                dmtStatusView2.setUseScreenHeight(dimensionPixelSize);
            }
            DmtStatusView dmtStatusView3 = this.o;
            if (dmtStatusView3 != null) {
                dmtStatusView3.setBackgroundColor(-1);
            }
            DmtStatusView dmtStatusView4 = this.o;
            if (dmtStatusView4 != null) {
                dmtStatusView4.setForceLightTheme(Boolean.TRUE);
            }
        }
        FeedSwipeRefreshLayout feedSwipeRefreshLayout = this.p;
        if (feedSwipeRefreshLayout != null) {
            feedSwipeRefreshLayout.setCanTouch(false);
        }
        LinearLayout linearLayout = this.C;
        if (linearLayout != null) {
            int paddingLeft = linearLayout.getPaddingLeft();
            int paddingTop = linearLayout.getPaddingTop();
            int paddingRight = linearLayout.getPaddingRight();
            int i = C14HE.LJIIL;
            C14HE c14he = C920003bv.LIZ;
            FragmentActivity activity = getActivity();
            c14he.getClass();
            linearLayout.setPadding(paddingLeft, paddingTop, paddingRight, C14HE.LJ(activity));
        }
        Context context2 = getContext();
        Intrinsics.checkNotNull(context2);
        View view = new View(context2);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, this.r + this.v);
        layoutParams.gravity = 48;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        view.setBackgroundColor(((Number) this.n.getValue()).intValue());
        this.f8080m = view;
        LinearLayout linearLayout2 = this.C;
        if (linearLayout2 != null) {
            linearLayout2.addView(view, 0);
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        ALambdaS70S0100100_49 aLambdaS70S0100100_49 = new ALambdaS70S0100100_49(jElapsedRealtime, this, 3);
        ALambdaS100S0100100_49 aLambdaS100S0100100_49 = new ALambdaS100S0100100_49(jElapsedRealtime, this, 2);
        DmtStatusView dmtStatusView5 = this.o;
        if (dmtStatusView5 != null) {
            dmtStatusView5.showLoading();
        }
        NovelXTabReporter.LIZ.getClass();
        NovelXTabReporter.LIZIZ("xtab");
        NovelTabReport novelTabReport = NovelTabReport.LIZ;
        boolean z = this.I;
        novelTabReport.getClass();
        NovelTabReport.LJII("novel_xtab", z);
        NovelPluginUtil.LIZ(aLambdaS70S0100100_49, aLambdaS100S0100100_49, null, "xtab", "", "");
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        NovelTabReport.LIZ.getClass();
        NovelTabReport.LJIIIZ("xtab_novel");
        XTabUtil.LIZ.getClass();
        if (XTabUtil.LIZJ()) {
            XTabUtil.LIZLLL();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void HV(java.lang.String r13) throws org.json.JSONException {
        /*
            r12 = this;
            java.lang.String r0 = "enterfrom"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            com.bytedance.novel.open_novel_impl.report.NovelTabReport r11 = com.bytedance.novel.open_novel_impl.report.NovelTabReport.LIZ
            boolean r10 = r12.BV()
            boolean r9 = r12.GV()
            int r5 = r12.L
            int r4 = r12.f8081t
            X.1E7Q r1 = X.C1E7Q.LIZIZ
            java.lang.String r0 = r12.l
            int r8 = r1.LIZLLL(r0)
            com.ss.android.ugc.aweme.service.MainActivityTabService r2 = com.ss.android.ugc.aweme.service.MainActivityTabServiceImpl.LJI()
            r1 = 1
            if (r2 == 0) goto Ld0
            androidx.fragment.app.FragmentActivity r0 = r12.getActivity()
            boolean r0 = r2.LIZLLL(r0)
            if (r0 != r1) goto Ld0
            r0 = 1
        L2d:
            r7 = -1000(0xfffffffffffffc18, float:NaN)
            r6 = -1
            if (r0 == 0) goto Lc2
            androidx.fragment.app.FragmentActivity r2 = r12.getActivity()
            boolean r1 = r2 instanceof com.ss.android.ugc.aweme.main.IMainActivity
            r0 = 0
            if (r1 == 0) goto L43
            com.ss.android.ugc.aweme.main.IMainActivity r2 = (com.ss.android.ugc.aweme.main.IMainActivity) r2
            if (r2 == 0) goto L43
            androidx.fragment.app.Fragment r0 = r2.getCurFragment()
        L43:
            boolean r0 = r0 instanceof X.InterfaceC2209291BSa
            if (r0 == 0) goto Lc2
            com.ss.android.ugc.aweme.ability.EzHomePage r1 = com.ss.android.ugc.aweme.ability.EzHomePage.INSTANCE
            com.ss.android.ugc.aweme.ability.IMFPageAbility r0 = r1.getIMFPageAbility()
            if (r0 == 0) goto L53
            int r6 = r0.SJ()
        L53:
            com.ss.android.ugc.aweme.ability.IMFPageAbility r0 = r1.getIMFPageAbility()
            if (r0 == 0) goto L5d
            int r7 = r0.XP0()
        L5d:
            kotlin.Pair r3 = new kotlin.Pair
            java.lang.Integer r1 = java.lang.Integer.valueOf(r6)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r7)
            r3.<init>(r1, r0)
        L6a:
            r11.getClass()
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            java.lang.String r0 = "enter_from"
            r2.putOpt(r0, r13)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r10)
            java.lang.String r0 = "on_novel_tab"
            r2.putOpt(r0, r1)
            java.lang.String r1 = "index"
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            r2.putOpt(r1, r0)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r9)
            java.lang.String r0 = "task_page_visible"
            r2.putOpt(r0, r1)
            java.lang.String r1 = "last_page_index"
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            r2.putOpt(r1, r0)
            java.lang.String r1 = "novel_tab_config_index"
            java.lang.Integer r0 = java.lang.Integer.valueOf(r8)
            r2.putOpt(r1, r0)
            java.lang.Object r1 = r3.getFirst()
            java.lang.String r0 = "current_tab_index"
            r2.putOpt(r0, r1)
            java.lang.String r1 = "current_tab_type"
            java.lang.Object r0 = r3.getSecond()
            r2.putOpt(r1, r0)
            java.lang.String r0 = "homepage_xtab_visible_report"
            com.bytedance.novel.open_novel_impl.report.NovelTabReport.LJIIIIZZ(r0, r2)
            int r0 = r12.L
            int r0 = r0 + 1
            r12.L = r0
            return
        Lc2:
            kotlin.Pair r3 = new kotlin.Pair
            java.lang.Integer r1 = java.lang.Integer.valueOf(r6)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r7)
            r3.<init>(r1, r0)
            goto L6a
        Ld0:
            r0 = 0
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.novel.open_novel_impl.feed.xtab.XTabFragment.HV(java.lang.String):void");
    }
}
