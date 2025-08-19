package com.bytedance.android.livesdk.message.model.extension;

import X.C2476409gN;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.message.model.IGiftUpdateMessage;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IMainGiftUpdateMessage extends InterfaceC21248217yn<IGiftUpdateMessage>, IGiftUpdateMessage {
    public static final C2476409gN Companion = C2476409gN.LIZ;

    @Override // com.bytedance.android.livesdk.message.model.IGiftUpdateMessage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.message.model.IGiftUpdateMessage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // com.bytedance.android.livesdk.message.model.IGiftUpdateMessage, X.InterfaceC1638720sdX
    /* synthetic */ ICommonMessageData getCommonData();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    List<Long> getUpdateAssetIds();

    List<Long> getUpdateGiftIds();

    @Override // com.bytedance.android.livesdk.message.model.IGiftUpdateMessage
    /* synthetic */ void setCommonData(ICommonMessageData iCommonMessageData);
}
