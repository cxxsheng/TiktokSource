package com.bytedance.android.livesdkapi.depend.message;

import X.C264680AIt;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ClientUIInfo extends FlexModel<ClientUIInfo> {
    public static final C264680AIt Companion = C264680AIt.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    AudioChatCycleUIInfo getAudioChatCycle();

    CrossRoomLinkmicUIInfo getCrossRoomLinkmic();

    RealTimeChorusUIInfo getRealTimeChorusInfo();

    List<Integer> getUiFeatureList();

    UITranslation getUiTranslation();

    VideoChatDynamic1V7Info getVideoChatDynamic1V7Info();

    void setAudioChatCycle(AudioChatCycleUIInfo audioChatCycleUIInfo);

    void setCrossRoomLinkmic(CrossRoomLinkmicUIInfo crossRoomLinkmicUIInfo);

    void setRealTimeChorusInfo(RealTimeChorusUIInfo realTimeChorusUIInfo);

    void setUiFeatureList(List<Integer> list);

    void setUiTranslation(UITranslation uITranslation);

    void setVideoChatDynamic1V7Info(VideoChatDynamic1V7Info videoChatDynamic1V7Info);
}
