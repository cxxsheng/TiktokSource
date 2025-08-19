package com.ss.android.ugc.aweme.projectscreen_api.util;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ott.sourceui.api.CastSourceUIManager;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.projectscreen_api.init.CastSettingsManager;
import java.util.List;
import java.util.ListIterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class CastUrlUtils {
    public static final CastUrlUtils LIZ = new CastUrlUtils();

    public static long LIZJ(Video video) {
        UrlModel h264PlayAddr;
        if (video != null) {
            h264PlayAddr = video.getH264PlayAddr();
            if (h264PlayAddr == null) {
                h264PlayAddr = video.getDownloadAddr();
            }
        } else {
            h264PlayAddr = null;
        }
        return LIZIZ(h264PlayAddr, null);
    }

    public static long LIZIZ(UrlModel urlModel, String str) {
        long cdnUrlExpired;
        List<String> urlList;
        VideoUrlModel videoUrlModel = null;
        if (urlModel instanceof VideoUrlModel) {
            videoUrlModel = (VideoUrlModel) urlModel;
        }
        long jLongValue = 0;
        if (videoUrlModel != null) {
            cdnUrlExpired = videoUrlModel.getCdnUrlExpired();
            if (cdnUrlExpired > 0) {
                return cdnUrlExpired;
            }
        } else {
            cdnUrlExpired = 0;
        }
        if (str == null && (urlModel == null || (urlList = urlModel.getUrlList()) == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) == null)) {
            return 0L;
        }
        int length = str.length();
        int i = 0;
        int i2 = 0;
        int i3 = -1;
        while (true) {
            if (i >= length) {
                break;
            }
            if (str.charAt(i) == '/') {
                i2++;
                if (i2 == 4) {
                    i3 = i + 1;
                } else if (i2 == 5) {
                    if (i > 0) {
                        String strSubstring = str.substring(i3, i);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strSubstring, 16);
                        if (longOrNull != null) {
                            jLongValue = longOrNull.longValue();
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("checkUrlIsExpire：urlExpired from url! expiredHex=");
                        sb.append(strSubstring);
                        sb.append(",expiredDec=");
                        sb.append(longOrNull);
                        StringBuilderCache.release(sb);
                        return jLongValue;
                    }
                }
            }
            i++;
        }
        return cdnUrlExpired;
    }

    public static boolean LIZ(String url, long j, int i, JSONArray apiUrlCondition) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(apiUrlCondition, "apiUrlCondition");
        int length = apiUrlCondition.length();
        for (int i2 = 0; i2 < length; i2++) {
            String strOptString = apiUrlCondition.optString(i2);
            if (strOptString != null && StringsKt__StringsKt.contains$default((CharSequence) url, (CharSequence) strOptString, false, 2, (Object) null)) {
                return false;
            }
        }
        if (j > 0 && System.currentTimeMillis() / 1000 <= j - i) {
            return false;
        }
        return true;
    }

    public final void fetchCastUrlFromLocal(int i, Video video, String str, Function2<? super String, ? super String, Unit> requestUrlCallBack) {
        String videoId;
        String str2;
        int iOptInt;
        Intrinsics.checkNotNullParameter(requestUrlCallBack, "requestUrlCallBack");
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("requestId=");
        sb2.append(str);
        sb.append(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(",videoId=");
        if (video != null) {
            videoId = video.getVideoId();
        } else {
            videoId = null;
        }
        sb3.append(videoId);
        sb.append(StringBuilderCache.release(sb3));
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("aweme/v1/play");
        jSONArray.put("aweme/v2/play");
        JSONArray jSONArrayOptJSONArray = CastSettingsManager.LIZIZ().optJSONArray("cast_url_expire_strategies");
        int iOptInt2 = 300;
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i2);
                if (jSONObjectOptJSONObject != null && ((iOptInt = jSONObjectOptJSONObject.optInt("scene_id", -1)) <= 0 || iOptInt == i)) {
                    iOptInt2 = jSONObjectOptJSONObject.optInt("cdn_url_expired_offset", 300);
                    JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("api_url_condition");
                    if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                        jSONArray = jSONArrayOptJSONArray2;
                    }
                }
            }
        }
        if (video == null) {
            sb.append(",video is null");
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            requestUrlCallBack.invoke("", string);
            return;
        }
        UrlModel h264PlayAddr = video.getH264PlayAddr();
        if (h264PlayAddr == null) {
            sb.append(",h264PlayAddr is null");
            h264PlayAddr = video.getDownloadAddr();
            if (h264PlayAddr == null) {
                sb.append(",downloadAddr is null");
                String string2 = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                requestUrlCallBack.invoke("", string2);
                return;
            }
        }
        List<String> urlList = h264PlayAddr.getUrlList();
        if (urlList == null) {
            sb.append(",urlList is null");
            String string3 = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
            requestUrlCallBack.invoke("", string3);
            return;
        }
        if (urlList.isEmpty()) {
            sb.append(",urlList is empty");
            String string4 = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
            requestUrlCallBack.invoke("", string4);
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(",urlList size ");
        sb4.append(urlList.size());
        sb.append(StringBuilderCache.release(sb4));
        String str3 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
        long jLIZIZ = LIZIZ(h264PlayAddr, str3);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(",cdnUrlExpired=");
        sb5.append(jLIZIZ);
        sb.append(StringBuilderCache.release(sb5));
        if (str3 != null && !LIZ(str3, jLIZIZ, iOptInt2, jSONArray)) {
            String string5 = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string5, "toString(...)");
            requestUrlCallBack.invoke(str3, string5);
            return;
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append(",firstUrl is ");
        if (str3 == null) {
            str2 = "null";
        } else {
            str2 = "expire";
        }
        sb6.append(str2);
        sb.append(StringBuilderCache.release(sb6));
        ListIterator<String> listIterator = urlList.listIterator(urlList.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                break;
            }
            String strPrevious = listIterator.previous();
            String str4 = strPrevious;
            if (str4 != null) {
                LIZ.getClass();
                if (!LIZ(str4, LIZIZ(h264PlayAddr, str4), iOptInt2, jSONArray)) {
                    if (strPrevious != null) {
                        String string6 = sb.toString();
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("detail_info", string6);
                        jSONObject.put("sceneId", i);
                        CastSourceUIManager.INSTANCE.sendCastSDKLog("castsdk_mobile_cast_url_expire", jSONObject);
                        if (CollectionsKt___CollectionsKt.lastOrNull((List) urlList) != null) {
                            requestUrlCallBack.invoke(CollectionsKt___CollectionsKt.lastOrNull((List) urlList), "");
                            return;
                        }
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("urlList.lastOrNull() = null,detailInfo = ");
                        sb7.append((Object) sb);
                        requestUrlCallBack.invoke("", StringBuilderCache.release(sb7));
                        return;
                    }
                }
            }
        }
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("findUrl failed!,detailInfo = ");
        sb8.append((Object) sb);
        requestUrlCallBack.invoke("", StringBuilderCache.release(sb8));
    }
}
