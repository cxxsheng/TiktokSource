package com.bytedance.bdp.app.miniapp.business.smartclient;

import X.C474670Icg;
import X.C474830Icw;
import X.C474850Icy;
import X.C474900Id3;
import android.graphics.Bitmap;
import android.webkit.ValueCallback;
import com.bytedance.bdp.app.miniapp.business.smartclient.PageFeatures;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.page.AppbrandSinglePage;
import kotlin.Deprecated;

/* loaded from: classes4.dex */
public interface FeatureCenterService extends IBdpService {
    public static final C474900Id3 Companion = new Object() { // from class: X.0Id3
    };

    public enum Timing {
        AFTER_LCP,
        BEFORE_LEAVE
    }

    PageFeatures.PageFeature getFeatureForPage(String str, int i);

    C474830Icw getPageContent(String str);

    Chain<C474850Icy> getPageHash(MiniAppContext miniAppContext, AppbrandSinglePage appbrandSinglePage, boolean z, Timing timing);

    void getScriptFeature(MiniAppContext miniAppContext, AppbrandSinglePage appbrandSinglePage, String str, ValueCallback<String> valueCallback, boolean z);

    Chain<String> getWebviewUrl(MiniAppContext miniAppContext, String str, AppbrandSinglePage appbrandSinglePage);

    void onViewDestroy(MiniAppContext miniAppContext, AppbrandSinglePage appbrandSinglePage);

    void onViewResume(MiniAppContext miniAppContext, AppbrandSinglePage appbrandSinglePage);

    @Deprecated(message = "不该在这个类里做二维码解析")
    C474670Icg syncDecodeQRCodeWithCache(Bitmap bitmap);

    void updatePageFeatures(PageFeatures.PageKey pageKey, PageFeatures.PageFeature pageFeature);
}
