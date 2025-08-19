package com.ss.android.excitingvideo;

import android.app.Activity;
import com.ss.android.excitingvideo.model.LiveAd;
import kotlin.Deprecated;
import org.json.JSONObject;

@Deprecated(message = "请使用ServiceManager注册ILiveService")
/* loaded from: classes40.dex */
public interface IOpenLiveListener {
    boolean isLivePluginEnable();

    void openLive(Activity activity, LiveAd liveAd, JSONObject jSONObject);
}
