package com.tt.miniapp.backuppage;

import android.net.Uri;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.defaults.ui.backuppage.BdpBackupPageService;
import com.bytedance.bdp.serviceapi.hostimpl.router.BdpRouterService;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class BdpBackupPageServiceImpl implements BdpBackupPageService {
    public String appName = "";
    public String icon = "";
    public final Lazy offlineConfig$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(515));
    public final Lazy url$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(516));

    private final JSONObject getOfflineConfig() {
        return (JSONObject) this.offlineConfig$delegate.getValue();
    }

    private final String getUrl() {
        return (String) this.url$delegate.getValue();
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.ui.backuppage.BdpBackupPageService
    public void saveMetaInfo(String appName, String icon) {
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(icon, "icon");
        this.appName = appName;
        this.icon = icon;
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.ui.backuppage.BdpBackupPageService
    public boolean jumpToBackupPage(SchemaInfo schemaInfo, boolean z) {
        String url;
        JSONObject offlineConfig;
        JSONObject jSONObjectOptJSONObject;
        String str;
        if (schemaInfo == null || (((url = getUrl()) != null && url.length() == 0) || (offlineConfig = getOfflineConfig()) == null || (jSONObjectOptJSONObject = offlineConfig.optJSONObject(schemaInfo.getAppId())) == null)) {
            return false;
        }
        String strOptString = jSONObjectOptJSONObject.optString("companyName", "");
        if (z) {
            str = "lynxview_popup";
        } else {
            str = "lynxview";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme://");
        sb.append(str);
        StringBuilder sb2 = new StringBuilder(StringBuilderCache.release(sb));
        sb2.append("/?surl=");
        sb2.append(Uri.encode(getUrl()));
        sb2.append("&appID=");
        sb2.append(Uri.encode(schemaInfo.getAppId()));
        sb2.append("&appIcon=");
        sb2.append(Uri.encode(this.icon));
        sb2.append("&appName=");
        sb2.append(Uri.encode(this.appName));
        sb2.append("&companyName=");
        sb2.append(Uri.encode(strOptString));
        if (z) {
            sb2.append("&height_percent=78&close_by_mask=1&isPopup=1");
        } else {
            sb2.append("&isPopup=0");
        }
        sb2.append("&popup_enter_type=bottom&width_percent=100&radius=12&container_bg_color=FFFFFF&nav_bar_color=FFFFFF&title_color=000000&title= ");
        ((BdpRouterService) BdpManager.getInst().getService(BdpRouterService.class)).jumpToBackupPage(BdpBaseApp.getApplication(), sb2.toString());
        return true;
    }
}
