package com.tt.miniapp.page;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.config.TabBar;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.base.route.PageRouteParams;
import com.tt.miniapp.page.tab.TabBarCache;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import com.tt.miniapp.report.pagetimeline.RouteType;
import com.tt.miniapp.stoploss.StopLossService;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class AppbrandTabHost extends LinearLayout {
    public static final Companion Companion = new Companion();
    public final int TAB_HEIGHT;
    public BdpAppContext mApp;
    public TabHostCallback mCallback;
    public Paint mDividerPaint;
    public ITabController mSelectedTab;
    public TabBar mTabConfig;
    public final ArrayList<ITabController> mTabControllers;
    public AppbrandTabInfo mTabInfo;

    public static final class Companion {
    }

    public interface TabHostCallback {
        void onTabChanged(PageRouteParams pageRouteParams);
    }

    public boolean com_tt_miniapp_page_AppbrandTabHost__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_page_AppbrandTabHost_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public static final class AppbrandTabInfo {
        public final int backgroundColor;
        public final String borderStyle;
        public final int color;
        public final int selectedColor;

        public final int getBackgroundColor() {
            return this.backgroundColor;
        }

        public final String getBorderStyle() {
            return this.borderStyle;
        }

        public final int getColor() {
            return this.color;
        }

        public final int getSelectedColor() {
            return this.selectedColor;
        }

        /* JADX WARN: Removed duplicated region for block: B:6:0x0033  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public AppbrandTabInfo(com.bytedance.bdp.app.miniapp.pkg.config.TabBar r3) {
            /*
                r2 = this;
                java.lang.String r0 = "tabConfig"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                r2.<init>()
                int r0 = r3.getColor()
                r2.color = r0
                int r0 = r3.getSelectedColor()
                r2.selectedColor = r0
                int r0 = r3.getBackgroundColor()
                r2.backgroundColor = r0
                java.lang.String r1 = "white"
                java.lang.String r0 = r3.getBorderStyle()
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                if (r0 != 0) goto L33
                java.lang.String r0 = r3.getBorderStyle()
                java.lang.String r1 = "black"
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                if (r0 == 0) goto L37
            L33:
                java.lang.String r1 = r3.getBorderStyle()
            L37:
                r2.borderStyle = r1
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.page.AppbrandTabHost.AppbrandTabInfo.<init>(com.bytedance.bdp.app.miniapp.pkg.config.TabBar):void");
        }
    }

    public final boolean isTabCustom() {
        TabBar tabBar = this.mTabConfig;
        if (tabBar != null) {
            return tabBar.LIZ();
        }
        return false;
    }

    public final void bindAppContext(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.mApp = appContext;
    }

    private final void logInfo(String str) {
        BdpAppContext bdpAppContext = this.mApp;
        if (bdpAppContext != null) {
            bdpAppContext.getLog().i("AppbrandTabHost", str);
        } else {
            BdpLogger.i("AppbrandTabHost", str);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.dispatchDraw(canvas);
        Paint paint = this.mDividerPaint;
        if (paint != null) {
            canvas.drawLine(0.0f, 0.0f, getWidth(), 0.0f, paint);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppbrandTabHost(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        int iDip2Px = (int) UIUtils.dip2Px(context, 50.0f);
        this.TAB_HEIGHT = iDip2Px;
        this.mTabControllers = new ArrayList<>();
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, iDip2Px);
        setOrientation(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
    }

    public final void switchTab(PageRouteParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#switchTab routeId=");
        sb.append(params.routeId);
        sb.append(" openType=");
        sb.append(params.routeType);
        sb.append(" pageUrl=");
        sb.append(params.url);
        logInfo(StringBuilderCache.release(sb));
        String path = params.getPath();
        Iterator<ITabController> it = this.mTabControllers.iterator();
        while (it.hasNext()) {
            ITabController next = it.next();
            if (Intrinsics.areEqual(next.getTabContext().pagePath, path)) {
                this.mSelectedTab = next;
                next.setSelected();
            } else {
                next.setUnSelected();
            }
        }
        TabHostCallback tabHostCallback = this.mCallback;
        if (tabHostCallback != null) {
            tabHostCallback.onTabChanged(params);
        }
    }

    public final String setTabBarRedDotVisibility(int i, boolean z) {
        if (i >= 0 && i < this.mTabControllers.size()) {
            this.mTabControllers.get(i).setRedDotVisibility(z);
            return "";
        }
        return "tabbar item not found";
    }

    public static boolean com_tt_miniapp_page_AppbrandTabHost_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(AppbrandTabHost appbrandTabHost, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(appbrandTabHost.com_tt_miniapp_page_AppbrandTabHost__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, appbrandTabHost);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.pag.app36", "com_tt_miniapp_page_AppbrandTabHost_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setupTabs(TabBar tabConfig, TabHostCallback callback) {
        final MiniAppMetaInfo miniAppMetaInfo;
        int color;
        Intrinsics.checkNotNullParameter(tabConfig, "tabConfig");
        Intrinsics.checkNotNullParameter(callback, "callback");
        logInfo("#setupTabs");
        final BdpAppContext bdpAppContext = this.mApp;
        if (bdpAppContext != null) {
            MetaInfo metaInfo = bdpAppContext.getAppInfo().getMetaInfo();
            String borderStyle = null;
            if ((metaInfo instanceof MiniAppMetaInfo) && (miniAppMetaInfo = (MiniAppMetaInfo) metaInfo) != null) {
                this.mTabConfig = tabConfig;
                this.mCallback = callback;
                AppbrandTabInfo appbrandTabInfo = new AppbrandTabInfo(tabConfig);
                this.mTabInfo = appbrandTabInfo;
                int i = 0;
                for (Object obj : tabConfig.getTabs()) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    final TabBar.TabContent tabContent = (TabBar.TabContent) obj;
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "context");
                    AppbrandTabItem tabItem = TabBarCache.getTabItem(context);
                    this.mTabControllers.add(new AppbrandTabController(bdpAppContext, tabItem, tabContent, appbrandTabInfo, i));
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
                    layoutParams.weight = 1.0f;
                    addView(tabItem, layoutParams);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(tabItem, new View.OnClickListener() { // from class: com.tt.miniapp.page.AppbrandTabHost$setupTabs$1$2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ViewEventTracker.onViewClick(view);
                            com_tt_miniapp_page_AppbrandTabHost$setupTabs$1$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                        }

                        public final void com_tt_miniapp_page_AppbrandTabHost$setupTabs$1$2__onClick$___twin___(View view) {
                            final TabBar.TabContent tabContent2 = tabContent;
                            final MiniAppMetaInfo miniAppMetaInfo2 = miniAppMetaInfo;
                            final BdpAppContext bdpAppContext2 = bdpAppContext;
                            final AppbrandTabHost appbrandTabHost = this.this$0;
                            Runnable runnable = new Runnable() { // from class: com.tt.miniapp.page.AppbrandTabHost$setupTabs$1$2$runnable$1
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    PageRouteParams pageRouteParamsCreate = PageRouteParams.Companion.create((RouteType) RouteType.SwitchTab.INSTANCE, tabContent2.pagePath, miniAppMetaInfo2, false);
                                    ((PageTimeline) bdpAppContext2.getService(PageTimeline.class)).subPageRouteStart(pageRouteParamsCreate);
                                    appbrandTabHost.switchTab(pageRouteParamsCreate);
                                }
                            };
                            BdpAppContext bdpAppContext3 = this.this$0.mApp;
                            if (bdpAppContext3 != null) {
                                if (((StopLossService) bdpAppContext3.getService(StopLossService.class)).waitIfNeedShowStopLossPage(tabContent.pagePath, false, StopLossService.TriggerType.ROUTE_OTHER).map(new ALambdaS948S0100000_11(runnable, 593)).start() != null) {
                                    return;
                                }
                            }
                            runnable.run();
                        }

                        public static void com_tt_miniapp_page_AppbrandTabHost$setupTabs$1$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AppbrandTabHost$setupTabs$1$2 appbrandTabHost$setupTabs$1$2, View view) {
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                com_tt_miniapp_page_AppbrandTabHost$setupTabs$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(appbrandTabHost$setupTabs$1$2, view);
                            } else {
                                OperateMonitor.onClick(view, appbrandTabHost$setupTabs$1$2.getClass().getName());
                                com_tt_miniapp_page_AppbrandTabHost$setupTabs$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(appbrandTabHost$setupTabs$1$2, view);
                            }
                        }

                        public static void com_tt_miniapp_page_AppbrandTabHost$setupTabs$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AppbrandTabHost$setupTabs$1$2 appbrandTabHost$setupTabs$1$2, View view) {
                            String simpleName;
                            appbrandTabHost$setupTabs$1$2.com_tt_miniapp_page_AppbrandTabHost$setupTabs$1$2__onClick$___twin___(view);
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(appbrandTabHost$setupTabs$1$2.toString());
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
                                CatcherTrace.reportThrowable(e, "c.tt.m.pag.AppbrandTabHost$setupTabs$1$2", "com_tt_miniapp_page_AppbrandTabHost$setupTabs$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                    i = i2;
                }
                setBackgroundColor(appbrandTabInfo.getBackgroundColor());
                Paint paint = new Paint();
                AppbrandTabInfo appbrandTabInfo2 = this.mTabInfo;
                if (appbrandTabInfo2 != null) {
                    borderStyle = appbrandTabInfo2.getBorderStyle();
                }
                if (Intrinsics.areEqual(borderStyle, "white")) {
                    color = ResUtils.getColor(R.color.__res_0x7f061354);
                } else {
                    color = ResUtils.getColor(R.color.__res_0x7f061353);
                }
                paint.setColor(color);
                this.mDividerPaint = paint;
                return;
            }
            throw new RuntimeException("metaInfo is null");
        }
        throw new RuntimeException("should call bindAppContext first");
    }

    public final String setTabBarBadge(boolean z, int i, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (i >= 0 && i < this.mTabControllers.size()) {
            this.mTabControllers.get(i).setBadge(z, text);
            return "";
        }
        return "tabbar item not found";
    }

    public final String setTabBarItem(int i, String str, String str2, String str3) {
        if (i >= 0 && i < this.mTabControllers.size()) {
            ITabController iTabController = this.mTabControllers.get(i);
            if (str == null) {
                str = "";
            }
            return iTabController.setItem(str, str2, str3);
        }
        return "tabbar item not found";
    }

    public final String setTabBarStyle(String str, String str2, String str3, String str4) {
        if (Intrinsics.areEqual(str4, "white")) {
            Paint paint = this.mDividerPaint;
            if (paint != null) {
                paint.setColor(ResUtils.getColor(R.color.__res_0x7f061354));
            }
            invalidate();
        } else if (Intrinsics.areEqual(str4, "black")) {
            Paint paint2 = this.mDividerPaint;
            if (paint2 != null) {
                paint2.setColor(ResUtils.getColor(R.color.__res_0x7f061353));
            }
            invalidate();
        }
        if (!TextUtils.isEmpty(str3)) {
            try {
                setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(UIUtils.rgbaToFullARGBStr(str3, "#ffffff")));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.pag.app36", "setabbarsty", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("illegal color ");
                sb.append(str3);
                BdpLogger.e("AppbrandTabHost", StringBuilderCache.release(sb), e);
            }
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(UIUtils.rgbaToFullARGBStr(str, "#222222"));
                Iterator<ITabController> it = this.mTabControllers.iterator();
                while (it.hasNext()) {
                    it.next().setColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.tt.m.pag.app36", "setabbarsty", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("illegal color ");
                sb2.append(str);
                BdpLogger.e("AppbrandTabHost", StringBuilderCache.release(sb2), e2);
            }
        }
        if (!TextUtils.isEmpty(str2)) {
            try {
                int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(UIUtils.rgbaToFullARGBStr(str2, "#F85959"));
                Iterator<ITabController> it2 = this.mTabControllers.iterator();
                while (it2.hasNext()) {
                    it2.next().setSelectedColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2);
                }
                return "";
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.tt.m.pag.app36", "setabbarsty", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("illegal color ");
                sb3.append(str2);
                BdpLogger.e("AppbrandTabHost", StringBuilderCache.release(sb3), e3);
                return "";
            }
        }
        return "";
    }
}
