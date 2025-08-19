package com.bytedance.apm.util;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.apm.net.DefaultHttpServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.news.common.service.manager.ServiceManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.HttpResponse;
import com.bytedance.services.apm.api.IHttpService;
import com.bytedance.services.apm.api.IMultipartUploader;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class FileUploadUtils {
    public static HttpResponse uploadFiles(String str, List<File> list, Map<String, String> map) {
        try {
            IHttpService defaultHttpServiceImpl = (IHttpService) ServiceManager.getService(IHttpService.class);
            if (defaultHttpServiceImpl == null) {
                defaultHttpServiceImpl = new DefaultHttpServiceImpl();
            }
            IMultipartUploader iMultipartUploaderBuildMultipartUpload = defaultHttpServiceImpl.buildMultipartUpload(str, "UTF-8", false);
            if (list != null && !list.isEmpty()) {
                for (File file : list) {
                    if (file.exists()) {
                        iMultipartUploaderBuildMultipartUpload.addFilePart(file.getName(), file, (String) null, new HashMap());
                    }
                }
            }
            if (map != null && !map.isEmpty()) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    iMultipartUploaderBuildMultipartUpload.addFormField(entry.getKey(), entry.getValue());
                }
            }
            String str2 = new String(iMultipartUploaderBuildMultipartUpload.finish().getResponseBytes());
            if (!TextUtils.isEmpty(str2)) {
                try {
                    JSONObject jSONObject = new JSONObject(str2);
                    return new HttpResponse(jSONObject.optInt("error_code", 0), jSONObject.optString("message", "").getBytes());
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.apm.uti.FileUploadUtils", "uploadFiles", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return null;
                }
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.apm.uti.FileUploadUtils", "uploadFiles", "java/lang/Exception", ProfileManager.VERSION);
        }
        return null;
    }
}
