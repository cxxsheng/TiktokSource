package com.bytedance.android.livesdk.log;

import android.content.Context;
import android.view.View;
import org.json.JSONObject;

/* loaded from: classes23.dex */
public class MobLogger {
    public void send(String str, String str2) {
    }

    public void send(String str, String str2, long j, long j2) {
    }

    public void send(String str, String str2, long j, long j2, JSONObject jSONObject) {
    }

    public void send(String str, String str2, long j, String str3, JSONObject jSONObject) {
    }

    public static MobLogger with(Context context) {
        return new MobLogger();
    }

    public static MobLogger with(View view) {
        return with(view.getContext());
    }
}
