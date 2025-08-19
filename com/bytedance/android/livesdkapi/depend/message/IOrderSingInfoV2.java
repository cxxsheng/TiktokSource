package com.bytedance.android.livesdkapi.depend.message;

import X.InterfaceC21248217yn;
import com.bytedance.android.livesdk.chatroom.model.interact.IOrderSingMVInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes52.dex */
public interface IOrderSingInfoV2 extends FlexModel<IOrderSingInfoV2> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    boolean getAiLyricsSwitchOn();

    List<Long> getAuditionGiftIds();

    boolean getAutoEnlarge();

    String getCurSingItemId();

    long getGiftId();

    List<Long> getGiftIds();

    Long getMode();

    IOrderSingMVInfo getMvInfo();

    Boolean getShowGiftInfo();

    List<IUserMicrophoneItem> getUserMicrophoneList();
}
