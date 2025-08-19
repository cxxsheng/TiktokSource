package com.ss.ttvideoengine.net;

import X.InterfaceC457330Hpo;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class TTVNetClient {

    public interface CompletionListener {
        void onCompletion(JSONObject jSONObject, Error error);
    }

    public void cancel() {
        TTVideoEngineLog.e("TTVNetClient", "TTVNetClient is a abstract class, imp is null");
    }

    public void startTask(String str, CompletionListener completionListener) {
        TTVideoEngineLog.e("TTVNetClient", "TTVNetClient is a abstract class, imp is null");
    }

    public void startTask(String str, Map<String, String> map, CompletionListener completionListener) {
        TTVideoEngineLog.e("TTVNetClient", "TTVNetClient is a abstract class, imp is null");
    }

    public void startTask(String str, Map<String, String> map, JSONObject jSONObject, int i, InterfaceC457330Hpo interfaceC457330Hpo) {
        TTVideoEngineLog.e("TTVNetClient", "TTVNetClient is a abstract class, imp is null");
    }

    public void startTask(String str, Map<String, String> map, JSONObject jSONObject, int i, CompletionListener completionListener) {
        TTVideoEngineLog.e("TTVNetClient", "TTVNetClient is a abstract class, imp is null");
    }
}
