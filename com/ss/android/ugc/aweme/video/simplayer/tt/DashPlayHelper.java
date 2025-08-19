package com.ss.android.ugc.aweme.video.simplayer.tt;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.model.VideoRef;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class DashPlayHelper {
    public static final /* synthetic */ int LIZ = 0;

    static {
        new LinkedHashMap<String, VideoModel>() { // from class: com.ss.android.ugc.aweme.video.simplayer.tt.DashPlayHelper$VIDEO_MODELS$1
            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<Map.Entry<String, VideoModel>> entrySet() {
                return getEntries();
            }

            public /* bridge */ Set<Map.Entry<String, VideoModel>> getEntries() {
                return super.entrySet();
            }

            public /* bridge */ Set<String> getKeys() {
                return super.keySet();
            }

            public /* bridge */ int getSize() {
                return super.size();
            }

            public /* bridge */ Collection<VideoModel> getValues() {
                return super.values();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<String> keySet() {
                return getKeys();
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ int size() {
                return getSize();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Collection<VideoModel> values() {
                return getValues();
            }

            public /* bridge */ boolean containsKey(String str) {
                return super.containsKey((Object) str);
            }

            public /* bridge */ boolean containsValue(VideoModel videoModel) {
                return super.containsValue((Object) videoModel);
            }

            public /* bridge */ VideoModel get(String str) {
                return (VideoModel) super.get((Object) str);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsKey(Object obj) {
                if (!(obj instanceof String)) {
                    return false;
                }
                return containsKey((String) obj);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsValue(Object obj) {
                if (!(obj instanceof VideoModel)) {
                    return false;
                }
                return containsValue((VideoModel) obj);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ VideoModel get(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return get((String) obj);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ VideoModel remove(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return remove((String) obj);
            }

            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry<String, VideoModel> entry) {
                if (size() > 50) {
                    return true;
                }
                return false;
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object get(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return get((String) obj);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object remove(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return remove((String) obj);
            }

            public /* bridge */ VideoModel remove(String str) {
                return (VideoModel) super.remove((Object) str);
            }

            public /* bridge */ VideoModel getOrDefault(String str, VideoModel videoModel) {
                return (VideoModel) super.getOrDefault((Object) str, (String) videoModel);
            }

            public /* bridge */ boolean remove(String str, VideoModel videoModel) {
                return super.remove((Object) str, (Object) videoModel);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
                if (!(obj instanceof String)) {
                    return obj2;
                }
                return getOrDefault((String) obj, (VideoModel) obj2);
            }

            public final /* bridge */ VideoModel getOrDefault(Object obj, VideoModel videoModel) {
                if (!(obj instanceof String)) {
                    return videoModel;
                }
                return getOrDefault((String) obj, videoModel);
            }

            @Override // java.util.HashMap, java.util.Map
            public final /* bridge */ boolean remove(Object obj, Object obj2) {
                if (!(obj instanceof String) || !(obj2 instanceof VideoModel)) {
                    return false;
                }
                return remove((String) obj, (VideoModel) obj2);
            }
        };
    }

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
            java.lang.String r3 = "c.s.a.u.aw.vi.sim1.tt.das"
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
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.video.simplayer.tt.DashPlayHelper.LIZJ(java.lang.String):com.ss.ttvideoengine.model.VideoModel");
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x0158  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.ttvideoengine.model.VideoModel LIZIZ(com.ss.android.ugc.playerkit.simapicommon.model.SimDashVideoInfo r18) {
        /*
            Method dump skipped, instructions count: 808
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.video.simplayer.tt.DashPlayHelper.LIZIZ(com.ss.android.ugc.playerkit.simapicommon.model.SimDashVideoInfo):com.ss.ttvideoengine.model.VideoModel");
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
