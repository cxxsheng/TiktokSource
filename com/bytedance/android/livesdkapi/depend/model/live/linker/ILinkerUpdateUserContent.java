package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.InterfaceC21248217yn;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import java.util.Map;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes52.dex */
public interface ILinkerUpdateUserContent extends FlexModel<ILinkerUpdateUserContent> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getAckMessage();

    ClientUIInfo getClientUiInfo();

    String getExtra();

    String getFromUserIdString();

    Map<Long, IRoomLinkerContentBridge> getLinkerContentMap();

    List<IAnchorLinkUserBridge> getMLinkUsers();

    int getMcStatus();

    int getSilenceStatus();

    String getToUserIdString();

    Map<String, String> getUpdateInfo();

    String getUpdateInfoString();

    long getVersion();

    boolean isBackground();

    boolean isBackgroundStatusUpdate();

    boolean isMcStatusUpdate();

    boolean isSilenceStatusUpdate();

    boolean isSongListChanged();
}
