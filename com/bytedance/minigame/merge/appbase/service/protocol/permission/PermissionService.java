package com.bytedance.minigame.merge.appbase.service.protocol.permission;

import android.net.Uri;
import com.bytedance.bdp.appbase.base.abtest.BdpAbTestService;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class PermissionService extends ContextService<BdpAppContext> {
    public final List<String> REQUEST_TASK_SUPPORT_PROTOCOL;
    public final List<String> REQUEST_TASK_SUPPORT_PROTOCOL_WHEN_SKIP_DOMAIN_CHECK;
    public final List<String> SOCKET_TASK_SUPPORT_PROTOCOL;
    public final List<String> SOCKET_TASK_SUPPORT_PROTOCOL_WHEN_SKIP_DOMAIN_CHECK;
    public final String TAG;
    public final Lazy disableJsControl$delegate;

    public void checkUnsafeParams(BdpAppContext context, String url, JSONObject jSONObject, JSONObject jSONObject2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
    }

    public abstract boolean enableTeenMode();

    public abstract boolean hasWhiteListApiPermission(String str);

    public abstract boolean isApiInBlockList(String str);

    public void monitorErrorCheckDomain(String type, String url, String errMsg) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
    }

    private final boolean getDisableJsControl() {
        return ((Boolean) this.disableJsControl$delegate.getValue()).booleanValue();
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
        this.disableJsControl$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 337));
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

    /* JADX WARN: Removed duplicated region for block: B:16:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean controlBridgeInvoke(java.lang.String r8) {
        /*
            r7 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.bytedance.bdp.bdpbase.manager.BdpManager r1 = com.bytedance.bdp.bdpbase.manager.BdpManager.getInst()
            java.lang.Class<com.byted.mgl.merge.service.api.privacy.IMglPrivacyService> r0 = com.byted.mgl.merge.service.api.privacy.IMglPrivacyService.class
            com.bytedance.bdp.bdpbase.service.IBdpService r0 = r1.getService(r0)
            com.byted.mgl.merge.service.api.privacy.IMglPrivacyService r0 = (com.byted.mgl.merge.service.api.privacy.IMglPrivacyService) r0
            com.byted.mgl.merge.service.api.privacy.security.ISecurityBridgeControl r3 = r0.getBridgeControlDelegate()
            java.lang.String r0 = "getInst().getService(IMg…va).bridgeControlDelegate"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r7.getAppContext()
            com.bytedance.bdp.appbase.core.IAppInfo r0 = r0.getAppInfo()
            java.lang.String r2 = r0.getAppId()
            r6 = 0
            if (r2 != 0) goto L2a
            return r6
        L2a:
            boolean r0 = r7.getDisableJsControl()
            if (r0 == 0) goto L31
            return r6
        L31:
            java.util.List r5 = r3.getValidateBridgeList()
            java.util.List r4 = r3.getFreeBridgeList()
            r1 = 1
            if (r5 == 0) goto L42
            boolean r0 = r5.isEmpty()
            if (r0 == 0) goto L4c
        L42:
            if (r4 == 0) goto Lc2
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto Lc2
            if (r5 == 0) goto L5a
        L4c:
            boolean r0 = r5.isEmpty()
            r0 = r0 ^ 1
            if (r0 != r1) goto L5a
            boolean r0 = r5.contains(r8)
            if (r0 != 0) goto L72
        L5a:
            if (r5 == 0) goto L62
            boolean r0 = r5.isEmpty()
            if (r0 == 0) goto Lc1
        L62:
            if (r4 == 0) goto Lc1
            boolean r0 = r4.isEmpty()
            r0 = r0 ^ 1
            if (r0 != r1) goto Lc1
            boolean r0 = r4.contains(r8)
            if (r0 != 0) goto Lc1
        L72:
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r7.getAppContext()
            com.bytedance.bdp.appbase.core.IAppInfo r0 = r0.getAppInfo()
            com.bytedance.bdp.bdpbase.schema.SchemaInfo r0 = r0.getSchemeInfo()
            if (r0 == 0) goto Lbf
            java.lang.String r0 = r0.getStartPagePath()
        L84:
            boolean r4 = r3.controlBridgeInvoke(r2, r8, r0)
            java.lang.String r3 = r7.TAG
            java.lang.Object[] r2 = new java.lang.Object[r1]
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "control "
            r1.append(r0)
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r7.getAppContext()
            com.bytedance.bdp.appbase.core.IAppInfo r0 = r0.getAppInfo()
            java.lang.String r0 = r0.getAppName()
            r1.append(r0)
            java.lang.String r0 = " bridge{"
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = "} invoke, flag = "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2[r6] = r0
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r3, r2)
            return r4
        Lbf:
            r0 = 0
            goto L84
        Lc1:
            return r6
        Lc2:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.minigame.merge.appbase.service.protocol.permission.PermissionService.controlBridgeInvoke(java.lang.String):boolean");
    }

    @Deprecated(message = "checkUrlPermission instead")
    public boolean isSafeDomain(String type, String url) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(url, "url");
        return checkUrlPermission(type, url).isSuccess();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public boolean enableSkipDomainCheck(IAppInfo appInfo, String type) {
        MetaInfo metaInfo;
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        Intrinsics.checkNotNullParameter(type, "type");
        switch (type.hashCode()) {
            case -1411064585:
                if (type.equals("appids") && (metaInfo = appInfo.getMetaInfo()) != null && metaInfo.isWhite) {
                    return true;
                }
                return false;
            case -897048717:
                if (!type.equals("socket")) {
                    return false;
                }
                break;
            case -838595071:
                if (!type.equals("upload")) {
                    return false;
                }
                break;
            case 1095692943:
                if (!type.equals("request")) {
                    return false;
                }
                break;
            case 1224424441:
                if (!type.equals("webview")) {
                    return false;
                }
                break;
            case 1427818632:
                if (!type.equals("download")) {
                    return false;
                }
                break;
            default:
                return false;
        }
        if (appInfo.isLocalDev() || appInfo.isPreview()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003d, code lost:
    
        if (r4.equals("upload") != false) goto L19;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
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
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.minigame.merge.appbase.service.protocol.permission.PermissionService.enableSkipProtocolCheck(com.bytedance.bdp.appbase.core.IAppInfo, java.lang.String):boolean");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x019e, code lost:
    
        if (r0 != false) goto L65;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01ef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult<com.bytedance.bdp.appbase.service.protocol.permission.entity.UrlPermissionError> checkUrlPermission(java.lang.String r18, java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 606
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.minigame.merge.appbase.service.protocol.permission.PermissionService.checkUrlPermission(java.lang.String, java.lang.String):com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult");
    }

    private final boolean isDomainMatch(String str, String str2, String str3) {
        boolean z;
        boolean z2;
        JSONArray jSONArrayOptJSONArray;
        if (!getAppContext().getAppInfo().isInteractGame()) {
            return StringsKt__StringsJVMKt.endsWith$default(str2, str3, false, 2, null);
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
}
