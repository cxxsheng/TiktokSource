package com.bytedance.novel.open_novel_impl.service;

import X.C1E7Q;
import X.InterfaceC2209291BSa;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.utils.ResLoadUtils;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderService;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.novelapi.NovelPluginUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.novel.open_novel_api.feed.INovelTab;
import com.bytedance.novel.open_novel_api.service.INovelHomepageService;
import com.bytedance.novel.open_novel_impl.feed.FeedWebExtraItem;
import com.bytedance.novel.open_novel_impl.feed.FeedWebExtraManager;
import com.bytedance.novel.open_novel_impl.feed.NovelBulletFragment;
import com.bytedance.novel.open_novel_impl.feed.NovelTabFragment;
import com.bytedance.novel.open_novel_impl.feed.NovelTabLazyFragment;
import com.bytedance.novel.open_novel_impl.feed.TabChangeListener;
import com.bytedance.novel.open_novel_impl.feed.XTabUtil;
import com.bytedance.novel.open_novel_impl.feed.xtab.XTabFragment;
import com.bytedance.novel.open_novel_impl.feed.xtab.XTabLazyFragment;
import com.bytedance.novel.open_novel_impl.feed.xtab.adapter.XTabFragmentAdapter;
import com.bytedance.novel.open_novel_impl.feed.xtab.data.XTabConfig;
import com.bytedance.novel.open_novel_impl.report.NovelXTabReporter;
import com.bytedance.novel.open_novel_impl.resource.ResourceConfig;
import com.bytedance.novel.open_novel_impl.setting.NovelHomepageConfigSettings;
import com.bytedance.novel.open_novel_impl.setting.NovelXTabPreloadSetting;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.homepage.land.router.IRouteListener;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.service.MainActivityTabService;
import com.ss.android.ugc.aweme.service.MainActivityTabServiceImpl;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.File;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS398S0000000_40;
import kotlin.jvm.internal.AFLambdaS408S0000000_49;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes46.dex */
public final class NovelHomepageService implements INovelHomepageService {
    public static final Companion Companion = new Companion(0);
    public String mEnterFrom = "";
    public String mEnterMethod = "";

    public boolean isLightBackground(int i) {
        return 64 == i;
    }

    @Override // com.bytedance.novel.open_novel_api.service.INovelHomepageService
    public String getNovelEnterFrom() {
        return this.mEnterFrom;
    }

