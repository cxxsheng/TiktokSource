package com.bytedance.android.ug.expore.widget.minigame;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class GamePromotion implements Serializable {

    @SerializedName("aid")
    public final int aid;

    @SerializedName(Constants.APP_ID)
    public final String appId;

    public final Object[] LIZ() {
        return new Object[]{this.appId, Integer.valueOf(this.aid)};
    }

    public final GamePromotion copy(String appId, int i) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        return new GamePromotion(appId, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GamePromotion) {
            return CheckNpe.checkEqual(((GamePromotion) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("GamePromotion:%s,%s", LIZ());
    }

    public final int getAid() {
        return this.aid;
    }

    public final String getAppId() {
        return this.appId;
    }

    public GamePromotion() {
        this("", 0);
    }

    public GamePromotion(String appId, int i) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        this.appId = appId;
        this.aid = i;
    }
}
