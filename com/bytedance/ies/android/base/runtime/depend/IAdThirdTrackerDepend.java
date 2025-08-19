package com.bytedance.ies.android.base.runtime.depend;

import java.util.List;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import org.json.JSONObject;

@Deprecated(message = "已废弃", replaceWith = @ReplaceWith(expression = "com.bytedance.android.ad.sdk.api.IAdTrackerDepend", imports = {}))
/* loaded from: classes5.dex */
public interface IAdThirdTrackerDepend {
    void track(String str, List<String> list, Long l, String str2, JSONObject jSONObject);
}
