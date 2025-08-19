package com.bytedance.bdp.service.plug.bpea.service;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.douyin.IUITrackerService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public class BdpBpeaServiceImpl implements BdpBpeaService {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(13));

    @Override // com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaService
    public final boolean supportBpea() {
        return true;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaService
    public final void removeJSBInfo(long j, String str) {
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-uiTrackerService>(...)");
        ((IUITrackerService) value).removeJSBInfo();
        if (DebugUtil.DEBUG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("removeJSBInfo, duration:");
            sb.append(System.currentTimeMillis() - j);
            sb.append(", apiName:");
            sb.append(str);
            BdpLogger.d("BdpBpeaServiceImpl", StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaService
    public final void collectJSBInfo(long j, String apiName, String str, boolean z, String str2, String str3) {
        String str4;
        String str5;
        String str6;
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        if (z) {
            str4 = "lynx";
        } else {
            str4 = "webview";
        }
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-uiTrackerService>(...)");
        IUITrackerService iUITrackerService = (IUITrackerService) value;
        String str7 = "";
        if (str == null) {
            str5 = "";
        } else {
            str5 = str;
        }
        if (str2 == null) {
            str6 = "";
        } else {
            str6 = str2;
        }
        if (str3 != null) {
            str7 = str3;
        }
        iUITrackerService.collectMiniAppJSBInfo(apiName, str5, str4, str6, str7);
        if (DebugUtil.DEBUG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("collectJSBInfo, duration:");
            sb.append(System.currentTimeMillis() - j);
            sb.append(", appId:");
            sb.append(str2);
            sb.append(", appName:");
            sb.append(str3);
            sb.append(", apiName:");
            sb.append(apiName);
            sb.append(", fromLynx: ");
            sb.append(z);
            sb.append(", schema:");
            sb.append(str);
            BdpLogger.d("BdpBpeaServiceImpl", StringBuilderCache.release(sb));
        }
    }
}
