package com.bytedance.minigame.merge.appbase.service.shortcut;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.SystemClock;
import com.byted.mgl.merge.service.api.router.BdpRouterService;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.network.BdpFromSource;
import com.bytedance.bdp.appbase.network.BdpNetworkManager;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.PackageUtil;
import com.bytedance.bdp.serviceapi.defaults.i18n.BdpI18nService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.api.BdpOpenApiUrlService;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.base.language.LanguageChangeListener;
import com.bytedance.minigame.merge.appbase.base.language.LocaleManager;
import com.bytedance.minigame.merge.appbase.service.shortcut.dialog.DialogConfig;
import com.bytedance.minigame.merge.appbase.service.shortcut.dialog.MultiSpanView;
import com.bytedance.minigame.merge.appbase.service.shortcut.dialog.ShortcutDialogHandler;
import com.bytedance.minigame.merge.appbase.service.shortcut.dialog.SingleSpanView;
import com.bytedance.minigame.merge.appbase.service.shortcut.dialog.TextSpan;
import com.bytedance.minigame.merge.appbase.service.shortcut.util.ShortcutPermissionUtil;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppBrandLogger;
import java.util.List;
import java.util.Locale;

/* loaded from: classes4.dex */
public class ShortcutGuideDialogUtil {
    public static ShortcutUrlManager sShortCutGuideManager;

    public static class ShortcutUrlManager implements LanguageChangeListener {
        public long latestReqeustTime;
        public BdpAppContext mAppContext;
        public volatile Locale mCurrrentValidLocale = Locale.ENGLISH;

        @Override // com.bytedance.minigame.merge.appbase.base.language.LanguageChangeListener
        public void onLanguageChange() {
            getLatestI18NLocaleAndVerify();
        }

        private void getLatestI18NLocaleAndVerify() {
            Locale currentHostSetLocale = LocaleManager.getInst().getCurrentHostSetLocale();
            if (currentHostSetLocale == null) {
                return;
            }
            testUrl(String.format(((BdpOpenApiUrlService) BdpManager.getInst().getService(BdpOpenApiUrlService.class)).getsShortcutGuideUrlI18n(), currentHostSetLocale.getLanguage()), currentHostSetLocale);
        }

        public String getCurrentValidUrl() {
            if (!((BdpI18nService) BdpManager.getInst().getService(BdpI18nService.class)).isEnableI18nNetRequest()) {
                return ((BdpOpenApiUrlService) BdpManager.getInst().getService(BdpOpenApiUrlService.class)).getShortcutGuideUrlCN();
            }
            return String.format(((BdpOpenApiUrlService) BdpManager.getInst().getService(BdpOpenApiUrlService.class)).getsShortcutGuideUrlI18n(), this.mCurrrentValidLocale.getLanguage());
        }

        public ShortcutUrlManager(BdpAppContext bdpAppContext) {
            this.mAppContext = bdpAppContext;
            if (((BdpI18nService) BdpManager.getInst().getService(BdpI18nService.class)).isEnableI18nNetRequest()) {
                LocaleManager.getInst().registerLangChangeListener(this);
                getLatestI18NLocaleAndVerify();
            }
        }

