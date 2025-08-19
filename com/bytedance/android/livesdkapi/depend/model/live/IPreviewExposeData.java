package com.bytedance.android.livesdkapi.depend.model.live;

import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IPreviewExposeData extends FlexModel<IPreviewExposeData> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    int getAliveChecker();

    List<IChatGroupExtendData> getChatGroupExtendDataList();

    List<IPreviewChatMessage> getChatMessages();

    ClientComponent getClientComponent();

    IEnterPublicAreaAnimation getEnterPublicAreaAnimation();

    List<IPreviewEtData> getEtDataList();

    List<IPreviewMeta> getForceInsertion();

    IGrowthTask getGrowthTask();

    IPreviewAnchorPointGuideData getLiveAnchorPointGuideData();

    long getMessageScrollAfterMs();

    long getMessageScrollIntervalMs();

    List<IPreviewMeta> getMetas();

    boolean getNeedRealtime();

    IPortraitData getPortraitData();

    IPreviewExitGuideData getPreviewExitGuideData();

    List<IPreviewExitGuideData> getPreviewExitGuideDataList();

    IPreviewExtendArea getPreviewExtend();

    IPreviewGuide getPreviewGuide();

    IPreviewIMExtend getPreviewIMExtend();

    String getPreviewIntro();

    IPreviewPromotion getPreviewPromotion();

    IPreviewSwitch getPreviewSwitch();

    IRevenueData getRevenueData();

    long getScrollAfterMs();

    int getShowNameAbberviation();

    boolean getShowPreviewCards();

    int getShowUvPv();

    int getStyle();

    boolean getSupportReplace();

    int isPreviewUseWebSocket();

    void setPreviewExtendFlex(IPreviewExtendArea iPreviewExtendArea);
}
