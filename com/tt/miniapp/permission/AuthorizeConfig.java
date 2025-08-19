package com.tt.miniapp.permission;

import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.PackageUtil;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class AuthorizeConfig {
    public final Lazy authorizeManager$delegate;
    public final BdpAppContext bdpAppContext;
    public final Lazy bindAccountSetting$delegate;
    public final Lazy hostSetting$delegate;
    public final Lazy microApkSetting$delegate;
    public final Lazy microApkSettingJson$delegate;
    public final Lazy systemSetting$delegate;
    public static final Companion Companion = new Companion();
    public static final Lazy<JSONObject> configJson$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(580));
    public static final Lazy<String> accessRecordSchema$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(577));
    public static final Lazy<String> managePhoneNumberSchema$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(581));
    public static final Lazy<String> addPhoneNumberSchema$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(578));
    public static final Lazy<ArrayList<String>> checkPhoneUsableList$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(579));
    public static final Lazy<Integer> accessRecordMaxDuration$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(576));

    public final class PermissionConfig {
        public final String description;
        public final String name;
        public final String scope;
        public final SubPagePermissionConfig subPage;
        public final /* synthetic */ AuthorizeConfig this$0;

        public final String getDescription() {
            return this.description;
        }

        public final String getName() {
            return this.name;
        }

        public final String getScope() {
            return this.scope;
        }

        public final SubPagePermissionConfig getSubPage() {
            return this.subPage;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PermissionConfig(name:");
            sb.append(this.name);
            sb.append(", scope:");
            sb.append(this.scope);
            sb.append(", description:");
            sb.append(this.description);
            sb.append("\nsubPage:");
            sb.append(this.subPage);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public PermissionConfig(AuthorizeConfig authorizeConfig, JSONObject permissionConfig) {
            Intrinsics.checkNotNullParameter(permissionConfig, "permissionConfig");
            this.this$0 = authorizeConfig;
            String strOptString = permissionConfig.optString("name");
            Intrinsics.checkNotNullExpressionValue(strOptString, "permissionConfig.optString(NAME)");
            this.name = authorizeConfig.toRealValue(strOptString);
            String strOptString2 = permissionConfig.optString("scope");
            this.scope = strOptString2 == null ? "" : strOptString2;
            String strOptString3 = permissionConfig.optString(MiPushMessage.KEY_DESC);
            Intrinsics.checkNotNullExpressionValue(strOptString3, "permissionConfig.optString(DESCRIPTION)");
            this.description = authorizeConfig.toRealValue(strOptString3);
            JSONObject jSONObjectOptJSONObject = permissionConfig.optJSONObject("sub_page");
            SubPagePermissionConfig subPagePermissionConfig = null;
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.keys().hasNext()) {
                subPagePermissionConfig = new SubPagePermissionConfig(authorizeConfig, jSONObjectOptJSONObject);
            }
            this.subPage = subPagePermissionConfig;
        }
    }

    public final class SubPagePermissionConfig {
        public final String description;
        public final String extra;
        public final SubPermissionConfig mainSwitch;
        public final String schema;
        public final JSONObject subPageConfigJson;
        public final Lazy subPermission$delegate;
        public final String subTitle;
        public final /* synthetic */ AuthorizeConfig this$0;
        public final String title;

        public final String getDescription() {
            return this.description;
        }

        public final String getExtra() {
            return this.extra;
        }

        public final SubPermissionConfig getMainSwitch() {
            return this.mainSwitch;
        }

        public final String getSchema() {
            return this.schema;
        }

        public final String getSubTitle() {
            return this.subTitle;
        }

        public final String getTitle() {
            return this.title;
        }

        public final List<SubPermissionConfig> getSubPermission() {
            return (List) this.subPermission$delegate.getValue();
        }

        public String toString() {
            boolean z;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SubPermissionConfig(title:");
            sb.append(this.title);
            sb.append(", description:");
            sb.append(this.description);
            sb.append(", schema:");
            sb.append(this.schema);
            sb.append(", hasMainSwitch:");
            if (this.mainSwitch != null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            sb.append(", hasSubPermission:");
            sb.append(!getSubPermission().isEmpty());
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public SubPagePermissionConfig(AuthorizeConfig authorizeConfig, JSONObject subPageConfigJson) {
            Intrinsics.checkNotNullParameter(subPageConfigJson, "subPageConfigJson");
            this.this$0 = authorizeConfig;
            this.subPageConfigJson = subPageConfigJson;
            String strOptString = subPageConfigJson.optString("schema");
            Intrinsics.checkNotNullExpressionValue(strOptString, "subPageConfigJson.optString(SCHEMA)");
            this.schema = authorizeConfig.toRealValue(strOptString);
            String strOptString2 = subPageConfigJson.optString(MiPushMessage.KEY_TITLE);
            Intrinsics.checkNotNullExpressionValue(strOptString2, "subPageConfigJson.optString(TITLE)");
            this.title = authorizeConfig.toRealValue(strOptString2);
            String strOptString3 = subPageConfigJson.optString("sub_title");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "subPageConfigJson.optString(SUB_TITLE)");
            this.subTitle = authorizeConfig.toRealValue(strOptString3);
            String strOptString4 = subPageConfigJson.optString(MiPushMessage.KEY_DESC);
            Intrinsics.checkNotNullExpressionValue(strOptString4, "subPageConfigJson.optString(DESCRIPTION)");
            this.description = authorizeConfig.toRealValue(strOptString4);
            JSONObject jSONObjectOptJSONObject = subPageConfigJson.optJSONObject("main_switch");
            SubPermissionConfig subPermissionConfig = null;
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.keys().hasNext()) {
                subPermissionConfig = authorizeConfig.new SubPermissionConfig(jSONObjectOptJSONObject);
            }
            this.mainSwitch = subPermissionConfig;
            String strOptString5 = subPageConfigJson.optString(MiPushMessage.KEY_EXTRA);
            Intrinsics.checkNotNullExpressionValue(strOptString5, "subPageConfigJson.optString(EXTRA)");
            this.extra = authorizeConfig.toRealValue(strOptString5);
            this.subPermission$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS536S0200000_11(this, authorizeConfig, 140));
        }
    }

    public final class SubPermissionConfig {
        public final String description;
        public final String name;
        public final String scope;

        public final String getDescription() {
            return this.description;
        }

        public final String getName() {
            return this.name;
        }

        public final String getScope() {
            return this.scope;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SubPermissionConfig(name:");
            sb.append(this.name);
            sb.append(", description:");
            sb.append(this.description);
            sb.append(", scope:");
            sb.append(this.scope);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public SubPermissionConfig(JSONObject jSONObject) {
            String strOptString;
            String strOptString2;
            String strOptString3;
            String realValue = null;
            String realValue2 = (jSONObject == null || (strOptString3 = jSONObject.optString("name")) == null || (realValue2 = AuthorizeConfig.this.toRealValue(strOptString3)) == null) ? "" : realValue2;
            this.name = realValue2;
            if (jSONObject != null && (strOptString2 = jSONObject.optString(MiPushMessage.KEY_DESC)) != null) {
                realValue = AuthorizeConfig.this.toRealValue(strOptString2);
            }
            this.description = realValue;
            if (jSONObject != null && (strOptString = jSONObject.optString("scope")) != null) {
                realValue2 = strOptString;
            }
            this.scope = realValue2;
        }
    }

    public static final class Companion {
        public final int getAccessRecordMaxDuration() {
            return AuthorizeConfig.accessRecordMaxDuration$delegate.getValue().intValue();
        }

        public final String getAccessRecordSchema() {
            return AuthorizeConfig.accessRecordSchema$delegate.getValue();
        }

        public final String getAddPhoneNumberSchema() {
            return AuthorizeConfig.addPhoneNumberSchema$delegate.getValue();
        }

        public final ArrayList<String> getCheckPhoneUsableList() {
            return AuthorizeConfig.checkPhoneUsableList$delegate.getValue();
        }

        public final JSONObject getConfigJson() {
            return AuthorizeConfig.configJson$delegate.getValue();
        }

        public final String getManagePhoneNumberSchema() {
            return AuthorizeConfig.managePhoneNumberSchema$delegate.getValue();
        }
    }

    public final AuthorizeManager getAuthorizeManager() {
        return (AuthorizeManager) this.authorizeManager$delegate.getValue();
    }

    public final List<PermissionConfig> getBindAccountSetting() {
        return (List) this.bindAccountSetting$delegate.getValue();
    }

    public final List<PermissionConfig> getHostSetting() {
        return (List) this.hostSetting$delegate.getValue();
    }

    public final List<PermissionConfig> getMicroApkSetting() {
        return (List) this.microApkSetting$delegate.getValue();
    }

    public final JSONArray getMicroApkSettingJson() {
        return (JSONArray) this.microApkSettingJson$delegate.getValue();
    }

    public final List<PermissionConfig> getSystemSetting() {
        return (List) this.systemSetting$delegate.getValue();
    }

    public final SubPagePermissionConfig getSubPagePermissionConfig(String scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        PermissionConfig permissionConfig = getPermissionConfig(scope);
        if (permissionConfig != null) {
            return permissionConfig.getSubPage();
        }
        return null;
    }

    public final List<PermissionConfig> toSettingList(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            try {
                Object obj = jSONArray.get(i);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.json.JSONObject");
                arrayList.add(new PermissionConfig(this, (JSONObject) obj));
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.per.aut54", "tsetli", "java/lang/ClassCastException", ProfileManager.VERSION);
                BdpLogger.d("AuthorizeConfig", "cast json fail");
            }
        }
        return arrayList;
    }

    public AuthorizeConfig(BdpAppContext bdpAppContext) {
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
        this.bdpAppContext = bdpAppContext;
        this.authorizeManager$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 627));
        this.hostSetting$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 629));
        this.systemSetting$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 631));
        this.bindAccountSetting$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 628));
        this.microApkSettingJson$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(582));
        this.microApkSetting$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 630));
    }

    public final String toRealValue(String str) {
        String applicationName = PackageUtil.getApplicationName(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication());
        Intrinsics.checkNotNullExpressionValue(applicationName, "getApplicationName(\n    …ss.java).hostApplication)");
        String strReplace$default = StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(str, "hostName", applicationName, false, 4, (Object) null), "appName", this.bdpAppContext.getAppInfo().getAppName(), false, 4, (Object) null);
        String appId = this.bdpAppContext.getAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        return StringsKt__StringsJVMKt.replace$default(strReplace$default, "appId", appId, false, 4, (Object) null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x006f, code lost:
    
        if (r2 == null) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.tt.miniapp.permission.AuthorizeConfig.PermissionConfig getPermissionConfig(java.lang.String r5) {
        /*
            r4 = this;
            java.lang.String r0 = "scope"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.util.List r0 = r4.getHostSetting()
            java.util.Iterator r1 = r0.iterator()
        Ld:
            boolean r0 = r1.hasNext()
            r3 = 0
            if (r0 == 0) goto L9a
            java.lang.Object r2 = r1.next()
            r0 = r2
            com.tt.miniapp.permission.AuthorizeConfig$PermissionConfig r0 = (com.tt.miniapp.permission.AuthorizeConfig.PermissionConfig) r0
            java.lang.String r0 = r0.getScope()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
            if (r0 == 0) goto Ld
        L25:
            com.tt.miniapp.permission.AuthorizeConfig$PermissionConfig r2 = (com.tt.miniapp.permission.AuthorizeConfig.PermissionConfig) r2
            if (r2 != 0) goto L9c
            java.util.List r0 = r4.getSystemSetting()
            java.util.Iterator r1 = r0.iterator()
        L31:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L98
            java.lang.Object r2 = r1.next()
            r0 = r2
            com.tt.miniapp.permission.AuthorizeConfig$PermissionConfig r0 = (com.tt.miniapp.permission.AuthorizeConfig.PermissionConfig) r0
            java.lang.String r0 = r0.getScope()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
            if (r0 == 0) goto L31
        L48:
            com.tt.miniapp.permission.AuthorizeConfig$PermissionConfig r2 = (com.tt.miniapp.permission.AuthorizeConfig.PermissionConfig) r2
            if (r2 != 0) goto L9c
            java.util.List r0 = r4.getBindAccountSetting()
            if (r0 == 0) goto L71
            java.util.Iterator r1 = r0.iterator()
        L56:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L96
            java.lang.Object r2 = r1.next()
            r0 = r2
            com.tt.miniapp.permission.AuthorizeConfig$PermissionConfig r0 = (com.tt.miniapp.permission.AuthorizeConfig.PermissionConfig) r0
            java.lang.String r0 = r0.getScope()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
            if (r0 == 0) goto L56
        L6d:
            com.tt.miniapp.permission.AuthorizeConfig$PermissionConfig r2 = (com.tt.miniapp.permission.AuthorizeConfig.PermissionConfig) r2
            if (r2 != 0) goto L9c
        L71:
            java.util.List r0 = r4.getMicroApkSetting()
            if (r0 == 0) goto L95
            java.util.Iterator r2 = r0.iterator()
        L7b:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L93
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.tt.miniapp.permission.AuthorizeConfig$PermissionConfig r0 = (com.tt.miniapp.permission.AuthorizeConfig.PermissionConfig) r0
            java.lang.String r0 = r0.getScope()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
            if (r0 == 0) goto L7b
            r3 = r1
        L93:
            com.tt.miniapp.permission.AuthorizeConfig$PermissionConfig r3 = (com.tt.miniapp.permission.AuthorizeConfig.PermissionConfig) r3
        L95:
            return r3
        L96:
            r2 = r3
            goto L6d
        L98:
            r2 = r3
            goto L48
        L9a:
            r2 = r3
            goto L25
        L9c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.permission.AuthorizeConfig.getPermissionConfig(java.lang.String):com.tt.miniapp.permission.AuthorizeConfig$PermissionConfig");
    }
}
