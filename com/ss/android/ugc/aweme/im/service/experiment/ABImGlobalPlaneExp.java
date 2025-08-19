package com.ss.android.ugc.aweme.im.service.experiment;

import X.C20637715iW;
import bolts.Task;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;

@ABKey("im_global_plane_expr")
/* loaded from: classes38.dex */
public final class ABImGlobalPlaneExp {

    @Group(isDefault = true, value = "默认首页、朋友页都有，开关由server控制")
    public static final C20637715iW LIZ = new C20637715iW();
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;
    public static volatile boolean LIZLLL;

    public static C20637715iW LIZIZ() {
        return (C20637715iW) LIZIZ.getValue();
    }

    static {
        UIUtils.dip2Px(PlatformAbility.LIZIZ.getApplication().getApplicationContext(), 76.0f);
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(391));
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(172));
    }

    public static boolean LIZ() {
        if (!LIZLLL) {
            LIZLLL = true;
            Task.callInBackground(new Callable() { // from class: X.0yUB
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    InterfaceC1863550yUA imGlobalPlaneService;
                    IIMInternalService iIMInternalServiceCreateIIMInternalServicebyMonsterPlugin = IMInternalService.createIIMInternalServicebyMonsterPlugin(false);
                    if (iIMInternalServiceCreateIIMInternalServicebyMonsterPlugin != null && (imGlobalPlaneService = iIMInternalServiceCreateIIMInternalServicebyMonsterPlugin.getImGlobalPlaneService()) != null) {
                        imGlobalPlaneService.LIZIZ();
                        return Unit.INSTANCE;
                    }
                    return null;
                }
            });
        }
        if (((Boolean) LIZJ.getValue()).booleanValue() && !IMInternalProxy.get().getB2CService().isSupportImEnterpriseMode()) {
            return true;
        }
        return false;
    }

    public static boolean LJ(int i) {
        if (!LIZJ(i) && !LIZLLL(i)) {
            return false;
        }
        return true;
    }

    public static boolean LIZJ(int i) {
        if (i != -1) {
            if (i != 0) {
                if (i != 1) {
                    if (i != 2 || !LIZ() || LIZIZ().LIZ() != 2) {
                        return false;
                    }
                } else {
                    if (LIZ() && LIZIZ().LIZIZ() == 2) {
                        return true;
                    }
                    return false;
                }
            } else {
                if (LIZ() && LIZIZ().LIZIZ() == 2 && LIZIZ().LIZ() == 2) {
                    return true;
                }
                return false;
            }
        } else {
            if (LIZ()) {
                if (LIZIZ().LIZIZ() == 2 || LIZIZ().LIZ() == 2) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public static boolean LIZLLL(int i) {
        if (i != -1) {
            if (i != 0) {
                if (i != 1) {
                    if (i != 2 || !LIZ() || LIZIZ().LIZ() != 3) {
                        return false;
                    }
                } else {
                    if (LIZ() && LIZIZ().LIZIZ() == 3) {
                        return true;
                    }
                    return false;
                }
            } else {
                if (LIZ() && LIZIZ().LIZIZ() == 3 && LIZIZ().LIZ() == 3) {
                    return true;
                }
                return false;
            }
        } else {
            if (LIZ()) {
                if (LIZIZ().LIZIZ() == 3 || LIZIZ().LIZ() == 3) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }
}
