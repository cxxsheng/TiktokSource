package com.bytedance.kmp.gamecp.base.message.model;

import X.InterfaceC1638720sdX;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ITeamPlayInfoMessage extends FlexModel<ITeamPlayInfoMessage>, InterfaceC1638720sdX {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    long getAnchorId();

    @Override // X.InterfaceC1638720sdX
    /* synthetic */ ICommonMessageData getCommonData();

    List<ITeamPlayMember> getMemberList();

    String getPlayId();

    ITeamPlayPopup getPopup();

    String getPromoteGameId();

    long getRoomIdLong();

    int getStatus();

    int getTeamJoinMode();

    int getTeamMemberNum();

    int getTeamSize();

    String getToast();

    void setAnchorId(long j);

    /* synthetic */ void setCommonData(ICommonMessageData iCommonMessageData);

    void setPlayId(String str);

    void setPopup(ITeamPlayPopup iTeamPlayPopup);

    void setPromoteGameId(String str);

    void setRoomIdLong(long j);

    void setStatus(int i);

    void setTeamJoinMode(int i);

    void setTeamMemberNum(int i);

    void setTeamSize(int i);

    void setToast(String str);
}
