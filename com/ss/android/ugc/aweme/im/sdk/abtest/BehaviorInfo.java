package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class BehaviorInfo implements Serializable {

    @SerializedName("activity_name")
    public final String activityName;

    @SerializedName("command_behavior_id")
    public final String commandBehaviorId;

    @SerializedName("qq_share_behavior_id")
    public final String qqBehaviorId;

    @SerializedName("qr_behavior_id")
    public final String qrBehaviorId;

    @SerializedName(Scene.SCENE_SERVICE)
    public final String scene;

    @SerializedName("wechat_share_behavior_id")
    public final String wechatBehaviorId;

    public final BehaviorInfo copy(String str, String str2, String str3, String str4, String str5, String str6) {
        return new BehaviorInfo(str, str2, str3, str4, str5, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BehaviorInfo)) {
            return false;
        }
        BehaviorInfo behaviorInfo = (BehaviorInfo) obj;
        return Intrinsics.areEqual(this.activityName, behaviorInfo.activityName) && Intrinsics.areEqual(this.wechatBehaviorId, behaviorInfo.wechatBehaviorId) && Intrinsics.areEqual(this.qqBehaviorId, behaviorInfo.qqBehaviorId) && Intrinsics.areEqual(this.commandBehaviorId, behaviorInfo.commandBehaviorId) && Intrinsics.areEqual(this.qrBehaviorId, behaviorInfo.qrBehaviorId) && Intrinsics.areEqual(this.scene, behaviorInfo.scene);
    }

    public int hashCode() {
        String str = this.activityName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.wechatBehaviorId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.qqBehaviorId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.commandBehaviorId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.qrBehaviorId;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.scene;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BehaviorInfo(activityName=");
        sb.append(this.activityName);
        sb.append(", wechatBehaviorId=");
        sb.append(this.wechatBehaviorId);
        sb.append(", qqBehaviorId=");
        sb.append(this.qqBehaviorId);
        sb.append(", commandBehaviorId=");
        sb.append(this.commandBehaviorId);
        sb.append(", qrBehaviorId=");
        sb.append(this.qrBehaviorId);
        sb.append(", scene=");
        sb.append(this.scene);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getActivityName() {
        return this.activityName;
    }

    public final String getCommandBehaviorId() {
        return this.commandBehaviorId;
    }

    public final String getQqBehaviorId() {
        return this.qqBehaviorId;
    }

    public final String getQrBehaviorId() {
        return this.qrBehaviorId;
    }

    public final String getScene() {
        return this.scene;
    }

    public final String getWechatBehaviorId() {
        return this.wechatBehaviorId;
    }

    public BehaviorInfo() {
        this(null, null, null, null, null, null);
    }

    public BehaviorInfo(String str, String str2, String str3, String str4, String str5, String str6) {
        this.activityName = str;
        this.wechatBehaviorId = str2;
        this.qqBehaviorId = str3;
        this.commandBehaviorId = str4;
        this.qrBehaviorId = str5;
        this.scene = str6;
    }
}
