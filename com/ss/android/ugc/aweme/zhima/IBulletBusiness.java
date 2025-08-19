package com.ss.android.ugc.aweme.zhima;

import android.app.Activity;
import android.webkit.WebView;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.bridge.IWebJsBridge;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.service.schema.model.BDXContainerModel;
import com.bytedance.ies.bullet.service.schema.model.BDXPageModel;
import com.ss.android.ugc.aweme.ad.model.AdExtraParamsBundle;
import com.ss.android.ugc.aweme.bullet.IBulletMonitor;

/* loaded from: classes26.dex */
public interface IBulletBusiness extends IZhima, IBulletMonitor {

    public static final class DefaultImpls {
        public static BDXContainerModel getContainerModel(IBulletBusiness iBulletBusiness) {
            return null;
        }

        public static ISchemaModel getKitModel(IBulletBusiness iBulletBusiness) {
            return null;
        }

        public static ISchemaData getSchemaData(IBulletBusiness iBulletBusiness) {
            return null;
        }

        public static BDXPageModel getUiModel(IBulletBusiness iBulletBusiness) {
            return null;
        }
    }

    void attachActivity(Activity activity);

    void attachExtraParams(AdExtraParamsBundle adExtraParamsBundle);

    void attachMonitor(IMonitorReportService iMonitorReportService);

    void attachSchemaModelUnion(SchemaModelUnion schemaModelUnion);

    void attachWebJsBridge(IWebJsBridge iWebJsBridge);

    void attachWebView(WebView webView);

    <T> T get(Class<T> cls);

    Activity getActivity();

    BDXContainerModel getContainerModel();

    AdExtraParamsBundle getExtraParams();

    ISchemaModel getKitModel();

    boolean getPopupEnable();

    ISchemaData getSchemaData();

    BDXPageModel getUiModel();

    IWebJsBridge getWebJsBridge();

    WebView getWebView();

    void setPopupEnable(boolean z);
}
