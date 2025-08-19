package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.C2561309u4;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface LinkRoomFightReplyGuestInfo extends FlexModel<LinkRoomFightReplyGuestInfo> {
    public static final C2561309u4 Companion = C2561309u4.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getOpenId();

    long getUserId();

    boolean isLowClientVersion();

    boolean isNotSupportApp();

    boolean isSelected();

    void setOpenId(String str);

    void setUserId(long j);
}
