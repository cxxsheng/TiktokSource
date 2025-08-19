package com.bytedance.lynx.webview.preparation;

import X.C21701419ph;
import X.C21704019q7;
import X.C21705219qJ;
import android.content.SharedPreferences;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public final class SoDownloadManager {
    public final C21701419ph LIZ;

    public enum DownloadError {
        CDN_CONTROL_LIMITED("CDN control."),
        NO_DOWNLOAD_ENV("no download env."),
        APP_DOWNLOAD_HANDLER_FAILED("app download failed."),
        APP_DOWNLOAD_HANDLER_EXCEPTION("app download exception."),
        SDK_DOWNLOAD_HANDLER_FAILED("sdk download failed."),
        SDK_DOWNLOAD_HANDLER_EXCEPTION("sdk download exception.");

        public final String description;

        @Override // java.lang.Enum
        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Download: ");
            sb.append(this.description);
            return StringBuilderCache.release(sb);
        }

        DownloadError(String str) {
            this.description = str;
        }
    }

    public final void LIZIZ() {
        PrepareInfoNG prepareInfoNG = this.LIZ.LIZIZ;
        C21705219qJ c21705219qJLIZ = C21705219qJ.LIZ();
        String str = prepareInfoNG.a;
        String str2 = prepareInfoNG.b;
        String str3 = prepareInfoNG.d;
        SharedPreferences.Editor editorEdit = c21705219qJLIZ.LIZ.edit();
        editorEdit.putString("downloaded_so_version", str);
        editorEdit.putString("downloaded_so_md5", str2);
        editorEdit.putString("downloaded_so_signature", str3);
        editorEdit.commit();
    }

    public SoDownloadManager(C21701419ph c21701419ph) {
        this.LIZ = c21701419ph;
    }

    public final void LIZ(String str) {
        this.LIZ.LIZIZ.k = str;
    }

    public static boolean LIZJ(InputStream inputStream) throws IOException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int i = inputStream.read(bArr);
                if (i == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, i);
            }
            JSONObject jSONObject = new JSONObject(byteArrayOutputStream.toString("UTF-8"));
            if (!jSONObject.has("BaseResp")) {
                C21704019q7.LIZIZ("[Download] isDownloadAllowed: BaseResp field not found in response");
                return false;
            }
            JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "BaseResp");
            int iOptInt = jSONObject2.optInt("StatusCode", -1);
            if (iOptInt == 0) {
                return true;
            }
            C21704019q7.LIZIZ("[Download] Download check permit failed due to: " + jSONObject2.optString("StatusMessage", "unknown") + ", statusCode: " + iOptInt);
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.we.preparation.SoDownloadManager", "pares1", "java/lang/Exception", ProfileManager.VERSION);
            C21704019q7.LIZIZ("[Download] isDownloadAllowed parse response failed: " + e);
            return false;
        }
    }
}
