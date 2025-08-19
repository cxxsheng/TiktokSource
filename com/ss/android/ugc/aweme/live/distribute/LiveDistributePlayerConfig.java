package com.ss.android.ugc.aweme.live.distribute;

import android.widget.FrameLayout;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveDistributePlayerConfig {
    public final FrameLayout container;
    public final String coverUrl;
    public final LiveDistributePlayerTagConfig liveTagConfig;
    public final HashMap<String, String> logParams;
    public final LiveDistributePlayerMsgConfig msgManager;
    public final LiveDistributePlayerMuteConfig muteIconConfig;
    public final LiveDistributePlayerPaidConfig paidBusiness;
    public final Room room;
    public final String scene;

    public final LiveDistributePlayerConfig copy(String scene, FrameLayout container, Room room, String str, LiveDistributePlayerPaidConfig paidBusiness, LiveDistributePlayerMsgConfig msgManager, LiveDistributePlayerMuteConfig muteIconConfig, LiveDistributePlayerTagConfig liveTagConfig, HashMap<String, String> logParams) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(paidBusiness, "paidBusiness");
        Intrinsics.checkNotNullParameter(msgManager, "msgManager");
        Intrinsics.checkNotNullParameter(muteIconConfig, "muteIconConfig");
        Intrinsics.checkNotNullParameter(liveTagConfig, "liveTagConfig");
        Intrinsics.checkNotNullParameter(logParams, "logParams");
        return new LiveDistributePlayerConfig(scene, container, room, str, paidBusiness, msgManager, muteIconConfig, liveTagConfig, logParams);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LiveDistributePlayerConfig)) {
            return false;
        }
        LiveDistributePlayerConfig liveDistributePlayerConfig = (LiveDistributePlayerConfig) obj;
        return Intrinsics.areEqual(this.scene, liveDistributePlayerConfig.scene) && Intrinsics.areEqual(this.container, liveDistributePlayerConfig.container) && Intrinsics.areEqual(this.room, liveDistributePlayerConfig.room) && Intrinsics.areEqual(this.coverUrl, liveDistributePlayerConfig.coverUrl) && Intrinsics.areEqual(this.paidBusiness, liveDistributePlayerConfig.paidBusiness) && Intrinsics.areEqual(this.msgManager, liveDistributePlayerConfig.msgManager) && Intrinsics.areEqual(this.muteIconConfig, liveDistributePlayerConfig.muteIconConfig) && Intrinsics.areEqual(this.liveTagConfig, liveDistributePlayerConfig.liveTagConfig) && Intrinsics.areEqual(this.logParams, liveDistributePlayerConfig.logParams);
    }

    public int hashCode() {
        int iHashCode = ((((this.scene.hashCode() * 31) + this.container.hashCode()) * 31) + this.room.hashCode()) * 31;
        String str = this.coverUrl;
        return ((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.paidBusiness.hashCode()) * 31) + this.msgManager.hashCode()) * 31) + this.muteIconConfig.hashCode()) * 31) + this.liveTagConfig.hashCode()) * 31) + this.logParams.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveDistributePlayerConfig(scene=");
        sb.append(this.scene);
        sb.append(", container=");
        sb.append(this.container);
        sb.append(", room=");
        sb.append(this.room);
        sb.append(", coverUrl=");
        sb.append(this.coverUrl);
        sb.append(", paidBusiness=");
        sb.append(this.paidBusiness);
        sb.append(", msgManager=");
        sb.append(this.msgManager);
        sb.append(", muteIconConfig=");
        sb.append(this.muteIconConfig);
        sb.append(", liveTagConfig=");
        sb.append(this.liveTagConfig);
        sb.append(", logParams=");
        sb.append(this.logParams);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final FrameLayout getContainer() {
        return this.container;
    }

    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public final LiveDistributePlayerTagConfig getLiveTagConfig() {
        return this.liveTagConfig;
    }

    public final HashMap<String, String> getLogParams() {
        return this.logParams;
    }

    public final LiveDistributePlayerMsgConfig getMsgManager() {
        return this.msgManager;
    }

    public final LiveDistributePlayerMuteConfig getMuteIconConfig() {
        return this.muteIconConfig;
    }

    public final LiveDistributePlayerPaidConfig getPaidBusiness() {
        return this.paidBusiness;
    }

    public final Room getRoom() {
        return this.room;
    }

    public final String getScene() {
        return this.scene;
    }

    public LiveDistributePlayerConfig(String scene, FrameLayout container, Room room, String str, LiveDistributePlayerPaidConfig paidBusiness, LiveDistributePlayerMsgConfig msgManager, LiveDistributePlayerMuteConfig muteIconConfig, LiveDistributePlayerTagConfig liveTagConfig, HashMap<String, String> logParams) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(paidBusiness, "paidBusiness");
        Intrinsics.checkNotNullParameter(msgManager, "msgManager");
        Intrinsics.checkNotNullParameter(muteIconConfig, "muteIconConfig");
        Intrinsics.checkNotNullParameter(liveTagConfig, "liveTagConfig");
        Intrinsics.checkNotNullParameter(logParams, "logParams");
        this.scene = scene;
        this.container = container;
        this.room = room;
        this.coverUrl = str;
        this.paidBusiness = paidBusiness;
        this.msgManager = msgManager;
        this.muteIconConfig = muteIconConfig;
        this.liveTagConfig = liveTagConfig;
        this.logParams = logParams;
    }
}
