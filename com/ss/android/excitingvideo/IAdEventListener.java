package com.ss.android.excitingvideo;

import android.content.Context;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public interface IAdEventListener {
    void onAdEvent(Context context, String str, String str2, long j, long j2, String str3, JSONObject jSONObject, int i);

    void onAdEventV3(Context context, String str, JSONObject jSONObject);
}
