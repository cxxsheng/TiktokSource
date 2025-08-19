package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes52.dex */
public interface ILinkerKickOutContent extends FlexModel<ILinkerKickOutContent> {

    /* loaded from: classes51.dex */
    public enum LinkmicActionSource {
        ActionSourceUndefined,
        ActionSourceOrigin,
        ActionSourceGamePannel,
        ActionSourceRoomBattleUnselected,
        ActionSourceSmallWindowToPKKicked
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getFromUserIdString();

    int getKickOutSource();

    int getLink_duration();

    int getPaid_count();
}
