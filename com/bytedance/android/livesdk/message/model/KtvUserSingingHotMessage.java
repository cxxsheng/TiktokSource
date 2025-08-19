package com.bytedance.android.livesdk.message.model;

import X.C2578009wl;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class KtvUserSingingHotMessage extends BaseLiveMessage implements FlexModel.Delegated<IKtvUserSingingHotMessage>, IKtvUserSingingHotMessage {
    public static int FIRST_ENTER_FLAG = -1;
    public static int HOT_STATUS_FEVER = 1;
    public static int HOT_STATUS_NORMAL;
    public transient FlexModelDelegate<IKtvUserSingingHotMessage> modelDefaultDelegate = new FlexModelDelegate<>(IKtvUserSingingHotMessage.class, this);

    @SerializedName("song_id")
    public long songId = 0;

    @SerializedName("hot")
    public long hot = -1;

    @SerializedName("hot_level")
    public int hotLevel = 0;

    @IgnoreProtoFieldCheck
    @SerializedName("user_id")
    public long userId = 0;

    @IgnoreProtoFieldCheck
    @SerializedName("open_id")
    public String openId = "";

    @SerializedName("hot_status")
    public int hotStatus = HOT_STATUS_NORMAL;

    @SerializedName("level2_threshold")
    public long level2_thresHold = 0;

    @SerializedName("level3_threshold")
    public long level3_thresHold = 0;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IKtvUserSingingHotMessage> getDelegate() {
        return this.modelDefaultDelegate;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKtvUserSingingHotMessage
    public long getHot() {
        return this.hot;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKtvUserSingingHotMessage
    public int getHotLevel() {
        return this.hotLevel;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKtvUserSingingHotMessage
    public int getHotStatus() {
        return this.hotStatus;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKtvUserSingingHotMessage
    public long getLevel2_thresHold() {
        return this.level2_thresHold;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKtvUserSingingHotMessage
    public long getLevel3_thresHold() {
        return this.level3_thresHold;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKtvUserSingingHotMessage
    public long getSongId() {
        return this.songId;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKtvUserSingingHotMessage
    public String getUserIdString() {
        return C2578009wl.LIZLLL(Long.valueOf(this.userId), this.openId);
    }

    public KtvUserSingingHotMessage() {
        this.type = MessageType.KTV_USER_SINGING_HOT_MESSAGE;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IKtvUserSingingHotMessage>> R castTo(Class<R> cls) {
        return (R) this.modelDefaultDelegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IKtvUserSingingHotMessage>> R castToOrNull(Class<R> cls) {
        return (R) this.modelDefaultDelegate.castToOrNull(cls);
    }
}
