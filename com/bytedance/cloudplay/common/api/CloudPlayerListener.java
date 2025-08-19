package com.bytedance.cloudplay.common.api;

import com.bytedance.cloudplay.common.model.VideoFrame;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public interface CloudPlayerListener {

    public static final class DefaultImpls {
        public static void onError(CloudPlayerListener cloudPlayerListener, String str, String str2) {
        }

        public static void onPlayEvent(CloudPlayerListener cloudPlayerListener, int i, JSONObject jSONObject) {
        }

        public static void onPlayFail(CloudPlayerListener cloudPlayerListener, int i, String str) {
        }

        public static void onPlaySuccess(CloudPlayerListener cloudPlayerListener) {
        }

        public static void onReceiveCustomMsg(CloudPlayerListener cloudPlayerListener, String str) {
        }

        public static void onSwitchResolution(CloudPlayerListener cloudPlayerListener, Integer num, String str) {
        }

        public static void onVideoFrame(CloudPlayerListener cloudPlayerListener, VideoFrame videoFrame) {
        }
    }

    void onError(String str, String str2);

    void onPlayEvent(int i, JSONObject jSONObject);

    void onPlayFail(int i, String str);

    void onPlaySuccess();

    void onReceiveCustomMsg(String str);

    void onSwitchResolution(Integer num, String str);

    void onVideoFrame(VideoFrame videoFrame);
}
