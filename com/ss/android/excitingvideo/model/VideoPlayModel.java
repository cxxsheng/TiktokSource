package com.ss.android.excitingvideo.model;

import X.C21478618ur;
import kotlin.jvm.JvmStatic;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class VideoPlayModel {
    public static final Companion Companion = new Companion();
    public int height;
    public boolean isVertical = true;
    public String videoId;
    public String videoModel;
    public int width;

    @JvmStatic
    public static final VideoPlayModel from(VideoAd videoAd) {
        return Companion.from(videoAd);
    }

    public final int getHeight() {
        return this.height;
    }

    public final String getVideoId() {
        return this.videoId;
    }

    public final String getVideoModel() {
        return this.videoModel;
    }

    public final int getWidth() {
        return this.width;
    }

    public final boolean isVertical() {
        return this.isVertical;
    }

    public final boolean isValid() {
        String str = this.videoId;
        if (str != null && str.length() > 0) {
            return true;
        }
        String str2 = this.videoModel;
        if (str2 != null && str2.length() > 0) {
            return true;
        }
        return false;
    }

    public static final class Companion {
        @JvmStatic
        public final VideoPlayModel from(VideoAd videoAd) {
            boolean z;
            if (videoAd == null) {
                return null;
            }
            C21478618ur c21478618ur = new C21478618ur();
            String str = videoAd.videoId;
            VideoPlayModel videoPlayModel = c21478618ur.LIZ;
            videoPlayModel.videoId = str;
            videoPlayModel.videoModel = videoAd.videoModel;
            videoPlayModel.width = videoAd.width;
            videoPlayModel.height = videoAd.height;
            if (videoPlayModel.getHeight() >= videoPlayModel.getWidth()) {
                z = true;
            } else {
                z = false;
            }
            videoPlayModel.isVertical = z;
            return videoPlayModel;
        }
    }

    @JvmStatic
    public static final VideoPlayModel from(JSONObject jSONObject) {
        boolean z;
        Companion.getClass();
        if (jSONObject == null) {
            return null;
        }
        C21478618ur c21478618ur = new C21478618ur();
        c21478618ur.LIZ.videoId = jSONObject.optString("id");
        c21478618ur.LIZ.videoModel = jSONObject.optString("video_model");
        c21478618ur.LIZ.width = jSONObject.optInt("width");
        int iOptInt = jSONObject.optInt("height");
        VideoPlayModel videoPlayModel = c21478618ur.LIZ;
        videoPlayModel.height = iOptInt;
        if (videoPlayModel.getHeight() >= videoPlayModel.getWidth()) {
            z = true;
        } else {
            z = false;
        }
        videoPlayModel.isVertical = z;
        return videoPlayModel;
    }
}
