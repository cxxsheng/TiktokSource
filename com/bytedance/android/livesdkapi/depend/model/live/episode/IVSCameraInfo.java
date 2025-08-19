package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C07P2;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes34.dex */
public interface IVSCameraInfo extends FlexModel<IVSCameraInfo> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    long getCameraId();

    String getCameraIdStr();

    CameraMatchInfo getCameraMatchInfo();

    C07P2 getCameraPaidInfo();

    IRoomAuthStatus getCameraRoomAuth();

    int getCameraType();

    IImageModel getCover();

    long getEndTime();

    long getGroupId();

    IImageModel getLabel();

    long getMatchId();

    long getStartTim();

    IBaseStreamUrl getStreamUrl();

    int getStyle();

    String getTitle();

    IImageModel getVerticalCover();

    boolean hasEnd();

    boolean isMatchCamera();

    boolean isPaidCamera();

    void setBaseStreamUrl(IBaseStreamUrl iBaseStreamUrl);

    void setCameraMathInfo(CameraMatchInfo cameraMatchInfo);

    boolean viewRight();
}
