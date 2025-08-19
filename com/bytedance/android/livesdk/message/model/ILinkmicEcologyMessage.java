package com.bytedance.android.livesdk.message.model;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.IHamletAvatarStartContent;
import com.bytedance.android.live.base.model.message.ILiveMatrixEntranceChangeContent;
import com.bytedance.android.live.base.model.message.INotifyMultiAvatarPublicStream;
import com.bytedance.android.live.base.model.message.IXplayInitContent;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ILinkmicEcologyMessage extends FlexModel<ILinkmicEcologyMessage> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    ILiveMatrixEntranceChangeContent getChangeContent();

    IHamletAvatarStartContent getHamletAvatarStartContent();

    int getMsg_type();

    INotifyMultiAvatarPublicStream getNotifyMultiAvatarPublicStream();

    IXplayInitContent getXplayINitContent();
}
