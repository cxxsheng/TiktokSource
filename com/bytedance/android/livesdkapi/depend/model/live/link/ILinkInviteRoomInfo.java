package com.bytedance.android.livesdkapi.depend.model.live.link;

import X.InterfaceC21248217yn;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ILinkInviteRoomInfo extends FlexModel<ILinkInviteRoomInfo> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    /* synthetic */ long getInviterRoomId();

    /* synthetic */ long getLiveRoomMode();

    /* synthetic */ String getRoomDesc();

    /* synthetic */ long getScore();

    /* synthetic */ String getScoreFuzzy();

    List<? extends Text> getTags();

    /* synthetic */ long getUserCount();

    /* synthetic */ String getUserCountFuzzy();
}
