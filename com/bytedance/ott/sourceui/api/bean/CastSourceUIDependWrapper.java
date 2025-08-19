package com.bytedance.ott.sourceui.api.bean;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.View;
import com.bytedance.ott.cast.entity.play.DanmakuSetting;
import com.bytedance.ott.cast.entity.play.ResolutionInfo;
import com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIDevice;
import com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIResolutionCallback;
import com.bytedance.ott.sourceui.api.common.interfaces.IGetPlayInfoCallback;
import com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend;
import com.bytedance.ott.sourceui.api.interfaces.IMatchRoomLandScapeAnimCallback;
import com.bytedance.ott.sourceui.api.live.base.LiveScreenMode;
import com.bytedance.ott.sourceui.api.live.option.OptionControlViewInfo;
import com.bytedance.ott.sourceui.api.live.option.OptionResolutionStrategyInfo;
import com.bytedance.ott.sourceui.api.live.option.OptionResolutionViewInfo;
import com.bytedance.ott.sourceui.api.live.option.OptionSearchViewInfo;
import com.bytedance.ott.sourceui.api.live.option.OptionUrlInfo;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* loaded from: classes50.dex */
public class CastSourceUIDependWrapper implements ICastSourceUIDepend {
    public final ICastSourceUIDepend base;

    public final ICastSourceUIDepend getBase() {
        return this.base;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public void searchPanelOpen() {
        ICastSourceUIDepend.DefaultImpls.searchPanelOpen(this);
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public void changeLiveFlow() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            iCastSourceUIDepend.changeLiveFlow();
        }
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public String getAuthorId() {
        return ICastSourceUIDepend.DefaultImpls.getAuthorId(this);
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public int getTrackSceneId() {
        return ICastSourceUIDepend.DefaultImpls.getTrackSceneId(this);
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public boolean isFeed() {
        return ICastSourceUIDepend.DefaultImpls.isFeed(this);
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public boolean isFromNetDisk() {
        return ICastSourceUIDepend.DefaultImpls.isFromNetDisk(this);
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public boolean isLongVideo() {
        return ICastSourceUIDepend.DefaultImpls.isLongVideo(this);
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public boolean isRealPlay() {
        return ICastSourceUIDepend.DefaultImpls.isRealPlay(this);
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public boolean isReplayRoom() {
        return ICastSourceUIDepend.DefaultImpls.isReplayRoom(this);
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public void onBallCLick() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            iCastSourceUIDepend.onBallCLick();
        }
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public void onDanmakuButtonClick() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            iCastSourceUIDepend.onDanmakuButtonClick();
        }
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public void onExitCasting() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            iCastSourceUIDepend.onExitCasting();
        }
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public void onHalfControlExpandClick() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            iCastSourceUIDepend.onHalfControlExpandClick();
        }
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public void onLandscapeExpandClick() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            iCastSourceUIDepend.onLandscapeExpandClick();
        }
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public void showCastControlView() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            iCastSourceUIDepend.showCastControlView();
        }
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public void startLoadingAnimation() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            iCastSourceUIDepend.startLoadingAnimation();
        }
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public void stopLoadingAnimation() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            iCastSourceUIDepend.stopLoadingAnimation();
        }
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public boolean canGetSSID() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            return iCastSourceUIDepend.canGetSSID();
        }
        return true;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public boolean canLandscapeExpandControlView() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null && iCastSourceUIDepend.canLandscapeExpandControlView()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public boolean customChangeEpisode() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            return iCastSourceUIDepend.customChangeEpisode();
        }
        return false;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public boolean customChangeResolution() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            return iCastSourceUIDepend.customChangeResolution();
        }
        return false;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public boolean enableHalfControlViewGesture() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null && iCastSourceUIDepend.enableHalfControlViewGesture()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public boolean enableLandscapeControlViewGesture() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null && iCastSourceUIDepend.enableLandscapeControlViewGesture()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public Activity getActivityContext() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            return iCastSourceUIDepend.getActivityContext();
        }
        return null;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public String getAlbumId() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            return iCastSourceUIDepend.getAlbumId();
        }
        return null;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public Rect getControlAnimStartRect() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            return iCastSourceUIDepend.getControlAnimStartRect();
        }
        return null;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public Integer getControlViewParentHeight() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            return iCastSourceUIDepend.getControlViewParentHeight();
        }
        return null;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public Integer getControlViewParentWidth() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            return iCastSourceUIDepend.getControlViewParentWidth();
        }
        return null;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public DanmakuSetting getDanmakuSetting() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            return iCastSourceUIDepend.getDanmakuSetting();
        }
        return null;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public String getFeedbackUrl() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            return iCastSourceUIDepend.getFeedbackUrl();
        }
        return null;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public float getFontScaleValue() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            return iCastSourceUIDepend.getFontScaleValue();
        }
        return 1.0f;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public String getGuideUrl() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            return iCastSourceUIDepend.getGuideUrl();
        }
        return null;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public int getHalfControlStyle() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            return iCastSourceUIDepend.getHalfControlStyle();
        }
        return 0;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public int getHalfControlViewMaxHeight() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            return iCastSourceUIDepend.getHalfControlViewMaxHeight();
        }
        return 239;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public String getHelpUrl() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            return iCastSourceUIDepend.getHelpUrl();
        }
        return null;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public LiveScreenMode getLiveScreenMode() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            return iCastSourceUIDepend.getLiveScreenMode();
        }
        return null;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public View getLoadingAnimationView() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            return iCastSourceUIDepend.getLoadingAnimationView();
        }
        return null;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public IMatchRoomLandScapeAnimCallback getMatchRoomLandScapeAnimCallback() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            return iCastSourceUIDepend.getMatchRoomLandScapeAnimCallback();
        }
        return null;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public int getMaxRoomResolution() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            return iCastSourceUIDepend.getMaxRoomResolution();
        }
        return 0;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public int getOnlySupportXsgConfig() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            return iCastSourceUIDepend.getOnlySupportXsgConfig();
        }
        return -1;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public OptionControlViewInfo getOptionControlViewInfo() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            return iCastSourceUIDepend.getOptionControlViewInfo();
        }
        return null;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public OptionResolutionViewInfo getOptionResolutionViewInfo() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            return iCastSourceUIDepend.getOptionResolutionViewInfo();
        }
        return null;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public OptionSearchViewInfo getOptionSearchViewInfo() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            return iCastSourceUIDepend.getOptionSearchViewInfo();
        }
        return null;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public OptionUrlInfo getOptionUrlInfo() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            return iCastSourceUIDepend.getOptionUrlInfo();
        }
        return null;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public Map<Integer, Object> getOptions() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            return iCastSourceUIDepend.getOptions();
        }
        return null;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public String getReallyVideoId() {
        String reallyVideoId;
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null && (reallyVideoId = iCastSourceUIDepend.getReallyVideoId()) != null) {
            return reallyVideoId;
        }
        return "";
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public OptionResolutionStrategyInfo getResolutionStrategyInfo() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            return iCastSourceUIDepend.getResolutionStrategyInfo();
        }
        return null;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public int getSceneId() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            return iCastSourceUIDepend.getSceneId();
        }
        return 101;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public Long getSearchTimeoutPeriodMobile() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            return iCastSourceUIDepend.getSearchTimeoutPeriodMobile();
        }
        return null;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public Long getSearchTimeoutPeriodWifi() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            return iCastSourceUIDepend.getSearchTimeoutPeriodWifi();
        }
        return null;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public Long getSearchTimeoutPeriodWifiXsg() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            return iCastSourceUIDepend.getSearchTimeoutPeriodWifiXsg();
        }
        return null;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public Long getSearchTimeoutPeriodWifiXsgOnly() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            return iCastSourceUIDepend.getSearchTimeoutPeriodWifiXsgOnly();
        }
        return null;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public Integer getSearchViewTargetHeight() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            return iCastSourceUIDepend.getSearchViewTargetHeight();
        }
        return null;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public HostThemeMode getSystemThemeMode() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            return iCastSourceUIDepend.getSystemThemeMode();
        }
        return null;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public HostThemeMode getThemeMode() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            return iCastSourceUIDepend.getThemeMode();
        }
        return null;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public String getUISettings() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            return iCastSourceUIDepend.getUISettings();
        }
        return null;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public int getUseSupportXsgNewUi() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            return iCastSourceUIDepend.getUseSupportXsgNewUi();
        }
        return -1;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public String getVideoId() {
        String videoId;
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null && (videoId = iCastSourceUIDepend.getVideoId()) != null) {
            return videoId;
        }
        return "";
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public String getXsgLabelBgColor() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            return iCastSourceUIDepend.getXsgLabelBgColor();
        }
        return null;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public String getXsgLabelColor() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            return iCastSourceUIDepend.getXsgLabelColor();
        }
        return null;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public String getXsgLabelText() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            return iCastSourceUIDepend.getXsgLabelText();
        }
        return null;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public boolean hasXsgOnlyResolution() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null && iCastSourceUIDepend.hasXsgOnlyResolution()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public boolean isInAutoPlay() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            return iCastSourceUIDepend.isInAutoPlay();
        }
        return false;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public Boolean isLandscape() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            return iCastSourceUIDepend.isLandscape();
        }
        return null;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public boolean isMatchRoom() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            return iCastSourceUIDepend.isMatchRoom();
        }
        return false;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public Boolean isPad() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            return iCastSourceUIDepend.isPad();
        }
        return null;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public boolean isPaidRoom() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            return iCastSourceUIDepend.isPaidRoom();
        }
        return false;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public boolean isTTStyle() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            return iCastSourceUIDepend.isTTStyle();
        }
        return false;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public Boolean isXsgDeviceShowNotBDLink() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            return iCastSourceUIDepend.isXsgDeviceShowNotBDLink();
        }
        return null;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public boolean landscapeActivitySensorEnable() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            return iCastSourceUIDepend.landscapeActivitySensorEnable();
        }
        return true;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public JSONObject lowSinkDeviceConfig() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            return iCastSourceUIDepend.lowSinkDeviceConfig();
        }
        return null;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public boolean needControlClickEventPassThrough() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            return iCastSourceUIDepend.needControlClickEventPassThrough();
        }
        return false;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public String playerResolution() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            return iCastSourceUIDepend.playerResolution();
        }
        return null;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public int playerType() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            return iCastSourceUIDepend.playerType();
        }
        return -1;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public boolean searchNeedStartControl() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            return iCastSourceUIDepend.searchNeedStartControl();
        }
        return true;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public boolean showHalfControlBackIcon() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            return iCastSourceUIDepend.showHalfControlBackIcon();
        }
        return true;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public boolean showHalfPlayController() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null && iCastSourceUIDepend.showHalfPlayController()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public boolean showLandscapePlayController() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null && iCastSourceUIDepend.showLandscapePlayController()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public boolean showLandscapeSearchMaskBg() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            return iCastSourceUIDepend.showLandscapeSearchMaskBg();
        }
        return false;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public boolean showSelectedDevice() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null && iCastSourceUIDepend.showSelectedDevice()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public boolean supportChangeResolution() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            return iCastSourceUIDepend.supportChangeResolution();
        }
        return true;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public boolean supportEpisode() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            return iCastSourceUIDepend.supportEpisode();
        }
        return false;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public boolean supportFoldMode() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            return iCastSourceUIDepend.supportFoldMode();
        }
        return false;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public boolean supportReconnect() {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            return iCastSourceUIDepend.supportReconnect();
        }
        return false;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public void onContinuousPlaySwitched(boolean z) {
        ICastSourceUIDepend.DefaultImpls.onContinuousPlaySwitched(this, z);
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public void onCtrlViewStatusChanged(int i) {
        ICastSourceUIDepend.DefaultImpls.onCtrlViewStatusChanged(this, i);
    }

    public CastSourceUIDependWrapper(ICastSourceUIDepend iCastSourceUIDepend) {
        this.base = iCastSourceUIDepend;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public void appendLogExtra(JSONObject jSONObject) {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            iCastSourceUIDepend.appendLogExtra(jSONObject);
        }
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public void getPlayInfo(IGetPlayInfoCallback iGetPlayInfoCallback) {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            iCastSourceUIDepend.getPlayInfo(iGetPlayInfoCallback);
        }
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public void onChangeResolution(ResolutionInfo resolutionInfo) {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            iCastSourceUIDepend.onChangeResolution(resolutionInfo);
        }
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public void onEpisodeClick(Activity activity) {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            iCastSourceUIDepend.onEpisodeClick(activity);
        }
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public void onHalfControlPageClose(Context context) {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            iCastSourceUIDepend.onHalfControlPageClose(context);
        }
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public void onPlayStatus(int i) {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            iCastSourceUIDepend.onPlayStatus(i);
        }
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public void onSwitchDeviceClick(boolean z) {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            iCastSourceUIDepend.onSwitchDeviceClick(z);
        }
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public void showHalfControlView(boolean z) {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            iCastSourceUIDepend.showHalfControlView(z);
        }
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public boolean showHostPortraitSearchDialog(View view) {
        return ICastSourceUIDepend.DefaultImpls.showHostPortraitSearchDialog(this, view);
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public ICastLoadingView getHostLoadingView(Context context) {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            return iCastSourceUIDepend.getHostLoadingView(context);
        }
        return null;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public boolean onKeyEvent(KeyEvent keyEvent) {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            return iCastSourceUIDepend.onKeyEvent(keyEvent);
        }
        return false;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public boolean hostShowToast(String str, int i) {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            return iCastSourceUIDepend.hostShowToast(str, i);
        }
        return false;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public boolean openWebPage(Context context, String str) {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            return iCastSourceUIDepend.openWebPage(context, str);
        }
        return false;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public boolean useRouteOutCertIdToIntent(Context context, Intent intent) {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            return iCastSourceUIDepend.useRouteOutCertIdToIntent(context, intent);
        }
        return false;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public void accessibilityAddContent(View view, String str, boolean z) {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            iCastSourceUIDepend.accessibilityAddContent(view, str, z);
        }
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public void onControlPageClose(Context context, boolean z, int i) {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            iCastSourceUIDepend.onControlPageClose(context, z, i);
        }
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public void onControlPageCloseOnStop(Context context, boolean z, int i) {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            iCastSourceUIDepend.onControlPageCloseOnStop(context, z, i);
        }
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public void onDeviceSelected(boolean z, ICastSourceUIDevice iCastSourceUIDevice, ICastSourceUIDevice iCastSourceUIDevice2) {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            iCastSourceUIDepend.onDeviceSelected(z, iCastSourceUIDevice, iCastSourceUIDevice2);
        }
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public void onOpenWebPageClick(String str, boolean z, int i) {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            iCastSourceUIDepend.onOpenWebPageClick(str, z, i);
        }
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public void onResolutionClick(boolean z, Activity activity, ICastSourceUIResolutionCallback iCastSourceUIResolutionCallback) {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            iCastSourceUIDepend.onResolutionClick(z, activity, iCastSourceUIResolutionCallback);
        }
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public void onSearchPageClose(Context context, boolean z, int i) {
        ICastSourceUIDepend iCastSourceUIDepend = this.base;
        if (iCastSourceUIDepend != null) {
            iCastSourceUIDepend.onSearchPageClose(context, z, i);
        }
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public void showConnectFailDialog(Context context, String str, String str2, DialogInterface.OnClickListener onClickListener) {
        ICastSourceUIDepend.DefaultImpls.showConnectFailDialog(this, context, str, str2, onClickListener);
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public void show4KDialog(Context context, String str, ResolutionInfo resolutionInfo, String str2, Function0<Unit> function0, Function2<? super ResolutionInfo, ? super String, Boolean> function2, Function1<? super Boolean, Unit> function1) {
        ICastSourceUIDepend.DefaultImpls.show4KDialog(this, context, str, resolutionInfo, str2, function0, function2, function1);
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public void show4KDialog2XSG(Context context, String str, String str2, ResolutionInfo resolutionInfo, String str3, Function0<Unit> function0, Function2<? super ResolutionInfo, ? super String, Boolean> function2, Function1<? super Boolean, Unit> function1) {
        ICastSourceUIDepend.DefaultImpls.show4KDialog2XSG(this, context, str, str2, resolutionInfo, str3, function0, function2, function1);
    }
}
