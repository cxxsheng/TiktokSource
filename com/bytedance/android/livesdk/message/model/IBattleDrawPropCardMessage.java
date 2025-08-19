package com.bytedance.android.livesdk.message.model;

import X.C21046017Hj;
import X.InterfaceC1638720sdX;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface IBattleDrawPropCardMessage extends FlexModel<IBattleDrawPropCardMessage>, InterfaceC1638720sdX {
    public static final C21046017Hj Companion = new Object() { // from class: X.17Hj
    };

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IImageModel getAnimation();

    long getBattleId();

    /* synthetic */ ICommonMessageData getCommonData();

    long getId();

    int getReason();

    int getStatus();

    void setAnimation(IImageModel iImageModel);

    void setBattleId(long j);

    /* synthetic */ void setCommonData(ICommonMessageData iCommonMessageData);

    void setId(long j);

    void setReason(int i);

    void setStatus(int i);
}
