package com.tt.miniapp.webbridge.sync;

import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpRegionPickerCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.AddressInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.WebViewManager;
import com.tt.miniapp.component.nativeview.picker.wheel.RegionOptions;
import com.tt.miniapp.webbridge.sync.picker.BasePickerEventHandler;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ShowRegionPickerViewHandler extends BasePickerEventHandler {
    @Override // com.tt.miniapp.webbridge.sync.picker.BasePickerEventHandler
    public String pickerAct() {
        try {
            JSONObject jSONObject = new JSONObject(this.mArgs);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("current");
            final String[] strArr = null;
            final RegionOptions regionOptions = new RegionOptions(jSONObject.optString("level", "region"), jSONObject.optString("customItem", null));
            if (jSONArrayOptJSONArray != null) {
                strArr = new String[jSONArrayOptJSONArray.length()];
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    strArr[i] = JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i);
                }
            }
            BdpThreadUtil.runOnUIThread(new Runnable() { // from class: com.tt.miniapp.webbridge.sync.ShowRegionPickerViewHandler.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    WebViewManager.IRender iRender = ShowRegionPickerViewHandler.this.mRender;
                    if (iRender == null) {
                        BdpLogger.e("tma_ShowRegionPickerViewHandler", "current render is null");
                        ShowRegionPickerViewHandler showRegionPickerViewHandler = ShowRegionPickerViewHandler.this;
                        showRegionPickerViewHandler.invokeHandler(showRegionPickerViewHandler.buildInternalError("current render is null"));
                        return;
                    }
                    Activity currentActivity = iRender.getAppContext().getCurrentActivity();
                    if (currentActivity == null) {
                        BdpLogger.e("tma_ShowRegionPickerViewHandler", "activity is null");
                        ShowRegionPickerViewHandler showRegionPickerViewHandler2 = ShowRegionPickerViewHandler.this;
                        showRegionPickerViewHandler2.invokeHandler(showRegionPickerViewHandler2.buildInternalError("activity is null"));
                        return;
                    }
                    ShowRegionPickerViewHandler.this.showRegionPickerViewFinal(currentActivity, strArr, regionOptions);
                }
            });
            return createOkMsg();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.sho84", "pickerAct", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.printStacktrace(e);
            return buildNativeException(e);
        }
    }

    public void showRegionPickerViewFinal(Activity activity, String[] strArr, RegionOptions regionOptions) {
        ((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).showRegionPickerView(activity, regionOptions, strArr, createStyleConfig(), new BdpRegionPickerCallback() { // from class: com.tt.miniapp.webbridge.sync.ShowRegionPickerViewHandler.2
            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpPickerBaseCallback
            public void onCancel() {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("tma_ShowRegionPickerViewHandler", "onWheeled onCancel");
                }
                ShowRegionPickerViewHandler.this.onPickerCancel();
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpPickerBaseCallback
            public void onDismiss() {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("tma_ShowRegionPickerViewHandler", "onWheeled onDismiss");
                }
                ShowRegionPickerViewHandler.this.onPickerCancel();
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpPickerBaseCallback
            public void onFailure(String str) {
                BdpLogger.e("tma_ShowRegionPickerViewHandler", "onWheeled onFailure", str);
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpRegionPickerCallback
            public void onConfirm(String[] strArr2, String[] strArr3) throws JSONException {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("tma_ShowRegionPickerViewHandler", "onWheeled onConfirm");
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    JSONArray jSONArray = new JSONArray();
                    for (String str : strArr2) {
                        jSONArray.put(str);
                    }
                    JSONArray jSONArray2 = new JSONArray();
                    for (String str2 : strArr3) {
                        jSONArray2.put(str2);
                    }
                    jSONObject.put("value", jSONArray);
                    jSONObject.put("code", jSONArray2);
                    ShowRegionPickerViewHandler.this.onPickerConfirm(jSONObject);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.ShowRegionPickerViewHandler$2", "onConfirm", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.printStacktrace(e);
                }
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpRegionPickerCallback
            public void onWheeled(int i, int i2, Object obj) throws JSONException {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("tma_ShowRegionPickerViewHandler", "onWheeled column", Integer.valueOf(i), " index ", Integer.valueOf(i2), " item ", obj);
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    if (obj instanceof AddressInfo) {
                        jSONObject.put("code", ((AddressInfo) obj).code);
                    } else {
                        BdpLogger.e("tma_ShowRegionPickerViewHandler", "item is not AddressInfo");
                    }
                    jSONObject.put("pickerId", ShowRegionPickerViewHandler.this.pickerId);
                    jSONObject.put("column", i);
                    jSONObject.put("current", i2);
                    ((WebViewManager) ShowRegionPickerViewHandler.this.getAppContext().getService(WebViewManager.class)).publish(ShowRegionPickerViewHandler.this.mRender.getWebViewId(), "onRegionPickerViewChange", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.ShowRegionPickerViewHandler$2", "onWheeled", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.printStacktrace(e);
                }
            }
        });
    }
}
