package com.tt.miniapp.webbridge.sync.picker;

import android.app.Activity;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.BdpHostBaseUIService;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpNormalPickerCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.WebViewManager;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ShowPickerViewHandler extends BasePickerEventHandler {
    @Override // com.tt.miniapp.webbridge.sync.picker.BasePickerEventHandler
    public String pickerAct() {
        try {
            JSONObject jSONObject = new JSONObject(this.mArgs);
            final int iOptInt = jSONObject.optInt("current");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("array");
            final ArrayList arrayList = new ArrayList();
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    arrayList.add(JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i));
                }
            }
            if (arrayList.size() > 0) {
                BdpThreadUtil.runOnUIThread(new Runnable() { // from class: com.tt.miniapp.webbridge.sync.picker.ShowPickerViewHandler.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        WebViewManager.IRender iRender = ShowPickerViewHandler.this.mRender;
                        if (iRender == null) {
                            BdpLogger.e("tma_ShowPickerViewHandler", "current render is null");
                            ShowPickerViewHandler showPickerViewHandler = ShowPickerViewHandler.this;
                            showPickerViewHandler.invokeHandler(showPickerViewHandler.buildInternalError("current render is null"));
                            return;
                        }
                        Activity currentActivity = iRender.getAppContext().getCurrentActivity();
                        if (currentActivity == null) {
                            BdpLogger.e("tma_ShowPickerViewHandler", "activity is null");
                            ShowPickerViewHandler showPickerViewHandler2 = ShowPickerViewHandler.this;
                            showPickerViewHandler2.invokeHandler(showPickerViewHandler2.buildInternalError("activity is null"));
                        } else if (currentActivity.isFinishing()) {
                            BdpLogger.e("tma_ShowPickerViewHandler", "activity is finishing");
                            ShowPickerViewHandler showPickerViewHandler3 = ShowPickerViewHandler.this;
                            showPickerViewHandler3.invokeHandler(showPickerViewHandler3.buildInternalError("activity is finishing"));
                        } else {
                            BdpHostBaseUIService bdpHostBaseUIService = (BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class);
                            ShowPickerViewHandler showPickerViewHandler4 = ShowPickerViewHandler.this;
                            bdpHostBaseUIService.showPickerView(currentActivity, showPickerViewHandler4.mArgs, iOptInt, arrayList, showPickerViewHandler4.createStyleConfig(), new BdpNormalPickerCallback<String>() { // from class: com.tt.miniapp.webbridge.sync.picker.ShowPickerViewHandler.1.1
                                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpPickerBaseCallback
                                public void onCancel() {
                                    BdpLogger.i("tma_ShowPickerViewHandler", "ShowPickerViewHandler2 onCancel");
                                    ShowPickerViewHandler.this.onPickerCancel();
                                }

                                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpPickerBaseCallback
                                public void onDismiss() {
                                    BdpLogger.i("tma_ShowPickerViewHandler", "ShowPickerViewHandler2 onDismiss");
                                    ShowPickerViewHandler.this.onPickerCancel();
                                }

                                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpPickerBaseCallback
                                public void onFailure(String str) {
                                    BdpLogger.e("tma_ShowPickerViewHandler", "ShowPickerViewHandler2 onFailure");
                                }

                                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpNormalPickerCallback
                                public void onItemPicked(int i2, String str) throws JSONException {
                                    BdpLogger.i("tma_ShowPickerViewHandler", "ShowPickerViewHandler2 onItemPicked index ", Integer.valueOf(i2), " item ", str);
                                    JSONObject jSONObject2 = new JSONObject();
                                    try {
                                        jSONObject2.put("index", i2);
                                    } catch (JSONException e) {
                                        CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.pic.ShowPickerViewHandler$1$1", "onItemPicked", "org/json/JSONException", ProfileManager.VERSION);
                                        BdpLogger.e("tma_ShowPickerViewHandler", e);
                                    }
                                    ShowPickerViewHandler.this.onPickerConfirm(jSONObject2);
                                }
                            });
                        }
                    }
                });
                return createOkMsg();
            }
            return makeFailMsg("empty array", 99, "D");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.pic.sho47", "pickerAct", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.printStacktrace(e);
            return buildNativeException(e);
        }
    }
}
