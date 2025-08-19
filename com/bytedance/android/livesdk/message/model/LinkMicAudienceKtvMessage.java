package com.bytedance.android.livesdk.message.model;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.live.multilink.ktv.SongUniqueInfo;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.util.KotlinTypeUtilsKt;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.List;

@ProtoMessage("webcast.im.LinkMicAudienceKtvMessage")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LinkMicAudienceKtvMessage extends BaseLiveMessage implements FlexModel.Delegated<ILinkMicAudienceKtvMessageBridge>, ILinkMicAudienceKtvMessageBridge {

    @SerializedName("all_song_unique_list")
    public List<SongUniqueInfo> allSongUniqueList;
    public final transient FlexModelDelegate<ILinkMicAudienceKtvMessageBridge> delegate = new FlexModelDelegate<>(ILinkMicAudienceKtvMessageBridge.class, this);

    @SerializedName("is_downgrade")
    public boolean isDowngrade;

    @SerializedName("list_info")
    public List<ListInfo> mMusicInfoList;

    @SerializedName(PushMessageHelper.MESSAGE_TYPE)
    public int messageType;

    @SerializedName("sung_song_count")
    public long sungSongCount;

    @SerializedName("want_sing_count")
    public long wantSingCount;

    @SerializedName("want_sing_song_threshold")
    public long wantSingSongThreshold;

    @Override // com.bytedance.android.livesdk.message.model.ILinkMicAudienceKtvMessageBridge
    public long getWantSingCount() {
        return 0L;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkMicAudienceKtvMessageBridge
    public long getWantSingSongThreshold() {
        return 0L;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkMicAudienceKtvMessageBridge
    public void setMessageIntType(int i) {
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkMicAudienceKtvMessageBridge
    public void setSungSongCount(long j) {
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkMicAudienceKtvMessageBridge
    public void setWantSingCount(long j) {
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkMicAudienceKtvMessageBridge
    public void setWantSingSongThreshold(long j) {
    }

    public static class ListInfo {

        @SerializedName("is_self_seeing")
        public boolean LIZ;

        @SerializedName("music")
        public KtvMusic mMusic;

        public boolean isSelfSeeing() {
            return this.LIZ;
        }
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkMicAudienceKtvMessageBridge
    public List<SongUniqueInfo> getAllSongUniqueList() {
        return this.allSongUniqueList;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<ILinkMicAudienceKtvMessageBridge> getDelegate() {
        return this.delegate;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkMicAudienceKtvMessageBridge
    public int getMessageIntType() {
        return this.messageType;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkMicAudienceKtvMessageBridge
    public long getSungSongCount() {
        return this.sungSongCount;
    }

    public ICommonMessageData getCommonData() {
        return getBaseMessage();
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkMicAudienceKtvMessageBridge
    public List<ListInfo> getMusicInfoList() {
        return KotlinTypeUtilsKt.LIZ(this.mMusicInfoList);
    }

    public LinkMicAudienceKtvMessage() {
        this.type = MessageType.LINK_MIC_AUDIENCE_KTV_MESSAGE;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkMicAudienceKtvMessageBridge
    public void setAllSongUniqueList(List<SongUniqueInfo> list) {
        this.allSongUniqueList = list;
    }

    public void setCommonData(ICommonMessageData iCommonMessageData) {
        setBaseMessage(iCommonMessageData);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkMicAudienceKtvMessageBridge>> R castTo(Class<R> cls) {
        return (R) this.delegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkMicAudienceKtvMessageBridge>> R castToOrNull(Class<R> cls) {
        return (R) this.delegate.castToOrNull(cls);
    }
}
