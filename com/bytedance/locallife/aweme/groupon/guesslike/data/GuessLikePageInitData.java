package com.bytedance.locallife.aweme.groupon.guesslike.data;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class GuessLikePageInitData {
    public Map<String, ? extends Object> containerBizDataParams;
    public String containerSessionId;
    public String enterFrom;
    public Map<String, ? extends Object> extraRequestParams;
    public String scene;
    public String sessionId;
    public Map<String, ? extends Object> trackParams;

    public final GuessLikePageInitData copy(String scene, String enterFrom, String sessionId, Map<String, ? extends Object> map, Map<String, ? extends Object> map2, String str, Map<String, ? extends Object> map3) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        return new GuessLikePageInitData(scene, enterFrom, sessionId, map, map2, str, map3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GuessLikePageInitData)) {
            return false;
        }
        GuessLikePageInitData guessLikePageInitData = (GuessLikePageInitData) obj;
        return Intrinsics.areEqual(this.scene, guessLikePageInitData.scene) && Intrinsics.areEqual(this.enterFrom, guessLikePageInitData.enterFrom) && Intrinsics.areEqual(this.sessionId, guessLikePageInitData.sessionId) && Intrinsics.areEqual(this.extraRequestParams, guessLikePageInitData.extraRequestParams) && Intrinsics.areEqual(this.trackParams, guessLikePageInitData.trackParams) && Intrinsics.areEqual(this.containerSessionId, guessLikePageInitData.containerSessionId) && Intrinsics.areEqual(this.containerBizDataParams, guessLikePageInitData.containerBizDataParams);
    }

    public int hashCode() {
        int iHashCode = ((((this.scene.hashCode() * 31) + this.enterFrom.hashCode()) * 31) + this.sessionId.hashCode()) * 31;
        Map<String, ? extends Object> map = this.extraRequestParams;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, ? extends Object> map2 = this.trackParams;
        int iHashCode3 = (iHashCode2 + (map2 == null ? 0 : map2.hashCode())) * 31;
        String str = this.containerSessionId;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        Map<String, ? extends Object> map3 = this.containerBizDataParams;
        return iHashCode4 + (map3 != null ? map3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuessLikePageInitData(scene=");
        sb.append(this.scene);
        sb.append(", enterFrom=");
        sb.append(this.enterFrom);
        sb.append(", sessionId=");
        sb.append(this.sessionId);
        sb.append(", extraRequestParams=");
        sb.append(this.extraRequestParams);
        sb.append(", trackParams=");
        sb.append(this.trackParams);
        sb.append(", containerSessionId=");
        sb.append(this.containerSessionId);
        sb.append(", containerBizDataParams=");
        sb.append(this.containerBizDataParams);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, Object> getContainerBizDataParams() {
        return this.containerBizDataParams;
    }

    public final String getContainerSessionId() {
        return this.containerSessionId;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final Map<String, Object> getExtraRequestParams() {
        return this.extraRequestParams;
    }

    public final String getScene() {
        return this.scene;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final Map<String, Object> getTrackParams() {
        return this.trackParams;
    }

    public GuessLikePageInitData() {
        this("", "", "", null, null, "", null);
    }

    public final void setContainerBizDataParams(Map<String, ? extends Object> map) {
        this.containerBizDataParams = map;
    }

    public final void setContainerSessionId(String str) {
        this.containerSessionId = str;
    }

    public final void setExtraRequestParams(Map<String, ? extends Object> map) {
        this.extraRequestParams = map;
    }

    public final void setTrackParams(Map<String, ? extends Object> map) {
        this.trackParams = map;
    }

    public final void setEnterFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterFrom = str;
    }

    public final void setScene(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.scene = str;
    }

    public final void setSessionId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sessionId = str;
    }

    public GuessLikePageInitData(String scene, String enterFrom, String sessionId, Map<String, ? extends Object> map, Map<String, ? extends Object> map2, String str, Map<String, ? extends Object> map3) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.scene = scene;
        this.enterFrom = enterFrom;
        this.sessionId = sessionId;
        this.extraRequestParams = map;
        this.trackParams = map2;
        this.containerSessionId = str;
        this.containerBizDataParams = map3;
    }
}
