package com.ss.android.excitingvideo.video;

import X.C19585411dB;
import X.C19809912Vy;
import X.C3211016g;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.excitingvideo.log.AdLog;
import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.excitingvideo.monitor.ExcitingSdkMonitorUtils;
import com.ss.android.excitingvideo.track.TrackerManager;
import java.util.Set;
import kotlin.text.Regex;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class VideoPlayerEvent {
    public int mEnterFrom;
    public String mEventTag;
    public boolean mHasCalledPlay;
    public boolean mHasComplete;
    public boolean mHasPlayEffective;
    public boolean mHasPlayEffectiveStatus;
    public boolean mHasPlayed;
    public boolean mIsDynamic;
    public long mLoadStartTime;
    public int mPlayPauseTime;
    public int mPlayTimes;
    public VideoAd mVideoAd;

    public void onLoadFinish() {
        VideoAd videoAd = this.mVideoAd;
        if (videoAd == null) {
            return;
        }
        videoAd.getMonitorParams().setPlayStatus(6);
        AdLog.Log log = AdLog.get(this.mVideoAd);
        log.tag(this.mEventTag);
        log.label("load_finish");
        log.isDynamicStyle(this.mIsDynamic);
        log.adExtraData("load_status", "load_success");
        log.adExtraData("load_time", Long.valueOf(System.currentTimeMillis() - this.mLoadStartTime));
        log.sendV1();
    }

    public void onLoadStart() {
        if (this.mVideoAd == null) {
            return;
        }
        this.mLoadStartTime = System.currentTimeMillis();
        this.mVideoAd.getMonitorParams().setPlayStatus(2);
        this.mVideoAd.getMonitorParams().setPlayDurationStatus(1);
        AdLog.Log log = AdLog.get(this.mVideoAd);
        log.tag(this.mEventTag);
        log.label("load_start");
        log.isDynamicStyle(this.mIsDynamic);
        log.sendV1();
    }

    public void onPlayContinue() {
        VideoAd videoAd = this.mVideoAd;
        if (videoAd == null) {
            return;
        }
        videoAd.getMonitorParams().setPlayStatus(3);
        AdLog.Log log = AdLog.get(this.mVideoAd);
        log.tag(this.mEventTag);
        log.label("play_continue");
        log.isDynamicStyle(this.mIsDynamic);
        log.param(getVideoAdExtra(this.mPlayPauseTime, false));
        log.sendV1();
    }

    public void onPlayOver() {
        VideoAd videoAd = this.mVideoAd;
        if (videoAd == null) {
            return;
        }
        this.mHasComplete = true;
        videoAd.getMonitorParams().setPlayDurationStatus(4);
        if (!this.mVideoAd.getPlayOverTrackUrl().isEmpty()) {
            VideoAd videoAd2 = this.mVideoAd;
            TrackerManager.sendPlayOver(videoAd2, videoAd2.getPlayOverTrackUrl());
        }
        AdLog.Log log = AdLog.get(this.mVideoAd);
        log.tag(this.mEventTag);
        log.label("play_over");
        log.isDynamicStyle(this.mIsDynamic);
        log.param(getVideoAdExtra(0, true));
        log.sendV1();
    }

    public void onPlay() {
        Set setLIZ;
        Set setLIZ2;
        this.mPlayTimes++;
        Regex regex = C19809912Vy.LIZ;
        int rit = this.mVideoAd.getRit();
        C3211016g c3211016g = C19585411dB.LIZ.get();
        boolean z = false;
        if ((c3211016g != null && c3211016g.LIZIZ()) || ((setLIZ = C19809912Vy.LIZ()) != null && !setLIZ.isEmpty() && (setLIZ2 = C19809912Vy.LIZ()) != null && setLIZ2.contains(Integer.valueOf(rit)))) {
            z = true;
        }
        VideoAd videoAd = this.mVideoAd;
        if (videoAd != null && this.mHasCalledPlay) {
            videoAd.getMonitorParams().setPlayStatus(3);
            this.mVideoAd.getMonitorParams().setPlayDurationStatus(2);
            if (this.mHasPlayed) {
                if (this.mHasComplete) {
                    if (z) {
                        AdLog.Log log = AdLog.get(this.mVideoAd);
                        log.tag(this.mEventTag);
                        log.label("play");
                        log.isDynamicStyle(this.mIsDynamic);
                        log.adExtraData("play_order", Integer.valueOf(this.mPlayTimes));
                        log.sendV1();
                    } else {
                        AdLog.Log log2 = AdLog.get(this.mVideoAd);
                        log2.tag(this.mEventTag);
                        log2.label("replay");
                        log2.isDynamicStyle(this.mIsDynamic);
                        log2.sendV1();
                    }
                }
            } else {
                this.mHasPlayed = true;
                if (!this.mVideoAd.getPlayTrackUrl().isEmpty()) {
                    VideoAd videoAd2 = this.mVideoAd;
                    TrackerManager.sendPlay(videoAd2, videoAd2.getPlayTrackUrl());
                }
                if (z) {
                    AdLog.Log log3 = AdLog.get(this.mVideoAd);
                    log3.tag(this.mEventTag);
                    log3.label("play");
                    log3.isDynamicStyle(this.mIsDynamic);
                    log3.adExtraData("play_order", Integer.valueOf(this.mPlayTimes));
                    log3.sendV1();
                } else {
                    AdLog.Log log4 = AdLog.get(this.mVideoAd);
                    log4.tag(this.mEventTag);
                    log4.label("play");
                    log4.isDynamicStyle(this.mIsDynamic);
                    log4.sendV1();
                }
            }
            if (this.mVideoAd.getMonitorParams().getBitRateResult() != null) {
                VideoAd videoAd3 = this.mVideoAd;
                ExcitingSdkMonitorUtils.monitorVideoBitRateSelect(videoAd3, videoAd3.getMonitorParams().getBitRateResult(), this.mEnterFrom);
            }
        }
    }

    public void setCalledPlay(boolean z) {
        this.mHasCalledPlay = z;
    }

    public void setEventTag(String str) {
        this.mEventTag = str;
    }

    public void monitorPlayComplete(int i) throws JSONException {
        ExcitingSdkMonitorUtils.monitorVideoPlayEffective(this.mVideoAd, this.mHasPlayed, this.mHasComplete, i, this.mEnterFrom, this.mIsDynamic);
    }

    public void onBufferEnd(int i) {
        VideoAd videoAd = this.mVideoAd;
        if (videoAd != null) {
            videoAd.getMonitorParams().setVideoBufferEndTime(System.currentTimeMillis());
        }
        ExcitingSdkMonitorUtils.monitorVideoBuffer(this.mVideoAd, 2, 0, 0, 0, i, this.mEnterFrom);
    }

    public void onRenderFirstFrame(int i) {
        ExcitingSdkMonitorUtils.monitorVideoFirstFrame(this.mVideoAd, i, this.mEnterFrom, this.mIsDynamic);
        ExcitingSdkMonitorUtils.monitorFirstFrame(this.mVideoAd, this.mIsDynamic, this.mEnterFrom);
    }

    public void onVideoStatusException(int i) {
        VideoAd videoAd = this.mVideoAd;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("status: ");
        sb.append(i);
        ExcitingSdkMonitorUtils.monitorLogInfo(videoAd, 21, StringBuilderCache.release(sb), null, this.mEnterFrom);
    }

    public void onPlayPause(int i) {
        VideoAd videoAd = this.mVideoAd;
        if (videoAd != null && this.mHasPlayed) {
            this.mPlayPauseTime = i;
            videoAd.getMonitorParams().setPlayStatus(4);
            AdLog.Log log = AdLog.get(this.mVideoAd);
            log.tag(this.mEventTag);
            log.label("play_pause");
            log.isDynamicStyle(this.mIsDynamic);
            log.param(getVideoAdExtra(i, false));
            log.sendV1();
        }
    }

    public void onRelease(int i) {
        VideoAd videoAd = this.mVideoAd;
        if (videoAd == null) {
            return;
        }
        if (!this.mHasComplete && this.mHasPlayed) {
            AdLog.Log log = AdLog.get(videoAd);
            log.tag(this.mEventTag);
            log.label("play_break");
            log.isDynamicStyle(this.mIsDynamic);
            log.param(getVideoAdExtra(i, false));
            log.sendV1();
        }
        monitorPlayComplete(i / 1000);
    }

    public void onPlayEffective(int i) {
        int i2;
        VideoAd videoAd = this.mVideoAd;
        if (videoAd != null) {
            videoAd.getMonitorParams().setPlayDuration(i);
            if (!this.mHasPlayEffectiveStatus && i / 1000 >= this.mVideoAd.getInspireTime()) {
                this.mHasPlayEffectiveStatus = true;
                this.mVideoAd.getMonitorParams().setPlayDurationStatus(3);
            }
        }
        VideoAd videoAd2 = this.mVideoAd;
        if (videoAd2 != null && !this.mHasPlayEffective && (i2 = i / 1000) > 0 && i2 == videoAd2.getEffectivePlayTime() && !this.mVideoAd.getEffectPlayTrackUrl().isEmpty() && !this.mHasPlayEffective) {
            this.mHasPlayEffective = true;
            VideoAd videoAd3 = this.mVideoAd;
            TrackerManager.sendPlayEffective(videoAd3, videoAd3.getEffectPlayTrackUrl());
        }
    }

    public void monitorLoadError(int i, String str) {
        VideoAd videoAd = this.mVideoAd;
        if (videoAd == null) {
            return;
        }
        videoAd.getMonitorParams().setPlayStatus(5);
        ExcitingSdkMonitorUtils.monitorVideoLoadError(this.mVideoAd, i, str, 0, this.mEnterFrom, this.mIsDynamic);
    }

    public JSONObject getVideoAdExtra(int i, boolean z) throws JSONException {
        int i2;
        int i3;
        if (this.mVideoAd == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            int duration = this.mVideoAd.getDuration() * 1000;
            if (z) {
                i2 = duration;
            } else {
                i2 = i;
            }
            jSONObject.put("duration", i2);
            jSONObject.put("video_length", duration);
            if (z) {
                i3 = 100;
            } else {
                i3 = (int) (((i * 1.0d) / duration) * 100.0d);
            }
            jSONObject.put("percent", i3);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.exc.vi.VideoPlayerEvent", "getVideoAdExtra", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    public void onBufferStart(int i, int i2, int i3) {
        VideoAd videoAd = this.mVideoAd;
        if (videoAd != null) {
            videoAd.getMonitorParams().setVideoBufferStartTime(System.currentTimeMillis());
        }
        ExcitingSdkMonitorUtils.monitorVideoBuffer(this.mVideoAd, 1, i, i2, i3, 0, this.mEnterFrom);
    }

    public void onLoadError(boolean z, int i, String str) {
        VideoAd videoAd = this.mVideoAd;
        if (videoAd == null) {
            return;
        }
        AdLog.Log log = AdLog.get(videoAd);
        log.tag(this.mEventTag);
        log.label("play_failed");
        log.isDynamicStyle(this.mIsDynamic);
        log.adExtraData("error_code", Integer.valueOf(i));
        log.adExtraData("error_msg", str);
        log.sendV1();
        if (!z) {
            AdLog.Log log2 = AdLog.get(this.mVideoAd);
            log2.tag(this.mEventTag);
            log2.label("load_finish");
            log2.isDynamicStyle(this.mIsDynamic);
            log2.adExtraData("error_code", Integer.valueOf(i));
            log2.adExtraData("error_msg", str);
            log2.adExtraData("load_status", "load_failed");
            log2.adExtraData("load_time", Long.valueOf(System.currentTimeMillis() - this.mLoadStartTime));
            log2.sendV1();
        }
    }

    public VideoPlayerEvent(VideoAd videoAd, String str, boolean z, int i) {
        this.mVideoAd = videoAd;
        this.mEventTag = str;
        this.mIsDynamic = z;
        this.mEnterFrom = i;
    }
}
