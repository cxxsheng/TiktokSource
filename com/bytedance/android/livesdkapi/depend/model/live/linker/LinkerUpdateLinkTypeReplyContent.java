package com.bytedance.android.livesdkapi.depend.model.live.linker;

import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LinkerUpdateLinkTypeReplyContent extends FlexModelBase<ILinkerUpdateLinkTypeReplyContent> implements ILinkerUpdateLinkTypeReplyContent {

    @SerializedName("from_open_id")
    public String _fromOpenId;

    @SerializedName("from_user_id")
    public long _fromUserId;

    @SerializedName("to_open_id")
    public String _toOpenId;

    @SerializedName("to_user_id")
    public long _toUserId;

    @SerializedName("reply_prompts")
    public String prompts;

    @SerializedName("reply_type")
    public int replyType;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerUpdateLinkTypeReplyContent
    public String getPrompts() {
        return this.prompts;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerUpdateLinkTypeReplyContent
    public int getReplyType() {
        return this.replyType;
    }

    public LinkerUpdateLinkTypeReplyContent() {
        super(ILinkerUpdateLinkTypeReplyContent.class);
    }

    public String getFromUserId() {
        return UserIdCompat.CC.userId(Long.valueOf(this._fromUserId), this._fromOpenId);
    }

    public String getToUserId() {
        return UserIdCompat.CC.userId(Long.valueOf(this._toUserId), this._toOpenId);
    }
}
