package com.tt.miniapp.report.pagetimeline;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class CollectData {
    public final JSONObject commonObj;
    public final JSONArray jsonArr;
    public boolean needFlushData;

    public CollectData(JSONArray jsonArr) {
        Intrinsics.checkNotNullParameter(jsonArr, "jsonArr");
        this.jsonArr = jsonArr;
        this.commonObj = new JSONObject();
    }
}
