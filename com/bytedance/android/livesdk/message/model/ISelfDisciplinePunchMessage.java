package com.bytedance.android.livesdk.message.model;

import X.C312480C6p;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes52.dex */
public interface ISelfDisciplinePunchMessage extends FlexModel<ISelfDisciplinePunchMessage> {
    public static final C312480C6p Companion = new Object() { // from class: X.0C6p
    };

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    int getMsgType();

    long getPunchDuration();

    long getPunchStartTime();

    int getPunchStatus();

    String getToastString();

    long getUserId();

    long messageId();
}
