package com.tt.miniapp.business.permission;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.setting.SettingService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionService;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.settings.keys.Settings;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class SecurityCore {
    public static final Companion Companion = new Companion();
    public final ArrayList<String> allowUrlList;
    public boolean enable;
    public boolean hasReportedFrequentlyUpload;
    public long lastHitTime;
    public long maxInterval;
    public boolean needReportUploadWithoutPermission;
    public final ArrayList<String> unsafeParams;

    public static final class Companion {
    }

    private final String checkUnsafeParamsInJsonObject(JSONObject jSONObject) {
        Iterator<String> it = this.unsafeParams.iterator();
        while (it.hasNext()) {
            String next = it.next();
            String strOptString = jSONObject.optString(next);
            if (!TextUtils.isEmpty(strOptString) && Pattern.matches("[0-9]+[.][0-9]*", strOptString)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(next);
                sb.append('=');
                sb.append(strOptString);
                return StringBuilderCache.release(sb);
            }
        }
        return null;
    }

    private final String checkUnsafeParamsInUrl(Uri uri) {
        Iterator<String> it = this.unsafeParams.iterator();
        while (it.hasNext()) {
            String next = it.next();
            String queryParameter = uri.getQueryParameter(next);
            if (queryParameter != null && Pattern.matches("[0-9]+[.][0-9]*", queryParameter)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(next);
                sb.append('=');
                sb.append(queryParameter);
                return StringBuilderCache.release(sb);
            }
        }
        return null;
    }

    public SecurityCore(BdpAppContext context) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        this.maxInterval = 1000L;
        ArrayList<String> arrayList = new ArrayList<>();
        this.allowUrlList = arrayList;
        ArrayList<String> arrayList2 = new ArrayList<>();
        this.unsafeParams = arrayList2;
        SettingService settingService = (SettingService) context.getService(SettingService.class);
        String string = Settings.BDP_REQUEST_UNSAFE_PARAM.toString();
        Intrinsics.checkNotNullExpressionValue(string, "BDP_REQUEST_UNSAFE_PARAM.toString()");
        JSONObject sDKRootSetting = settingService.getSDKRootSetting(string);
        if (sDKRootSetting != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unsafe params settings: ");
            sb.append(sDKRootSetting);
            BdpLogger.i("SecurityCore", StringBuilderCache.release(sb));
            if (sDKRootSetting.optInt(Settings.BdpRequestUnsafeParam.ENABLE.toString()) == 1) {
                z = true;
            } else {
                z = false;
            }
            this.enable = z;
            JSONArray jSONArrayOptJSONArray = sDKRootSetting.optJSONArray(Settings.BdpRequestUnsafeParam.UNSAFE_PARAMS.toString());
            if (jSONArrayOptJSONArray != null) {
                addJsonArray2List(jSONArrayOptJSONArray, arrayList2);
            }
            JSONArray jSONArrayOptJSONArray2 = sDKRootSetting.optJSONArray(Settings.BdpRequestUnsafeParam.ALLOW_URL_LIST.toString());
            if (jSONArrayOptJSONArray2 != null) {
                addJsonArray2List(jSONArrayOptJSONArray2, arrayList);
            }
            this.maxInterval = sDKRootSetting.optLong(Settings.BdpRequestUnsafeParam.MAX_INTERVAL.toString());
        }
        this.needReportUploadWithoutPermission = (((AuthorizationService) context.getService(AuthorizationService.class)).getAuthorizeManager().isGranted(MiniAppPermissions.LOCATION) && ((BdpPermissionService) BdpManager.getInst().getService(BdpPermissionService.class)).hasPermission(context.getApplicationContext(), "android.permission.ACCESS_COARSE_LOCATION")) ? false : true;
    }

    private final void addJsonArray2List(JSONArray jSONArray, ArrayList<String> arrayList) {
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            arrayList.add(jSONArray.optString(i));
        }
    }

    public final void checkUnsafeParams(BdpAppContext context, String url, JSONObject jSONObject, JSONObject jSONObject2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        if (!this.enable || this.hasReportedFrequentlyUpload) {
            return;
        }
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = url.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        Uri uri = Uri.parse(lowerCase);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(uri.getHost());
        sb.append(uri.getPath());
        String strRelease = StringBuilderCache.release(sb);
        if (this.allowUrlList.contains(strRelease)) {
            return;
        }
        String strCheckUnsafeParamsInUrl = checkUnsafeParamsInUrl(uri);
        if (strCheckUnsafeParamsInUrl == null && ((jSONObject == null || (strCheckUnsafeParamsInUrl = checkUnsafeParamsInJsonObject(jSONObject)) == null) && (jSONObject2 == null || (strCheckUnsafeParamsInUrl = checkUnsafeParamsInJsonObject(jSONObject2)) == null))) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("hit unsafe param, time: ");
        sb2.append(jCurrentTimeMillis);
        BdpLogger.i("SecurityCore", StringBuilderCache.release(sb2));
        if (this.needReportUploadWithoutPermission) {
            this.needReportUploadWithoutPermission = false;
            InnerEventHelper.mpReportUploadLocation(context, strRelease, 1, strCheckUnsafeParamsInUrl);
        }
        if (jCurrentTimeMillis - this.lastHitTime < this.maxInterval) {
            this.hasReportedFrequentlyUpload = true;
            InnerEventHelper.mpReportUploadLocation(context, strRelease, 0, strCheckUnsafeParamsInUrl);
        } else {
            this.lastHitTime = jCurrentTimeMillis;
        }
    }
}
