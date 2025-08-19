package com.bytedance.android.livesdk.message.model;

import X.InterfaceC1638720sdX;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ILinkMicBattleEndPunishMessageBridge extends InterfaceC1638720sdX, FlexModel<ILinkMicBattleEndPunishMessageBridge> {
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // X.InterfaceC1638720sdX
    /* synthetic */ ICommonMessageData getCommonData();

    /* synthetic */ void setCommonData(ICommonMessageData iCommonMessageData);
}
