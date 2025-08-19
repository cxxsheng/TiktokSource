package com.bytedance.android.livesdkapi.message;

import X.C2520109nQ;
import X.C261490A6m;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public interface IPublicAreaCommon extends FlexModel<IPublicAreaCommon> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    int getActionType();

    boolean getBatchRefresh();

    C2520109nQ getChatMentionInfo();

    boolean getForbidProfile();

    Long getForceInsertionPriority();

    boolean getHasTailButton();

    HoverInfo getHoverInfo();

    int getIndividualPriority();

    Map<String, String> getIndividualStrategyResult();

    Map<String, String> getLightInteractMobParams();

    C261490A6m getPersonalizedInfo();

    boolean getShouldLogLightInteractMob();

    SuffixText getSuffixText();

    long getSupportPin();

    Map<String, String> getTrackingParams();

    IImageModel getUserLabel();

    boolean isAiMsg();

    boolean isFirstAggregateHistoryMessage();

    boolean isFirstFetchBatchMsg();

    boolean isFirstFetchPartialBatchMsg();

    boolean isLikeComment();

    long isSelected();

    void setActionType(int i);

    void setFirstAggregateHistoryMessage(boolean z);

    void setFirstFetchBatchMsg(boolean z);

    void setFirstFetchPartialBatchMsg(boolean z);

    void setForbidProfile(boolean z);

    void setIndividualPriority(int i);
}
