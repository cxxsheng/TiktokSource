package com.bytedance.android.livesdk.message.model;

import X.InterfaceC1638630sdO;
import X.InterfaceC1638720sdX;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public interface IAssetMessage extends FlexModel<IAssetMessage>, InterfaceC1638720sdX, InterfaceC1638630sdO {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    long getAssetId();

    @Override // X.InterfaceC1638720sdX
    /* synthetic */ ICommonMessageData getCommonData();

    String getDiyItemInfo();

    IBaseUser getFromUser();

    IGiftIMPriority getGiftPriority();

    /* synthetic */ long getGiftTimeStamp();

    @Override // X.InterfaceC1638630sdO
    /* synthetic */ String getLogId();

    /* synthetic */ Map<Integer, Long> getMaps();

    IText getPanelDisplayText();

    int getPlayPriority();

    List<Integer> getRequiredAssets();

    String getScene();

    boolean getShowMessage();

    boolean getShowPanel();

    /* synthetic */ IBaseUser getToUser();

    boolean isLocalExt();

    void setAssetId(long j);

    /* synthetic */ void setCommonData(ICommonMessageData iCommonMessageData);

    void setFromUser(IBaseUser iBaseUser);

    /* synthetic */ void setGiftTimeStamp(long j);

    /* synthetic */ void setLogId(String str);

    /* synthetic */ void setMaps(Map<Integer, Long> map);

    /* synthetic */ void setTimeStampMap(int i, long j);

    /* synthetic */ void setToUser(IBaseUser iBaseUser);
}
