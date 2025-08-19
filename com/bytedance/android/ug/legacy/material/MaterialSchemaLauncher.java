package com.bytedance.android.ug.legacy.material;

import X.C1107090eo4;
import X.C1109640esB;
import X.C1112220ewL;
import X.C2002107m4;
import X.C335101Bq;
import Y.ACallableS406S0100000_19;
import Y.AConsumerS112S0100000_25;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.bytedance.android.ug.legacy.material.MaterialLynxGeckoPreloader;
import com.bytedance.android.ug.legacy.material.MaterialSchemaLauncher;
import com.bytedance.android.ug.legacy.material.model.MaterialSchemaConfigManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.deeplink.DeepLinkEnv$FromScene;
import com.ss.android.ugc.aweme.deeplink.IDeepLinkService;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class MaterialSchemaLauncher {
    public static final MaterialSchemaLauncher LIZ = new MaterialSchemaLauncher();
    public static final Lazy LIZIZ;
    public static volatile boolean LIZJ;
    public static boolean LIZLLL;

    public static boolean LIZ() {
        if (!LIZJ && !C1109640esB.LIZ.getBoolean("KEVA_KEY_HAS_LAUNCHED", false)) {
            return false;
        }
        return true;
    }

    static {
        Keva.getRepo("MaterialSchemaLauncher");
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(77));
        AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS112S0100000_25((AnonymousClass1) new Function1<Boolean, Unit>() { // from class: com.bytedance.android.ug.legacy.material.MaterialSchemaLauncher.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                Boolean bool2 = bool;
                if (bool2.booleanValue()) {
                    MaterialSchemaLauncher materialSchemaLauncher = MaterialSchemaLauncher.LIZ;
                    Intrinsics.checkNotNull(bool2);
                    MaterialSchemaLauncher.LIZLLL = bool2.booleanValue();
                }
                return Unit.INSTANCE;
            }
        }, 14));
    }

    public static void LIZIZ(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!((Boolean) LIZIZ.getValue()).booleanValue()) {
            CrashlyticsWrapper.log(3, "MaterialSchemaLauncher", "Not first launch");
            return;
        }
        C1112220ewL c1112220ewL = C1112220ewL.e;
        WeakReference<FragmentActivity> weakReference = new WeakReference<>(C1107090eo4.LIZ());
        c1112220ewL.b = weakReference;
        FragmentActivity fragmentActivity = weakReference.get();
        if (fragmentActivity != null && !c1112220ewL.c) {
            c1112220ewL.c = true;
            CrashlyticsWrapper.log(4, "AwemeChangeObserve", "register awemeChange Listener");
            c1112220ewL.a = C2002107m4.Zk1(fragmentActivity, fragmentActivity, c1112220ewL);
        }
        CrashlyticsWrapper.log(3, "MaterialSchemaLauncher", "requestMaterialConfig START");
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        Runnable runnable = new Runnable() { // from class: X.0f1b
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1115450f1Y c1115450f1Y = MaterialSchemaConfigManager.LIZ;
                MaterialSchemaConfigManager.LIZIZ(MaterialSchemaConfigManager.RequestMode.PREFER_CACHE, new InterfaceC1115620f1p<C1115450f1Y>(jElapsedRealtime, context) { // from class: X.0f1X
                    public final /* synthetic */ long LIZ;

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r0v12, types: [T, kotlin.Unit] */
                    /* JADX WARN: Type inference failed for: r0v35, types: [T, java.lang.Long] */
                    @Override // X.InterfaceC1115620f1p
                    public final void onResult(Object obj) {
                        String strLIZ;
                        int size;
                        Map<String, String> mapEmptyMap;
                        int iIntValue;
                        boolean z;
                        Integer numLJ;
                        String strLIZ2;
                        String strLIZ3;
                        Integer numLJ2;
                        C1115500f1d c1115500f1dLIZ;
                        Integer numLIZ;
                        long jLongValue;
                        Long lLJFF;
                        Map<String, String> mapLIZIZ;
                        C810860Vkf c810860VkfLIZLLL;
                        C1115450f1Y c1115450f1Y2 = (C1115450f1Y) obj;
                        if (c1115450f1Y2 != null && (c810860VkfLIZLLL = c1115450f1Y2.LIZLLL()) != null) {
                            strLIZ = c810860VkfLIZLLL.LIZ();
                        } else {
                            strLIZ = null;
                        }
                        if (c1115450f1Y2 != null && (mapLIZIZ = c1115450f1Y2.LIZIZ()) != null) {
                            size = mapLIZIZ.size();
                        } else {
                            size = 0;
                        }
                        HashMap map = new HashMap(size);
                        if (c1115450f1Y2 == null || (mapEmptyMap = c1115450f1Y2.LIZIZ()) == null) {
                            mapEmptyMap = MapsKt__MapsKt.emptyMap();
                        }
                        map.putAll(mapEmptyMap);
                        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - this.LIZ;
                        CallScope callScope = new CallScope();
                        AwemePaasTargetUtilsKt.getCurrentAppTarget();
                        if (!callScope.getHasMatched()) {
                            CallResult callResult = callScope.getCallResult();
                            if (c1115450f1Y2 != null && (lLJFF = c1115450f1Y2.LJFF()) != null) {
                                jLongValue = lLJFF.longValue();
                            } else {
                                jLongValue = PageSessionHandleDelay.DEFAULT;
                            }
                            callResult.value = Long.valueOf(jLongValue);
                        }
                        long jLongValue2 = ((Number) callScope.getCallResult().value).longValue();
                        if (c1115450f1Y2 != null && (c1115500f1dLIZ = c1115450f1Y2.LIZ()) != null && (numLIZ = c1115500f1dLIZ.LIZ()) != null) {
                            iIntValue = numLIZ.intValue();
                        } else {
                            iIntValue = 3;
                        }
                        if (c1115450f1Y2 != null && (numLJ2 = c1115450f1Y2.LJ()) != null && numLJ2.intValue() == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        String str = "";
                        if (z && iIntValue == 4) {
                            C967710bBG c967710bBGLIZJ = c1115450f1Y2.LIZJ();
                            if (c967710bBGLIZJ != null) {
                                strLIZ2 = c967710bBGLIZJ.LIZ();
                            } else {
                                strLIZ2 = null;
                            }
                            if (!TextUtils.isEmpty(strLIZ2)) {
                                C967710bBG c967710bBGLIZJ2 = c1115450f1Y2.LIZJ();
                                if (c967710bBGLIZJ2 == null || (strLIZ3 = c967710bBGLIZJ2.LIZ()) == null) {
                                    strLIZ3 = "";
                                }
                                MaterialLynxGeckoPreloader.LIZIZ(strLIZ3);
                            }
                        }
                        CallScope callScope2 = new CallScope();
                        AwemePaasTargetUtilsKt.getCurrentAppTarget();
                        if (!callScope2.getHasMatched()) {
                            CallResult callResult2 = callScope2.getCallResult();
                            if (jElapsedRealtime2 > jLongValue2) {
                                if (strLIZ != null) {
                                    str = strLIZ;
                                }
                                C1115460f1Z.LIZJ(-11, iIntValue, jElapsedRealtime2, str, map);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("requestPopupConfig timeout. timeoutLimit:{");
                                sb.append(jLongValue2);
                                sb.append("}, cost:{");
                                sb.append(jElapsedRealtime2);
                                sb.append('}');
                                CrashlyticsWrapper.log(5, "MaterialSchemaLauncher", StringBuilderCache.release(sb));
                                return;
                            }
                            if (c1115450f1Y2 != null && (numLJ = c1115450f1Y2.LJ()) != null && numLJ.intValue() == 0 && strLIZ != null && strLIZ.length() > 0) {
                                if ((iIntValue == 3 || iIntValue == 1) && C1145300fnh.LIZIZ(strLIZ)) {
                                    C1145300fnh.LIZ(null, 3);
                                    CrashlyticsWrapper.log(3, "MaterialSchemaLauncher", "try init mini app. waiting for dialog");
                                } else {
                                    T t2 = 0;
                                    if (iIntValue != 1 && iIntValue != 2) {
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("auto launch is disable. launchMode=");
                                        sb2.append(iIntValue);
                                        CrashlyticsWrapper.log(4, "MaterialSchemaLauncher", StringBuilderCache.release(sb2));
                                    } else {
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("jump to landing page, launchMode=");
                                        sb3.append(iIntValue);
                                        CrashlyticsWrapper.log(3, "MaterialSchemaLauncher", StringBuilderCache.release(sb3));
                                        MaterialSchemaLauncher materialSchemaLauncher = MaterialSchemaLauncher.LIZ;
                                        MaterialSchemaLauncher.LIZJ = true;
                                        C1109640esB.LIZ.storeBoolean("KEVA_KEY_HAS_LAUNCHED", true);
                                        AwemePaasTargetUtilsKt.getCurrentAppTarget();
                                        if (!callScope2.getHasMatched()) {
                                            CallResult callResult3 = callScope2.getCallResult();
                                            Activity validTopActivity = ActivityStack.getValidTopActivity();
                                            if (validTopActivity != null) {
                                                IDeepLinkService iDeepLinkServiceLIZ = DeepLinkServiceImpl.LIZ();
                                                Intent intent = new Intent();
                                                intent.setData(Uri.parse(strLIZ));
                                                iDeepLinkServiceLIZ.deeplink(validTopActivity, intent, DeepLinkEnv$FromScene.NEW_USE_LANDING);
                                                t2 = Unit.INSTANCE;
                                            }
                                            callResult3.value = t2;
                                        }
                                        callScope2.getCallResult();
                                        C1115460f1Z.LIZJ(0, iIntValue, jElapsedRealtime2, strLIZ, map);
                                        C1112220ewL.e.LIZ();
                                    }
                                }
                            } else {
                                CrashlyticsWrapper.log(5, "MaterialSchemaLauncher", "schema is empty");
                            }
                            callResult2.value = Unit.INSTANCE;
                        }
                        callScope2.getCallResult();
                    }
                }, new InterfaceC1115610f1o<C1115450f1Y>() { // from class: X.0f1g
                    @Override // X.InterfaceC1115610f1o
                    public final C1115450f1Y LIZ(C1115450f1Y input) {
                        Intrinsics.checkNotNullParameter(input, "input");
                        return input;
                    }
                }, 0L, 24);
            }
        };
        if (C335101Bq.LIZ()) {
            Task.callInBackground(new ACallableS406S0100000_19(runnable, 3));
        } else {
            runnable.run();
        }
    }
}
