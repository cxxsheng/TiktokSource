package com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema;

import X.C1725980uuH;
import X.C1726000uuJ;
import X.C1754620veT;
import X.InterfaceC1726190uuc;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.RouteManager;
import com.bytedance.router.SmartRouter;
import com.bytedance.router.util.Util;
import com.im.infra.utils.IMExtKt;
import com.im.infra.utils.IMExtKt$tryCatch$1;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes29.dex */
public final class SupportSchemaUtils {
    public static final Map<String, Boolean> LIZ = new LinkedHashMap();

    public static String LIZ(String str) {
        Map<String, String> routeMap = RouteManager.getInstance().getRouteMap();
        String realRouteUrl = Util.getRealRouteUrl(str);
        String str2 = routeMap.get(realRouteUrl);
        if (TextUtils.isEmpty(str2)) {
            Intrinsics.checkNotNull(realRouteUrl);
            if (StringsKt__StringsJVMKt.endsWith$default(realRouteUrl, "/", false, 2, null) && realRouteUrl.length() > 1) {
                Intrinsics.checkNotNull(realRouteUrl);
                realRouteUrl = realRouteUrl.substring(0, realRouteUrl.length() - 1);
                Intrinsics.checkNotNullExpressionValue(realRouteUrl, "substring(...)");
                str2 = routeMap.get(realRouteUrl);
            }
        }
        if (TextUtils.isEmpty(str2)) {
            realRouteUrl = Util.getRouteUrl(str);
            str2 = routeMap.get(realRouteUrl);
        }
        if (TextUtils.isEmpty(str2)) {
            Intrinsics.checkNotNull(realRouteUrl);
            if (StringsKt__StringsJVMKt.endsWith$default(realRouteUrl, "/", false, 2, null) && realRouteUrl.length() > 1) {
                Intrinsics.checkNotNull(realRouteUrl);
                String strSubstring = realRouteUrl.substring(0, realRouteUrl.length() - 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                return routeMap.get(strSubstring);
            }
            return str2;
        }
        return str2;
    }

    public static boolean LIZIZ(String str, C1726000uuJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (str == null || str.length() == 0) {
            return false;
        }
        if (str.length() != 0 && !TextUtils.isEmpty(str) && Util.isLegalUrl(str) && (IMExtensionsKt.isNonNullOrEmpty(LIZ(str)) || SmartRouter.canOpen(str))) {
            try {
                String strLIZ = LIZ(str);
                if (!IMExtensionsKt.isNonNullOrEmpty(strLIZ) || !InterfaceC1726190uuc.class.isAssignableFrom(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(strLIZ))) {
                    return true;
                }
                Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(strLIZ).newInstance();
                if (!(objNewInstance instanceof InterfaceC1726190uuc)) {
                    return true;
                }
                boolean zIsSupport = ((InterfaceC1726190uuc) objNewInstance).isSupport(str, params);
                if (zIsSupport) {
                    IMLog.LIZ("isSupport " + str + ' ' + zIsSupport);
                    return zIsSupport;
                }
                IMLog.i("isSupport " + str + ' ' + zIsSupport);
                return zIsSupport;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.inp.act2.sc.sup5", "issupscnoca", "java/lang/Exception", ProfileManager.VERSION);
                IMLog.e(e);
                return true;
            }
        }
        IMLog.i("isSupport canOpen " + str + " false");
        return false;
    }

    public static void LIZJ(final String scene, String str, final String str2) {
        final String queryParameter;
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (str != null && (queryParameter = Uri.parse(str).getQueryParameter("exeunt")) != null) {
            IMExtKt.LJIJJLI(new Function0<Object>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.SupportSchemaUtils$markExeunt$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    ArrayList<String> arrayListLIZJ;
                    String strRelease;
                    C1725980uuH c1725980uuH = (C1725980uuH) GsonUtil.LIZ(queryParameter, C1725980uuH.class);
                    if (c1725980uuH.LJ() && (arrayListLIZJ = c1725980uuH.LIZJ()) != null && true == arrayListLIZJ.contains(scene)) {
                        if (c1725980uuH.LIZLLL()) {
                            String str3 = str2;
                            if (str3 != null) {
                                ConversationModelImpl conversationModelImplLIZ = C1754620veT.LIZ(str3);
                                String strLIZ = c1725980uuH.LIZ();
                                if (strLIZ == null) {
                                    strRelease = "";
                                } else {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("a:exeunt:");
                                    sb.append(strLIZ);
                                    strRelease = StringBuilderCache.release(sb);
                                }
                                conversationModelImplLIZ.LJIJI(strRelease, String.valueOf(System.currentTimeMillis() + c1725980uuH.LIZIZ()));
                                return str3;
                            }
                            return null;
                        }
                        IMLog.LIZJ("is not support dimen");
                        return Unit.INSTANCE;
                    }
                    IMLog.LIZJ("exeuntBean is not valid");
                    return Unit.INSTANCE;
                }
            }, (IMExtKt$tryCatch$1) new Function1<Exception, Unit>() { // from class: com.im.infra.utils.IMExtKt$tryCatch$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Exception exc) {
                    Exception e = exc;
                    Intrinsics.checkNotNullParameter(e, "e");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return Unit.INSTANCE;
                }
            });
        }
    }
}
