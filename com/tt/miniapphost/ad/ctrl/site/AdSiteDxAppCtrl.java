package com.tt.miniapphost.ad.ctrl.site;

import android.app.Activity;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.serviceapi.hostimpl.ad.AdSiteCallback;
import com.bytedance.bdp.serviceapi.hostimpl.ad.AdSiteDxppListener;
import com.bytedance.bdp.serviceapi.hostimpl.ad.AdSiteOpenListener;
import com.bytedance.bdp.serviceapi.hostimpl.ad.entity.AdSiteDxppModel;
import com.bytedance.bdp.serviceapi.hostimpl.ad.entity.AdSiteOpenModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapphost.ad.ModuleManager;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class AdSiteDxAppCtrl implements IAdSiteDxAppService {
    public volatile IAdSiteDxAppService mImpl = ModuleManager.newAdSiteDxAppService();

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ad.AdSiteDxppManager
    public void unsubscribeAppAds() {
        if (this.mImpl == null) {
            return;
        }
        this.mImpl.unsubscribeAppAds();
    }

    public AdSiteDxAppCtrl() {
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("null == mImpl?");
        sb.append(this.mImpl == null);
        objArr[0] = StringBuilderCache.release(sb);
        BdpLogger.i("MP.ad.Ctrl.Site", objArr);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ad.AdSiteDxppManager
    public void adTrackUrls(List<String> list, JSONObject jSONObject) {
        if (this.mImpl == null) {
            return;
        }
        this.mImpl.adTrackUrls(list, jSONObject);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ad.AdSiteDxppManager
    public void cancelDxppAd(AdSiteDxppModel adSiteDxppModel, AdSiteCallback adSiteCallback) {
        if (this.mImpl == null) {
            return;
        }
        this.mImpl.cancelDxppAd(adSiteDxppModel, adSiteCallback);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ad.AdSiteDxppManager
    public void dxppAd(AdSiteDxppModel adSiteDxppModel, AdSiteCallback adSiteCallback) {
        if (this.mImpl == null) {
            return;
        }
        this.mImpl.dxppAd(adSiteDxppModel, adSiteCallback);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ad.AdSiteDxppManager
    public void unsubscribeAppAd(AdSiteDxppModel adSiteDxppModel, AdSiteCallback adSiteCallback) {
        if (this.mImpl == null) {
            return;
        }
        this.mImpl.unsubscribeAppAd(adSiteDxppModel, adSiteCallback);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ad.AdSiteDxppManager
    public void openAdLandPageLinks(Activity activity, AdSiteOpenModel adSiteOpenModel, AdSiteOpenListener adSiteOpenListener) {
        if (this.mImpl == null) {
            return;
        }
        this.mImpl.openAdLandPageLinks(activity, adSiteOpenModel, adSiteOpenListener);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ad.AdSiteDxppManager
    public void subscribeAppAd(AdSiteDxppModel adSiteDxppModel, AdSiteDxppListener adSiteDxppListener, AdSiteCallback adSiteCallback) {
        if (this.mImpl == null) {
            return;
        }
        this.mImpl.subscribeAppAd(adSiteDxppModel, adSiteDxppListener, adSiteCallback);
    }
}
