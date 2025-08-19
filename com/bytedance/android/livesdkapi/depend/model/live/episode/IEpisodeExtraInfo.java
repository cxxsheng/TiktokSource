package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C2556109tE;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdkapi.depend.model.live.IEpisodePreviewImage;
import com.bytedance.android.livesdkapi.depend.model.live.matchroom.IMatchRoomInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import java.util.Map;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public interface IEpisodeExtraInfo extends FlexModel<IEpisodeExtraInfo>, IEpisodeExtraInfoBase {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String currentPeriod();

    IImageModel getBackground();

    List<? extends IVSCameraInfo> getCameraInfos();

    IImageModel getCover();

    String getCurrentPeriod();

    long getDefaultCameraId();

    String getEpisodeIdStr();

    BaseEpisodeMod getEpisodeMod();

    IEpisodeWatchInfo getEpisodeWatchInfo();

    IEpisodePremierePlay getFirstShowPlayControl();

    boolean getHighLightFirst();

    List<IEpisodeHighLight> getHighlights();

    Long getId();

    String getItemId();

    long getLatestPeriod();

    IBaseUser getLiveUser();

    IMatchRoomInfo getMatchRoomInfo();

    IBaseEpisodeMod getMod();

    IMultiTab getMultiTab();

    List<String> getOperationPlaceTextList();

    String getOwnerUserIdStr();

    IEpisodePaidInfo getPaidInfo();

    IImageModel getPreviewBackground();

    IEpisodePreviewBottom getPreviewBottom();

    String getPreviewBottomText();

    IEpisodePreviewImage getPreviewImage();

    IVSCameraInfo getPriorityCameraInfo();

    Map<String, C2556109tE> getPrivilegeInfo();

    String getPublicScreenColor();

    BaseEpisodeMod getRealMod();

    String getRelationPlaceText();

    long getRoomId();

    IImageModel getSeasonCoverVertical();

    IEpisodeWatchInfo getSeasonWatchInfo();

    String getShowName();

    IEpisodeStartHighLight getStartHighLight();

    IEpisodeStatistics getStatistics();

    String getTitle();

    IVSTitleIcon getTitleIcon();

    IEpisodeUserStatistics getUserStatistics();

    IVSGiftPanel getVSGiftPanel();

    IEpisodeVideo getVideo();

    IVSWatermark getVsWatermark();

    long getWatchPeriod();

    boolean isInteractConfigExist();

    String multiSeasonTag();

    String releaseTime();

    String seasonId();

    void setStyle(int i);

    void setTitle(String str);

    int style();

    String title();

    void updateStyle(int i);
}
