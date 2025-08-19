package com.bytedance.timon.permission_keeper.timon_system;

import X.AbstractC833410Wfw;
import X.C0ITF;
import X.C0ITG;
import X.C0WGJ;
import X.C1244540iNl;
import X.C1245210iOq;
import X.C1246130iQK;
import android.app.Application;
import com.bytedance.timon.permission_keeper.manager.PermissionKeeperManager;
import com.bytedance.timon.permission_keeper.scene_store.SceneStore;
import com.bytedance.timon.permission_keeper.utils.PermissionEventReporter;
import com.bytedance.timon.permission_keeper.utils.PermissionKeeperUtil;
import com.bytedance.timon.pipeline.TimonEntity;
import com.bytedance.timonbase.TMEnv;
import java.util.Set;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* loaded from: classes14.dex */
public final class PermissionStatusSystem extends AbstractC833410Wfw {
    public static final Set<Integer> LIZJ = SetsKt__SetsKt.setOf((Object[]) new Integer[]{102607, 102608, 102609, 102610});
    public final boolean LIZIZ;

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final String name() {
        return "PermissionStatus";
    }

    @Override // X.AbstractC833410Wfw
    public final Set<Integer> LIZ() {
        return LIZJ;
    }

    public PermissionStatusSystem(boolean z) {
        this.LIZIZ = z;
    }

    @Override // X.AbstractC833410Wfw, com.bytedance.timon.pipeline.TimonSystem
    public final boolean postInvoke(TimonEntity timonEntity) {
        if (!this.LIZIZ) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC833410Wfw, com.bytedance.timon.pipeline.TimonSystem
    public final boolean preInvoke(TimonEntity timonEntity) {
        Object objFirstOrNull;
        Application application;
        if (!this.LIZIZ) {
            return false;
        }
        C0ITF c0itfLIZLLL = timonEntity.LIZLLL(C1246130iQK.class);
        if (c0itfLIZLLL != null) {
            final C1246130iQK c1246130iQK = (C1246130iQK) c0itfLIZLLL;
            if (!LIZJ.contains(Integer.valueOf(c1246130iQK.LIZ()))) {
                return false;
            }
            Object[] objArr = c1246130iQK.f;
            if (objArr != null) {
                objFirstOrNull = ArraysKt___ArraysKt.firstOrNull(objArr);
            } else {
                objFirstOrNull = null;
            }
            if (!(objFirstOrNull instanceof String)) {
                objFirstOrNull = null;
            }
            final String str = (String) objFirstOrNull;
            if (str != null && (application = TMEnv.LJ) != null) {
                final String strLIZ = PermissionKeeperUtil.LIZ(null);
                String str2 = C0WGJ.LIZ;
                final int iCheckSelfPermission = application.checkSelfPermission(str);
                final Ref.IntRef intRef = new Ref.IntRef();
                intRef.element = iCheckSelfPermission;
                if (c1246130iQK.LIZ() != 102609 && c1246130iQK.LIZ() != 102610) {
                    if (intRef.element == 0 && strLIZ != null) {
                        intRef.element = SceneStore.LIZIZ.LIZ(strLIZ, str);
                    }
                    timonEntity.LIZ(C1245210iOq.class, new C1245210iOq(Integer.valueOf(intRef.element), true, false));
                    final String strInvoke = PermissionKeeperManager.LJIIIZ.invoke();
                    Function0<Unit> function0 = new Function0<Unit>() { // from class: com.bytedance.timon.permission_keeper.timon_system.PermissionStatusSystem$preInvoke$action$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            int iLIZ = c1246130iQK.LIZ();
                            String str3 = str;
                            String str4 = strLIZ;
                            if (str4 == null) {
                                str4 = "";
                            }
                            PermissionEventReporter.LIZ(iLIZ, iCheckSelfPermission, intRef.element, str3, str4, strInvoke);
                            return Unit.INSTANCE;
                        }
                    };
                    if (C1244540iNl.LIZ) {
                        C0ITG.LIZ(timonEntity, function0);
                        return false;
                    }
                    function0.invoke();
                    return false;
                }
                if (intRef.element == 0 && strLIZ != null && SceneStore.LIZIZ.LIZ(strLIZ, str) == -1) {
                    timonEntity.LIZ(C1245210iOq.class, new C1245210iOq(Boolean.TRUE, true, false));
                }
            }
            return false;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.pipeline.ApiCallInfo");
    }
}