    @Override // com.bytedance.novel.open_novel_api.service.INovelHomepageService
    public String getNovelEnterMethod() {
        return this.mEnterMethod;
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    @Override // com.bytedance.novel.open_novel_api.service.INovelHomepageService
    public IRouteListener getTabRouteListener() {
        return new TabChangeListener();
    }

    @Override // com.bytedance.novel.open_novel_api.service.INovelHomepageService
    public boolean isDarkMode() {
        return TiktokSkinHelper.isNightMode();
    }

    private final boolean enableXTab() {
        NovelHomepageConfigSettings.LIZ.getClass();
        return Intrinsics.areEqual(NovelHomepageConfigSettings.LIZ().LIZ(), Boolean.TRUE);
    }

    @Override // com.bytedance.novel.open_novel_api.service.INovelHomepageService
    public long getPageOutTimeThreshold() {
        NovelHomepageConfigSettings.LIZ.getClass();
        Long lLIZIZ = NovelHomepageConfigSettings.LIZ().LIZIZ();
        if (lLIZIZ != null) {
            return lLIZIZ.longValue();
        }
        return PageSessionHandleDelay.DEFAULT;
    }

    public String getNovelTitle() {
        String strLIZJ;
        if (enableXTab()) {
            NovelHomepageConfigSettings.LIZ.getClass();
            XTabConfig xTabConfigLJ = NovelHomepageConfigSettings.LIZ().LJ();
            if (xTabConfigLJ != null && (strLIZJ = xTabConfigLJ.LIZJ()) != null) {
                return strLIZJ;
            }
        } else {
            NovelHomepageConfigSettings.LIZ.getClass();
            String strLIZJ2 = NovelHomepageConfigSettings.LIZ().LIZJ();
            if (strLIZJ2 != null) {
                return strLIZJ2;
            }
        }
        return "小说";
    }

    @Override // com.bytedance.novel.open_novel_api.service.INovelHomepageService
    public Fragment createNovelFragment() {
        if (enableXTab()) {
            XTabUtil.LIZ.getClass();
            if (XTabUtil.LIZ()) {
                XTabFragment.N.getClass();
                return new XTabFragment();
            }
            return new XTabLazyFragment();
        }
        Bundle bundle = new Bundle();
        NovelHomepageConfigSettings.LIZ.getClass();
        bundle.putString("novel_schema", NovelHomepageConfigSettings.LIZ().LIZLLL());
        XTabUtil.LIZ.getClass();
        if (XTabUtil.LIZ()) {
            NovelTabFragment novelTabFragment = new NovelTabFragment();
            novelTabFragment.setArguments(bundle);
            return novelTabFragment;
        }
        NovelTabLazyFragment novelTabLazyFragment = new NovelTabLazyFragment();
        novelTabLazyFragment.setArguments(bundle);
        return novelTabLazyFragment;
    }

    public void preloadResource() {
        String str;
        XTabUtil.LIZ.getClass();
        LoaderUtil loaderUtil = LoaderUtil.INSTANCE;
        NovelHomepageConfigSettings.LIZ.getClass();
        if (loaderUtil.isNotNullOrEmpty(NovelHomepageConfigSettings.LIZ().LIZLLL()) || (Intrinsics.areEqual(NovelHomepageConfigSettings.LIZ().LIZ(), Boolean.TRUE) && NovelHomepageConfigSettings.LIZ().LJ() != null)) {
            if (!XTabUtil.LIZIZ()) {
                ALog.i("NovelSDKHomepageService", "[preloadResource] disable");
                return;
            }
            if (XTabUtil.LIZIZ()) {
                NovelXTabPreloadSetting.LIZ.getClass();
                if (Intrinsics.areEqual(NovelXTabPreloadSetting.LIZ().LIZLLL(), Boolean.TRUE)) {
                    NovelXTabReporter.LIZ.getClass();
                    NovelXTabReporter.LIZIZ("NovelSDKHomepageService");
                    final long jElapsedRealtime = SystemClock.elapsedRealtime();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[preloadResource] start load plugin ");
                    sb.append(ThreadMethodProxy.currentThread().getName());
                    ALog.i("NovelSDKHomepageService", StringBuilderCache.release(sb));
                    Lazy lazy = NovelPluginUtil.LIZ;
                    final String str2 = "novel_plugin";
                    NovelPluginUtil.LIZ(AFLambdaS408S0000000_49.get$arr$(25), new Function2<Boolean, Throwable, Unit>() { // from class: com.bytedance.novel.open_novel_impl.service.NovelHomepageService.preloadResource.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Throwable th) throws JSONException {
                            boolean zBooleanValue = bool.booleanValue();
                            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("[preloadResource] loadPlugin finish: ");
                            sb2.append(zBooleanValue);
                            sb2.append(", exception ");
                            sb2.append(th);
                            sb2.append(", cost ");
                            sb2.append(jElapsedRealtime2);
                            sb2.append(" ms");
                            ALog.i("NovelSDKHomepageService", StringBuilderCache.release(sb2));
                            NovelXTabReporter novelXTabReporter = NovelXTabReporter.LIZ;
                            String str3 = str2;
                            novelXTabReporter.getClass();
                            NovelXTabReporter.LIZ(jElapsedRealtime2, str3, "NovelSDKHomepageService");
                            return Unit.INSTANCE;
                        }
                    }, null, "preload_source", "", "");
                }
            }
            if (XTabUtil.LIZIZ()) {
                NovelXTabPreloadSetting.LIZ.getClass();
                if (Intrinsics.areEqual(NovelXTabPreloadSetting.LIZ().LIZJ(), Boolean.TRUE)) {
                    ResourceConfig.LIZ.getClass();
                    if (Intrinsics.areEqual(AppContextManager.INSTANCE.getChannel(), "local_test")) {
                        str = "89f1b07c15461b520068877f1f4f7fc8";
                    } else {
                        str = "f223c6c03fc71345c464c6bac69ed8a8";
                    }
                    String str3 = GeckoGlobalManager.inst().getAccessKeyDirs().get(str);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[preloadResource] ak ");
                    sb2.append(str);
                    sb2.append(", dir ");
                    sb2.append(str3);
                    ALog.i("NovelSDKHomepageService", StringBuilderCache.release(sb2));
                    if (str3 != null && str3.length() > 0) {
                        try {
                            if (!ResLoadUtils.checkExist(new File(str3), str, "novel_phoenix")) {
                                ALog.i("NovelSDKHomepageService", "[preloadResource] gecko not ready.");
                                ResourceLoaderService resourceLoaderServiceWith = ResourceLoader.INSTANCE.with("default_bid", "default_bid");
                                String str4 = ResourceConfig.LIZIZ;
                                TaskConfig taskConfig = new TaskConfig(str);
                                taskConfig.setDynamic(1);
                                taskConfig.setBid("");
                                resourceLoaderServiceWith.loadAsync(str4, taskConfig, AFLambdaS398S0000000_40.get$arr$(17), (AnonymousClass5) new Function1<Throwable, Unit>() { // from class: com.bytedance.novel.open_novel_impl.service.NovelHomepageService.preloadResource.5
                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                                        Throwable it = th;
                                        Intrinsics.checkNotNullParameter(it, "it");
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("[preloadResource] gecko error ");
                                        sb3.append(it.getMessage());
                                        sb3.append('.');
                                        ALog.e("NovelSDKHomepageService", StringBuilderCache.release(sb3));
                                        return Unit.INSTANCE;
                                    }
                                });
                            } else {
                                ALog.i("NovelSDKHomepageService", "[preloadResource] gecko is ready.");
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.nov.ope17.se.nov8", "preres2", "java/lang/Throwable", ProfileManager.VERSION);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("[preloadResource] error ");
                            sb3.append(th.getMessage());
                            sb3.append('.');
                            ALog.i("NovelSDKHomepageService", StringBuilderCache.release(sb3));
                        }
                    } else {
                        ALog.i("NovelSDKHomepageService", "[preloadResource] dir empty.");
                    }
                }
            }
            XTabUtil.LIZ.getClass();
            if (XTabUtil.LIZJ()) {
                XTabUtil.LIZLLL();
                return;
            }
            return;
        }
        ALog.i("NovelSDKHomepageService", "[preloadResource] no tab config.");
    }

