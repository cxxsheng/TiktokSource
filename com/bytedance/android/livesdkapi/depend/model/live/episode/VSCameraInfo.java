package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C07P2;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainVSCameraInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes34.dex */
public class VSCameraInfo extends FlexModelBase<IVSCameraInfo> implements IVSCameraInfo {

    @SerializedName("ban_switch")
    public boolean banSwitch;

    @SerializedName("camera_id")
    public long cameraId;

    @SerializedName("camera_id_str")
    public String cameraIdStr;

    @SerializedName("camera_match_info")
    public CameraMatchInfo cameraMatchInfo;

    @SerializedName("camera_room_auth")
    public IRoomAuthStatus cameraRoomAuth;

    @SerializedName("camera_type")
    public int cameraType;

    @SerializedName("cover")
    public IImageModel cover;

    @SerializedName("end_time")
    public long endTime;

    @SerializedName("group_id")
    public long groupId;

    @SerializedName("is_subscribed")
    public boolean isSubscribed;

    @SerializedName("label")
    public IImageModel label;

    @SerializedName("start_time")
    public long startTim;

    @SerializedName("stream_info")
    public IBaseStreamUrl streamUrl;

    @SerializedName("style")
    public int style;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("cover_vertical")
    public IImageModel verticalCover;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo
    public long getCameraId() {
        return this.cameraId;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo
    public String getCameraIdStr() {
        return this.cameraIdStr;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo
    public CameraMatchInfo getCameraMatchInfo() {
        return this.cameraMatchInfo;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo
    public IRoomAuthStatus getCameraRoomAuth() {
        return this.cameraRoomAuth;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo
    public int getCameraType() {
        return this.cameraType;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo
    public IImageModel getCover() {
        return this.cover;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo
    public long getEndTime() {
        return this.endTime;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo
    public long getGroupId() {
        return this.groupId;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo
    public IImageModel getLabel() {
        return this.label;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo
    public long getStartTim() {
        return this.startTim;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo
    public IBaseStreamUrl getStreamUrl() {
        return this.streamUrl;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo
    public int getStyle() {
        return this.style;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo
    public String getTitle() {
        return this.title;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo
    public IImageModel getVerticalCover() {
        return this.verticalCover;
    }

    public VSCameraInfo() {
        super(IVSCameraInfo.class);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo
    public C07P2 getCameraPaidInfo() {
        return ((IMainVSCameraInfo) castToOrNull(IMainVSCameraInfo.class)).getCameraPaidInfo();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo
    public long getMatchId() {
        CameraMatchInfo cameraMatchInfo = this.cameraMatchInfo;
        if (cameraMatchInfo == null) {
            return 0L;
        }
        return cameraMatchInfo.getMatchId();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo
    public boolean isMatchCamera() {
        if (this.cameraType == VSCameraType.CAMERA_TYPE_MATCH.getValue()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo
    public boolean hasEnd() {
        if (this.endTime <= System.currentTimeMillis() / 1000) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo
    public boolean isPaidCamera() {
        IMainVSCameraInfo iMainVSCameraInfo = (IMainVSCameraInfo) castToOrNull(IMainVSCameraInfo.class);
        if (iMainVSCameraInfo == null || iMainVSCameraInfo.getCameraPaidInfo() == null || iMainVSCameraInfo.getCameraPaidInfo().e == null || iMainVSCameraInfo.getCameraPaidInfo().e.getPaidLiveType() != 3) {
            return false;
        }
        return true;
    }

    public boolean isPaidCameraInSameTicket() {
        IMainVSCameraInfo iMainVSCameraInfo = (IMainVSCameraInfo) castToOrNull(IMainVSCameraInfo.class);
        if (iMainVSCameraInfo == null || iMainVSCameraInfo.getCameraPaidInfo() == null || iMainVSCameraInfo.getCameraPaidInfo().e == null || iMainVSCameraInfo.getCameraPaidInfo().e.getPaidLiveType() != 11) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo
    public boolean viewRight() {
        IMainVSCameraInfo iMainVSCameraInfo = (IMainVSCameraInfo) castToOrNull(IMainVSCameraInfo.class);
        if (iMainVSCameraInfo == null || iMainVSCameraInfo.getCameraPaidInfo() == null || iMainVSCameraInfo.getCameraPaidInfo().e == null || iMainVSCameraInfo.getCameraPaidInfo().e.e == 0) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo
    public void setBaseStreamUrl(IBaseStreamUrl iBaseStreamUrl) {
        this.streamUrl = iBaseStreamUrl;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo
    public void setCameraMathInfo(CameraMatchInfo cameraMatchInfo) {
        this.cameraMatchInfo = cameraMatchInfo;
    }

    public void setCameraPaidInfo(C07P2 c07p2) {
        if (c07p2 instanceof CameraPaidInfo) {
            ((IMainVSCameraInfo) castToOrNull(IMainVSCameraInfo.class)).setCameraPaidInfo((CameraPaidInfo) c07p2);
        }
    }
}
