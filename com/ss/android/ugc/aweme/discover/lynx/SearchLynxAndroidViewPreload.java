package com.ss.android.ugc.aweme.discover.lynx;

import X.InterfaceC1222520hoF;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.LynxContext;
import com.ss.android.ugc.aweme.discover.absettings.SearchPreloadAndroidViewConfig;
import com.ss.android.ugc.aweme.discover.absettings.SearchPreloadAndroidViewConfigList;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchLynxAndroidViewPreload {
    public static volatile PreloadViewPool<View> LIZ;
    public static final TransmitHandler LIZIZ;
    public static final Lazy LIZJ;
    public static final Function0<Unit> LIZLLL;
    public static boolean LJ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SearchLynxAndroidViewPreload_<clinit>_handler");
        LIZIZ = transmitHandler;
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(178));
        LIZLLL = AFLambdaS319S0000000_21.get$arr$(218);
    }

    public static View LIZIZ(String key) {
        Integer numValueOf;
        boolean z;
        Intrinsics.checkNotNullParameter(key, "key");
        PreloadViewPool<View> preloadViewPool = LIZ;
        Object objPop = null;
        if (preloadViewPool == null) {
            return null;
        }
        synchronized (preloadViewPool) {
            Stack stack = (Stack) ((Map) preloadViewPool.LIZ.getValue()).get(key);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("viewKey: ");
            sb.append(key);
            sb.append(" get stack size: ");
            if (stack == null) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(stack.size());
            }
            sb.append(numValueOf);
            StringBuilderCache.release(sb);
            if (stack != null && !stack.isEmpty()) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                objPop = stack.pop();
            }
        }
        return (View) objPop;
    }

    public static void LIZ(final Context context, SearchPreloadAndroidViewConfigList searchPreloadAndroidViewConfigList) {
        View viewOnCreateView;
        PreloadViewPool<View> preloadViewPool;
        final DisplayMetrics displayMetrics = new DisplayMetrics();
        LynxContext lynxContext = new LynxContext(context, displayMetrics) { // from class: X.0hoB
            @Override // com.lynx.tasm.behavior.LynxContext, com.lynx.tasm.behavior.ExceptionHandler
            public final void handleException(Exception exc) {
            }

            @Override // com.lynx.tasm.behavior.LynxContext, com.lynx.tasm.behavior.ExceptionHandler
            public final void handleException(Exception exc, int i) {
            }

            {
                Intrinsics.checkNotNullParameter(displayMetrics, "metrics");
            }
        };
        List<SearchPreloadAndroidViewConfig> lynxView = searchPreloadAndroidViewConfigList.getLynxView();
        if (lynxView != null) {
            for (SearchPreloadAndroidViewConfig searchPreloadAndroidViewConfig : lynxView) {
                if (searchPreloadAndroidViewConfig.getTagName() == null) {
                    return;
                }
                Behavior behavior = (Behavior) ((Map) LIZJ.getValue()).get(searchPreloadAndroidViewConfig.getTagName());
                if (behavior != null) {
                    try {
                        int amount = searchPreloadAndroidViewConfig.getAmount();
                        for (int i = 0; i < amount; i++) {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            Cloneable cloneableCreateUI = behavior.createUI(lynxContext);
                            Intrinsics.checkNotNullExpressionValue(cloneableCreateUI, "createUI(...)");
                            if ((cloneableCreateUI instanceof InterfaceC1222520hoF) && (viewOnCreateView = ((InterfaceC1222520hoF) cloneableCreateUI).onCreateView(lynxContext.getBaseContext())) != null && (preloadViewPool = LIZ) != null) {
                                String name = behavior.getName();
                                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                                preloadViewPool.LIZ(name, viewOnCreateView);
                            }
                            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("create ");
                            sb.append(behavior.getName());
                            sb.append(" time cost: ");
                            sb.append(jCurrentTimeMillis2);
                            StringBuilderCache.release(sb);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ly.sea339", "cwcon", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
        }
    }
}
