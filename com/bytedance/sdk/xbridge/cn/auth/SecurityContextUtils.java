package com.bytedance.sdk.xbridge.cn.auth;

import X.C1152920fzz;
import X.C1519610pXQ;
import X.InterfaceC1519570pXM;
import com.bytedance.ies.bullet.core.BulletEnv;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.PlatformType;
import com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall;
import com.bytedance.sdk.xbridge.cn.registry.core.BaseBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public final class SecurityContextUtils {
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"__prefetch", "downloadFile", "fetch", "downloadFileWithMetaData", "pda.awemeRequest", "request", "ttcjpay.request"});

    public static String LIZ(PlatformType platformType) {
        int i = C1152920fzz.LIZ[platformType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return "worker";
                }
                throw new NoWhenBranchMatchedException();
            }
            return "h5";
        }
        return "lynx";
    }

    public static String LJFF(String str) {
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, "?", 0, false, 6, (Object) null);
        if (iIndexOf$default == -1) {
            return str;
        }
        String strSubstring = str.substring(0, iIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String LIZIZ(CallContext callContext) {
        Intrinsics.checkNotNullParameter(callContext, "<this>");
        C1519610pXQ securityContext = callContext.getSecurityContext();
        String str = securityContext.LIZJ;
        String str2 = securityContext.LIZ;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        String str4 = securityContext.LIZIZ;
        BulletEnv.Companion companion = BulletEnv.Companion;
        String str5 = companion.getInstance().LIZLLL;
        if (str5 == null) {
            str5 = "";
        }
        String str6 = companion.getInstance().LJ;
        if (str6 == null) {
            str6 = "";
        }
        String str7 = companion.getInstance().LJFF;
        if (str7 != null) {
            str3 = str7;
        }
        String str8 = securityContext.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BridgeNetworkRequest/");
        sb.append(str);
        sb.append(" aid/");
        sb.append(str5);
        sb.append('/');
        sb.append(str6);
        sb.append("/Android/");
        sb.append(str3);
        sb.append('/');
        sb.append(str8);
        sb.append('/');
        sb.append(str4);
        sb.append(' ');
        sb.append(LJFF(str2));
        return StringBuilderCache.release(sb);
    }

    public static String LIZJ(InterfaceC1519570pXM interfaceC1519570pXM) {
        Intrinsics.checkNotNullParameter(interfaceC1519570pXM, "<this>");
        String strLIZ = interfaceC1519570pXM.LIZ();
        String strLIZIZ = interfaceC1519570pXM.LIZIZ();
        String appId = interfaceC1519570pXM.getAppId();
        String channel = interfaceC1519570pXM.getChannel();
        String appVersion = interfaceC1519570pXM.getAppVersion();
        String containerType = interfaceC1519570pXM.getContainerType();
        String methodName = interfaceC1519570pXM.getMethodName();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BridgeNetworkRequest/");
        sb.append(methodName);
        sb.append(" aid/");
        sb.append(appId);
        sb.append('/');
        sb.append(channel);
        sb.append("/Android/");
        sb.append(appVersion);
        sb.append('/');
        sb.append(containerType);
        sb.append('/');
        sb.append(strLIZIZ);
        sb.append(' ');
        sb.append(LJFF(strLIZ));
        return StringBuilderCache.release(sb);
    }

    public static String LIZLLL(IBDXBridgeContext iBDXBridgeContext) {
        Intrinsics.checkNotNullParameter(iBDXBridgeContext, "<this>");
        BaseBridgeCall<?> bridgeCall = iBDXBridgeContext.getBridgeCall();
        String str = bridgeCall.LJIILLIIL;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String str3 = bridgeCall.LJIILIIL;
        BulletEnv.Companion companion = BulletEnv.Companion;
        String str4 = companion.getInstance().LIZLLL;
        if (str4 == null) {
            str4 = "";
        }
        String str5 = companion.getInstance().LJ;
        if (str5 == null) {
            str5 = "";
        }
        String methodName = bridgeCall.getMethodName();
        String str6 = companion.getInstance().LJFF;
        if (str6 != null) {
            str2 = str6;
        }
        String strLIZ = LIZ(bridgeCall.LIZJ());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BridgeNetworkRequest/");
        sb.append(methodName);
        sb.append(" aid/");
        sb.append(str4);
        sb.append('/');
        sb.append(str5);
        sb.append("/Android/");
        sb.append(str2);
        sb.append('/');
        sb.append(strLIZ);
        sb.append('/');
        sb.append(str3);
        sb.append(' ');
        sb.append(LJFF(str));
        return StringBuilderCache.release(sb);
    }

    public static void LJ(BaseBDXBridgeContext containerContext, BaseBridgeCall call) {
        ContextProviderFactory contextProviderFactory;
        Intrinsics.checkNotNullParameter(containerContext, "containerContext");
        Intrinsics.checkNotNullParameter(call, "call");
        if (LIZ.contains(call.getMethodName()) && (contextProviderFactory = (ContextProviderFactory) containerContext.getService(ContextProviderFactory.class)) != null) {
            contextProviderFactory.registerProvider(InterfaceC1519570pXM.class, new ALambdaS862S0100000_31(call, (BaseBridgeCall<?>) 255));
        }
    }
}
