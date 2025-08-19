package com.tt.miniapphost.ad.mannor;

import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.ss.android.mannor_data.model.AdData;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import com.tt.miniapphost.ad.ctrl.draw.AdInfoData;
import com.tt.miniapphost.ad.mannor.BdpMannorAdService;
import com.tt.miniapphost.ad.mannor.draw.MicroAppDrawAdView;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class BdpMannorAdServiceImpl implements BdpMannorAdService {
    @Override // com.tt.miniapphost.ad.mannor.BdpMannorAdService
    public void clearReturnListener(int i) {
    }

    @Override // com.tt.miniapphost.ad.mannor.BdpMannorAdService
    public void dealMannorMethod(String uuid, String method, String str, JSONObject params, String iLokiReturnUUID, IpcBaseCallback<Boolean> ipcListener) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iLokiReturnUUID, "iLokiReturnUUID");
        Intrinsics.checkNotNullParameter(ipcListener, "ipcListener");
    }

    @Override // com.tt.miniapphost.ad.mannor.BdpMannorAdService
    public void iLokiReturn(String uuid, boolean z, int i, String data) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // com.tt.miniapphost.ad.mannor.BdpMannorAdService
    public void mannorAdJump(Context context, String str, String uuid, String mannorType, String type, JSONObject params, String iLokiReturnUUID) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(mannorType, "mannorType");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iLokiReturnUUID, "iLokiReturnUUID");
    }

    @Override // com.tt.miniapphost.ad.mannor.BdpMannorAdService
    public void postMannorEvent(String uuid, String key, JSONObject value) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
    }

    @Override // com.tt.miniapphost.ad.mannor.BdpMannorAdService
    public MicroAppDrawAdView.MannorComponentInfo renderBizComponentAndMannor(BdpAppContext context, MicroAppDrawAdView microAppDrawAdView, AdInfoData adInfo, int i, ViewGroup rootView, NativeComponentService.NativeComponent component, ParamsProvider componentParamsProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(microAppDrawAdView, "microAppDrawAdView");
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(componentParamsProvider, "componentParamsProvider");
        return null;
    }

    @Override // com.tt.miniapphost.ad.mannor.BdpMannorAdService
    public void reportOtherEvent(String tag, String label, String logExtraStr, String refer, AdData adData, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(logExtraStr, "logExtraStr");
        Intrinsics.checkNotNullParameter(refer, "refer");
        Intrinsics.checkNotNullParameter(adData, "adData");
    }

    @Override // com.tt.miniapphost.ad.mannor.BdpMannorAdService
    public void storeAdDataFromIPC(String uuid, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
    }

    @Override // com.tt.miniapphost.ad.mannor.BdpMannorAdService
    public void initMannorAd(BdpAppContext context, BdpMannorAdService.MannorInitCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        callback.onFailed(-1, "host not support");
    }
}
