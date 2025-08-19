package com.bytedance.android.livesdk.message.model;

import X.C2449209bz;
import X.C2499509k6;
import X.C2524909oC;
import X.C2565609ul;
import X.C2565909uo;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IKtvChorusActionMessage extends FlexModel<IKtvChorusActionMessage> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    C2449209bz getConcertSongPauseContent();

    C2565609ul getFinishContent();

    C2565909uo getGiftSentContent();

    ChorusInitContent getInitContent();

    Integer getMsgType();

    ChorusStageContent getStageUpdateContent();

    ChorusFollowCDNStartContent getStartContent();

    C2499509k6 getStopContent();

    C2524909oC getTriggerReportContent();

    ChorusVolumeChangedContent getVolumeChangedContent();

    void setConcertSongPauseContent(C2449209bz c2449209bz);

    void setInitContent(ChorusInitContent chorusInitContent);

    void setStageUpdateContent(ChorusStageContent chorusStageContent);

    void setVolumeChangedContent(ChorusVolumeChangedContent chorusVolumeChangedContent);
}
