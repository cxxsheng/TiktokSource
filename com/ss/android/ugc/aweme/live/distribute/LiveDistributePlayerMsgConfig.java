package com.ss.android.ugc.aweme.live.distribute;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveDistributePlayerMsgConfig {
    public final boolean enable;
    public final String msgScene;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.enable), this.msgScene};
    }

    public final LiveDistributePlayerMsgConfig copy(boolean z, String msgScene) {
        Intrinsics.checkNotNullParameter(msgScene, "msgScene");
        return new LiveDistributePlayerMsgConfig(z, msgScene);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LiveDistributePlayerMsgConfig) {
            return CheckNpe.checkEqual(((LiveDistributePlayerMsgConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("LiveDistributePlayerMsgConfig:%s,%s", getObjects());
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final String getMsgScene() {
        return this.msgScene;
    }

    public LiveDistributePlayerMsgConfig(boolean z, String msgScene) {
        Intrinsics.checkNotNullParameter(msgScene, "msgScene");
        this.enable = z;
        this.msgScene = msgScene;
    }
}
