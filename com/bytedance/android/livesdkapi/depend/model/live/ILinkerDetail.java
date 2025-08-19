package com.bytedance.android.livesdkapi.depend.model.live;

import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import java.util.Map;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes23.dex */
public interface ILinkerDetail extends FlexModel<ILinkerDetail> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    long getEnlargeGuestTurnOnSource();

    String getFunctionType2();

    String getInitSource();

    int getIntegrationAnchorEnableAudienceLinkmic();

    int getKtvExhibitMode();

    String getKtvLyricMode();

    int getLayoutConfigVersion();

    Map<String, String> getPlayModeDetail();

    List<Long> getPlayModes();

    int getUiLayout();

    boolean isAnchorAcceptAudiencePreApply();

    boolean isForbidApplyFromOther();

    void setAnchorAcceptAudiencePreApply(boolean z);
}