        private void testUrl(final String str, final Locale locale) {
            final long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.latestReqeustTime = jElapsedRealtime;
            BdpThreadUtil.runOnWorkIO(new Runnable() { // from class: com.bytedance.minigame.merge.appbase.service.shortcut.ShortcutGuideDialogUtil.ShortcutUrlManager.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (!BdpNetworkManager.with(ShortcutUrlManager.this.mAppContext.getApplicationContext()).get(ShortcutUrlManager.this.mAppContext, str, BdpFromSource.merge).isSuccessful()) {
                            return;
                        }
                        long j = jElapsedRealtime;
                        ShortcutUrlManager shortcutUrlManager = ShortcutUrlManager.this;
                        if (j < shortcutUrlManager.latestReqeustTime) {
                            return;
                        }
                        shortcutUrlManager.mCurrrentValidLocale = locale;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.mi.me.app.se.sho2.ShortcutGuideDialogUtil$ShortcutUrlManager$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        AppBrandLogger.e("ShortcutUrlManager", e);
                    }
                }
            });
        }
    }

    public static void goSetting(Context context) throws Throwable {
        ShortcutPermissionUtil.goSettingPage(context);
    }

    public static Dialog showDialog(BdpAppContext bdpAppContext, OnShortcutDialogEventListener onShortcutDialogEventListener) {
        if (sShortCutGuideManager == null) {
            sShortCutGuideManager = new ShortcutUrlManager(bdpAppContext);
        }
        return showDialogInternal(bdpAppContext.getCurrentActivity(), onShortcutDialogEventListener);
    }

    public static Dialog showDialogInternal(final Activity activity, final OnShortcutDialogEventListener onShortcutDialogEventListener) {
        SingleSpanView singleSpanView = new SingleSpanView(DialogConfig.createDefaultTitle(activity, ResUtils.getString(R.string.__res_0x7f115ce1)));
        final BdpHostInfo hostInfo = HostAppInfoUtil.getHostInfo();
        List<TextSpan> listCreateDefaultContent = DialogConfig.createDefaultContent(activity, new String[]{ResUtils.getString(R.string.__res_0x7f115cd4, PackageUtil.getApplicationName(activity.getApplicationContext())), ResUtils.getString(R.string.__res_0x7f115cd5)});
        TextSpan.Builder builder = new TextSpan.Builder();
        builder.setText(ResUtils.getString(R.string.__res_0x7f115cd3));
        builder.setTextColor(ResUtils.getColor(R.color.__res_0x7f0604de));
        builder.setTextSize(ResUtils.getDimension(R.dimen.__res_0x7f070107));
        builder.setClickCallback(new DialogConfig.TextClickListener() { // from class: com.bytedance.minigame.merge.appbase.service.shortcut.ShortcutGuideDialogUtil.1
            @Override // com.bytedance.minigame.merge.appbase.service.shortcut.dialog.DialogConfig.TextClickListener
            public void onTextClick(String str) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(ShortcutGuideDialogUtil.sShortCutGuideManager.getCurrentValidUrl());
                sb.append("?phoneBrand=");
                sb.append(ShortcutPermissionUtil.getPhoneBrand());
                sb.append("&aid=");
                sb.append(hostInfo.getAppId());
                ((BdpRouterService) BdpManager.getInst().getService(BdpRouterService.class)).jumpToWebView(activity, StringBuilderCache.release(sb), ResUtils.getString(R.string.__res_0x7f115cd6), false);
                OnShortcutDialogEventListener onShortcutDialogEventListener2 = onShortcutDialogEventListener;
                if (onShortcutDialogEventListener2 != null) {
                    onShortcutDialogEventListener2.onClickEvent(0);
                }
            }
        });
        listCreateDefaultContent.add(builder.build());
        MultiSpanView multiSpanView = new MultiSpanView(listCreateDefaultContent, true, 8388611);
        TextSpan.Builder builder2 = new TextSpan.Builder();
        builder2.setText(ResUtils.getString(R.string.__res_0x7f115ccf));
        builder2.setTextColor(ResUtils.getColor(activity, R.color.__res_0x7f0604cc));
        builder2.setTextSize(ResUtils.getDimension(R.dimen.__res_0x7f070107));
        SingleSpanView singleSpanView2 = new SingleSpanView(builder2.build());
        TextSpan.Builder builder3 = new TextSpan.Builder();
        builder3.setText(ResUtils.getString(R.string.__res_0x7f115c9f));
        builder3.setTextSize(ResUtils.getDimension(R.dimen.__res_0x7f070107));
        builder3.setTextColor(ResUtils.getColor(R.color.__res_0x7f0604cc));
        return ShortcutDialogHandler.showDialogByConfig(new DialogConfig(singleSpanView, multiSpanView, activity, singleSpanView2, new SingleSpanView(builder3.build())), new ShortcutDialogHandler.CallBackListener() { // from class: com.bytedance.minigame.merge.appbase.service.shortcut.ShortcutGuideDialogUtil.2
            @Override // com.bytedance.minigame.merge.appbase.service.shortcut.dialog.ShortcutDialogHandler.CallBackListener
            public void mobEvent() {
                OnShortcutDialogEventListener onShortcutDialogEventListener2 = onShortcutDialogEventListener;
                if (onShortcutDialogEventListener2 != null) {
                    onShortcutDialogEventListener2.onDialogShow();
                }
            }

            @Override // com.bytedance.minigame.merge.appbase.service.shortcut.dialog.ShortcutDialogHandler.CallBackListener
            public void cancel() {
                OnShortcutDialogEventListener onShortcutDialogEventListener2 = onShortcutDialogEventListener;
                if (onShortcutDialogEventListener2 != null) {
                    onShortcutDialogEventListener2.onClickEvent(2);
                }
            }

            @Override // com.bytedance.minigame.merge.appbase.service.shortcut.dialog.ShortcutDialogHandler.CallBackListener
            public void confirm() throws Throwable {
                ShortcutGuideDialogUtil.goSetting(activity);
                OnShortcutDialogEventListener onShortcutDialogEventListener2 = onShortcutDialogEventListener;
                if (onShortcutDialogEventListener2 != null) {
                    onShortcutDialogEventListener2.onClickEvent(1);
                }
            }
        });
    }
}
