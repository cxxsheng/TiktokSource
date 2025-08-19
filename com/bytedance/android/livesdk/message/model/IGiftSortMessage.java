package com.bytedance.android.livesdk.message.model;

import X.C2506309lC;
import X.InterfaceC1638720sdX;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.gift.model.IGiftSortStrategy;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IGiftSortMessage extends FlexModel<IGiftSortMessage>, InterfaceC1638720sdX {
    public static final C2506309lC Companion = new Object() { // from class: X.09lC
    };

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // X.InterfaceC1638720sdX
    /* synthetic */ ICommonMessageData getCommonData();

    long getMinConsumeLevel();

    long getMsgType();

    IGiftSortStrategy getSceneInsertStrategy();

    /* synthetic */ void setCommonData(ICommonMessageData iCommonMessageData);

    void setMinConsumeLevel(long j);

    void setSceneInsertStrategy(IGiftSortStrategy iGiftSortStrategy);
}
