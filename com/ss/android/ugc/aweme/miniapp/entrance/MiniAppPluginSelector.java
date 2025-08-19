package com.ss.android.ugc.aweme.miniapp.entrance;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.Iterator;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class MiniAppPluginSelector {
    public static final MiniAppPluginSelector LIZ = new MiniAppPluginSelector();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(172));

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] LIZ;
        public static final /* synthetic */ int[] LIZIZ;

        static {
            int[] iArr = new int[BizType.values().length];
            try {
                iArr[BizType.MINI_APP.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.ent.MiniAppPluginSelector$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[BizType.MINI_GAME.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.m.ent.MiniAppPluginSelector$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[BizType.COMMON.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.m.ent.MiniAppPluginSelector$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[BizType.MAP.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.m.ent.MiniAppPluginSelector$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            LIZ = iArr;
            int[] iArr2 = new int[PluginType.values().length];
            try {
                iArr2[PluginType.FULL.ordinal()] = 1;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.m.ent.MiniAppPluginSelector$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr2[PluginType.START_UP.ordinal()] = 2;
            } catch (NoSuchFieldError e6) {
                CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.m.ent.MiniAppPluginSelector$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            LIZIZ = iArr2;
        }
    }

    public static MiniAppPluginController LIZ(BizType bizType) {
        Intrinsics.checkNotNullParameter(bizType, "bizType");
        return LIZIZ(bizType, PluginType.FULL);
    }

    public static MiniAppPluginController LIZJ(String packageName) {
        Object next;
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Iterator it = ((Set) LIZIZ.getValue()).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((MiniAppPluginController) next).LIZJ(), packageName)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (MiniAppPluginController) next;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [T, com.ss.android.ugc.aweme.miniapp.entrance.V8Plugin] */
    /* JADX WARN: Type inference failed for: r0v16, types: [T, com.ss.android.ugc.aweme.miniapp.entrance.MiniAppPlugin] */
    public static MiniAppPluginController LIZIZ(BizType bizType, PluginType pluginType) {
        Intrinsics.checkNotNullParameter(bizType, "bizType");
        Intrinsics.checkNotNullParameter(pluginType, "pluginType");
        int i = WhenMappings.LIZ[bizType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return MapPlugin.LIZ;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                return MiniAppPlugin.INSTANCE;
            }
            return MiniAppPlugin.INSTANCE;
        }
        if (!((Boolean) MiniAppPluginFreeSettings.LIZ.getValue()).booleanValue()) {
            return MiniAppPlugin.INSTANCE;
        }
        int i2 = WhenMappings.LIZIZ[pluginType.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                callScope.getCallResult().value = V8Plugin.LIZ;
                callScope.setHasMatched(true);
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = MiniAppPlugin.INSTANCE;
                }
                return (MiniAppPluginController) callScope.getCallResult().value;
            }
            throw new NoWhenBranchMatchedException();
        }
        return MiniAppPlugin.INSTANCE;
    }
}
