package com.bytedance.android.livesdkapi.depend.model.live.linker;

import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.livesdk.link.model.ILinkerResumeAudienceContent;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdkapi.util.KotlinTypeUtilsKt;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;

@ProtoMessage("webcast.im.LinkerResumeAudienceContent")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LinkerResumeAudienceContent extends FlexModelBase<ILinkerResumeAudienceContent> implements ILinkerResumeAudienceContent {

    @SerializedName("live_core_ext_info")
    public String liveCoreExtInfo;

    @SerializedName("linked_users")
    public List<AnchorLinkUser> mLinkUsers;

    @SerializedName("rtc_ext_info")
    public String rtcExtInfo;

    @SerializedName("version")
    public long version;

    @Override // com.bytedance.android.livesdk.link.model.ILinkerResumeAudienceContent
    public String getLiveCoreExtInfo() {
        return this.liveCoreExtInfo;
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerResumeAudienceContent
    public String getRtcExtInfo() {
        return this.rtcExtInfo;
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerResumeAudienceContent
    public long getVersion() {
        return this.version;
    }

    public LinkerResumeAudienceContent() {
        super(ILinkerResumeAudienceContent.class);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerResumeAudienceContent
    public List<IAnchorLinkUserBridge> getMLinkUsers() {
        return KotlinTypeUtilsKt.LIZ(this.mLinkUsers);
    }

    public String toString() {
        if (this.mLinkUsers == null) {
            return "LinkerResumeAudienceContent{mLinkUsers=null}";
        }
        StringBuilder sb = new StringBuilder("LinkerResumeAudienceContent ");
        for (AnchorLinkUser anchorLinkUser : this.mLinkUsers) {
            sb.append("[");
            if (anchorLinkUser.mUser != null) {
                sb.append("uid=");
                sb.append(anchorLinkUser.mUser.getIdString());
                sb.append(",name=");
                sb.append(anchorLinkUser.mUser.getRealNickName());
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            sb.append("pos=");
            sb.append(anchorLinkUser.mUserPosition);
            sb.append(",silence=");
            sb.append(anchorLinkUser.mSilenceStatus);
            sb.append(",linkId=");
            sb.append(anchorLinkUser.mLinkmicIdStr);
            sb.append(",linkType=");
            sb.append(anchorLinkUser.mLinkType);
            sb.append(",extra=");
            sb.append(anchorLinkUser.extra);
            sb.append("] ");
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("LinkerResumeAudienceContent{rtcExtInfo='");
        sb2.append(this.rtcExtInfo);
        sb2.append('\'');
        sb2.append(", liveCoreExtInfo='");
        sb2.append(this.liveCoreExtInfo);
        sb2.append('\'');
        sb2.append(", mLinkUsers=");
        sb2.append(sb.toString());
        sb2.append(", version=");
        sb2.append(this.version);
        sb2.append('}');
        return StringBuilderCache.release(sb2);
    }
}
