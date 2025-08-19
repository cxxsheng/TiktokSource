package com.ss.android.ugc.aweme.im.service;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class CreateGroupPanelParams {
    public final int LIZ;
    public final CreateGroupPanelUIConfig LIZIZ;
    public final Callback<CreateGroupChatData> LIZJ;
    public final GroupPanelMobEvent LIZLLL;
    public final CreateGroupParams LJ;
    public final boolean LJFF;

    public CreateGroupPanelParams() {
        this(0, null, null, null, null, false, 63, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CreateGroupPanelParams)) {
            return false;
        }
        CreateGroupPanelParams createGroupPanelParams = (CreateGroupPanelParams) obj;
        return this.LIZ == createGroupPanelParams.LIZ && Intrinsics.areEqual(this.LIZIZ, createGroupPanelParams.LIZIZ) && Intrinsics.areEqual(this.LIZJ, createGroupPanelParams.LIZJ) && Intrinsics.areEqual(this.LIZLLL, createGroupPanelParams.LIZLLL) && Intrinsics.areEqual(this.LJ, createGroupPanelParams.LJ) && this.LJFF == createGroupPanelParams.LJFF;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        CreateGroupPanelUIConfig createGroupPanelUIConfig = this.LIZIZ;
        int iHashCode = (i + (createGroupPanelUIConfig == null ? 0 : createGroupPanelUIConfig.hashCode())) * 31;
        Callback<CreateGroupChatData> callback = this.LIZJ;
        int iHashCode2 = (((iHashCode + (callback == null ? 0 : callback.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31;
        CreateGroupParams createGroupParams = this.LJ;
        return ((iHashCode2 + (createGroupParams != null ? createGroupParams.hashCode() : 0)) * 31) + (this.LJFF ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CreateGroupPanelParams(panelType=");
        sb.append(this.LIZ);
        sb.append(", uiParams=");
        sb.append(this.LIZIZ);
        sb.append(", callback=");
        sb.append(this.LIZJ);
        sb.append(", mobEvent=");
        sb.append(this.LIZLLL);
        sb.append(", groupCreateParams=");
        sb.append(this.LJ);
        sb.append(", autoEnterChat=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public CreateGroupPanelParams(int i, CreateGroupPanelUIConfig createGroupPanelUIConfig, Callback callback, GroupPanelMobEvent mobEvent, CreateGroupParams createGroupParams, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        i = (i2 & 1) != 0 ? CreateGroupPanelType.GROUP_NAME.getValue() : i;
        createGroupPanelUIConfig = (i2 & 2) != 0 ? null : createGroupPanelUIConfig;
        callback = (i2 & 4) != 0 ? null : callback;
        mobEvent = (i2 & 8) != 0 ? new GroupPanelMobEvent() : mobEvent;
        createGroupParams = (i2 & 16) != 0 ? null : createGroupParams;
        z = (i2 & 32) != 0 ? false : z;
        Intrinsics.checkNotNullParameter(mobEvent, "mobEvent");
        this.LIZ = i;
        this.LIZIZ = createGroupPanelUIConfig;
        this.LIZJ = callback;
        this.LIZLLL = mobEvent;
        this.LJ = createGroupParams;
        this.LJFF = z;
    }
}
