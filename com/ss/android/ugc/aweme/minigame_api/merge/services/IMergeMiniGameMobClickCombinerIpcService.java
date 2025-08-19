package com.ss.android.ugc.aweme.minigame_api.merge.services;

import android.content.Context;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public interface IMergeMiniGameMobClickCombinerIpcService {
    void enable(boolean z);

    boolean isEnabled();

    void onEvent(Context context, String str, String str2, String str3, long j, long j2, JSONObject jSONObject);

    void onEventV3(String str, JSONObject jSONObject);
}
