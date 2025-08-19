package com.tt.miniapp.component.nativeview.video;

import android.os.Bundle;
import androidx.core.view.MotionEventCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.ad.model.AdType;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.component.Event;
import com.tt.miniapp.video.report.VideoReportLogic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class VideoEvents {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    public enum ControlType {
        PLAY("play"),
        REPLAY("replay"),
        RETRY("retry"),
        PAUSE("pause"),
        FULLSCREEN("fullscreen"),
        MUTE("mute"),
        UNMUTE("unmute"),
        PLAYBACK_RATE("playbackRate"),
        PROGRESS("progress"),
        CASTING("casting"),
        BACK("back"),
        LOCK("lock"),
        UNLOCK("unlock"),
        DEFINITION("definition"),
        MORE("more"),
        GESTURE("gesture");

        public final String controlName;

        public final String getControlName() {
            return this.controlName;
        }

        ControlType(String str) {
            this.controlName = str;
        }
    }

    public static final class OnInternalVideoPlaybackRateListChange extends Event {
        public final JSONArray list;

        @Override // com.tt.miniapp.component.Event
        public boolean autoAddData() {
            return false;
        }

        public final JSONArray getList() {
            return this.list;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnInternalVideoPlaybackRateListChange(JSONArray list) {
            super("onInternalVideoPlaybackRateListChange");
            Intrinsics.checkNotNullParameter(list, "list");
            this.list = list;
        }

        @Override // com.tt.miniapp.component.Event
        public JSONObject toJson(JSONObject jsonObject) throws JSONException {
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            super.toJson(jsonObject);
            jsonObject.put("playbackRateList", this.list);
            return jsonObject;
        }
    }

    public static final class OnOperateVideoFullscreenDivChange extends Event {
        public final boolean enterFullScreen;

        public final boolean getEnterFullScreen() {
            return this.enterFullScreen;
        }

        public OnOperateVideoFullscreenDivChange(boolean z) {
            super("operateVideoFullscreenDivChange");
            this.enterFullScreen = z;
        }

        @Override // com.tt.miniapp.component.Event
        public JSONObject toJson(JSONObject jsonObject) throws JSONException {
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            super.toJson(jsonObject);
            jsonObject.put("fullScreen", this.enterFullScreen);
            return jsonObject;
        }
    }

    public static final class OnVideoAdErrorEvent extends VideoAdEvent {
        public final int code;
        public final String msg;

        public final int getCode() {
            return this.code;
        }

        public final String getMsg() {
            return this.msg;
        }

        @Override // com.tt.miniapp.component.nativeview.video.VideoEvents.VideoAdEvent, com.tt.miniapp.component.Event
        public JSONObject toJson(JSONObject jsonObject) throws JSONException {
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            super.toJson(jsonObject);
            jsonObject.put("errCode", this.code);
            jsonObject.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, this.msg);
            return jsonObject;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnVideoAdErrorEvent(boolean z, int i, String msg) {
            super("onVideoAdError", z);
            Intrinsics.checkNotNullParameter(msg, "msg");
            this.code = i;
            this.msg = msg;
        }
    }

    public static final class OnVideoAdFullscreenChangeEvent extends VideoAdEvent {
        public final boolean isFullscreen;

        public final boolean isFullscreen() {
            return this.isFullscreen;
        }

        @Override // com.tt.miniapp.component.nativeview.video.VideoEvents.VideoAdEvent, com.tt.miniapp.component.Event
        public JSONObject toJson(JSONObject jsonObject) throws JSONException {
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            super.toJson(jsonObject);
            jsonObject.put("fullscreen", this.isFullscreen);
            return jsonObject;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnVideoAdFullscreenChangeEvent(String name, boolean z, boolean z2) {
            super(name, z);
            Intrinsics.checkNotNullParameter(name, "name");
            this.isFullscreen = z2;
        }
    }

    public static final class OnVideoAdVisibilityChangeEvent extends VideoAdEvent {
        public final boolean hidden;

        public final boolean getHidden() {
            return this.hidden;
        }

        @Override // com.tt.miniapp.component.nativeview.video.VideoEvents.VideoAdEvent, com.tt.miniapp.component.Event
        public JSONObject toJson(JSONObject jsonObject) throws JSONException {
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            super.toJson(jsonObject);
            jsonObject.put("hidden", this.hidden);
            return jsonObject;
        }

        public OnVideoAdVisibilityChangeEvent(boolean z, boolean z2) {
            super("onStuffOverVideoVisibilityShouldChange", z);
            this.hidden = z2;
        }
    }

    /* loaded from: classes30.dex */
    public static final class OnVideoBufferProgress extends Event {
        public final int percent;

        public final int getPercent() {
            return this.percent;
        }

        public OnVideoBufferProgress(int i) {
            super("onVideoBufferProgress");
            this.percent = i;
        }

        @Override // com.tt.miniapp.component.Event
        public JSONObject toJson(JSONObject jsonObject) throws JSONException {
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            super.toJson(jsonObject);
            jsonObject.put("buffered", this.percent);
            return jsonObject;
        }
    }

    public static final class OnVideoControlTap extends Event {
        public final ControlType type;

        public final ControlType getType() {
            return this.type;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnVideoControlTap(ControlType type) {
            super("onVideoControlTap");
            Intrinsics.checkNotNullParameter(type, "type");
            this.type = type;
        }

        @Override // com.tt.miniapp.component.Event
        public JSONObject toJson(JSONObject jsonObject) throws JSONException {
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            super.toJson(jsonObject);
            jsonObject.put("controlType", this.type.getControlName());
            return jsonObject;
        }
    }

    /* loaded from: classes30.dex */
    public static final class OnVideoControlsToggle extends Event {
        public final boolean visible;

        public final boolean getVisible() {
            return this.visible;
        }

        public OnVideoControlsToggle(boolean z) {
            super("onVideoControlsToggle");
            this.visible = z;
        }

        @Override // com.tt.miniapp.component.Event
        public JSONObject toJson(JSONObject jsonObject) throws JSONException {
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            super.toJson(jsonObject);
            jsonObject.put("show", this.visible);
            return jsonObject;
        }
    }

    public static final class OnVideoDefinitionChange extends Event {
        public final String definition;
        public final String type;

        public final String getDefinition() {
            return this.definition;
        }

        public final String getType() {
            return this.type;
        }

        @Override // com.tt.miniapp.component.Event
        public JSONObject toJson(JSONObject jsonObject) throws JSONException {
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            super.toJson(jsonObject);
            jsonObject.put("name", this.definition);
            jsonObject.put("type", this.type);
            return jsonObject;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnVideoDefinitionChange(String definition, String type) {
            super("onVideoDefinitionItemChange");
            Intrinsics.checkNotNullParameter(definition, "definition");
            Intrinsics.checkNotNullParameter(type, "type");
            this.definition = definition;
            this.type = type;
        }
    }

    public static final class OnVideoError extends Event {
        public final int errCode;
        public final String errMsg;
        public final String errType;

        public final int getErrCode() {
            return this.errCode;
        }

        public final String getErrMsg() {
            return this.errMsg;
        }

        public final String getErrType() {
            return this.errType;
        }

        @Override // com.tt.miniapp.component.Event
        public JSONObject toJson(JSONObject jsonObject) throws JSONException {
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            super.toJson(jsonObject);
            jsonObject.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, this.errMsg);
            jsonObject.put("errorCode", this.errCode);
            jsonObject.put("errorType", this.errType);
            return jsonObject;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnVideoError(String errMsg, int i, String errType) {
            super("onVideoError");
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            Intrinsics.checkNotNullParameter(errType, "errType");
            this.errMsg = errMsg;
            this.errCode = i;
            this.errType = errType;
        }
    }

    /* loaded from: classes30.dex */
    public static final class OnVideoFirstFrame extends Event {
        public final long timestamp;

        @Override // com.tt.miniapp.component.Event
        public boolean autoAddData() {
            return false;
        }

        public final long getTimestamp() {
            return this.timestamp;
        }

        public OnVideoFirstFrame(long j) {
            super("onVideoFirstFrame");
            this.timestamp = j;
        }

        @Override // com.tt.miniapp.component.Event
        public JSONObject toJson(JSONObject jsonObject) throws JSONException {
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            super.toJson(jsonObject);
            jsonObject.put("timestamp", this.timestamp);
            return jsonObject;
        }
    }

    public static final class OnVideoFullscreenChange extends Event {
        public final int direction;
        public final boolean isFullscreen;

        public final int getDirection() {
            return this.direction;
        }

        public final boolean isFullscreen() {
            return this.isFullscreen;
        }

        @Override // com.tt.miniapp.component.Event
        public JSONObject toJson(JSONObject jsonObject) throws JSONException {
            String str;
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            super.toJson(jsonObject);
            jsonObject.put("fullScreen", this.isFullscreen);
            int i = this.direction;
            if (i != 0 && i != 8) {
                str = "vertical";
            } else {
                str = "horizontal";
            }
            jsonObject.put("direction", str);
            return jsonObject;
        }

        public OnVideoFullscreenChange(boolean z, int i) {
            super("onVideoFullScreenChange");
            this.isFullscreen = z;
            this.direction = i;
        }
    }

    public static final class OnVideoLoadedMetaData extends Event {
        public final JSONObject data;

        public final JSONObject getData() {
            return this.data;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnVideoLoadedMetaData(JSONObject data) {
            super("onVideoLoadedMetaData");
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
        }

        @Override // com.tt.miniapp.component.Event
        public JSONObject toJson(JSONObject jsonObject) {
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            JSONObject jSONObject = this.data;
            super.toJson(jSONObject);
            return jSONObject;
        }
    }

    public static final class OnVideoLogicEvent extends Event {
        public static final Companion Companion = new Companion();
        public final Action action;
        public Bundle data;
        public final long time;

        public enum Action {
            START_BY_SETUP,
            START_BY_SEEK_COMPLETE,
            START_BY_UI_CONTROLS_OR_GESTURE,
            START_BY_CAST_DIALOG_CLOSE,
            START_BY_OPERATE_CONTEXT,
            START_BY_AD_PRE,
            START_BY_AD_POST,
            RESUME_BY_PAGE,
            RESUME_BY_BG_PLAY,
            START_BY_FLOAT_WINDOW,
            PAUSE_BY_PAGE,
            PAUSE_BY_OPERATE_CONTEXT,
            PAUSE_BY_BECOMING_NOISY,
            PAUSE_BY_VISIBILITY_HIDE,
            PAUSE_BY_SEEK_COMPLETE,
            PAUSE_BY_LOSS_AUDIO_FOCUS,
            PAUSE_BY_POSTER_RENDERED,
            PAUSE_BY_RENDER_START_CALLBACK,
            PAUSE_BY_RENDER_START_AD_CALLBACK,
            PAUSE_BY_UI_CONTROLS_OR_GESTURE,
            PAUSE_BY_CAST_DIALOG_SHOW,
            PAUSE_BY_BG_PLAY_CLOSE,
            PAUSE_BY_AD_PRE,
            PAUSE_BY_AD_POST,
            STOP_BY_OPERATE_CONTEXT,
            STOP_BY_DURATION,
            SEEK_BY_OPERATE_CONTEXT,
            SEEK_BY_STOP,
            SEEK_BY_UI_CONTROL_OR_GESTURE,
            SEEK_BY_CREATE_NEW_TEXTURE_VIEW,
            SET_MUTE_BY_SETUP,
            SET_MUTE_BY_RECOVER_AFTER_PREPARE_COVER,
            SET_MUTE_BY_UI_CONTROLS,
            SHOW_CAST_DEVICES_DIALOG_BY_UI_CONTROLS,
            SET_SPEED_BY_UI_CONTROLS,
            SET_SPEED_BY_OPERATE_CONTEXT,
            ENTER_FULLSCREEN_BY_UI_CONTROLS,
            ENTER_FULLSCREEN_BY_OPERATE_CONTEXT,
            EXIT_FULLSCREEN_BY_UI_CONTROLS,
            EXIT_FULLSCREEN_BY_BACK_BUTTON,
            EXIT_FULLSCREEN_BY_OPERATE_CONTEXT,
            EXIT_FULLSCREEN_BY_DESTROY,
            EXIT_FULLSCREEN_BY_LOGIC,
            EXIT_FULLSCREEN_BY_CLICK_MORE
        }

        public static final class Companion {
        }

        public final Action getAction() {
            return this.action;
        }

        public final Bundle getData() {
            return this.data;
        }

        public final long getTime() {
            return this.time;
        }

        public final void setData(Bundle bundle) {
            this.data = bundle;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnVideoLogicEvent(Action action) {
            super("logic_action");
            Intrinsics.checkNotNullParameter(action, "action");
            this.action = action;
            this.time = System.currentTimeMillis();
        }
    }

    public static final class OnVideoMute extends Event {
        public final boolean isMute;

        public final boolean isMute() {
            return this.isMute;
        }

        public OnVideoMute(boolean z) {
            super("onVideoMute");
            this.isMute = z;
        }

        @Override // com.tt.miniapp.component.Event
        public JSONObject toJson(JSONObject jsonObject) throws JSONException {
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            super.toJson(jsonObject);
            jsonObject.put("isMuted", this.isMute);
            return jsonObject;
        }
    }

    public static final class OnVideoPlay extends Event {
        public final VideoReportLogic reportVideo;

        public final VideoReportLogic getReportVideo() {
            return this.reportVideo;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnVideoPlay(VideoReportLogic reportVideo) {
            super("onVideoPlay");
            Intrinsics.checkNotNullParameter(reportVideo, "reportVideo");
            this.reportVideo = reportVideo;
        }
    }

    /* loaded from: classes30.dex */
    public static final class OnVideoPlaybackRate extends Event {
        public final float playbackRate;

        public final float getPlaybackRate() {
            return this.playbackRate;
        }

        public OnVideoPlaybackRate(float f) {
            super("onVideoPlaybackRate");
            this.playbackRate = f;
        }

        @Override // com.tt.miniapp.component.Event
        public JSONObject toJson(JSONObject jsonObject) throws JSONException {
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            super.toJson(jsonObject);
            jsonObject.put("playbackRate", Float.valueOf(this.playbackRate));
            return jsonObject;
        }
    }

    public static final class OnVideoPlaybackRateListChange extends Event {
        public final JSONArray list;

        @Override // com.tt.miniapp.component.Event
        public boolean autoAddData() {
            return false;
        }

        public final JSONArray getList() {
            return this.list;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnVideoPlaybackRateListChange(JSONArray list) {
            super("onVideoPlaybackRateListChange");
            Intrinsics.checkNotNullParameter(list, "list");
            this.list = list;
        }

        @Override // com.tt.miniapp.component.Event
        public JSONObject toJson(JSONObject jsonObject) throws JSONException {
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            super.toJson(jsonObject);
            jsonObject.put("playbackRateList", this.list);
            return jsonObject;
        }
    }

    public static final class OnVideoPosterLoad extends Event {
        public final String status;
        public final long timestamp;

        @Override // com.tt.miniapp.component.Event
        public boolean autoAddData() {
            return false;
        }

        public final String getStatus() {
            return this.status;
        }

        public final long getTimestamp() {
            return this.timestamp;
        }

        @Override // com.tt.miniapp.component.Event
        public JSONObject toJson(JSONObject jsonObject) throws JSONException {
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            super.toJson(jsonObject);
            jsonObject.put("timestamp", this.timestamp);
            jsonObject.put("status", this.status);
            return jsonObject;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnVideoPosterLoad(String status, long j) {
            super("onPosterLoad");
            Intrinsics.checkNotNullParameter(status, "status");
            this.status = status;
            this.timestamp = j;
        }
    }

    /* loaded from: classes30.dex */
    public static final class OnVideoProgress extends Event {
        public final int percent;

        public final int getPercent() {
            return this.percent;
        }

        public OnVideoProgress(int i) {
            super("onVideoProgress");
            this.percent = i;
        }

        @Override // com.tt.miniapp.component.Event
        public JSONObject toJson(JSONObject jsonObject) throws JSONException {
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            super.toJson(jsonObject);
            jsonObject.put("buffered", this.percent);
            return jsonObject;
        }
    }

    /* loaded from: classes30.dex */
    public static final class OnVideoSeekComplete extends Event {
        public final long positionInMs;

        public final long getPositionInMs() {
            return this.positionInMs;
        }

        public OnVideoSeekComplete(long j) {
            super("onVideoSeekComplete");
            this.positionInMs = j;
        }

        @Override // com.tt.miniapp.component.Event
        public JSONObject toJson(JSONObject jsonObject) throws JSONException {
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            super.toJson(jsonObject);
            jsonObject.put("position", this.positionInMs);
            return jsonObject;
        }
    }

    public static final class OnVideoSizeChanged extends Event {
        public final int height;
        public final int sampleHeight;
        public final int sampleWidth;
        public final String videoId;
        public final int width;

        public final int getHeight() {
            return this.height;
        }

        public final int getSampleHeight() {
            return this.sampleHeight;
        }

        public final int getSampleWidth() {
            return this.sampleWidth;
        }

        public final String getVideoId() {
            return this.videoId;
        }

        public final int getWidth() {
            return this.width;
        }

        @Override // com.tt.miniapp.component.Event
        public JSONObject toJson(JSONObject jsonObject) throws JSONException {
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            super.toJson(jsonObject);
            jsonObject.put("videoId", this.videoId);
            jsonObject.put("width", this.width);
            jsonObject.put("height", this.height);
            return jsonObject;
        }

        public OnVideoSizeChanged(String str, int i, int i2, int i3, int i4) {
            super("onVideoSizeChanged");
            this.videoId = str;
            this.width = i;
            this.height = i2;
            this.sampleWidth = i3;
            this.sampleHeight = i4;
        }
    }

    /* loaded from: classes30.dex */
    public static final class OnVideoSuperResolutionResultChange extends Event {
        public final boolean enable;
        public final int errCode;
        public final String errMsg;

        public final boolean getEnable() {
            return this.enable;
        }

        public final int getErrCode() {
            return this.errCode;
        }

        public final String getErrMsg() {
            return this.errMsg;
        }

        @Override // com.tt.miniapp.component.Event
        public JSONObject toJson(JSONObject jsonObject) throws JSONException {
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            super.toJson(jsonObject);
            jsonObject.put("enable", this.enable);
            jsonObject.put("errCode", this.errCode);
            jsonObject.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, this.errMsg);
            return jsonObject;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnVideoSuperResolutionResultChange(boolean z, int i, String errMsg) {
            super("onVideoSuperResolutionResultChange");
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            this.enable = z;
            this.errCode = i;
            this.errMsg = errMsg;
        }
    }

    public static final class OnVideoTimeUpdate extends Event {
        public final int current;
        public final int duration;

        public final int getCurrent() {
            return this.current;
        }

        public final int getDuration() {
            return this.duration;
        }

        @Override // com.tt.miniapp.component.Event
        public JSONObject toJson(JSONObject jsonObject) throws JSONException {
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            super.toJson(jsonObject);
            jsonObject.put("currentTime", this.current);
            jsonObject.put("duration", this.duration);
            return jsonObject;
        }

        public OnVideoTimeUpdate(int i, int i2) {
            super("onVideoTimeUpdate");
            this.current = i;
            this.duration = i2;
        }
    }

    public static abstract class VideoAdEvent extends Event {
        public final boolean isPreRollAd;

        public final boolean isPreRollAd() {
            return this.isPreRollAd;
        }

        @Override // com.tt.miniapp.component.Event
        public JSONObject toJson(JSONObject jsonObject) throws JSONException {
            AdType adType;
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            super.toJson(jsonObject);
            if (this.isPreRollAd) {
                adType = AdType.APP_VIDEO_PATCH_AD_PRE;
            } else {
                adType = AdType.APP_VIDEO_PATCH_AD_POST;
            }
            jsonObject.put("adType", adType.getStrType());
            return jsonObject;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VideoAdEvent(String name, boolean z) {
            super(name);
            Intrinsics.checkNotNullParameter(name, "name");
            this.isPreRollAd = z;
        }
    }

    /* loaded from: classes30.dex */
    public static final class OnVideoCloseBackground extends Event {
        public OnVideoCloseBackground() {
            super("onVideoCloseBackground");
        }
    }

    public static final class OnVideoEnded extends Event {
        public OnVideoEnded() {
            super("onVideoEnded");
        }
    }

    public static final class OnVideoEnterBackground extends Event {
        public OnVideoEnterBackground() {
            super("onVideoEnterBackground");
        }
    }

    public static final class OnVideoExitFullscreenChange extends Event {
        public OnVideoExitFullscreenChange() {
            super("onVideoExitFullScreen");
        }
    }

    /* loaded from: classes30.dex */
    public static final class OnVideoLeaveBackground extends Event {
        public OnVideoLeaveBackground() {
            super("onVideoLeaveBackground");
        }
    }

    public static final class OnVideoPause extends Event {
        public OnVideoPause() {
            super("onVideoPause");
        }
    }

    public static final class OnVideoPrepared extends Event {
        public OnVideoPrepared() {
            super("onVideoPrepared");
        }
    }

    public static final class OnVideoRequestFullscreenChange extends Event {
        public OnVideoRequestFullscreenChange() {
            super("onVideoRequestFullScreen");
        }
    }

    public static final class OnVideoUsePrerender extends Event {
        public OnVideoUsePrerender() {
            super("onVideoUsePrerender");
        }
    }

    public static final class OnVideoWaiting extends Event {
        public OnVideoWaiting() {
            super("onVideoWaiting");
        }
    }

    public static final class OnVideoAdCloseEvent extends VideoAdEvent {
        public OnVideoAdCloseEvent(boolean z) {
            super("onVideoAdClose", z);
        }
    }

    public static final class OnVideoAdEndEvent extends VideoAdEvent {
        public OnVideoAdEndEvent(boolean z) {
            super("onVideoAdEnded", z);
        }
    }

    public static final class OnVideoAdLoadEvent extends VideoAdEvent {
        public OnVideoAdLoadEvent(boolean z) {
            super("onVideoAdLoad", z);
        }
    }

    public static final class OnVideoAdStartEvent extends VideoAdEvent {
        public OnVideoAdStartEvent(boolean z) {
            super("onVideoAdStart", z);
        }
    }

    public static final class EventFilter {
        public OnVideoLogicEvent lastLogicPauseEvent;
        public OnVideoLogicEvent lastLogicPlayEvent;
        public OnVideoLogicEvent lastLogicSeekEvent;
        public OnVideoLogicEvent lastLogicSetMuteEvent;
        public OnVideoLogicEvent lastLogicStopEvent;

        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[OnVideoLogicEvent.Action.values().length];
                try {
                    iArr[OnVideoLogicEvent.Action.PAUSE_BY_POSTER_RENDERED.ordinal()] = 1;
                } catch (NoSuchFieldError e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.vi.VideoEvents$EventFilter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[OnVideoLogicEvent.Action.PAUSE_BY_AD_POST.ordinal()] = 2;
                } catch (NoSuchFieldError e2) {
                    CatcherTrace.reportThrowable(e2, "c.tt.m.com3.na.vi.VideoEvents$EventFilter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[OnVideoLogicEvent.Action.PAUSE_BY_AD_PRE.ordinal()] = 3;
                } catch (NoSuchFieldError e3) {
                    CatcherTrace.reportThrowable(e3, "c.tt.m.com3.na.vi.VideoEvents$EventFilter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[OnVideoLogicEvent.Action.PAUSE_BY_BECOMING_NOISY.ordinal()] = 4;
                } catch (NoSuchFieldError e4) {
                    CatcherTrace.reportThrowable(e4, "c.tt.m.com3.na.vi.VideoEvents$EventFilter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[OnVideoLogicEvent.Action.PAUSE_BY_LOSS_AUDIO_FOCUS.ordinal()] = 5;
                } catch (NoSuchFieldError e5) {
                    CatcherTrace.reportThrowable(e5, "c.tt.m.com3.na.vi.VideoEvents$EventFilter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[OnVideoLogicEvent.Action.PAUSE_BY_OPERATE_CONTEXT.ordinal()] = 6;
                } catch (NoSuchFieldError e6) {
                    CatcherTrace.reportThrowable(e6, "c.tt.m.com3.na.vi.VideoEvents$EventFilter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[OnVideoLogicEvent.Action.PAUSE_BY_PAGE.ordinal()] = 7;
                } catch (NoSuchFieldError e7) {
                    CatcherTrace.reportThrowable(e7, "c.tt.m.com3.na.vi.VideoEvents$EventFilter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[OnVideoLogicEvent.Action.PAUSE_BY_SEEK_COMPLETE.ordinal()] = 8;
                } catch (NoSuchFieldError e8) {
                    CatcherTrace.reportThrowable(e8, "c.tt.m.com3.na.vi.VideoEvents$EventFilter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[OnVideoLogicEvent.Action.PAUSE_BY_UI_CONTROLS_OR_GESTURE.ordinal()] = 9;
                } catch (NoSuchFieldError e9) {
                    CatcherTrace.reportThrowable(e9, "c.tt.m.com3.na.vi.VideoEvents$EventFilter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[OnVideoLogicEvent.Action.PAUSE_BY_VISIBILITY_HIDE.ordinal()] = 10;
                } catch (NoSuchFieldError e10) {
                    CatcherTrace.reportThrowable(e10, "c.tt.m.com3.na.vi.VideoEvents$EventFilter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[OnVideoLogicEvent.Action.PAUSE_BY_RENDER_START_CALLBACK.ordinal()] = 11;
                } catch (NoSuchFieldError e11) {
                    CatcherTrace.reportThrowable(e11, "c.tt.m.com3.na.vi.VideoEvents$EventFilter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[OnVideoLogicEvent.Action.PAUSE_BY_RENDER_START_AD_CALLBACK.ordinal()] = 12;
                } catch (NoSuchFieldError e12) {
                    CatcherTrace.reportThrowable(e12, "c.tt.m.com3.na.vi.VideoEvents$EventFilter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[OnVideoLogicEvent.Action.START_BY_SEEK_COMPLETE.ordinal()] = 13;
                } catch (NoSuchFieldError e13) {
                    CatcherTrace.reportThrowable(e13, "c.tt.m.com3.na.vi.VideoEvents$EventFilter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[OnVideoLogicEvent.Action.START_BY_UI_CONTROLS_OR_GESTURE.ordinal()] = 14;
                } catch (NoSuchFieldError e14) {
                    CatcherTrace.reportThrowable(e14, "c.tt.m.com3.na.vi.VideoEvents$EventFilter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[OnVideoLogicEvent.Action.START_BY_SETUP.ordinal()] = 15;
                } catch (NoSuchFieldError e15) {
                    CatcherTrace.reportThrowable(e15, "c.tt.m.com3.na.vi.VideoEvents$EventFilter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[OnVideoLogicEvent.Action.START_BY_AD_POST.ordinal()] = 16;
                } catch (NoSuchFieldError e16) {
                    CatcherTrace.reportThrowable(e16, "c.tt.m.com3.na.vi.VideoEvents$EventFilter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[OnVideoLogicEvent.Action.START_BY_AD_PRE.ordinal()] = 17;
                } catch (NoSuchFieldError e17) {
                    CatcherTrace.reportThrowable(e17, "c.tt.m.com3.na.vi.VideoEvents$EventFilter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[OnVideoLogicEvent.Action.START_BY_OPERATE_CONTEXT.ordinal()] = 18;
                } catch (NoSuchFieldError e18) {
                    CatcherTrace.reportThrowable(e18, "c.tt.m.com3.na.vi.VideoEvents$EventFilter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[OnVideoLogicEvent.Action.SEEK_BY_OPERATE_CONTEXT.ordinal()] = 19;
                } catch (NoSuchFieldError e19) {
                    CatcherTrace.reportThrowable(e19, "c.tt.m.com3.na.vi.VideoEvents$EventFilter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[OnVideoLogicEvent.Action.SEEK_BY_STOP.ordinal()] = 20;
                } catch (NoSuchFieldError e20) {
                    CatcherTrace.reportThrowable(e20, "c.tt.m.com3.na.vi.VideoEvents$EventFilter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[OnVideoLogicEvent.Action.SEEK_BY_UI_CONTROL_OR_GESTURE.ordinal()] = 21;
                } catch (NoSuchFieldError e21) {
                    CatcherTrace.reportThrowable(e21, "c.tt.m.com3.na.vi.VideoEvents$EventFilter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[OnVideoLogicEvent.Action.STOP_BY_OPERATE_CONTEXT.ordinal()] = 22;
                } catch (NoSuchFieldError e22) {
                    CatcherTrace.reportThrowable(e22, "c.tt.m.com3.na.vi.VideoEvents$EventFilter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[OnVideoLogicEvent.Action.STOP_BY_DURATION.ordinal()] = 23;
                } catch (NoSuchFieldError e23) {
                    CatcherTrace.reportThrowable(e23, "c.tt.m.com3.na.vi.VideoEvents$EventFilter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[OnVideoLogicEvent.Action.SET_MUTE_BY_SETUP.ordinal()] = 24;
                } catch (NoSuchFieldError e24) {
                    CatcherTrace.reportThrowable(e24, "c.tt.m.com3.na.vi.VideoEvents$EventFilter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[OnVideoLogicEvent.Action.SET_MUTE_BY_UI_CONTROLS.ordinal()] = 25;
                } catch (NoSuchFieldError e25) {
                    CatcherTrace.reportThrowable(e25, "c.tt.m.com3.na.vi.VideoEvents$EventFilter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[OnVideoLogicEvent.Action.SET_MUTE_BY_RECOVER_AFTER_PREPARE_COVER.ordinal()] = 26;
                } catch (NoSuchFieldError e26) {
                    CatcherTrace.reportThrowable(e26, "c.tt.m.com3.na.vi.VideoEvents$EventFilter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public final boolean filterEvent(VideoView videoView, Event event) {
            OnVideoLogicEvent onVideoLogicEvent;
            OnVideoLogicEvent.Action action;
            Intrinsics.checkNotNullParameter(videoView, "videoView");
            Intrinsics.checkNotNullParameter(event, "event");
            if (event instanceof OnVideoLogicEvent) {
                OnVideoLogicEvent onVideoLogicEvent2 = (OnVideoLogicEvent) event;
                switch (WhenMappings.$EnumSwitchMapping$0[onVideoLogicEvent2.getAction().ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        this.lastLogicPauseEvent = onVideoLogicEvent2;
                        return true;
                    case 13:
                    case 14:
                    case 15:
                    case 16:
                    case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                    case 18:
                        this.lastLogicPlayEvent = onVideoLogicEvent2;
                        return true;
                    case 19:
                    case 20:
                    case 21:
                        this.lastLogicSeekEvent = onVideoLogicEvent2;
                        return true;
                    case MotionEventCompat.AXIS_GAS /* 22 */:
                    case MotionEventCompat.AXIS_BRAKE /* 23 */:
                        this.lastLogicStopEvent = onVideoLogicEvent2;
                        return true;
                    case 24:
                    case MotionEventCompat.AXIS_TILT /* 25 */:
                    case 26:
                        this.lastLogicSetMuteEvent = onVideoLogicEvent2;
                        return true;
                }
            }
            if (event instanceof OnVideoPlay) {
                if (videoView.getVideoController().isNeedAutoPause()) {
                    return false;
                }
                OnVideoLogicEvent onVideoLogicEvent3 = this.lastLogicPlayEvent;
                if (onVideoLogicEvent3 != null && VideoEventsKt.isTimeInValid(onVideoLogicEvent3)) {
                    OnVideoLogicEvent onVideoLogicEvent4 = this.lastLogicPlayEvent;
                    Boolean boolValueOf = null;
                    if (onVideoLogicEvent4 != null) {
                        action = onVideoLogicEvent4.getAction();
                    } else {
                        action = null;
                    }
                    if (action == OnVideoLogicEvent.Action.START_BY_SEEK_COMPLETE) {
                        OnVideoLogicEvent onVideoLogicEvent5 = this.lastLogicPlayEvent;
                        Intrinsics.checkNotNull(onVideoLogicEvent5);
                        Bundle data = onVideoLogicEvent5.getData();
                        if (data != null) {
                            boolValueOf = Boolean.valueOf(data.getBoolean("needPauseAfterSeek"));
                        }
                        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                            return false;
                        }
                    }
                }
            } else if (event instanceof OnVideoPause) {
                OnVideoLogicEvent onVideoLogicEvent6 = this.lastLogicPauseEvent;
                if (onVideoLogicEvent6 != null && VideoEventsKt.isTimeInValid(onVideoLogicEvent6)) {
                    OnVideoLogicEvent onVideoLogicEvent7 = this.lastLogicPauseEvent;
                    Intrinsics.checkNotNull(onVideoLogicEvent7);
                    int i = WhenMappings.$EnumSwitchMapping$0[onVideoLogicEvent7.getAction().ordinal()];
                    if (i != 1 && i != 11 && i != 12) {
                        return true;
                    }
                    return false;
                }
            } else if (event instanceof OnVideoSeekComplete) {
                OnVideoLogicEvent onVideoLogicEvent8 = this.lastLogicSeekEvent;
                if (onVideoLogicEvent8 != null && VideoEventsKt.isTimeInValid(onVideoLogicEvent8)) {
                    OnVideoLogicEvent onVideoLogicEvent9 = this.lastLogicSeekEvent;
                    Intrinsics.checkNotNull(onVideoLogicEvent9);
                    if (onVideoLogicEvent9.getAction() == OnVideoLogicEvent.Action.SEEK_BY_STOP) {
                        return false;
                    }
                }
            } else if ((event instanceof OnVideoMute) && (onVideoLogicEvent = this.lastLogicSetMuteEvent) != null && VideoEventsKt.isTimeInValid(onVideoLogicEvent)) {
                OnVideoLogicEvent onVideoLogicEvent10 = this.lastLogicSetMuteEvent;
                Intrinsics.checkNotNull(onVideoLogicEvent10);
                if (onVideoLogicEvent10.getAction() != OnVideoLogicEvent.Action.SET_MUTE_BY_UI_CONTROLS) {
                    return false;
                }
            }
            return true;
        }
    }
}
