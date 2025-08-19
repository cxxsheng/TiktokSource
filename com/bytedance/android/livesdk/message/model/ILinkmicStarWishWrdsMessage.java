package com.bytedance.android.livesdk.message.model;

import X.C09YX;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdk.chatroom.model.interact.ILinkMicStarWishInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.IStarwishStageToast;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ILinkmicStarWishWrdsMessage extends FlexModel<ILinkmicStarWishWrdsMessage> {
    public static final C09YX Companion = new Object() { // from class: X.09YX
    };

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    int getMsgType();

    IStarwishStageToast getStageToast();

    ILinkMicStarWishInfo getStarWishInfo();
}
