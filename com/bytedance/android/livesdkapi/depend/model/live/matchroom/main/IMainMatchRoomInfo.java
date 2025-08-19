package com.bytedance.android.livesdkapi.depend.model.live.matchroom.main;

import X.C0A8C;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdkapi.depend.model.live.matchroom.IMatchRoomInfo;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IMainMatchRoomInfo extends InterfaceC21248217yn<IMatchRoomInfo>, IMatchRoomInfo {
    public static final C0A8C Companion = C0A8C.LIZ;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.matchroom.IMatchRoomInfo, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdkapi.depend.model.live.matchroom.IMatchRoomInfo, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    Map<Long, Long> getMatchHostChannel();

    void setMatchHostChannel(Map<Long, Long> map);
}
