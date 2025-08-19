package com.bytedance.bdp.appbase.service.protocol.permission;

import android.net.Uri;
import com.bytedance.bdp.appbase.base.abtest.BdpAbTestService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Deprecated;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class PermissionService extends ContextService<BdpAppContext> {
    public final List<String> REQUEST_TASK_SUPPORT_PROTOCOL;
    public final List<String> REQUEST_TASK_SUPPORT_PROTOCOL_WHEN_SKIP_DOMAIN_CHECK;
    public final List<String> SOCKET_TASK_SUPPORT_PROTOCOL;
    public final List<String> SOCKET_TASK_SUPPORT_PROTOCOL_WHEN_SKIP_DOMAIN_CHECK;
    public final String TAG;

    public void checkUnsafeParams(BdpAppContext context, String url, JSONObject jSONObject, JSONObject jSONObject2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
    }

    public void checkUnsafeParamsOpt(BdpAppContext context, String url, String str, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
    }

    public abstract boolean hasWhiteListApiPermission(String str);

    public abstract boolean isApiInBlockList(String str, String str2, String str3);

    public void monitorErrorCheckDomain(String type, String url, String errMsg) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PermissionService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.TAG = "PermissionService";
        this.REQUEST_TASK_SUPPORT_PROTOCOL_WHEN_SKIP_DOMAIN_CHECK = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"https", "http"});
        this.REQUEST_TASK_SUPPORT_PROTOCOL = CollectionsKt__CollectionsJVMKt.listOf("https");
        this.SOCKET_TASK_SUPPORT_PROTOCOL_WHEN_SKIP_DOMAIN_CHECK = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"wss", "ws"});
        this.SOCKET_TASK_SUPPORT_PROTOCOL = CollectionsKt__CollectionsJVMKt.listOf("wss");
    }

    private final String getDomainCheckTarget(Uri uri) {
        int port;
        JSONObject bdpSettings = ((BdpAbTestService) BdpManager.getInst().getService(BdpAbTestService.class)).getBdpSettings("bdp_domain_check_config");
        if (bdpSettings != null && bdpSettings.optInt("check_support_port", 0) == 1 && (port = uri.getPort()) != -1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(uri.getHost());
            sb.append(':');
            sb.append(port);
            return StringBuilderCache.release(sb);
        }
        return uri.getHost();
    }

    @Deprecated(message = "checkUrlPermission instead")
    public boolean isSafeDomain(String type, String url) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(url, "url");
        return checkUrlPermission$default(this, type, url, null, 4, null).isSuccess();
    }

    private final boolean isWildCardDomainMatch(String str, String str2) {
        if (!StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) "*", false, 2, (Object) null) || !StringsKt__StringsJVMKt.startsWith$default(str2, "*.", false, 2, null)) {
            return false;
        }
        String strReplace$default = StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(str2, ".", "\\.", false, 4, (Object) null), "*\\.", "^([a-zA-Z0-9](?:[a-zA-Z0-9-]*[a-zA-Z0-9])?\\.)*", false, 4, (Object) null);
        String str3 = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isWildCardDomainMatch host:");
        sb.append(str);
        sb.append(", whiteListDomain:");
        sb.append(str2);
        sb.append(", escaped:");
        sb.append(strReplace$default);
        BdpLogger.i(str3, StringBuilderCache.release(sb));
        return new Regex(strReplace$default).matches(str);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003d, code lost:
    
        if (r4.equals("upload") != false) goto L19;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean enableSkipProtocolCheck(com.bytedance.bdp.appbase.core.IAppInfo r3, java.lang.String r4) {
        /*
            r2 = this;
            java.lang.String r0 = "appInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            boolean r0 = com.bytedance.bdp.appbase.debug.DebugUtil.isLocalTest()
            r1 = 0
            if (r0 != 0) goto L12
            return r1
        L12:
            int r0 = r4.hashCode()
            switch(r0) {
                case -838595071: goto L36;
                case 1095692943: goto L2d;
                case 1224424441: goto L23;
                case 1427818632: goto L1a;
                default: goto L19;
            }
        L19:
            return r1
        L1a:
            java.lang.String r0 = "download"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L3f
            return r1
        L23:
            java.lang.String r0 = "webview"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L3f
            return r1
        L2d:
            java.lang.String r0 = "request"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L3f
            return r1
        L36:
            java.lang.String r0 = "upload"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L19
        L3f:
            com.bytedance.bdp.bdpbase.manager.BdpManager r1 = com.bytedance.bdp.bdpbase.manager.BdpManager.getInst()
            java.lang.Class<com.bytedance.bdp.serviceapi.hostimpl.devtool.BdpDevToolService> r0 = com.bytedance.bdp.serviceapi.hostimpl.devtool.BdpDevToolService.class
            com.bytedance.bdp.bdpbase.service.IBdpService r0 = r1.getService(r0)
            com.bytedance.bdp.serviceapi.hostimpl.devtool.BdpDevToolService r0 = (com.bytedance.bdp.serviceapi.hostimpl.devtool.BdpDevToolService) r0
            boolean r0 = r0.boeSkipHttpCheck()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.appbase.service.protocol.permission.PermissionService.enableSkipProtocolCheck(com.bytedance.bdp.appbase.core.IAppInfo, java.lang.String):boolean");
    }

    private final boolean isDomainMatch(String str, String str2, String str3) {
        boolean z;
        boolean z2;
        JSONArray jSONArrayOptJSONArray;
        if (StringsKt__StringsJVMKt.startsWith$default(str2, "*.", false, 2, null)) {
            return false;
        }
        JSONObject bdpSettings = ((BdpAbTestService) BdpManager.getInst().getService(BdpAbTestService.class)).getBdpSettings("bdp_domain_check_config");
        if (bdpSettings != null && bdpSettings.optInt("sub_domain_default_support") == 1) {
            z = true;
        } else {
            z = false;
        }
        JSONObject bdpSettings2 = ((BdpAbTestService) BdpManager.getInst().getService(BdpAbTestService.class)).getBdpSettings("bdp_domain_check_config");
        if (bdpSettings2 != null && (jSONArrayOptJSONArray = bdpSettings2.optJSONArray("sub_domain_support_white_list")) != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                if (Intrinsics.areEqual(str, jSONArrayOptJSONArray.get(i))) {
                    z2 = true;
                    break;
                }
            }
            z2 = false;
        } else {
            z2 = false;
        }
        if (!z && !z2) {
            return Intrinsics.areEqual(str2, str3);
        }
        if (!Intrinsics.areEqual(str2, str3)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('.');
            sb.append(str3);
            if (!StringsKt__StringsJVMKt.endsWith$default(str2, StringBuilderCache.release(sb), false, 2, null)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean enableSkipDomainCheck(com.bytedance.bdp.appbase.core.IAppInfo r4, java.lang.String r5, java.lang.String r6) {
        /*
            r3 = this;
            java.lang.String r0 = "appInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r1 = 1
            r2 = 0
            if (r6 == 0) goto L15
            boolean r0 = kotlin.text.StringsKt.isBlank(r6)
            if (r0 != 0) goto L15
            return r2
        L15:
            int r0 = r5.hashCode()
            switch(r0) {
                case -1411064585: goto L1d;
                case -897048717: goto L56;
                case -838595071: goto L4c;
                case 1095692943: goto L43;
                case 1224424441: goto L39;
                case 1427818632: goto L30;
                default: goto L1c;
            }
        L1c:
            return r2
        L1d:
            java.lang.String r0 = "appids"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L1c
            com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo r0 = r4.getMetaInfo()
            if (r0 == 0) goto L6d
            boolean r0 = r0.isWhite
            if (r0 != r1) goto L6d
            return r1
        L30:
            java.lang.String r0 = "download"
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto L5f
            return r2
        L39:
            java.lang.String r0 = "webview"
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto L5f
            return r2
        L43:
            java.lang.String r0 = "request"
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto L5f
            return r2
        L4c:
            java.lang.String r0 = "upload"
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto L5f
            return r2
        L56:
            java.lang.String r0 = "socket"
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto L5f
            return r2
        L5f:
            boolean r0 = r4.isLocalDev()
            if (r0 != 0) goto L6c
            boolean r0 = r4.isPreview()
            if (r0 != 0) goto L6c
            r1 = 0
        L6c:
            return r1
        L6d:
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.appbase.service.protocol.permission.PermissionService.enableSkipDomainCheck(com.bytedance.bdp.appbase.core.IAppInfo, java.lang.String, java.lang.String):boolean");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0125, code lost:
    
        if (r0.LIZ(r20, r18, r13) != false) goto L62;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult<com.bytedance.bdp.appbase.service.protocol.permission.entity.UrlPermissionError> checkUrlPermission(java.lang.String r18, java.lang.String r19, java.lang.String r20) {
        /*
            Method dump skipped, instructions count: 708
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.appbase.service.protocol.permission.PermissionService.checkUrlPermission(java.lang.String, java.lang.String, java.lang.String):com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult");
    }

    public static /* synthetic */ ExtendOperateResult checkUrlPermission$default(PermissionService permissionService, String str, String str2, String str3, int i, Object obj) {
        if (obj == null) {
            if ((i & 4) != 0) {
                str3 = null;
            }
            return permissionService.checkUrlPermission(str, str2, str3);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkUrlPermission");
    }
}
