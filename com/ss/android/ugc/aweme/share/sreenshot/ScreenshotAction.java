package com.ss.android.ugc.aweme.share.sreenshot;

import X.AbstractC20650215kX;
import X.C1084990eEQ;
import X.C1085000eER;
import X.C20655915lS;
import X.InterfaceC1081140e8D;
import X.InterfaceC1094210eTI;
import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.Window;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.PopupToast;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.screenshot_panel.utils.ScreenshotPanelTracker;
import com.ss.android.ugc.aweme.settings.ScreenshotCanShowOutsideChannel;
import com.ss.android.ugc.aweme.share.IScreenshotAction;
import com.ss.android.ugc.aweme.share.ShareQrCodeManager;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.share.improve.pkg.AwemeSharePackage;
import com.ss.android.ugc.aweme.share.sreenshot.ScreenshotAction;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharefeed.impl.ShareFeedImpl;
import com.ss.android.ugc.aweme.sharer.IntentChannel;
import com.ss.android.ugc.aweme.sharer.ext.QQChannel;
import com.ss.android.ugc.aweme.sharer.ext.QzoneChannel;
import com.ss.android.ugc.aweme.sharer.ext.ToutiaoChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatMomentChannel;
import com.ss.android.ugc.aweme.sharer.ext.WeiboChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS26S0300100_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ScreenshotAction implements IScreenshotAction {
    public final C20655915lS LIZ;
    public final InterfaceC1081140e8D LIZIZ;
    public final Function1<Integer, Unit> LIZJ;
    public final IntentChannel LIZLLL;
    public boolean LJ;

    @Override // com.ss.android.ugc.aweme.share.IScreenshotAction
    public final boolean enable() {
        return this.LIZ.LIZ.getExtras().getBoolean("is_qr_code_enabled", false);
    }

    @Override // com.ss.android.ugc.aweme.share.IScreenshotAction
    public final boolean canShow() {
        if (!ScreenshotCanShowOutsideChannel.getCanShow()) {
            return false;
        }
        return this.LIZLLL.isInstalled(this.LIZ.LIZIZ);
    }

    @Override // com.ss.android.ugc.aweme.share.IScreenshotAction
    public final boolean execute() {
        this.LJ = false;
        if (!enable()) {
            DuxToast.showToast(this.LIZ.LIZIZ, "暂无法分享", (Drawable) null);
            return false;
        }
        SharePackage sharePackage = this.LIZ.LIZ;
        if (sharePackage instanceof AwemeSharePackage) {
            ScreenshotPanelTracker screenshotPanelTracker = ScreenshotPanelTracker.INSTANCE;
            Aweme aweme = ((AwemeSharePackage) sharePackage).a;
            String clickArea = this.LIZLLL.key();
            screenshotPanelTracker.getClass();
            Intrinsics.checkNotNullParameter(clickArea, "clickArea");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("token_form", "screenshot");
            linkedHashMap.put("schema_type", String.valueOf(ScreenshotPanelTracker.LIZ(aweme)));
            linkedHashMap.put("click_area", clickArea);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("ug_share_screenshot_sharepanel_click", linkedHashMap, "com.ss.android.ugc.aweme.feed.screenshot_panel.utils.ScreenshotPanelTracker", "com.ss.android.ugc.aweme.feed.screenshot_panel.utils.ScreenshotPanelTracker", "onChannelClick", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", "0");
        }
        this.LIZ.LIZ.getExtras().putString("share_channel", this.LIZLLL.key());
        final ShareQrcodeConfig shareQrcodeConfig = (ShareQrcodeConfig) this.LIZ.LIZLLL.getValue();
        final Activity context = shareQrcodeConfig.getContext();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final PopupToast popupToastShowDoubleBallLoadingToast = DuxToast.showDoubleBallLoadingToast(context, "", new DuxToast.onLoadingCancelListener() { // from class: X.15lM
            @Override // com.bytedance.dux.toast.DuxToast.onLoadingCancelListener
            public final void LIZ(PopupToast popupToast) {
                this.LIZ.LJ = true;
                popupToast.hidePopupToast();
                Toast toast = DuxToast.lastShownToast.get();
                if (toast != null) {
                    toast.cancel();
                }
                DuxToast.showToast(context, "已取消下载图片", (Drawable) null);
                ScreenshotAction screenshotAction = this.LIZ;
                long j = jCurrentTimeMillis;
                screenshotAction.getClass();
                ScreenshotAction.LIZIZ(2, j);
            }
        });
        Window window = popupToastShowDoubleBallLoadingToast.LIZLLL.getWindow();
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 32);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 16);
        }
        popupToastShowDoubleBallLoadingToast.LIZLLL.setCanceledOnTouchOutside(false);
        Intrinsics.checkNotNull(popupToastShowDoubleBallLoadingToast);
        SharePackage sharePackage2 = this.LIZ.LIZ;
        String strKey = this.LIZLLL.key();
        Bundle extras = sharePackage2.getExtras();
        Bundle bundle = new Bundle();
        bundle.putString("event_type", extras.getString("enter_from", ""));
        bundle.putString("enter_method", extras.getString("enter_method", ""));
        Intrinsics.checkNotNull(sharePackage2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.share.improve.pkg.AwemeSharePackage");
        C1084990eEQ c1084990eEQ = new C1084990eEQ(new C1085000eER(((AwemeSharePackage) sharePackage2).a, bundle, sharePackage2, strKey));
        String string = extras.getString("panel_type", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        c1084990eEQ.LJIIIIZZ = string;
        ShareFeedImpl.LJJI().LJIIIZ(c1084990eEQ, context);
        ShareQrCodeManager.LIZIZ(shareQrcodeConfig, new AbstractC20650215kX() { // from class: com.ss.android.ugc.aweme.share.sreenshot.ScreenshotAction.execute.1
            @Override // X.AbstractC20650215kX
            public final void LIZIZ(int i, boolean z) {
                ScreenshotAction screenshotAction = ScreenshotAction.this;
                if (screenshotAction.LJ || !z) {
                    return;
                }
                ShareQrCodeManager.LJFF(new ALambdaS26S0300100_42(screenshotAction, popupToastShowDoubleBallLoadingToast, context, jCurrentTimeMillis, 1), shareQrcodeConfig);
            }

            @Override // X.AbstractC20650215kX
            public final void LIZ(int i, boolean z) {
                if (ScreenshotAction.this.LJ || !z) {
                    return;
                }
                popupToastShowDoubleBallLoadingToast.hidePopupToast();
                Toast toast = DuxToast.lastShownToast.get();
                if (toast != null) {
                    toast.cancel();
                }
                DuxToast.showToast(context, "图片保存失败，请稍后再试。", (Drawable) null);
                ScreenshotAction screenshotAction = ScreenshotAction.this;
                long j = jCurrentTimeMillis;
                screenshotAction.getClass();
                ScreenshotAction.LIZIZ(1, j);
            }
        });
        return true;
    }

    public final String LIZ(InterfaceC1094210eTI interfaceC1094210eTI) {
        Intrinsics.checkNotNullParameter(interfaceC1094210eTI, "<this>");
        String strKey = interfaceC1094210eTI.key();
        new WechatChannel();
        if (Intrinsics.areEqual(strKey, "weixin")) {
            return "微信";
        }
        if (Intrinsics.areEqual(strKey, new QQChannel().key())) {
            return "QQ";
        }
        if (Intrinsics.areEqual(strKey, new WechatMomentChannel().key())) {
            return "朋友圈";
        }
        if (Intrinsics.areEqual(strKey, new QzoneChannel().key())) {
            return "QQ空间";
        }
        if (Intrinsics.areEqual(strKey, new WeiboChannel(null, null, 3, null).key())) {
            return "微博";
        }
        if (Intrinsics.areEqual(strKey, new ToutiaoChannel().key())) {
            return "今日头条";
        }
        return "";
    }

    public static void LIZIZ(int i, long j) {
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("status", i);
        eventMapBuilderNewBuilder.appendParam("costTime", jCurrentTimeMillis);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("screenshot_qrcode_share", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.sreenshot.ScreenshotAction", "com.ss.android.ugc.aweme.share.sreenshot.ScreenshotAction", "mobScreenshotShare", "(IJ)V", "0");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ScreenshotAction(C20655915lS commonModel, InterfaceC1081140e8D channelKey, Function1<? super Integer, Unit> cb) {
        IntentChannel wechatChannel;
        Intrinsics.checkNotNullParameter(commonModel, "commonModel");
        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
        Intrinsics.checkNotNullParameter(cb, "cb");
        this.LIZ = commonModel;
        this.LIZIZ = channelKey;
        this.LIZJ = cb;
        if (channelKey == ChannelKey.qq) {
            wechatChannel = new QQChannel();
        } else if (channelKey == ChannelKey.qzone) {
            wechatChannel = new QzoneChannel();
        } else if (channelKey == ChannelKey.weixin) {
            wechatChannel = new WechatChannel();
        } else if (channelKey == ChannelKey.weixin_moments) {
            wechatChannel = new WechatMomentChannel();
        } else if (channelKey == ChannelKey.weibo) {
            wechatChannel = new WeiboChannel(null, null, 3, null);
        } else if (channelKey == ChannelKey.toutiao) {
            wechatChannel = new ToutiaoChannel();
        } else {
            wechatChannel = new WechatChannel();
        }
        this.LIZLLL = wechatChannel;
    }
}
