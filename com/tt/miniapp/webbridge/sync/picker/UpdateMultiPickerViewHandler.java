package com.tt.miniapp.webbridge.sync.picker;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.BdpHostBaseUIService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class UpdateMultiPickerViewHandler extends BasePickerEventHandler {
    @Override // com.tt.miniapp.webbridge.sync.picker.BasePickerEventHandler
    public boolean allowExistPicker() {
        return true;
    }

    @Override // com.tt.miniapp.webbridge.sync.picker.BasePickerEventHandler
    public String pickerAct() {
        try {
            JSONObject jSONObject = new JSONObject(this.mArgs);
            final int iOptInt = jSONObject.optInt("column");
            final int iOptInt2 = jSONObject.optInt("current");
            final ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("array");
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    arrayList.add(JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i));
                }
            }
            BdpThreadUtil.runOnUIThread(new Runnable() { // from class: com.tt.miniapp.webbridge.sync.picker.UpdateMultiPickerViewHandler.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    if (!((BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class)).updateMultiPickerView(iOptInt, arrayList, iOptInt2)) {
                        UpdateMultiPickerViewHandler updateMultiPickerViewHandler = UpdateMultiPickerViewHandler.this;
                        updateMultiPickerViewHandler.invokeHandler(updateMultiPickerViewHandler.makeFailMsg("multi picker is null", 1, "D"));
                    }
                }
            });
            return createOkMsg();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.pic.upd29", "pickerAct", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("UpdateMultiPickerViewHandler", e);
            return buildNativeException(e.toString());
        }
    }
}
