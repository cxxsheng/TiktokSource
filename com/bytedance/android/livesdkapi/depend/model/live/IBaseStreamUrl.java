package com.bytedance.android.livesdkapi.depend.model.live;

import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import java.util.Map;
import java.util.Set;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public interface IBaseStreamUrl extends FlexModel<IBaseStreamUrl> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getBindNodeRtmpUrl();

    List<String> getCandidateResolution();

    int getCompoundSceneType();

    String getCompoundStreamData();

    String getCompoundStreamDefaultQualitySdkKey();

    String getDefaultDefinition();

    String getDefaultPullSdkParams();

    String getDefaultQuality();

    String getDefaultResolutionFlex();

    IExtension getExtension();

    IStreamUrlExtra getExtra();

    Map<String, String> getFlvPullUrl();

    long getId();

    String getIdStr();

    ILiveCoreSDKData getLiveCoreSDKData();

    String getLowestQuality();

    String getMultiStreamData();

    String getMultiStreamDataFromPullDatas();

    String getMultiStreamDataFromPullDatas(String str);

    String getMultiStreamDefaultQualityName();

    String getMultiStreamDefaultQualitySdkKey();

    String getMultiStreamLowestQualityName();

    IPlaySetting getPlay();

    int getProvider();

    Map<String, IPullData> getPullDatas();

    String getPullSdkParams();

    Map<String, String> getPullSdkParamsMap();

    String getPushSdkParams();

    List<String> getPushUrlList();

    Set<String> getQualities();

    List<? extends IQuality> getQualityList();

    Map<String, String> getResolutionName();

    String getRtmpPullUrl();

    String getRtmpPushUrl();

    int getStreamOrientation();

    boolean getVPassDefault();

    int getVrType();

    boolean hasLiveCoreSDKData();

    boolean isCompoundScene();

    boolean isMultiPullDataValid();

    boolean isPullUrlValid();

    void validateMultiPullData();

    void validatePullUrl();
}
