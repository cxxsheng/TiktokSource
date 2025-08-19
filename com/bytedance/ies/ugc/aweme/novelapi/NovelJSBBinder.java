package com.bytedance.ies.ugc.aweme.novelapi;

import java.util.List;
import org.json.JSONObject;

/* loaded from: classes.dex */
public interface NovelJSBBinder {
    void handle(String str, JSONObject jSONObject, INovelReturn iNovelReturn);

    List<String> jsbMethodName();
}
