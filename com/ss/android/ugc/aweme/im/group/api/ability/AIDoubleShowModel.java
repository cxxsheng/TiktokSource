package com.ss.android.ugc.aweme.im.group.api.ability;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class AIDoubleShowModel implements Serializable {
    public final UrlModel botAvatarUrl;
    public String botCreatorSecUId;
    public final String botDesc;
    public final boolean botEnable;
    public long botId;
    public String botNickName;

    public final AIDoubleShowModel copy(long j, String botCreatorSecUId, String str, String botDesc, boolean z, UrlModel urlModel) {
        Intrinsics.checkNotNullParameter(botCreatorSecUId, "botCreatorSecUId");
        Intrinsics.checkNotNullParameter(botDesc, "botDesc");
        return new AIDoubleShowModel(j, botCreatorSecUId, str, botDesc, z, urlModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AIDoubleShowModel)) {
            return false;
        }
        AIDoubleShowModel aIDoubleShowModel = (AIDoubleShowModel) obj;
        return this.botId == aIDoubleShowModel.botId && Intrinsics.areEqual(this.botCreatorSecUId, aIDoubleShowModel.botCreatorSecUId) && Intrinsics.areEqual(this.botNickName, aIDoubleShowModel.botNickName) && Intrinsics.areEqual(this.botDesc, aIDoubleShowModel.botDesc) && this.botEnable == aIDoubleShowModel.botEnable && Intrinsics.areEqual(this.botAvatarUrl, aIDoubleShowModel.botAvatarUrl);
    }

    public int hashCode() {
        long j = this.botId;
        int iHashCode = ((((int) (j ^ (j >>> 32))) * 31) + this.botCreatorSecUId.hashCode()) * 31;
        String str = this.botNickName;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.botDesc.hashCode()) * 31) + (this.botEnable ? 1231 : 1237)) * 31;
        UrlModel urlModel = this.botAvatarUrl;
        return iHashCode2 + (urlModel != null ? urlModel.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIDoubleShowModel(botId=");
        sb.append(this.botId);
        sb.append(", botCreatorSecUId=");
        sb.append(this.botCreatorSecUId);
        sb.append(", botNickName=");
        sb.append(this.botNickName);
        sb.append(", botDesc=");
        sb.append(this.botDesc);
        sb.append(", botEnable=");
        sb.append(this.botEnable);
        sb.append(", botAvatarUrl=");
        sb.append(this.botAvatarUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlModel getBotAvatarUrl() {
        return this.botAvatarUrl;
    }

    public final String getBotCreatorSecUId() {
        return this.botCreatorSecUId;
    }

    public final String getBotDesc() {
        return this.botDesc;
    }

    public final boolean getBotEnable() {
        return this.botEnable;
    }

    public final long getBotId() {
        return this.botId;
    }

    public final String getBotNickName() {
        return this.botNickName;
    }

    public final void setBotId(long j) {
        this.botId = j;
    }

    public final void setBotNickName(String str) {
        this.botNickName = str;
    }

    public final void setBotCreatorSecUId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.botCreatorSecUId = str;
    }

    public AIDoubleShowModel(long j, String botCreatorSecUId, String str, String botDesc, boolean z, UrlModel urlModel) {
        Intrinsics.checkNotNullParameter(botCreatorSecUId, "botCreatorSecUId");
        Intrinsics.checkNotNullParameter(botDesc, "botDesc");
        this.botId = j;
        this.botCreatorSecUId = botCreatorSecUId;
        this.botNickName = str;
        this.botDesc = botDesc;
        this.botEnable = z;
        this.botAvatarUrl = urlModel;
    }
}
