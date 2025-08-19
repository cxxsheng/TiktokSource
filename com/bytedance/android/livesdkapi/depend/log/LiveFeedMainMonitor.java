package com.bytedance.android.livesdkapi.depend.log;

import X.C936980aNh;
import android.text.TextUtils;
import com.bytedance.android.live.middlelayer.alog.ILiveALogService;
import com.bytedance.android.livesdk.utils.LiveLoggerUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveFeedMainMonitor {
    public static final LiveFeedMainMonitor LIZ = new LiveFeedMainMonitor();

    public static String LIZIZ(String str, String str2, String str3, String str4) {
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("roomId=");
            sb2.append(str);
            sb.append(StringBuilderCache.release(sb2));
        }
        if (!TextUtils.isEmpty(str2)) {
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("anchorName=");
            sb3.append(str2);
            sb.append(StringBuilderCache.release(sb3));
        }
        if (!TextUtils.isEmpty(str3)) {
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("uniqueId=");
            sb4.append(str3);
            sb.append(StringBuilderCache.release(sb4));
        }
        if (!TextUtils.isEmpty(str4)) {
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("extra=");
            sb5.append(str4);
            sb.append(StringBuilderCache.release(sb5));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @JvmStatic
    public static final void LIZ(String scene, String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        LiveLoggerUtil liveLoggerUtil = LiveLoggerUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(scene);
        sb.append("->");
        sb.append(str);
        sb.append(", [");
        LIZ.getClass();
        sb.append(LIZIZ(str2, "", str3, str4));
        sb.append(']');
        String strRelease = StringBuilderCache.release(sb);
        liveLoggerUtil.getClass();
        ILiveALogService iLiveALogServiceLJFF = C936980aNh.LJFF();
        if (iLiveALogServiceLJFF != null) {
            iLiveALogServiceLJFF.e("LiveFeedLog", strRelease);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(" - logcat");
        StringBuilderCache.release(sb2);
    }

    @JvmStatic
    public static final void printFeedLog(String scene, String str, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        LiveLoggerUtil liveLoggerUtil = LiveLoggerUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(scene);
        sb.append("->");
        sb.append(str);
        sb.append(", [");
        LIZ.getClass();
        sb.append(LIZIZ(str2, str3, str4, str5));
        sb.append(']');
        String strRelease = StringBuilderCache.release(sb);
        liveLoggerUtil.getClass();
        ILiveALogService iLiveALogServiceLJFF = C936980aNh.LJFF();
        if (iLiveALogServiceLJFF != null) {
            iLiveALogServiceLJFF.i("LiveFeedLog", strRelease);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(" - logcat");
        StringBuilderCache.release(sb2);
    }
}
