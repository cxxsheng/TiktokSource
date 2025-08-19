package com.ss.android.socialbase.downloader.constants;

import android.text.TextUtils;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class DownloadConstants {
    public static final JSONObject EMPTY_JSON = new JSONObject();
    public static long LIMIT_SPEED_EVERTS_ECOND = 512000;
    public static volatile String LOWER_OPPO = "";
    public static volatile String MIME_APK = "";
    public static int OKHTTP_SEGMENT_SIZE = 8192;
    public static int TTNET_DEFAULT_BUFFER_SIZE = 32768;
    public static volatile String UPPER_OPPO = "";

    public static void setMimeApk(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        MIME_APK = str;
    }
}
