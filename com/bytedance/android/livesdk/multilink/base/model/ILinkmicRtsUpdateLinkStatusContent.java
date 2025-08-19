package com.bytedance.android.livesdk.multilink.base.model;

import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ILinkmicRtsUpdateLinkStatusContent extends FlexModel<ILinkmicRtsUpdateLinkStatusContent> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getAckMessage();

    boolean getForceResumeAudioStream();

    boolean getForceResumeVideoStream();

    int getLinkType();

    boolean getNeedAck();

    int getSilenceStatus();

    long getTargetAwemeUid();

    String getTargetLinkMicIdStr();

    String getTargetOpenId();

    boolean isKtv();
}
