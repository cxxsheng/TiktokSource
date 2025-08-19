package com.bytedance.bdp.appbase.meta.impl.meta;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.utils.BdpAppKVUtil;
import com.bytedance.bdp.appbase.meta.impl.pkg.RequestType;
import com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType;
import com.bytedance.bdp.appbase.netapi.base.ReqParamError;
import com.bytedance.bdp.appbase.network.DigestUtil;
import com.bytedance.bdp.appbase.settings.BdpInnerSettingsHelper;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.TTCodeHolder;
import com.bytedance.bdp.netapi.apt.meta.service.AbsMetaRequester;
import com.bytedance.bdp.netapi.apt.meta.service.MetaParams;
import com.bytedance.bdp.serviceapi.hostimpl.account.BdpAccountService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class BaseMetaRequester extends AbsMetaRequester {
    public static final Companion Companion = new Companion();
    public final Lazy LIZ;
    public final Context context;
    public final TriggerType triggerType;

    @JvmStatic
    public static final int getMetaHostType(Context context) {
        return Companion.getMetaHostType(context);
    }

    @Override // com.bytedance.bdp.netapi.apt.meta.service.AbsMetaRequester
    public String getOsVersionParam() {
        String RELEASE = Build.VERSION.RELEASE;
        Intrinsics.checkNotNullExpressionValue(RELEASE, "RELEASE");
        return RELEASE;
    }

    @Override // com.bytedance.bdp.netapi.apt.meta.service.AbsMetaRequester
    public String getHeader_Meta_XUSEPPE() {
        if (getMetaHostType() == 6) {
            return ProfileManager.VERSION;
        }
        return null;
    }

    @Override // com.bytedance.bdp.netapi.apt.meta.service.AbsMetaRequester
    public String getHeader_Meta_Xgwtype() {
        if (this.triggerType.getMainType() == RequestType.preload) {
            return "preload";
        }
        return null;
    }

    public final int getMetaHostType() {
        return ((Number) this.LIZ.getValue()).intValue();
    }

    @Override // com.bytedance.bdp.netapi.apt.meta.service.AbsMetaRequester
    public String getTtCodeParam() {
        String strEncode = URLEncoder.encode(TTCodeHolder.getCode(this.context).code);
        Intrinsics.checkNotNullExpressionValue(strEncode, "encode(TTCodeHolder.getCode(context).code)");
        return strEncode;
    }

    @Override // com.bytedance.bdp.netapi.apt.meta.service.AbsMetaRequester
    public String getHeader_Meta_XTTENV() {
        int metaHostType = getMetaHostType();
        if (metaHostType != 1) {
            if (metaHostType == 2 || metaHostType == 6) {
                return BdpAppKVUtil.getInstance().getSharedPreferences(this.context, "meta_request_host_sp").getString("meta_request_boe_env", "prod");
            }
        } else {
            String string = BdpAppKVUtil.getInstance().getSharedPreferences(this.context, "meta_request_host_sp").getString("meta_request_boe_env", null);
            if (string != null && string.length() != 0) {
                return string;
            }
        }
        return null;
    }

    @Override // com.bytedance.bdp.netapi.apt.meta.service.AbsMetaRequester
    public String getSumUidParam() {
        String uid = ((BdpAccountService) BdpManager.getInst().getService(BdpAccountService.class)).getUserInfo("").userId;
        if (TextUtils.isEmpty(uid)) {
            return "";
        }
        DigestUtil digestUtil = DigestUtil.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(uid, "uid");
        byte[] bytes = uid.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        String strMd5Hex = digestUtil.md5Hex(bytes);
        if (strMd5Hex != null) {
            String lowerCase = strMd5Hex.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            String strSubstring = lowerCase.substring(8, 28);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006e  */
    @Override // com.bytedance.bdp.netapi.apt.meta.service.AbsMetaRequester
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String getAbi64Param() {
        /*
            r4 = this;
            com.bytedance.bdp.bdpbase.manager.BdpManager r1 = com.bytedance.bdp.bdpbase.manager.BdpManager.getInst()
            java.lang.Class<com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService> r0 = com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService.class
            com.bytedance.bdp.bdpbase.service.IBdpService r0 = r1.getService(r0)
            com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService r0 = (com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService) r0
            com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo r0 = r0.getHostInfo()
            java.lang.String r1 = r0.getHostAbi()
            java.lang.String r0 = "hostInfo.hostAbi"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            r3 = 0
            if (r0 != 0) goto L41
            java.lang.CharSequence r0 = kotlin.text.StringsKt.trim(r1)
            java.lang.String r2 = r0.toString()
            java.util.Locale r1 = java.util.Locale.getDefault()
            java.lang.String r0 = "getDefault()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r1 = r2.toLowerCase(r1)
            java.lang.String r0 = "toLowerCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            int r0 = r1.hashCode()
            switch(r0) {
                case -1073971299: goto L5d;
                case -806050265: goto L53;
                case 117110: goto L4c;
                case 3351711: goto L49;
                case 145444210: goto L46;
                case 1431565292: goto L66;
                default: goto L41;
            }
        L41:
            java.lang.String r0 = java.lang.String.valueOf(r3)
            return r0
        L46:
            java.lang.String r0 = "armeabi-v7a"
            goto L4f
        L49:
            java.lang.String r0 = "mips"
            goto L4f
        L4c:
            java.lang.String r0 = "x86"
        L4f:
            r1.equals(r0)
            goto L41
        L53:
            java.lang.String r0 = "x86_64"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L6e
            goto L41
        L5d:
            java.lang.String r0 = "mips64"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L6e
            goto L41
        L66:
            java.lang.String r0 = "arm64-v8a"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L41
        L6e:
            r3 = 1
            goto L41
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.appbase.meta.impl.meta.BaseMetaRequester.getAbi64Param():java.lang.String");
    }

    public static final class Companion {
        @JvmStatic
        public final int getMetaHostType(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (Intrinsics.areEqual(BdpAppInfoUtil.getInstance().getChannel(), "local_test")) {
                SharedPreferences sharedPreferences = BdpAppKVUtil.getInstance().getSharedPreferences(context, "meta_request_host_sp");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("AppInfoHelper get sp: ");
                sb.append(sharedPreferences);
                BdpLogger.i("MiniAppMetaRequester", StringBuilderCache.release(sb));
                return sharedPreferences.getInt("meta_request_host_type", 4);
            }
            return 3;
        }

        public final MetaParams setupCustomMetaRequesterInfo(SchemaInfo schema, MetaParams params) {
            JSONArray jSONArrayOptJSONArray;
            String strOptString;
            Intrinsics.checkNotNullParameter(schema, "schema");
            Intrinsics.checkNotNullParameter(params, "params");
            JSONObject miniAppSettings = BdpInnerSettingsHelper.getMiniAppSettings("bdp_meta_config");
            if (miniAppSettings != null && (jSONArrayOptJSONArray = miniAppSettings.optJSONArray("meta_custom_params")) != null) {
                HashMap map = new HashMap();
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    String key = jSONArrayOptJSONArray.optString(i);
                    if (key != null && key.length() != 0) {
                        Intrinsics.checkNotNullExpressionValue(key, "key");
                        JSONObject bdpLog = schema.getBdpLog();
                        if (bdpLog == null || (strOptString = bdpLog.optString(key)) == null) {
                            strOptString = "none";
                        }
                        map.put(key, strOptString);
                    }
                }
                params.LIZ = map;
            }
            return params;
        }
    }

    public final String getMetaUrl(Context context) {
        JSONArray jSONArrayOptJSONArray;
        String strOptString;
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("metaHostType is ");
        sb.append(getMetaHostType());
        BdpLogger.i("MiniAppMetaRequester", StringBuilderCache.release(sb));
        int metaHostType = getMetaHostType();
        if (metaHostType != 1) {
            if (metaHostType != 2) {
                if (metaHostType != 5) {
                    JSONObject miniAppSettings = BdpInnerSettingsHelper.getMiniAppSettings("bdp_meta_url_v4");
                    if (miniAppSettings == null || (jSONArrayOptJSONArray = miniAppSettings.optJSONArray("urls")) == null || (strOptString = jSONArrayOptJSONArray.optString(0)) == null || strOptString.length() <= 0) {
                        return null;
                    }
                    return strOptString;
                }
                return "https://open-sandbox.douyin.com/api/apps/v3/meta";
            }
            return "https://developer-boe.toutiao.com/api/apps/v3/meta";
        }
        String string = BdpAppKVUtil.getInstance().getSharedPreferences(context, "meta_request_host_sp").getString("meta_request_host_url", null);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("read sp, metaSpecificRequestHost is ");
        sb2.append(string);
        BdpLogger.i("MiniAppMetaRequester", StringBuilderCache.release(sb2));
        if (string == null || string.length() == 0) {
            return null;
        }
        return string;
    }

    public BaseMetaRequester(Context context, TriggerType triggerType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(triggerType, "triggerType");
        this.context = context;
        this.triggerType = triggerType;
        this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 251));
    }

    @Override // com.bytedance.bdp.netapi.apt.meta.service.AbsMetaRequester
    public void check_GameMeta_RequestValidOrThrow(Map<String, String> queries, Map<String, String> reqHeader) throws ReqParamError {
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
        String str = queries.get("appid");
        if (str != null && str.length() != 0 && !Intrinsics.areEqual(str, "null")) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("API : game meta request param appid:");
        sb.append(str);
        sb.append(" is error");
        throw new ReqParamError(StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.bdp.netapi.apt.meta.service.AbsMetaRequester
    public void check_Meta_RequestValidOrThrow(Map<String, String> queries, Map<String, String> reqHeader) throws ReqParamError {
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
        String str = queries.get("appid");
        if (str != null && str.length() != 0 && !Intrinsics.areEqual(str, "null")) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("API : meta request param appid:");
        sb.append(str);
        sb.append(" is error");
        throw new ReqParamError(StringBuilderCache.release(sb));
    }
}
