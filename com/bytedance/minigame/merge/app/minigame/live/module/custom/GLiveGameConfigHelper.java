package com.bytedance.minigame.merge.app.minigame.live.module.custom;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class GLiveGameConfigHelper {
    public static final Companion Companion = new Companion();
    public double floatComponentPosY;
    public volatile boolean mParsed;
    public boolean enableEnterGuideModal = true;
    public boolean enableExitRecommendGame = true;
    public JSONArray customRecommendGames = new JSONArray();
    public int floatComponentHeight = 2;

    public static final class Companion {
    }

    public final JSONArray getCustomRecommendGames() {
        return this.customRecommendGames;
    }

    public final boolean getEnableEnterGuideModal() {
        return this.enableEnterGuideModal;
    }

    public final boolean getEnableExitRecommendGame() {
        return this.enableExitRecommendGame;
    }

    public final int getFloatComponentHeight() {
        return this.floatComponentHeight;
    }

    public final double getFloatComponentPosY() {
        return this.floatComponentPosY;
    }

    public final void setEnableEnterGuideModal(boolean z) {
        this.enableEnterGuideModal = z;
    }

    public final void setEnableExitRecommendGame(boolean z) {
        this.enableExitRecommendGame = z;
    }

    public final void setFloatComponentHeight(int i) {
        this.floatComponentHeight = i;
    }

    public final void setFloatComponentPosY(double d) {
        this.floatComponentPosY = d;
    }

    public final void setCustomRecommendGames(JSONArray jSONArray) {
        Intrinsics.checkNotNullParameter(jSONArray, "<set-?>");
        this.customRecommendGames = jSONArray;
    }

    public final void parseConfig(JSONObject jSONObject) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("config=");
        sb.append(jSONObject);
        BdpLogger.i("GLive.client.m.custom.cfg", StringBuilderCache.release(sb));
        if (!this.mParsed && jSONObject != null) {
            this.enableEnterGuideModal = jSONObject.optBoolean("enableEnterGuideModal", this.enableEnterGuideModal);
            this.enableExitRecommendGame = jSONObject.optBoolean("enableExitRecommendGame", this.enableExitRecommendGame);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("customRecommendGames");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                this.customRecommendGames = jSONArrayOptJSONArray;
            } else {
                this.customRecommendGames = new JSONArray();
            }
            this.floatComponentPosY = jSONObject.optDouble("floatComponentPosY");
            this.mParsed = true;
        }
    }
}
