package com.bytedance.android.livesdk.message.model;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.live.multilink.ktv.SongUniqueInfo;
import com.bytedance.android.livesdk.message.model.LinkMicAudienceKtvMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ILinkMicAudienceKtvMessageBridge extends FlexModel<ILinkMicAudienceKtvMessageBridge>, IBaseLiveMessage {
    public static final Companion Companion = Companion.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ boolean currUserIsAnchor();

    List<SongUniqueInfo> getAllSongUniqueList();

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ ICommonMessageData getBaseMessage();

    int getMessageIntType();

    List<LinkMicAudienceKtvMessage.ListInfo> getMusicInfoList();

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ byte[] getRawPayload();

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ long getReceiveTime();

    long getSungSongCount();

    long getWantSingCount();

    long getWantSingSongThreshold();

    void setAllSongUniqueList(List<SongUniqueInfo> list);

    /* synthetic */ void setBaseMessage(ICommonMessageData iCommonMessageData);

    void setMessageIntType(int i);

    void setSungSongCount(long j);

    void setWantSingCount(long j);

    void setWantSingSongThreshold(long j);

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ boolean supportDisplayText();

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final int LIZIZ = 1;
        public static final int LIZJ = 3;

        public final int getTYPE_SONG_LIST_CHANGED() {
            return LIZIZ;
        }

        public final int getType_SONG_LIST_CHANGE_MINI() {
            return LIZJ;
        }
    }
}
