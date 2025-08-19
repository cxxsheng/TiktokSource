package com.tt.miniapphost.ad.mannor;

import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.ss.android.mannor_data.model.AdData;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import com.tt.miniapphost.ad.ctrl.draw.AdInfoData;
import com.tt.miniapphost.ad.mannor.draw.MicroAppDrawAdView;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public interface BdpMannorAdService extends IBdpService {

    public interface MannorInitCallback {
        void onFailed(int i, String str);

        void onSuccess();
    }

    void clearReturnListener(int i);

    void dealMannorMethod(String str, String str2, String str3, JSONObject jSONObject, String str4, IpcBaseCallback<Boolean> ipcBaseCallback);

    void iLokiReturn(String str, boolean z, int i, String str2);

    void initMannorAd(BdpAppContext bdpAppContext, MannorInitCallback mannorInitCallback);

    void mannorAdJump(Context context, String str, String str2, String str3, String str4, JSONObject jSONObject, String str5);

    void postMannorEvent(String str, String str2, JSONObject jSONObject);

    MicroAppDrawAdView.MannorComponentInfo renderBizComponentAndMannor(BdpAppContext bdpAppContext, MicroAppDrawAdView microAppDrawAdView, AdInfoData adInfoData, int i, ViewGroup viewGroup, NativeComponentService.NativeComponent nativeComponent, ParamsProvider paramsProvider);

    void reportOtherEvent(String str, String str2, String str3, String str4, AdData adData, JSONObject jSONObject);

    void storeAdDataFromIPC(String str, String str2, String str3, String str4);
}
