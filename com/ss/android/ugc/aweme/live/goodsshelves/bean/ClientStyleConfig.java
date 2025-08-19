package com.ss.android.ugc.aweme.live.goodsshelves.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class ClientStyleConfig implements Serializable {

    @SerializedName("background_config")
    public final BackgroundConfig backgroundConfig;

    @SerializedName("first_screen_card_num")
    public final int firstScreenCardNum;

    public final ClientStyleConfig copy(int i, BackgroundConfig backgroundConfig) {
        return new ClientStyleConfig(i, backgroundConfig);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClientStyleConfig)) {
            return false;
        }
        ClientStyleConfig clientStyleConfig = (ClientStyleConfig) obj;
        return this.firstScreenCardNum == clientStyleConfig.firstScreenCardNum && Intrinsics.areEqual(this.backgroundConfig, clientStyleConfig.backgroundConfig);
    }

    public int hashCode() {
        int i = this.firstScreenCardNum * 31;
        BackgroundConfig backgroundConfig = this.backgroundConfig;
        return i + (backgroundConfig == null ? 0 : backgroundConfig.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ClientStyleConfig(firstScreenCardNum=");
        sb.append(this.firstScreenCardNum);
        sb.append(", backgroundConfig=");
        sb.append(this.backgroundConfig);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final BackgroundConfig getBackgroundConfig() {
        return this.backgroundConfig;
    }

    public final int getFirstScreenCardNum() {
        return this.firstScreenCardNum;
    }

    public ClientStyleConfig() {
        this(5, null);
    }

    public ClientStyleConfig(int i, BackgroundConfig backgroundConfig) {
        this.firstScreenCardNum = i;
        this.backgroundConfig = backgroundConfig;
    }
}
