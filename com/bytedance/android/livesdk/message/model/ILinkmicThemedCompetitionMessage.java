package com.bytedance.android.livesdk.message.model;

import X.C2426809Wd;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.ss.ugc.live.sdk.message.data.IMessage;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ILinkmicThemedCompetitionMessage extends FlexModel<ILinkmicThemedCompetitionMessage>, IMessage {
    public static final C2426809Wd Companion = new Object() { // from class: X.09Wd
    };

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    ILinkmicThemedCompetitionCloseContent getCloseContent();

    int getMsgType();

    ILinkmicThemedCompetitionOnceMoreContent getOnceMoreContent();

    ILinkmicThemedCompetitionScoreChangeContent getScoreChangeContent();

    ILinkmicThemedCompetitionShowTimeFinishContent getShowTimeFinishContent();

    ILinkmicThemedCompetitionShowTimeStartContent getShowTimeStartContent();

    ILinkmicThemedCompetitionStartContent getStartContent();
}
