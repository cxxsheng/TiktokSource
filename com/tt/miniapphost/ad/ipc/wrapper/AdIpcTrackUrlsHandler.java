package com.tt.miniapphost.ad.ipc.wrapper;

import com.bytedance.bdp.serviceapi.hostimpl.ad.AdTrackUrlsHandler;
import com.tt.miniapphost.ad.ipc.AdIpcBridge;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class AdIpcTrackUrlsHandler implements AdTrackUrlsHandler {
    public AdTrackUrlsHandler mTarget;

    public interface Holder {
        public static final AdIpcTrackUrlsHandler INSTANCE = new AdIpcTrackUrlsHandler();
    }

    public static AdIpcTrackUrlsHandler mainProxy() {
        return Holder.INSTANCE;
    }

    public AdIpcTrackUrlsHandler() {
    }

    public static AdTrackUrlsHandler newChildProxy() {
        return new AdTrackUrlsHandler() { // from class: com.tt.miniapphost.ad.ipc.wrapper.AdIpcTrackUrlsHandler.1
            @Override // com.bytedance.bdp.serviceapi.hostimpl.ad.AdTrackUrlsHandler
            public void adTrackUrls(List<String> list, JSONObject jSONObject) {
                AdIpcBridge.adTrackUrls(list, jSONObject);
            }
        };
    }

    public void setTarget(AdTrackUrlsHandler adTrackUrlsHandler) {
        this.mTarget = adTrackUrlsHandler;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ad.AdTrackUrlsHandler
    public void adTrackUrls(List<String> list, JSONObject jSONObject) {
        AdTrackUrlsHandler adTrackUrlsHandler = this.mTarget;
        if (adTrackUrlsHandler != null) {
            adTrackUrlsHandler.adTrackUrls(list, jSONObject);
        }
    }
}
