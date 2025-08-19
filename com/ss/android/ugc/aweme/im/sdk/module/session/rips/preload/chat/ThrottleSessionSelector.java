package com.ss.android.ugc.aweme.im.sdk.module.session.rips.preload.chat;

import X.InterfaceC898203Wf;
import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ThrottleSessionSelector implements InterfaceC898203Wf {
    public static final ThrottleSessionSelector$Companion$throttleMap$1 LIZIZ = new ThrottleSessionSelector$Companion$throttleMap$1();
    public final boolean LIZ;

    public ThrottleSessionSelector(boolean z) {
        this.LIZ = z;
    }

    @Override // X.InterfaceC898203Wf
    public final List<SessionInteract> LIZ(List<? extends SessionInteract> sessionList) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(sessionList, "sessionList");
        ArrayList arrayList = new ArrayList();
        for (Object obj : sessionList) {
            String str = ((SessionInteract) obj).a;
            ThrottleSessionSelector$Companion$throttleMap$1 throttleSessionSelector$Companion$throttleMap$1 = LIZIZ;
            Long l = (Long) throttleSessionSelector$Companion$throttleMap$1.get((Object) str);
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = Long.MIN_VALUE;
            }
            if (System.currentTimeMillis() - jLongValue > 20000) {
                throttleSessionSelector$Companion$throttleMap$1.put(str, Long.valueOf(System.currentTimeMillis()));
            } else if (this.LIZ) {
                throttleSessionSelector$Companion$throttleMap$1.put(str, Long.valueOf(System.currentTimeMillis()));
            }
            arrayList.add(obj);
        }
        return arrayList;
    }
}
