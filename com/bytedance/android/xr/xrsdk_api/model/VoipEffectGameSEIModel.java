package com.bytedance.android.xr.xrsdk_api.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class VoipEffectGameSEIModel {

    @SerializedName("game_Info")
    public final XrGameInfo gameInfo;

    private Object[] getObjects() {
        return new Object[]{this.gameInfo};
    }

    public final VoipEffectGameSEIModel copy(XrGameInfo gameInfo) {
        Intrinsics.checkNotNullParameter(gameInfo, "gameInfo");
        return new VoipEffectGameSEIModel(gameInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof VoipEffectGameSEIModel) {
            return CheckNpe.checkEqual(((VoipEffectGameSEIModel) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("VoipEffectGameSEIModel:%s", getObjects());
    }

    public final XrGameInfo getGameInfo() {
        return this.gameInfo;
    }

    public VoipEffectGameSEIModel(XrGameInfo gameInfo) {
        Intrinsics.checkNotNullParameter(gameInfo, "gameInfo");
        this.gameInfo = gameInfo;
    }
}
