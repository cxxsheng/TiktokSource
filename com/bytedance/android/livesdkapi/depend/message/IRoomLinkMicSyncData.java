package com.bytedance.android.livesdkapi.depend.message;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkerBaseInfo;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import java.util.Map;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes52.dex */
public interface IRoomLinkMicSyncData extends FlexModel<IRoomLinkMicSyncData> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    ClientUIInfo getClientUIInfo();

    ILinkerBaseInfo getLinkerBaseInfo();

    Map<Long, IRoomLinkerContentBridge> getLinkerContentMap();

    List<LinkmicPositionItem> getLockedPositions();

    List<IAnchorLinkUserBridge> getMLinkUsers();

    List<LinkmicPositionItem> getPositions();
}
