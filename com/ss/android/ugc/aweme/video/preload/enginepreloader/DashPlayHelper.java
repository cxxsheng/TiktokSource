package com.ss.android.ugc.aweme.video.preload.enginepreloader;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.model.VideoRef;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class DashPlayHelper {
    public static final Resolution LIZ = Resolution.H_High;
    public static final DashPlayHelper$VIDEO_MODELS$1 LIZIZ = new DashPlayHelper$VIDEO_MODELS$1();

    /* JADX WARN: Removed duplicated region for block: B:22:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.ttvideoengine.model.VideoModel LIZJ(java.lang.String r6) {
        /*
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            r5 = 0
            if (r0 == 0) goto L8
            return r5
        L8:
            com.ss.android.ugc.playerkit.exp.PlayerSettingCenter r0 = com.ss.android.ugc.playerkit.exp.PlayerSettingCenter.INSTANCE
            boolean r0 = r0.getEnablePlayerkitDashNewVideoModelCache()
            if (r0 == 0) goto L1b
            com.ss.android.ugc.playerkit.simapicommon.model.DashStrVideoModelCache r0 = com.ss.android.ugc.playerkit.simapicommon.model.SimDashVideoModelUtil.LIZIZ
            java.lang.Object r5 = r0.get(r6)
            com.ss.ttvideoengine.model.VideoModel r5 = (com.ss.ttvideoengine.model.VideoModel) r5
            if (r5 == 0) goto L1b
            return r5
        L1b:
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L55
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)     // Catch: java.lang.Throwable -> L55
            r4.<init>(r6)     // Catch: java.lang.Throwable -> L55
            java.lang.String r0 = "enable_video_dash_reconstruct"
            r1 = 0
            int r0 = r4.optInt(r0, r1)     // Catch: java.lang.Throwable -> L55
            r3 = 1
            if (r0 != r3) goto L39
            com.ss.ttvideoengine.model.VideoModel r2 = new com.ss.ttvideoengine.model.VideoModel     // Catch: java.lang.Throwable -> L55
            r2.<init>()     // Catch: java.lang.Throwable -> L55
            r2.initWithJson(r4)     // Catch: java.lang.Throwable -> L52
            LIZ(r2, r1)     // Catch: java.lang.Throwable -> L52
            goto L62
        L39:
            com.ss.ttvideoengine.model.VideoRef r1 = new com.ss.ttvideoengine.model.VideoRef     // Catch: java.lang.Throwable -> L55
            r1.<init>()     // Catch: java.lang.Throwable -> L55
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L55
            r0.<init>(r6)     // Catch: java.lang.Throwable -> L55
            r1.extractFields(r0)     // Catch: java.lang.Throwable -> L55
            com.ss.ttvideoengine.model.VideoModel r2 = new com.ss.ttvideoengine.model.VideoModel     // Catch: java.lang.Throwable -> L55
            r2.<init>()     // Catch: java.lang.Throwable -> L55
            r2.setVideoRef(r1)     // Catch: java.lang.Throwable -> L55
            LIZ(r2, r3)     // Catch: java.lang.Throwable -> L52
            goto L62
        L52:
            r4 = move-exception
            r5 = r2
            goto L56
        L55:
            r4 = move-exception
        L56:
            java.lang.String r3 = "c.s.a.u.aw.vi.pre1.eng2.das"
            java.lang.String r2 = "gvimodf"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            r2 = r5
        L62:
            com.ss.android.ugc.playerkit.exp.PlayerSettingCenter r0 = com.ss.android.ugc.playerkit.exp.PlayerSettingCenter.INSTANCE
            boolean r0 = r0.getEnablePlayerkitDashNewVideoModelCache()
            if (r0 == 0) goto L77
            com.ss.android.ugc.playerkit.simapicommon.model.DashStrVideoModelCache r1 = com.ss.android.ugc.playerkit.simapicommon.model.SimDashVideoModelUtil.LIZIZ
            kotlin.Pair r0 = new kotlin.Pair
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            r0.<init>(r6, r2)
            r1.add(r0)
        L77:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.video.preload.enginepreloader.DashPlayHelper.LIZJ(java.lang.String):com.ss.ttvideoengine.model.VideoModel");
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x016c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.ttvideoengine.model.VideoModel LIZIZ(com.ss.android.ugc.playerkit.simapicommon.model.SimDashVideoInfo r19) {
        /*
            Method dump skipped, instructions count: 850
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.video.preload.enginepreloader.DashPlayHelper.LIZIZ(com.ss.android.ugc.playerkit.simapicommon.model.SimDashVideoInfo):com.ss.ttvideoengine.model.VideoModel");
    }

    public static void LIZ(VideoModel videoModel, boolean z) {
        String strOptString;
        List<VideoInfo> videoInfoList;
        int valueInt;
        if (videoModel.getVideoRef() == null) {
            return;
        }
        VideoRef videoRef = videoModel.getVideoRef();
        if (!z) {
            List<VideoInfo> videoInfoList2 = videoRef.getVideoInfoList();
            if (videoInfoList2 != null) {
                for (VideoInfo videoInfo : videoInfoList2) {
                    if (videoInfo != null) {
                        int valueInt2 = videoInfo.getValueInt(49);
                        int valueInt3 = videoInfo.getValueInt(3);
                        if (valueInt2 <= 0 && valueInt3 > 0) {
                            videoInfo.setValue(49, valueInt3);
                        }
                    }
                }
            }
        } else if (videoRef == null) {
            return;
        }
        int valueInt4 = videoRef.getValueInt(3);
        if (valueInt4 > 0) {
            int dashBitrateMode = PlayerSettingCenter.getDashBitrateMode(valueInt4 * 1000, z);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("calibrateBitrate media ");
            JSONObject mediaInfo = videoModel.getMediaInfo();
            if (mediaInfo != null) {
                strOptString = mediaInfo.optString("vid");
            } else {
                strOptString = null;
            }
            sb.append(strOptString);
            StringBuilderCache.release(sb);
            if (dashBitrateMode == 1) {
                List<VideoInfo> videoInfoList3 = videoRef.getVideoInfoList();
                if (videoInfoList3 != null) {
                    for (VideoInfo videoInfo2 : videoInfoList3) {
                        if (videoInfo2 != null && (valueInt = videoInfo2.getValueInt(44)) > 0) {
                            videoInfo2.setValue(3, valueInt);
                        }
                    }
                    return;
                }
                return;
            }
            if (dashBitrateMode == 2 && z && (videoInfoList = videoRef.getVideoInfoList()) != null) {
                for (VideoInfo videoInfo3 : videoInfoList) {
                    int valueLong = (int) ((videoInfo3.getValueLong(12) * 8.0d) / valueInt4);
                    if (valueLong > 0) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("replace bitrate ");
                        sb2.append(Integer.valueOf(videoInfo3.getValueInt(3)));
                        sb2.append("  with average bitrate ");
                        sb2.append(valueLong);
                        StringBuilderCache.release(sb2);
                        videoInfo3.setValue(3, valueLong);
                    } else {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("not replace bitrate ");
                        sb3.append(Integer.valueOf(videoInfo3.getValueInt(3)));
                        sb3.append("  with average bitrate ");
                        sb3.append(valueLong);
                        StringBuilderCache.release(sb3);
                    }
                }
            }
        }
    }
}
