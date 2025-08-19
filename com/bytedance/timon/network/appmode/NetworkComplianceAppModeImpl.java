package com.bytedance.timon.network.appmode;

import X.C972820bJV;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.foundation.interfaces.ILogger;
import com.bytedance.timon.network.api.INetworkComplianceApi;
import com.bytedance.timon.network.api.INetworkComplianceApiService;
import com.bytedance.timon.network.api.NetworkComplianceBusinessService;
import com.bytedance.timon.network.impl.NetworkComplianceBusinessServiceImpl;
import com.bytedance.timon.scenecontext.SceneContextServiceImpl;
import com.bytedance.timon.scenecontext.api.ISceneContextService;
import com.bytedance.timon.scenecontext.api.SceneInfoNode;
import com.bytedance.timonbase.utils.TMThreadUtils;
import com.google.gson.JsonObject;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Field;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS552S0200000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class NetworkComplianceAppModeImpl implements INetworkComplianceApiService {
    public static volatile NetworkComplianceAppModeImpl LIZ;

    public static NetworkComplianceAppModeImpl LIZLLL() {
        if (LIZ == null) {
            synchronized (NetworkComplianceAppModeImpl.class) {
                if (LIZ == null) {
                    LIZ = new NetworkComplianceAppModeImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.timon.network.api.INetworkComplianceApiService
    public final String LIZ() {
        return "timon_network_app_mode_mark";
    }

    @Override // com.bytedance.timon.network.api.INetworkComplianceApiService
    public final String LIZIZ() {
        return "enable";
    }

    @Override // com.bytedance.timon.network.api.INetworkComplianceApiService
    public final void init() {
        NetworkComplianceBusinessService networkComplianceBusinessServiceLIZ = NetworkComplianceBusinessServiceImpl.LIZ();
        JsonObject jsonObjectLJJIIJ = networkComplianceBusinessServiceLIZ.LJJIIJ("timon_network_app_mode_mark");
        if (jsonObjectLJJIIJ != null) {
            C972820bJV.LIZ(jsonObjectLJJIIJ);
            if (C972820bJV.LIZIZ()) {
                networkComplianceBusinessServiceLIZ.LJJIJIL(new INetworkComplianceApi() { // from class: X.0iKi
                    @Override // com.bytedance.timon.network.api.INetworkComplianceApi
                    public final String name() {
                        return "app_mode_appender";
                    }

                    @Override // com.bytedance.timon.network.api.INetworkComplianceApi
                    public final INetworkComplianceApi.Type LIZ() {
                        return INetworkComplianceApi.Type.REQUEST_FUSE;
                    }

                    @Override // com.bytedance.timon.network.api.INetworkComplianceApi
                    public final INetworkComplianceApi.Priority priority() {
                        return INetworkComplianceApi.Priority.LOW;
                    }

                    @Override // com.bytedance.timon.network.api.INetworkComplianceApi
                    public final C1243010iLI LIZIZ(C1242280iK7 c1242280iK7) {
                        if (!C972820bJV.LIZIZ()) {
                            return null;
                        }
                        String str = c1242280iK7.LIZLLL;
                        String str2 = c1242280iK7.LIZJ;
                        if (C972820bJV.LIZLLL(str, str2) || ((Boolean) C972820bJV.LIZJ(str, str2).getFirst()).booleanValue()) {
                            return null;
                        }
                        return new C1243010iLI(null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("x-tm-md", C1244600iNr.LIZ())), null, null, false, false, 61);
                    }
                });
                networkComplianceBusinessServiceLIZ.LJJIJIL(new INetworkComplianceApi() { // from class: X.0iKj
                    @Override // com.bytedance.timon.network.api.INetworkComplianceApi
                    public final String name() {
                        return "app_mode_response_reporter";
                    }

                    @Override // com.bytedance.timon.network.api.INetworkComplianceApi
                    public final INetworkComplianceApi.Type LIZ() {
                        return INetworkComplianceApi.Type.RESPONSE_GUARD;
                    }

                    @Override // com.bytedance.timon.network.api.INetworkComplianceApi
                    public final INetworkComplianceApi.Priority priority() {
                        return INetworkComplianceApi.Priority.LOW;
                    }

                    @Override // com.bytedance.timon.network.api.INetworkComplianceApi
                    public final C1243010iLI LIZIZ(C1242280iK7 c1242280iK7) {
                        if (C972820bJV.LIZIZ() && !C972820bJV.LIZLLL(c1242280iK7.LIZLLL, c1242280iK7.LIZJ) && NetworkComplianceBusinessServiceImpl.LIZ().LJIJJLI()) {
                            Lazy lazy = TMThreadUtils.LIZ;
                            TMThreadUtils.LIZ(new ALambdaS552S0200000_27(this, c1242280iK7, 18));
                        }
                        return null;
                    }
                });
            }
        }
        if (SceneContextServiceImpl.LJI().enable()) {
            networkComplianceBusinessServiceLIZ.LJJIJIL(new INetworkComplianceApi() { // from class: X.0iKm
                @Override // com.bytedance.timon.network.api.INetworkComplianceApi
                public final String name() {
                    return "page_code_appender";
                }

                @Override // com.bytedance.timon.network.api.INetworkComplianceApi
                public final INetworkComplianceApi.Type LIZ() {
                    return INetworkComplianceApi.Type.REQUEST_FUSE;
                }

                @Override // com.bytedance.timon.network.api.INetworkComplianceApi
                public final INetworkComplianceApi.Priority priority() {
                    return INetworkComplianceApi.Priority.LOW;
                }

                public static String LIZJ(String str) throws NoSuchFieldException {
                    if (str != null) {
                        try {
                            Field field = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str).getField("_tmPageCode");
                            Intrinsics.checkExpressionValueIsNotNull(field, "clazz.getField(\"_tmPageCode\")");
                            return field.get(null).toString();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.tim.n.appmode.con37.PageCodeAppender", "getPageCode", "java/lang/Exception", ProfileManager.VERSION);
                            return "";
                        }
                    }
                    return "";
                }

                @Override // com.bytedance.timon.network.api.INetworkComplianceApi
                public final C1243010iLI LIZIZ(C1242280iK7 c1242280iK7) {
                    SceneInfoNode currentActivity;
                    SceneInfoNode currentFragment;
                    SceneInfoNode sceneInfoNodeLIZLLL;
                    String name;
                    String name2;
                    ISceneContextService iSceneContextServiceLJI = SceneContextServiceImpl.LJI();
                    String name3 = null;
                    if (iSceneContextServiceLJI != null) {
                        currentActivity = iSceneContextServiceLJI.getCurrentActivity();
                    } else {
                        currentActivity = null;
                    }
                    ISceneContextService iSceneContextServiceLJI2 = SceneContextServiceImpl.LJI();
                    if (iSceneContextServiceLJI2 != null) {
                        currentFragment = iSceneContextServiceLJI2.getCurrentFragment();
                    } else {
                        currentFragment = null;
                    }
                    ISceneContextService iSceneContextServiceLJI3 = SceneContextServiceImpl.LJI();
                    if (iSceneContextServiceLJI3 != null) {
                        sceneInfoNodeLIZLLL = iSceneContextServiceLJI3.LIZLLL();
                    } else {
                        sceneInfoNodeLIZLLL = null;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("");
                    if (currentActivity != null) {
                        name = currentActivity.getName();
                    } else {
                        name = null;
                    }
                    sb.append(LIZJ(name));
                    String strRelease = StringBuilderCache.release(sb);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    String strRelease2 = StringBuilderCache.release(sb2);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strRelease2);
                    if (currentFragment != null) {
                        name2 = currentFragment.getName();
                    } else {
                        name2 = null;
                    }
                    sb3.append(LIZJ(name2));
                    String strRelease3 = StringBuilderCache.release(sb3);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(strRelease3);
                    sb4.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    String strRelease4 = StringBuilderCache.release(sb4);
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(strRelease4);
                    if (sceneInfoNodeLIZLLL != null) {
                        name3 = sceneInfoNodeLIZLLL.getName();
                    }
                    sb5.append(LIZJ(name3));
                    String strRelease5 = StringBuilderCache.release(sb5);
                    ILogger iLoggerLIZLLL = C1243490iM4.LIZLLL();
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append(c1242280iK7.LIZJ);
                    sb6.append('/');
                    sb6.append(c1242280iK7.LIZLLL);
                    sb6.append(',');
                    sb6.append(strRelease5);
                    iLoggerLIZLLL.i("PageSceneAppender", StringBuilderCache.release(sb6));
                    return new C1243010iLI(null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("x-tm-pd", strRelease5)), null, null, false, false, 61);
                }
            });
        }
    }

    @Override // com.bytedance.timon.network.api.INetworkComplianceApiService
    public final void LIZJ(JsonObject jsonObject) {
        C972820bJV.LIZ(jsonObject);
    }
}
