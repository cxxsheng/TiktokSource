package com.ss.android.ugc.aweme.intelligentpopup;

import O.O;
import X.AbstractC1103060ehZ;
import X.C1114090ezM;
import X.C1114100ezN;
import X.C1114130ezQ;
import X.C1114140ezR;
import X.InterfaceC1101920efj;
import X.InterfaceC1114110ezO;
import X.InterfaceC1114190ezW;
import X.InterfaceC1114200ezX;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class IntelligentPopupServiceImpl implements IIntelligentPopupService {
    public static volatile IntelligentPopupServiceImpl LIZJ;
    public final C1114140ezR LIZ = new C1114140ezR();
    public final C1114090ezM LIZIZ = new C1114090ezM();

    public static IntelligentPopupServiceImpl LIZJ() {
        if (LIZJ == null) {
            synchronized (IntelligentPopupServiceImpl.class) {
                if (LIZJ == null) {
                    LIZJ = new IntelligentPopupServiceImpl();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.intelligentpopup.IIntelligentPopupService
    public final boolean LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        C1114140ezR c1114140ezR = this.LIZ;
        c1114140ezR.getClass();
        InterfaceC1114110ezO interfaceC1114110ezOLIZ = C1114100ezN.LIZ(key);
        if (interfaceC1114110ezOLIZ == null) {
            return true;
        }
        List<String> rules = interfaceC1114110ezOLIZ.getRules();
        if (rules != null) {
            for (String str : rules) {
                InterfaceC1114190ezW interfaceC1114190ezW = (InterfaceC1114190ezW) ((LinkedHashMap) c1114140ezR.LIZ).get(str);
                if (interfaceC1114190ezW != null && !interfaceC1114190ezW.shouldShow()) {
                    C1114130ezQ.LIZIZ(key, str, false);
                    return false;
                }
            }
        }
        C1114130ezQ.LIZIZ(key, "", true);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.intelligentpopup.IIntelligentPopupService
    public final void LIZIZ(String key, InterfaceC1114200ezX listener) {
        AbstractC1103060ehZ abstractC1103060ehZ;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(listener, "listener");
        final C1114090ezM c1114090ezM = this.LIZIZ;
        c1114090ezM.getClass();
        synchronized (c1114090ezM.LIZ) {
            InterfaceC1114110ezO interfaceC1114110ezOLIZ = C1114100ezN.LIZ(key);
            if (!c1114090ezM.LIZ.containsKey(key) && interfaceC1114110ezOLIZ != null) {
                c1114090ezM.LIZ.put(key, listener);
                List<String> listLIZIZ = interfaceC1114110ezOLIZ.LIZIZ();
                if (listLIZIZ != null) {
                    for (final String str : listLIZIZ) {
                        if (c1114090ezM.LIZIZ.containsKey(str) && !c1114090ezM.LIZJ.containsKey(str)) {
                            c1114090ezM.LIZJ.put(str, new InterfaceC1101920efj<Boolean>() { // from class: X.0ezT
                                @Override // X.InterfaceC1101920efj
                                public final void onChange(Boolean bool) {
                                    bool.booleanValue();
                                    final C1114090ezM c1114090ezM2 = c1114090ezM;
                                    final String str2 = str;
                                    c1114090ezM2.getClass();
                                    Task.callInBackground(new Callable() { // from class: X.0ezP
                                        @Override // java.util.concurrent.Callable
                                        public final Object call() {
                                            List<String> listLIZIZ2;
                                            for (String key2 : ((LinkedHashMap) c1114090ezM2.LIZ).keySet()) {
                                                try {
                                                    InterfaceC1114110ezO interfaceC1114110ezOLIZ2 = C1114100ezN.LIZ(key2);
                                                    if (interfaceC1114110ezOLIZ2 != null && (listLIZIZ2 = interfaceC1114110ezOLIZ2.LIZIZ()) != null && listLIZIZ2.contains(str2)) {
                                                        if (!c1114090ezM2.LIZ(key2)) {
                                                            if (C1114170ezU.LIZIZ.LIZ(key2)) {
                                                                InterfaceC1114200ezX interfaceC1114200ezX = (InterfaceC1114200ezX) ((LinkedHashMap) c1114090ezM2.LIZ).get(key2);
                                                                if (interfaceC1114200ezX != null) {
                                                                    interfaceC1114200ezX.LIZ(str2);
                                                                }
                                                                c1114090ezM2.LIZIZ(key2);
                                                                C1114130ezQ.LIZ(key2, str2);
                                                            }
                                                        } else {
                                                            C1114090ezM c1114090ezM3 = c1114090ezM2;
                                                            Intrinsics.checkNotNullParameter(key2, "key");
                                                            synchronized (c1114090ezM3.LIZ) {
                                                                if (c1114090ezM3.LIZ.containsKey(key2)) {
                                                                    c1114090ezM3.LIZ.remove(key2);
                                                                }
                                                            }
                                                        }
                                                    }
                                                } catch (Exception e) {
                                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int138.man.IntelligentPopupCompensateManager$notifyPopupCompensate$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                                                    C779860Ubl.LIZIZ("IntelligentPopupCompensateManager", O.C("scene ", str2, " notifyPopupCompensate error: ", e.getMessage()));
                                                }
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    });
                                }
                            });
                            InterfaceC1101920efj interfaceC1101920efj = (InterfaceC1101920efj) ((LinkedHashMap) c1114090ezM.LIZJ).get(str);
                            if (interfaceC1101920efj != null && (abstractC1103060ehZ = (AbstractC1103060ehZ) ((LinkedHashMap) c1114090ezM.LIZIZ).get(str)) != null) {
                                abstractC1103060ehZ.LIZ(interfaceC1101920efj);
                            }
                        }
                    }
                }
            }
        }
    }
}
