package com.ss.android.ugc.aweme.minigame_api.merge.services.mgl;

import org.json.JSONObject;

/* loaded from: classes50.dex */
public interface ISocialGameMessageChannel {

    public interface ISocialGameMessageCallback {
        void onError(int i, JSONObject jSONObject, Throwable th);

        void onSuccess(int i, JSONObject jSONObject);
    }

    public interface ISocialGameMessageHandler {
        void onGameMessage(int i, JSONObject jSONObject, ISocialGameMessageCallback iSocialGameMessageCallback);

        void onGameSetMessageHandler(boolean z);
    }

    void addGameMessageHandler(ISocialGameMessageHandler iSocialGameMessageHandler);

    void postMessage(int i, JSONObject jSONObject, ISocialGameMessageCallback iSocialGameMessageCallback);

    void removeGameMessageHandler(ISocialGameMessageHandler iSocialGameMessageHandler);

    void setHeliumGameMessageHandler(ISocialGameMessageHandler iSocialGameMessageHandler);
}
