package com.bytedance.android.livesdkapi.depend.model.live.episode.main;

import X.C07P2;
import X.C07WH;
import X.C21248617yr;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.episode.CameraMatchInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.CameraPaidInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainVSCameraInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes34.dex */
public class IMainVSCameraInfoExtensionImpl extends ModelExtensionBase<IVSCameraInfo, IMainVSCameraInfo> implements IMainVSCameraInfo, C07WH {
    public CameraPaidInfo cameraPaidInfo;
    public NullableCachedModelProperty<CameraPaidInfo> cameraPaidInfoDelegate;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo
    public final long getCameraId() {
        return getFlexInstance().getCameraId();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo
    public final String getCameraIdStr() {
        return getFlexInstance().getCameraIdStr();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo
    public final CameraMatchInfo getCameraMatchInfo() {
        return getFlexInstance().getCameraMatchInfo();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo
    public final C07P2 getCameraPaidInfo() {
        return getFlexInstance().getCameraPaidInfo();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainVSCameraInfo, com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo
    public CameraPaidInfo getCameraPaidInfo() {
        return this.cameraPaidInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo
    public final IRoomAuthStatus getCameraRoomAuth() {
        return getFlexInstance().getCameraRoomAuth();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo
    public final int getCameraType() {
        return getFlexInstance().getCameraType();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo
    public final IImageModel getCover() {
        return getFlexInstance().getCover();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo
    public final long getEndTime() {
        return getFlexInstance().getEndTime();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo
    public final long getGroupId() {
        return getFlexInstance().getGroupId();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo
    public final IImageModel getLabel() {
        return getFlexInstance().getLabel();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo
    public final long getMatchId() {
        return getFlexInstance().getMatchId();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo
    public final long getStartTim() {
        return getFlexInstance().getStartTim();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo
    public final IBaseStreamUrl getStreamUrl() {
        return getFlexInstance().getStreamUrl();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo
    public final int getStyle() {
        return getFlexInstance().getStyle();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo
    public final String getTitle() {
        return getFlexInstance().getTitle();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo
    public final IImageModel getVerticalCover() {
        return getFlexInstance().getVerticalCover();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo
    public final boolean hasEnd() {
        return getFlexInstance().hasEnd();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo
    public final boolean isMatchCamera() {
        return getFlexInstance().isMatchCamera();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo
    public final boolean isPaidCamera() {
        return getFlexInstance().isPaidCamera();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo
    public final void setBaseStreamUrl(IBaseStreamUrl iBaseStreamUrl) {
        getFlexInstance().setBaseStreamUrl(iBaseStreamUrl);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo
    public final void setCameraMathInfo(CameraMatchInfo cameraMatchInfo) {
        getFlexInstance().setCameraMathInfo(cameraMatchInfo);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainVSCameraInfo
    public void setCameraPaidInfo(CameraPaidInfo cameraPaidInfo) {
        this.cameraPaidInfoDelegate.setValue(cameraPaidInfo);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo
    public final boolean viewRight() {
        return getFlexInstance().viewRight();
    }

    public IMainVSCameraInfoExtensionImpl() {
        this((IVSCameraInfo) ((FlexModel) C21248617yr.LIZLLL(IVSCameraInfo.class)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMainVSCameraInfoExtensionImpl(IVSCameraInfo flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        IMainVSCameraInfo.Companion.getClass();
        this.cameraPaidInfoDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), IMainVSCameraInfo.Companion.LIZIZ, null);
    }
}
