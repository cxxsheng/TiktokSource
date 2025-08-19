package com.bytedance.caijing.sdk.infra.base.api.pitaya;

import android.content.Context;
import android.graphics.Bitmap;
import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;
import java.util.Map;
import kotlin.Pair;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public interface PitayaService extends ICJService {
    byte[] compress(Object obj);

    Pair<Boolean, String> decideWndTypeViaJs(String str, long j, RetainDecisionModuleExecFunction retainDecisionModuleExecFunction);

    void evaluateJavaScript(String str);

    void init(Context context, JSONObject jSONObject, String str, PitayaCallBack pitayaCallBack);

    void onSubmitEvent(String str, Map<String, ? extends Object> map);

    void registerApplogRunEventCallback(Context context, String str, String str2, TaskResultCallback taskResultCallback);

    Pair<Boolean, JSONObject> runTask(String str, String str2, JSONObject jSONObject, long j);

    void runTask(String str, int i, String str2, Bitmap bitmap, TaskResultCallback taskResultCallback);

    void runTask(String str, String str2, JSONObject jSONObject, TaskResultCallback taskResultCallback);

    void starRunVmJSWorker(Context context, ClientDecisionCallback clientDecisionCallback);
}
