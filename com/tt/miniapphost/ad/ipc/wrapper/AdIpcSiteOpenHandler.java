package com.tt.miniapphost.ad.ipc.wrapper;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.bdp.serviceapi.hostimpl.ad.AdSiteOpenHandler;
import com.bytedance.bdp.serviceapi.hostimpl.ad.entity.AdSiteOpenModel;

/* loaded from: classes40.dex */
public class AdIpcSiteOpenHandler {
    public AdSiteOpenHandler mTarget;

    public interface Holder {
        public static final AdIpcSiteOpenHandler INSTANCE = new AdIpcSiteOpenHandler();
    }

    public static AdIpcSiteOpenHandler mainProxy() {
        return Holder.INSTANCE;
    }

    public AdIpcSiteOpenHandler() {
    }

    public void setTarget(AdSiteOpenHandler adSiteOpenHandler) {
        this.mTarget = adSiteOpenHandler;
    }

    public boolean openAdLandPage(Context context, AdSiteOpenModel adSiteOpenModel) {
        if (this.mTarget == null) {
            return false;
        }
        if (TextUtils.isEmpty(adSiteOpenModel.type)) {
            return this.mTarget.tryOpenAdLandPage(context, adSiteOpenModel.getDataJson());
        }
        String str = adSiteOpenModel.type;
        str.getClass();
        switch (str.hashCode()) {
            case -1665624867:
                if (!str.equals("microapp")) {
                    return false;
                }
                return this.mTarget.tryOpenMicroApp(context, adSiteOpenModel);
            case -1081306052:
                if (!str.equals("market")) {
                    return false;
                }
                return this.mTarget.tryOpenMarket(context, adSiteOpenModel);
            case -1066405612:
                if (!str.equals("quickapp")) {
                    return false;
                }
                return this.mTarget.tryOpenQuickApp(context, adSiteOpenModel);
            case -907987551:
                if (!str.equals("schema")) {
                    return false;
                }
                return this.mTarget.tryOpenSchema(context, adSiteOpenModel);
            default:
                return false;
        }
    }
}
