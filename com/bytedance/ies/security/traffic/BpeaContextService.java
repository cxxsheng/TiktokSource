package com.bytedance.ies.security.traffic;

import X.C1235250i8m;
import X.C1236380iAb;
import X.C1236480iAl;
import X.C1236620iAz;
import X.C1236740iBB;
import X.C1236830iBK;
import X.C1236950iBW;
import X.C1237360iCB;
import X.C1237550iCU;
import X.C963370b4G;
import X.InterfaceC1235320i8t;
import X.InterfaceC1236520iAp;
import android.os.SystemClock;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.entry.api.appjump.AppJumpEntry;
import com.bytedance.bpea.entry.api.appjump.ITransformer;
import com.bytedance.ies.security.settings.BpeaStatementPreload;
import com.bytedance.squirtle.security.jump.consumer.ConsumeManager;
import com.bytedance.timon.bpea.IBpeaBusinessService;
import com.bytedance.timonkit.Timon;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.ALambdaS105S1000000_7;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class BpeaContextService implements InterfaceC1236520iAp {
    @Override // X.InterfaceC1236520iAp
    public final String LIZ() {
        Cert certLIZ = C1237360iCB.LIZ();
        if (certLIZ != null) {
            return certLIZ.certToken();
        }
        return null;
    }

    @Override // X.InterfaceC1236520iAp
    public final Map<String, Object> LIZIZ() {
        Cert certLIZ = C1237360iCB.LIZ();
        if (certLIZ != null) {
            return certLIZ.customInfo();
        }
        return null;
    }

    public BpeaContextService() {
        AppJumpEntry.EntryCompat.INSTANCE.init(new ITransformer() { // from class: X.0iC9
            @Override // com.bytedance.bpea.entry.api.appjump.ITransformer
            public final Cert getThreadEnvCert(String entryToken, int i) {
                Intrinsics.checkNotNullParameter(entryToken, "entryToken");
                SystemClock.elapsedRealtimeNanos();
                Cert certLIZIZ = C1237360iCB.LIZIZ(i, entryToken);
                if (certLIZIZ == null) {
                    return C1237360iCB.LIZ();
                }
                return certLIZIZ;
            }
        });
        C1236480iAl c1236480iAl = C1236620iAz.LIZ;
        InterfaceC1235320i8t interfaceC1235320i8t = new InterfaceC1235320i8t() { // from class: com.bytedance.ies.security.traffic.BpeaContextService.2
            @Override // X.InterfaceC1235320i8t
            public final boolean LIZ() {
                return true;
            }

            @Override // X.InterfaceC1235320i8t
            public void onJumpEvent(C1236380iAb jumpEvent) {
                C1237550iCU c1237550iCULIZJ;
                String str;
                Intrinsics.checkNotNullParameter(jumpEvent, "jumpEvent");
                C1236830iBK c1236830iBK = jumpEvent.LJII;
                if (c1236830iBK == null) {
                    return;
                }
                Iterator<Integer> it = C1237360iCB.LIZ.iterator();
                while (true) {
                    if (it.hasNext()) {
                        c1237550iCULIZJ = C1237360iCB.LIZJ(it.next().intValue(), null);
                        if (c1237550iCULIZJ != null) {
                            break;
                        }
                    } else {
                        c1237550iCULIZJ = C1237360iCB.LIZJ(-1, "customize_start_activity");
                        break;
                    }
                }
                int i = C1236950iBW.LIZ[c1236830iBK.LIZIZ.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        C1235250i8m.LIZJ("BpeaContextService", new ALambdaS858S0100000_27(jumpEvent, 22));
                        return;
                    }
                    if (c1237550iCULIZJ != null) {
                        c1237550iCULIZJ.LIZ = new C963370b4G(-300, 2);
                    }
                    C1235250i8m.LIZJ("BpeaContextService", AFLambdaS325S0000000_27.get$arr$(59));
                    return;
                }
                Map<String, String> map = c1236830iBK.LJ;
                if (map == null || (str = map.get("pending_traffic_session")) == null) {
                    str = "";
                }
                if (c1237550iCULIZJ != null) {
                    c1237550iCULIZJ.LIZ = new C963370b4G(-301, str);
                }
                C1235250i8m.LIZJ("BpeaContextService", new ALambdaS105S1000000_7(str, 91));
            }
        };
        CopyOnWriteArrayList<InterfaceC1235320i8t> copyOnWriteArrayList = ConsumeManager.LIZ;
        if (!copyOnWriteArrayList.contains(interfaceC1235320i8t)) {
            copyOnWriteArrayList.add(interfaceC1235320i8t);
        }
        if (((Boolean) BpeaStatementPreload.LIZ.getValue()).booleanValue()) {
            Task.delay(50000L).continueWith(new Continuation() { // from class: X.0iCA
                @Override // bolts.Continuation
                public final Object then(Task task) {
                    boolean z = Timon.LIZ;
                    ((IBpeaBusinessService) Timon.LIZJ(IBpeaBusinessService.class)).LJJIJL();
                    return 0;
                }
            });
        }
    }

    @Override // X.InterfaceC1236520iAp
    public final C1236740iBB LIZJ(String cert) {
        Intrinsics.checkNotNullParameter(cert, "cert");
        boolean z = Timon.LIZ;
        Object objLJJIIZ = ((IBpeaBusinessService) Timon.LIZJ(IBpeaBusinessService.class)).LJJIIZ(cert);
        if (objLJJIIZ instanceof C1236740iBB) {
            return (C1236740iBB) objLJJIIZ;
        }
        return null;
    }
}
