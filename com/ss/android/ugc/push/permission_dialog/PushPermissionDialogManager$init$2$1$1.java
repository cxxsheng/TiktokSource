package com.ss.android.ugc.push.permission_dialog;

import android.app.Activity;
import android.view.Display;
import android.view.WindowManager;
import com.bytedance.pitaya.api.PTYMessageHandler;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class PushPermissionDialogManager$init$2$1$1 implements PTYMessageHandler {
    @Override // com.bytedance.pitaya.api.PTYMessageHandler
    public JSONObject onMessage(JSONObject message) throws JSONException {
        Display defaultDisplay;
        int rotation;
        Intrinsics.checkNotNullParameter(message, "message");
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        boolean z = false;
        if (validTopActivity == null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("result", false);
            return jSONObject;
        }
        JSONObject jSONObject2 = new JSONObject();
        ExecutorService executorService = PushPermissionDialogManager.LIZ;
        WindowManager windowManager = validTopActivity.getWindowManager();
        if (windowManager != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null && ((rotation = defaultDisplay.getRotation()) == 1 || rotation == 3)) {
            z = true;
        }
        jSONObject2.put("result", z);
        return jSONObject2;
    }
}
