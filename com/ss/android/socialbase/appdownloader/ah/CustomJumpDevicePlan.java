package com.ss.android.socialbase.appdownloader.ah;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Iterator;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class CustomJumpDevicePlan extends AbsDevicePlan {
    public final JSONObject mAntiConfig;

    @Override // com.ss.android.socialbase.appdownloader.ah.IAhDevicePlan
    public Intent getJumpIntent() {
        String strOptString = this.mAntiConfig.optString("action");
        String strOptString2 = this.mAntiConfig.optString("category");
        int iOptInt = this.mAntiConfig.optInt("flags", 1342210048);
        String strOptString3 = this.mAntiConfig.optString("path_extra_key");
        String strOptString4 = this.mAntiConfig.optString("path_data_key");
        JSONObject jSONObjectOptJSONObject = this.mAntiConfig.optJSONObject(MiPushMessage.KEY_EXTRA);
        JSONObject jSONObjectOptJSONObject2 = this.mAntiConfig.optJSONObject("extra_type");
        if (TextUtils.isEmpty(strOptString)) {
            return null;
        }
        Intent intent = new Intent(strOptString);
        if (!TextUtils.isEmpty(strOptString2)) {
            intent.addCategory(strOptString2);
        }
        if (!TextUtils.isEmpty(strOptString4)) {
            try {
                intent.setData(Uri.parse(String.format(strOptString4, this.mJumpPath)));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.app16.ah.CustomJumpDevicePlan", "getJumpIntent", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        intent.setFlags(iOptInt);
        if (!TextUtils.isEmpty(strOptString3)) {
            intent.putExtra(strOptString3, this.mJumpPath);
        }
        putExtra(intent, jSONObjectOptJSONObject, jSONObjectOptJSONObject2);
        return intent;
    }

    public static void putExtra(Intent intent, JSONObject jSONObject, JSONObject jSONObject2) {
        Iterator<String> itKeys;
        if (jSONObject != null && jSONObject2 != null && jSONObject.length() == jSONObject2.length() && intent != null && (itKeys = jSONObject.keys()) != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String strOptString = jSONObject2.optString(next);
                if (strOptString != null) {
                    parseValueAndPut(jSONObject, next, strOptString, intent);
                }
            }
        }
    }

    public CustomJumpDevicePlan(Context context, DownloadSetting downloadSetting, String str, JSONObject jSONObject) {
        super(context, downloadSetting, str);
        this.mAntiConfig = jSONObject;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    public static void parseValueAndPut(JSONObject jSONObject, String str, String str2, Intent intent) {
        str2.getClass();
        switch (str2.hashCode()) {
            case -1325958191:
                if (str2.equals("double")) {
                    intent.putExtra(str, jSONObject.optDouble(str));
                    break;
                }
                break;
            case -891985903:
                if (str2.equals("string")) {
                    intent.putExtra(str, jSONObject.optString(str));
                    break;
                }
                break;
            case 104431:
                if (str2.equals("int")) {
                    intent.putExtra(str, jSONObject.optInt(str));
                    break;
                }
                break;
            case 3327612:
                if (str2.equals("long")) {
                    intent.putExtra(str, jSONObject.optLong(str));
                    break;
                }
                break;
            case 64711720:
                if (str2.equals("boolean")) {
                    intent.putExtra(str, jSONObject.optBoolean(str));
                    break;
                }
                break;
        }
    }
}
