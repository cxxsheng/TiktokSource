package com.bytedance.android.livesdk.message.model;

import X.C2461009dt;
import X.C2510209lp;
import X.C2531109pC;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdk.chatroom.model.interact.LinkmicSubtitleSettingStatus;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ILinkmicPlaymodeMessage extends FlexModel<ILinkmicPlaymodeMessage> {
    public static final C2510209lp Companion = new Object() { // from class: X.09lp
    };

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    C2531109pC getInteractActingMessage();

    List<C2461009dt> getLinkmicChestGameStatusList();

    LinkmicSubtitleSettingStatus getLinkmicSubtitleSettingStatus();

    long getMessageIdFlex();

    String getWrdsSubKeyFlex();
}
