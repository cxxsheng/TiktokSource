package com.tt.miniapp.report.timeline;

import com.bytedance.bdp.bdpbase.util.JsonUtils;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class LoadTimeLine {
    public static TLPoint buildLoadCoreJsPoint(String str, final String str2) {
        TLPoint tLPoint = new TLPoint(str);
        tLPoint.extra = new Callable<JSONObject>() { // from class: com.tt.miniapp.report.timeline.LoadTimeLine.1
            @Override // java.util.concurrent.Callable
            public JSONObject call() {
                JSONObject jSONObject = new JSONObject();
                JsonUtils.safePutObj(jSONObject, "file_path", str2);
                return jSONObject;
            }
        };
        return tLPoint;
    }

    public static TLPoint buildWxEvalJsPoint(String str, final String str2, final int i) {
        TLPoint tLPoint = new TLPoint(str);
        tLPoint.extra = new Callable<JSONObject>() { // from class: com.tt.miniapp.report.timeline.LoadTimeLine.2
            @Override // java.util.concurrent.Callable
            public JSONObject call() {
                JSONObject jSONObject = new JSONObject();
                JsonUtils.safePutObj(jSONObject, "file_path", str2);
                JsonUtils.safePutObj(jSONObject, "webviewId", Integer.valueOf(i));
                JsonUtils.safePutObj(jSONObject, "render_type", "webview");
                return jSONObject;
            }
        };
        return tLPoint;
    }
}
