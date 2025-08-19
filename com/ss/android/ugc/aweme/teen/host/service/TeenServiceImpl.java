package com.ss.android.ugc.aweme.teen.host.service;

import android.content.Context;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.TeenModeServiceProxy;
import com.ss.android.ugc.aweme.teen.api.ITeenMultiAppAdapter;
import com.ss.android.ugc.aweme.teen.api.ITeenService;
import com.ss.android.ugc.aweme.teen.homepage.ui.TeenMainActivity;
import com.ss.android.ugc.aweme.teen.host.utils.TeenPluginManager;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS999S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenServiceImpl implements ITeenService {
    public static volatile TeenServiceImpl LIZ;

    public static TeenServiceImpl LJ() {
        if (LIZ == null) {
            synchronized (TeenServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new TeenServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.teen.api.ITeenService
    public final Class<?> LIZJ() {
        return TeenMainActivity.class;
    }

    @Override // com.ss.android.ugc.aweme.teen.api.ITeenService
    public final ITeenMultiAppAdapter getMultiAppAdapter() {
        return new ITeenMultiAppAdapter() { // from class: X.0k9A
            @Override // com.ss.android.ugc.aweme.teen.api.ITeenMultiAppAdapter
            public final void LIZJ() {
            }

            @Override // com.ss.android.ugc.aweme.teen.api.ITeenMultiAppAdapter
            public final void LIZLLL() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Boolean] */
            @Override // com.ss.android.ugc.aweme.teen.api.ITeenMultiAppAdapter
            public final boolean isCreationEnable() {
                CallScope callScope = new CallScope();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = Boolean.FALSE;
                }
                return ((Boolean) callScope.getCallResult().value).booleanValue();
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v0, types: [T, java.lang.Boolean] */
            @Override // com.ss.android.ugc.aweme.teen.api.ITeenMultiAppAdapter
            public final boolean LIZ() {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                callScope.getCallResult().value = Boolean.FALSE;
                callScope.setHasMatched(true);
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult();
                    return !TeenModeServiceProxy.INSTANCE.getTeenNewDescEnable();
                }
                return ((Boolean) callScope.getCallResult().value).booleanValue();
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.Boolean] */
            /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.Boolean] */
            @Override // com.ss.android.ugc.aweme.teen.api.ITeenMultiAppAdapter
            public final boolean LIZIZ() {
                TeenModeServiceProxy teenModeServiceProxy = TeenModeServiceProxy.INSTANCE;
                if (teenModeServiceProxy.isTerminalTeen() || teenModeServiceProxy.parentalGuardianOffline()) {
                    return false;
                }
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                callScope.getCallResult().value = Boolean.TRUE;
                callScope.setHasMatched(true);
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = Boolean.FALSE;
                }
                return ((Boolean) callScope.getCallResult().value).booleanValue();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.teen.api.ITeenService
    public final int LIZIZ() {
        String str = TeenPluginManager.LIZ;
        return TeenPluginManager.LIZJ;
    }

    public static ITeenService LIZLLL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ITeenService.class, false);
        if (serviceFromMap != null) {
            return (ITeenService) serviceFromMap;
        }
        return LJ();
    }

    @Override // com.ss.android.ugc.aweme.teen.api.ITeenService
    public final void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Hive.INSTANCE.getClass();
        if (!Hive.LIZJ("com.ss.android.ugc.aweme.teen")) {
            String str = TeenPluginManager.LIZ;
            TeenPluginManager.LIZIZ(context, new ALambdaS999S0100000_12((Function2) null, (Function2<? super Boolean, ? super Integer, Unit>) 14));
        }
    }
}