    @Override // com.bytedance.novel.open_novel_api.service.INovelHomepageService
    public boolean currentIsMainActivity(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context instanceof IMainActivity;
    }

    @Override // com.bytedance.novel.open_novel_api.service.INovelHomepageService
    public boolean isNovelTabFragmentVisible(Context context) {
        Activity activity;
        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            return isNovelTabFragmentVisible(activity);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x002f  */
    @Override // com.bytedance.novel.open_novel_api.service.INovelHomepageService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public androidx.fragment.app.Fragment getFragmentInMainTab(android.app.Activity r3) {
        /*
            r2 = this;
            com.ss.android.ugc.aweme.service.MainActivityTabService r0 = com.ss.android.ugc.aweme.service.MainActivityTabServiceImpl.LJI()
            if (r0 == 0) goto L2f
            boolean r1 = r0.LIZLLL(r3)
            r0 = 1
            if (r1 != r0) goto L2f
        Ld:
            r1 = 0
            if (r0 == 0) goto L2c
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.main.IMainActivity
            if (r0 == 0) goto L2d
            com.ss.android.ugc.aweme.main.IMainActivity r3 = (com.ss.android.ugc.aweme.main.IMainActivity) r3
            if (r3 == 0) goto L2d
            androidx.fragment.app.Fragment r0 = r3.getCurFragment()
        L1c:
            boolean r0 = r0 instanceof X.InterfaceC2209291BSa
            if (r0 == 0) goto L2c
            com.ss.android.ugc.aweme.ability.EzHomePage r0 = com.ss.android.ugc.aweme.ability.EzHomePage.INSTANCE
            com.ss.android.ugc.aweme.ability.IMFPageAbility r0 = r0.getIMFPageAbility()
            if (r0 == 0) goto L2c
            androidx.fragment.app.Fragment r1 = r0.Pc1()
        L2c:
            return r1
        L2d:
            r0 = r1
            goto L1c
        L2f:
            r0 = 0
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.novel.open_novel_impl.service.NovelHomepageService.getFragmentInMainTab(android.app.Activity):androidx.fragment.app.Fragment");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean isNovelTabFragmentVisible(Activity activity) {
        Fragment curFragment;
        IMainActivity iMainActivity;
        MainActivityTabService mainActivityTabServiceLJI = MainActivityTabServiceImpl.LJI();
        if (mainActivityTabServiceLJI != null && mainActivityTabServiceLJI.LIZLLL(activity)) {
            Fragment fragmentPc1 = null;
            if ((activity instanceof IMainActivity) && (iMainActivity = (IMainActivity) activity) != null) {
                curFragment = iMainActivity.getCurFragment();
            } else {
                curFragment = null;
            }
            if (curFragment instanceof InterfaceC2209291BSa) {
                IMFPageAbility iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility();
                if (iMFPageAbility != null) {
                    fragmentPc1 = iMFPageAbility.Pc1();
                }
                return fragmentPc1 instanceof INovelTab;
            }
        }
        return false;
    }

    @Override // com.bytedance.novel.open_novel_api.service.INovelHomepageService
    public String getTabExtra(String str) {
        FeedWebExtraManager.LIZ.getClass();
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        FeedWebExtraItem feedWebExtraItem = FeedWebExtraManager.LIZIZ.get(str);
        if (feedWebExtraItem != null) {
            long j = feedWebExtraItem.LIZIZ;
            String str2 = feedWebExtraItem.LIZ;
            if (j > 0) {
                long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[getFeedWebExtra] thresh:10000, category:");
                sb.append(str);
                sb.append(", return value:");
                sb.append(str2);
                sb.append(", time:");
                sb.append(jElapsedRealtime);
                ALog.i("NovelSDKFeedWebExtraManager", StringBuilderCache.release(sb));
                return str2;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[getFeedWebExtra] thresh:10000, category:");
            sb2.append(str);
            sb2.append(", time not set");
            ALog.i("NovelSDKFeedWebExtraManager", StringBuilderCache.release(sb2));
            return "";
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[getFeedWebExtra] thresh:10000, category:");
        sb3.append(str);
        sb3.append(" not found");
        ALog.i("NovelSDKFeedWebExtraManager", StringBuilderCache.release(sb3));
        return "";
    }

    public void onEnterHomeTopPageNovelLite(String enterFrom, String enterMethod) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.mEnterFrom = enterFrom;
        this.mEnterMethod = enterMethod;
    }

    @Override // com.bytedance.novel.open_novel_api.service.INovelHomepageService
    public Fragment getNovelFragment(Context context, String url) {
        Fragment fragmentCq0;
        NovelBulletFragment novelBulletFragmentLLLLIL;
        Intrinsics.checkNotNullParameter(url, "url");
        if (!(context instanceof IMainActivity)) {
            return null;
        }
        Uri uri = Uri.parse(url);
        String queryParameter = uri.getQueryParameter("novel_page_container_id");
        String str = "";
        if (queryParameter == null) {
            queryParameter = "";
        }
        String queryParameter2 = uri.getQueryParameter(ProfileManager.VERSION);
        if (queryParameter2 != null) {
            str = queryParameter2;
        }
        if (str.length() <= 0) {
            queryParameter = "homepage_novel_lite";
        }
        int iLIZLLL = C1E7Q.LIZIZ.LIZLLL(queryParameter);
        IMFPageAbility iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility();
        if (iMFPageAbility != null) {
            fragmentCq0 = iMFPageAbility.cq0(iLIZLLL);
        } else {
            fragmentCq0 = null;
        }
        if (fragmentCq0 instanceof XTabFragment) {
            XTabFragment xTabFragment = (XTabFragment) fragmentCq0;
            XTabFragmentAdapter xTabFragmentAdapter = xTabFragment.D;
            if (xTabFragmentAdapter == null || (novelBulletFragmentLLLLIL = xTabFragmentAdapter.LLLLIL(xTabFragment.F)) == null) {
                return null;
            }
            return novelBulletFragmentLLLLIL;
        }
        return fragmentCq0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean isVisible(Activity activity, String str) {
        Fragment curFragment;
        Fragment fragmentPc1;
        XTabFragment xTabFragment;
        String strWV;
        String strCurrentShowTab;
        XTabFragmentAdapter xTabFragmentAdapter;
        NovelBulletFragment novelBulletFragmentLLLLIL;
        IMainActivity iMainActivity;
        MainActivityTabService mainActivityTabServiceLJI = MainActivityTabServiceImpl.LJI();
        if (mainActivityTabServiceLJI != null && mainActivityTabServiceLJI.LIZLLL(activity)) {
            String strCurrentShowTab2 = null;
            if ((activity instanceof IMainActivity) && (iMainActivity = (IMainActivity) activity) != null) {
                curFragment = iMainActivity.getCurFragment();
            } else {
                curFragment = null;
            }
            if (GoldBoosterDowngradeImpl.LIZ().isTaskTabPageVisible()) {
                return false;
            }
            if ((activity instanceof AppCompatActivity) && !((ComponentActivity) activity).getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
                ALog.i("NovelHomepageService", "isVisible  activity invisible");
                return false;
            }
            if (curFragment instanceof InterfaceC2209291BSa) {
                IMFPageAbility iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility();
                if (iMFPageAbility != null) {
                    fragmentPc1 = iMFPageAbility.Pc1();
                } else {
                    fragmentPc1 = null;
                }
                ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                if (fragmentPc1 instanceof XTabFragment) {
                    xTabFragment = (XTabFragment) fragmentPc1;
                } else {
                    xTabFragment = null;
                }
                String str2 = "";
                if (xTabFragment == null || (xTabFragmentAdapter = xTabFragment.D) == null || (novelBulletFragmentLLLLIL = xTabFragmentAdapter.LLLLIL(xTabFragment.F)) == null) {
                    strWV = "";
                } else {
                    strWV = novelBulletFragmentLLLLIL.wV();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[isVisible] ");
                sb.append(fragmentPc1);
                sb.append(' ');
                if (topTabAbility != null) {
                    strCurrentShowTab = topTabAbility.currentShowTab();
                } else {
                    strCurrentShowTab = null;
                }
                sb.append(strCurrentShowTab);
                ALog.d("NovelSDKHomepageService", StringBuilderCache.release(sb));
                if (str != null) {
                    String queryParameter = Uri.parse(str).getQueryParameter("novel_page_container_id");
                    if (queryParameter != null) {
                        str2 = queryParameter;
                    }
                    if (Intrinsics.areEqual(str2, "top_tab")) {
                        return fragmentPc1 instanceof NovelTabFragment;
                    }
                    return Intrinsics.areEqual(strWV, str2);
                }
                if (topTabAbility != null) {
                    strCurrentShowTab2 = topTabAbility.currentShowTab();
                }
                return Intrinsics.areEqual(strCurrentShowTab2, "homepage_novel_lite");
            }
        }
        return false;
    }

    @Override // com.bytedance.novel.open_novel_api.service.INovelHomepageService
    public void goTab(String tabID, String enterMethod, boolean z) {
        FeedWebExtraItem feedWebExtraItem;
        Intrinsics.checkNotNullParameter(tabID, "tabID");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[goTab] ");
        sb.append(tabID);
        sb.append(' ');
        sb.append(enterMethod);
        sb.append(' ');
        sb.append(z);
        ALog.d("NovelSDKHomepageService", StringBuilderCache.release(sb));
        if (!z || !Intrinsics.areEqual(enterMethod, "click_homepage_novel_lite")) {
            FeedWebExtraManager.LIZ.getClass();
            if (!Intrinsics.areEqual(tabID, "") && (feedWebExtraItem = FeedWebExtraManager.LIZIZ.get(tabID)) != null) {
                SystemClock.elapsedRealtime();
                feedWebExtraItem.LIZ = "";
                feedWebExtraItem.LIZIZ = 0L;
            }
        }
    }
}
