package com.tt.miniapp.video.event;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.model.VideoRef;
import com.tt.miniapp.component.nativeview.api.DefinitionEntity;
import com.tt.miniapp.component.nativeview.api.VideoModelWrap;
import com.tt.miniapp.video.plugin.feature.toolbar.v2.VideoResolutionHelper;
import com.tt.miniapp.video.report.VideoReportLogic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class VideoModelWrapExtKt {
    public static final VideoReportLogic.VideoFormat getFormat(VideoModelWrap videoModelWrap) {
        if (videoModelWrap != null) {
            String str = videoModelWrap.src;
            if (str != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) VideoReportLogic.VideoFormat.MP4.getFormat(), false, 2, (Object) null)) {
                return VideoReportLogic.VideoFormat.MP4;
            }
            String str2 = videoModelWrap.src;
            if (str2 != null && StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) VideoReportLogic.VideoFormat.M3U8.getFormat(), false, 2, (Object) null)) {
                return VideoReportLogic.VideoFormat.M3U8;
            }
        }
        return VideoReportLogic.VideoFormat.OTHER;
    }

    public static final String desensitize(String str) {
        boolean z;
        boolean z2;
        boolean z3 = true;
        if (StringsKt__StringsJVMKt.startsWith$default(str, "http", false, 2, null)) {
            int length = str.length();
            if (length >= 0 && length < 16) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append("******");
                return StringBuilderCache.release(sb);
            }
            if (16 > length || length >= 26) {
                z3 = false;
            }
            if (z3) {
                StringBuilder sb2 = StringBuilderCache.get();
                String strSubstring = str.substring(0, 15);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                sb2.append(strSubstring);
                sb2.append("******");
                return StringBuilderCache.release(sb2);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            String strSubstring2 = str.substring(0, 15);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            sb3.append(strSubstring2);
            sb3.append("******");
            String strSubstring3 = str.substring(str.length() - 10);
            Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
            sb3.append(strSubstring3);
            return StringBuilderCache.release(sb3);
        }
        int length2 = str.length();
        if (length2 >= 0 && length2 < 5) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(str);
            sb4.append("****");
            return StringBuilderCache.release(sb4);
        }
        if (5 > length2 || length2 >= 9) {
            z3 = false;
        }
        if (z3) {
            StringBuilder sb5 = StringBuilderCache.get();
            String strSubstring4 = str.substring(0, 4);
            Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
            sb5.append(strSubstring4);
            sb5.append("****");
            return StringBuilderCache.release(sb5);
        }
        StringBuilder sb6 = StringBuilderCache.get();
        String strSubstring5 = str.substring(0, 4);
        Intrinsics.checkNotNullExpressionValue(strSubstring5, "substring(...)");
        sb6.append(strSubstring5);
        sb6.append("****");
        String strSubstring6 = str.substring(str.length() - 4);
        Intrinsics.checkNotNullExpressionValue(strSubstring6, "substring(...)");
        sb6.append(strSubstring6);
        return StringBuilderCache.release(sb6);
    }

    public static final JSONObject getSource(VideoModelWrap videoModelWrap) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (videoModelWrap != null) {
            if (!TextUtils.isEmpty(videoModelWrap.src)) {
                jSONObject.put("src", videoModelWrap.src);
            }
            if (!TextUtils.isEmpty(videoModelWrap.xToutiaoToken)) {
                jSONObject.put("xToutiaoToken", videoModelWrap.xToutiaoToken);
            }
            if (!TextUtils.isEmpty(videoModelWrap.xToutiaoEncryptToken)) {
                jSONObject.put("xToutiaoEncryptToken", videoModelWrap.xToutiaoEncryptToken);
            }
            if (!TextUtils.isEmpty(videoModelWrap.xToutiaoVideoModel)) {
                jSONObject.put("xToutiaoVideoModel", videoModelWrap.xToutiaoVideoModel);
            }
            if (!TextUtils.isEmpty(videoModelWrap.xToutiaoFetcher)) {
                jSONObject.put("xToutiaoFetcher", videoModelWrap.xToutiaoFetcher);
            }
            if (!TextUtils.isEmpty(videoModelWrap.xToutiaoAuthToken)) {
                jSONObject.put("xToutiaoAuthToken", videoModelWrap.xToutiaoAuthToken);
            }
            if (!TextUtils.isEmpty(videoModelWrap.xToutiaoResolution)) {
                jSONObject.put("xToutiaoResolution", videoModelWrap.xToutiaoResolution);
            }
            if (!TextUtils.isEmpty(videoModelWrap.xToutiaoVid)) {
                jSONObject.put("xToutiaoVid", videoModelWrap.xToutiaoVid);
            }
            int i = videoModelWrap.xToutiaoApiVersion;
            if (i != 0) {
                jSONObject.put("xToutiaoApiVersion", i);
            }
            DefinitionEntity definitionEntity = videoModelWrap.definition;
            if (definitionEntity != null) {
                jSONObject.put("definition", definitionEntity);
            }
            Resolution resolution = videoModelWrap.currentResolution;
            if (resolution != null) {
                jSONObject.put("currentResolution", resolution);
            }
        }
        return jSONObject;
    }

    public static final JSONObject getDesensitizedSource(VideoModelWrap videoModelWrap) throws JSONException {
        String str;
        JSONArray jSONArray;
        Resolution resolution;
        String strDesensitize;
        String str2;
        String str3;
        String strDesensitize2;
        String strDesensitize3;
        String strDesensitize4;
        String strDesensitize5;
        String strDesensitize6;
        String strDesensitize7;
        String strDesensitize8;
        JSONObject jSONObject = new JSONObject();
        if (videoModelWrap != null) {
            if (!TextUtils.isEmpty(videoModelWrap.src)) {
                String str4 = videoModelWrap.src;
                if (str4 != null) {
                    strDesensitize8 = desensitize(str4);
                } else {
                    strDesensitize8 = null;
                }
                jSONObject.put("src", strDesensitize8);
            }
            if (!TextUtils.isEmpty(videoModelWrap.xToutiaoToken)) {
                String str5 = videoModelWrap.xToutiaoToken;
                if (str5 != null) {
                    strDesensitize7 = desensitize(str5);
                } else {
                    strDesensitize7 = null;
                }
                jSONObject.put("xToutiaoToken", strDesensitize7);
            }
            if (!TextUtils.isEmpty(videoModelWrap.xToutiaoEncryptToken)) {
                String str6 = videoModelWrap.xToutiaoEncryptToken;
                if (str6 != null) {
                    strDesensitize6 = desensitize(str6);
                } else {
                    strDesensitize6 = null;
                }
                jSONObject.put("xToutiaoEncryptToken", strDesensitize6);
            }
            if (!TextUtils.isEmpty(videoModelWrap.xToutiaoVideoModel)) {
                String str7 = videoModelWrap.xToutiaoVideoModel;
                if (str7 != null) {
                    strDesensitize5 = desensitize(str7);
                } else {
                    strDesensitize5 = null;
                }
                jSONObject.put("xToutiaoVideoModel", strDesensitize5);
            }
            if (!TextUtils.isEmpty(videoModelWrap.xToutiaoFetcher)) {
                String str8 = videoModelWrap.xToutiaoFetcher;
                if (str8 != null) {
                    strDesensitize4 = desensitize(str8);
                } else {
                    strDesensitize4 = null;
                }
                jSONObject.put("xToutiaoFetcher", strDesensitize4);
            }
            if (!TextUtils.isEmpty(videoModelWrap.xToutiaoAuthToken)) {
                String str9 = videoModelWrap.xToutiaoAuthToken;
                if (str9 != null) {
                    strDesensitize3 = desensitize(str9);
                } else {
                    strDesensitize3 = null;
                }
                jSONObject.put("xToutiaoAuthToken", strDesensitize3);
            }
            if (!TextUtils.isEmpty(videoModelWrap.xToutiaoResolution)) {
                String str10 = videoModelWrap.xToutiaoResolution;
                if (str10 != null) {
                    strDesensitize2 = desensitize(str10);
                } else {
                    strDesensitize2 = null;
                }
                jSONObject.put("xToutiaoResolution", strDesensitize2);
            }
            if (!TextUtils.isEmpty(videoModelWrap.xToutiaoVid)) {
                jSONObject.put("xToutiaoVid", videoModelWrap.xToutiaoVid);
            }
            int i = videoModelWrap.xToutiaoApiVersion;
            if (i != 0) {
                jSONObject.put("xToutiaoApiVersion", i);
            }
            DefinitionEntity definitionEntity = videoModelWrap.definition;
            if (definitionEntity != null) {
                str = definitionEntity.defaultDefinition;
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                DefinitionEntity definitionEntity2 = videoModelWrap.definition;
                if (definitionEntity2 != null) {
                    str3 = definitionEntity2.defaultDefinition;
                } else {
                    str3 = null;
                }
                jSONObject.put("defaultDefinition", str3);
            }
            DefinitionEntity definitionEntity3 = videoModelWrap.definition;
            if (definitionEntity3 != null) {
                jSONArray = definitionEntity3.list;
            } else {
                jSONArray = null;
            }
            VideoResolutionHelper.ResolutionInfo[] resolutionInfoArrEntityArray2ResolutionInfoArray = VideoResolutionHelper.entityArray2ResolutionInfoArray(jSONArray);
            if (resolutionInfoArrEntityArray2ResolutionInfoArray != null) {
                if (resolutionInfoArrEntityArray2ResolutionInfoArray.length != 0) {
                    StringBuilder sb = new StringBuilder();
                    for (VideoResolutionHelper.ResolutionInfo resolutionInfo : resolutionInfoArrEntityArray2ResolutionInfoArray) {
                        if (resolutionInfo != null) {
                            resolution = resolutionInfo.resolution;
                        } else {
                            resolution = null;
                        }
                        sb.append(resolution);
                        sb.append(": ");
                        if (resolutionInfo != null && (str2 = resolutionInfo.url) != null) {
                            strDesensitize = desensitize(str2);
                        } else {
                            strDesensitize = null;
                        }
                        sb.append(strDesensitize);
                        sb.append("; ");
                    }
                    jSONObject.put("definitionList", sb.toString());
                }
            }
            Resolution resolution2 = videoModelWrap.currentResolution;
            if (resolution2 != null) {
                jSONObject.put("currentResolution", resolution2.toString(VideoRef.TYPE_VIDEO));
            }
        }
        return jSONObject;
    }
}
