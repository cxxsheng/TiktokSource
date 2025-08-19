package com.bytedance.android.livesdk.message.model;

import X.InterfaceC1638720sdX;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.gift.model.IGiftPanelTopBar;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public interface ICarnivalTouchMessage extends FlexModel<ICarnivalTouchMessage>, InterfaceC1638720sdX {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IComboTrayInfo getComboTrayInfo();

    @Override // X.InterfaceC1638720sdX
    /* synthetic */ ICommonMessageData getCommonData();

    IBaseUser getCurrentAnchor();

    int getDisplayPosition();

    IGiftPanelTopBar getGiftPanelTopBar();

    String getScene();

    long getTimeStamp();

    /* synthetic */ void setCommonData(ICommonMessageData iCommonMessageData);
}
