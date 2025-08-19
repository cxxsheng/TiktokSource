package com.lynx.tasm;

import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.behavior.LynxContext;
import java.io.File;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class LynxGenericInfo {
    public static String applicationExternalCacheDir;
    public static String applicationFilesDir;
    public static final Set<String> mReservedQueryKeys;
    public String mPropValueRelativePath;
    public String mPropValueURL;

    public String getPropValueRelativePath() {
        return this.mPropValueRelativePath;
    }

    static {
        HashSet hashSet = new HashSet();
        mReservedQueryKeys = hashSet;
        hashSet.add("url");
        hashSet.add("surl");
        hashSet.add("channel");
        hashSet.add("bundle");
    }

    public JSONObject toJSONObject() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("url", this.mPropValueURL);
            jSONObject.putOpt("relative_path", this.mPropValueRelativePath);
            return jSONObject;
        } catch (JSONException e) {
            LLog.w("LynxGenericInfo", "LynxGenericInfo toJSONObject failed");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    private void getApplicationExternalCacheDir(LynxContext lynxContext) {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir;
        String str = applicationExternalCacheDir;
        if ((str == null || str.isEmpty()) && lynxContext != null && (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(lynxContext)) != null) {
            applicationExternalCacheDir = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getPath();
        }
    }

    private void getApplicationFilesDir(LynxContext lynxContext) {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir;
        String str = applicationFilesDir;
        if ((str == null || str.isEmpty()) && lynxContext != null && (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(lynxContext)) != null) {
            applicationFilesDir = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.getPath();
        }
    }

    private void updateRelativeURL(LynxContext lynxContext) {
        this.mPropValueRelativePath = this.mPropValueURL;
        getApplicationExternalCacheDir(lynxContext);
        getApplicationFilesDir(lynxContext);
        String str = applicationExternalCacheDir;
        if (str != null && !str.isEmpty()) {
            this.mPropValueRelativePath = this.mPropValueRelativePath.replace(applicationExternalCacheDir, "");
        }
        String str2 = applicationFilesDir;
        if (str2 != null && !str2.isEmpty()) {
            this.mPropValueRelativePath = this.mPropValueRelativePath.replace(applicationFilesDir, "");
        }
        this.mPropValueRelativePath = removeRedundantQueryParams(this.mPropValueRelativePath);
    }

    private String removeRedundantQueryParams(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            Uri uri = Uri.parse(str);
            if (uri.isHierarchical()) {
                Uri.Builder builder = new Uri.Builder();
                builder.scheme(uri.getScheme()).encodedAuthority(uri.getEncodedAuthority()).encodedPath(uri.getEncodedPath());
                for (String str2 : mReservedQueryKeys) {
                    String queryParameter = uri.getQueryParameter(str2);
                    if (!TextUtils.isEmpty(queryParameter)) {
                        builder.appendQueryParameter(str2, queryParameter);
                    }
                }
                str = builder.toString();
                return str;
            }
        } catch (IllegalArgumentException | IndexOutOfBoundsException | NullPointerException | UnsupportedOperationException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Parsing hierarchical schema failed for url is null with ");
            sb.append(e.getMessage());
            LLog.w("LynxGenericInfo", StringBuilderCache.release(sb));
        }
        return str;
    }

    public void updateLynxUrl(LynxContext lynxContext, String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, this.mPropValueURL)) {
            return;
        }
        this.mPropValueURL = str;
        TraceEvent.beginSection("LynxGenericInfo.updateRelativeURL");
        updateRelativeURL(lynxContext);
        TraceEvent.endSection("LynxGenericInfo.updateRelativeURL");
    }
}
