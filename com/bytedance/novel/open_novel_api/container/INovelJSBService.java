package com.bytedance.novel.open_novel_api.container;

import android.content.Context;
import android.webkit.WebView;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public interface INovelJSBService {
    void LIZ(Context context, WebView webView, Function1 function1, JSONObject jSONObject);

    void registerJsEvent(String str);
}
