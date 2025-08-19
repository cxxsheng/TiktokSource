package com.bytedance.android.livesdkapi.depend.model.live.linker;

import android.text.TextUtils;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;

@ProtoMessage("webcast.data.BanUser")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class BanUser extends FlexModelBase<IBanUser> implements IBanUser {

    @SerializedName("anchor_explain")
    public String anchorExplain;

    @SerializedName("audience_explain")
    public String audienceExplain;

    @SerializedName("open_id")
    public String openUserId;

    @SerializedName(MiPushCommandMessage.KEY_REASON)
    public String reason;

    @SerializedName("url")
    public String url;

    @SerializedName("user_id")
    public long userId;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.IBanUser
    public String getAnchorExplain() {
        return this.anchorExplain;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.IBanUser
    public String getAudienceExplain() {
        return this.audienceExplain;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.IBanUser
    public long getAwemeUserId() {
        return this.userId;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.IBanUser
    public String getOpenUserId() {
        return this.openUserId;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.IBanUser
    public String getReason() {
        return this.reason;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.IBanUser
    public String getUrl() {
        return this.url;
    }

    public BanUser() {
        super(IBanUser.class);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.IBanUser
    public boolean isAnchorLinkBan() {
        if (TextUtils.isEmpty(this.anchorExplain) && TextUtils.isEmpty(this.audienceExplain)) {
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BanUser{userId=");
        sb.append(this.userId);
        sb.append(", reason='");
        sb.append(this.reason);
        sb.append('\'');
        sb.append(", url='");
        sb.append(this.url);
        sb.append('\'');
        sb.append(", anchorExplain='");
        sb.append(this.anchorExplain);
        sb.append('\'');
        sb.append(", audienceExplain='");
        sb.append(this.audienceExplain);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.IBanUser
    public boolean isValidAudienceLinkBan(boolean z) {
        if (z) {
            return !TextUtils.isEmpty(this.anchorExplain);
        }
        return !TextUtils.isEmpty(this.audienceExplain);
    }
}
