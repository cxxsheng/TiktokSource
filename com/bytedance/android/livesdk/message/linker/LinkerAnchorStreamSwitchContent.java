package com.bytedance.android.livesdk.message.linker;

import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.livesdk.link.model.ILinkerAnchorStreamSwitchContent;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdkapi.util.KotlinTypeUtilsKt;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.im.LinkerAnchorStreamSwitchContent")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LinkerAnchorStreamSwitchContent extends FlexModelBase<ILinkerAnchorStreamSwitchContent> implements ILinkerAnchorStreamSwitchContent {

    @SerializedName("anchor_open_user_id")
    public String anchorOpenUserId;

    @SerializedName("anchor_user_id")
    public long anchorUserId;

    @SerializedName("use_backup_stream")
    public boolean isUseBackUp;

    @SerializedName("linked_users")
    public List<AnchorLinkUser> linkUsers;

    @SerializedName("version")
    public long version;

    @Override // com.bytedance.android.livesdk.link.model.ILinkerAnchorStreamSwitchContent
    public long getVersion() {
        return this.version;
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerAnchorStreamSwitchContent
    public boolean isUseBackUp() {
        return this.isUseBackUp;
    }

    public LinkerAnchorStreamSwitchContent() {
        super(ILinkerAnchorStreamSwitchContent.class);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerAnchorStreamSwitchContent
    public List<IAnchorLinkUserBridge> getLinkUsers() {
        return KotlinTypeUtilsKt.LIZ(this.linkUsers);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerAnchorStreamSwitchContent
    public String getAnchorUserId() {
        return UserIdCompat.CC.userId(Long.valueOf(this.anchorUserId), this.anchorOpenUserId);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerAnchorStreamSwitchContent
    public String getAnchorUserIdString() {
        return UserIdCompat.CC.userId(Long.valueOf(this.anchorUserId), this.anchorOpenUserId);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LinkerAnchorStreamSwitchContent{isUseBackUp=");
        sb.append(this.isUseBackUp);
        sb.append(", anchorUserId=");
        sb.append(this.anchorUserId);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
