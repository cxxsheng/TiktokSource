package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IEpisode extends FlexModel<IEpisode> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    VSGiftPannel getGiftPanel();

    long getId();

    long getIdExt();

    IBaseUser getOwnerExt();

    List<IVSToolbarConfigData> getPannelToolbarList();

    IRoomAuthStatus getRoomAuthStatus();

    long getRoomIdExt();

    String getSeasonIdFlex();

    void setId(long j);

    void setRoomAuthStatus(IRoomAuthStatus iRoomAuthStatus);
}
