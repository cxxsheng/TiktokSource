package com.tt.miniapp.webbridge.sync.picker;

import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.BdpHostBaseUIService;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpMultiPickerCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.WebViewManager;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ShowMultiPickerViewHandler extends BasePickerEventHandler {
    @Override // com.tt.miniapp.webbridge.sync.picker.BasePickerEventHandler
    public String pickerAct() {
        try {
            JSONObject jSONObject = new JSONObject(this.mArgs);
            JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "array");
            final ArrayList arrayList = new ArrayList();
            if (jSONArray != null) {
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONArray jSONArray2 = JSONArrayProtectorUtils.getJSONArray(jSONArray, i);
                    if (jSONArray2 != null) {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList.add(arrayList2);
                        int length2 = jSONArray2.length();
                        for (int i2 = 0; i2 < length2; i2++) {
                            arrayList2.add(JSONArrayProtectorUtils.getString(jSONArray2, i2));
                        }
                    }
                }
            }
            int size = arrayList.size();
            if (size == 0) {
                return makeFailMsg("empty array", 99, "D");
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("current");
            final int[] iArr = new int[arrayList.size()];
            if (jSONArrayOptJSONArray != null) {
                for (int i3 = 0; i3 < size; i3++) {
                    iArr[i3] = JSONArrayProtectorUtils.getInt(jSONArrayOptJSONArray, i3);
                }
            }
            BdpThreadUtil.runOnUIThread(new Runnable() { // from class: com.tt.miniapp.webbridge.sync.picker.ShowMultiPickerViewHandler.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    WebViewManager.IRender iRender = ShowMultiPickerViewHandler.this.mRender;
                    if (iRender == null) {
                        BdpLogger.e("tma_ShowMultiPickerViewHandler", "current render is null");
                        ShowMultiPickerViewHandler showMultiPickerViewHandler = ShowMultiPickerViewHandler.this;
                        showMultiPickerViewHandler.invokeHandler(showMultiPickerViewHandler.buildInternalError("current render is null"));
                        return;
                    }
                    Activity currentActivity = iRender.getAppContext().getCurrentActivity();
                    if (currentActivity == null) {
                        BdpLogger.e("tma_ShowMultiPickerViewHandler", "activity is null");
                        ShowMultiPickerViewHandler showMultiPickerViewHandler2 = ShowMultiPickerViewHandler.this;
                        showMultiPickerViewHandler2.invokeHandler(showMultiPickerViewHandler2.buildInternalError("activity is null"));
                        return;
                    }
                    ShowMultiPickerViewHandler.this.showMultiPickerViewFinal(currentActivity, arrayList, iArr);
                }
            });
            return createOkMsg();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.pic.sho46", "pickerAct", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.printStacktrace(e);
            return buildNativeException(e);
        }
    }

    public void showMultiPickerViewFinal(Activity activity, List<List<String>> list, int[] iArr) {
        ((BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class)).showMultiPickerView(activity, this.mArgs, list, iArr, createStyleConfig(), new BdpMultiPickerCallback() { // from class: com.tt.miniapp.webbridge.sync.picker.ShowMultiPickerViewHandler.2
            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpPickerBaseCallback
            public void onCancel() {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("tma_ShowMultiPickerViewHandler", "onWheeled onCancel");
                }
                ShowMultiPickerViewHandler.this.onPickerCancel();
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpPickerBaseCallback
            public void onDismiss() {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("tma_ShowMultiPickerViewHandler", "onWheeled onDismiss");
                }
                ShowMultiPickerViewHandler.this.onPickerCancel();
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpPickerBaseCallback
            public void onFailure(String str) {
                BdpLogger.e("tma_ShowMultiPickerViewHandler", "onWheeled onFailure", str);
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpMultiPickerCallback
            public void onConfirm(int[] iArr2) throws JSONException {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("tma_ShowMultiPickerViewHandler", "onWheeled onConfirm");
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    JSONArray jSONArray = new JSONArray();
                    for (int i : iArr2) {
                        jSONArray.put(i);
                    }
                    jSONObject.put("current", jSONArray);
                    ShowMultiPickerViewHandler.this.onPickerConfirm(jSONObject);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.pic.ShowMultiPickerViewHandler$2", "onConfirm", "org/json/JSONException", ProfileManager.VERSION);
                    BdpLogger.printStacktrace(e);
                }
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpMultiPickerCallback
            public void onWheeled(int i, int i2, Object obj) throws JSONException {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("tma_ShowMultiPickerViewHandler", "onWheeled column", Integer.valueOf(i), " index ", Integer.valueOf(i2), " item ", obj);
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("column", i);
                    jSONObject.put("current", i2);
                    jSONObject.put("pickerId", ShowMultiPickerViewHandler.this.pickerId);
                    ((WebViewManager) ShowMultiPickerViewHandler.this.getAppContext().getService(WebViewManager.class)).publish(ShowMultiPickerViewHandler.this.mRender.getWebViewId(), "onMultiPickerViewChange", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.pic.ShowMultiPickerViewHandler$2", "onWheeled", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.printStacktrace(e);
                }
            }
        });
    }
}
