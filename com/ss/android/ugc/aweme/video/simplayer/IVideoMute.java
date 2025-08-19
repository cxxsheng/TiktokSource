package com.ss.android.ugc.aweme.video.simplayer;

/* loaded from: classes36.dex */
public interface IVideoMute {
    public static final IVideoMute DEF = new IVideoMute() { // from class: com.ss.android.ugc.aweme.video.simplayer.IVideoMute.1
        @Override // com.ss.android.ugc.aweme.video.simplayer.IVideoMute
        public final boolean isMuteVideo(String str) {
            return false;
        }

        @Override // com.ss.android.ugc.aweme.video.simplayer.IVideoMute
        public final boolean isVideoMute(String str) {
            return false;
        }
    };

    boolean isMuteVideo(String str);

    boolean isVideoMute(String str);
}
