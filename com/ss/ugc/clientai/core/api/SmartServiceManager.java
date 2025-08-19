package com.ss.ugc.clientai.core.api;

import X.C19937612st;
import X.C19937712su;
import X.C19948512ue;
import X.C20011913Bq;
import X.InterfaceC19936012sd;
import X.RunnableC19937412sr;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public class SmartServiceManager {
    public static final Companion Companion = new Companion();
    public final ConcurrentHashMap<String, SmartService> LIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, ArrayList<InterfaceC19936012sd>> LIZIZ = new ConcurrentHashMap<>();

    @JvmStatic
    public static final SmartServiceManager LIZJ() {
        return Companion.instance();
    }

    public SmartService LIZIZ(String serviceName) {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        return null;
    }

    public static final class Companion {
        @JvmStatic
        public final SmartServiceManager instance() {
            SmartServiceManager smartServiceManager = C19937712su.LIZ;
            if (smartServiceManager == null) {
                return C19937612st.LIZ;
            }
            return smartServiceManager;
        }
    }

    public SmartService getService(String serviceName) {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        return this.LIZ.get(serviceName);
    }

    public final void LIZLLL(String type, InterfaceC19936012sd listener) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(listener, "listener");
        ArrayList<InterfaceC19936012sd> arrayList = this.LIZIZ.get(type);
        if (arrayList != null) {
            synchronized (arrayList) {
                arrayList.remove(listener);
            }
        }
    }

    public final void LIZ(String type, InterfaceC19936012sd listener) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.LIZIZ.get(type) == null) {
            this.LIZIZ.put(type, new ArrayList<>());
        }
        ArrayList<InterfaceC19936012sd> arrayList = this.LIZIZ.get(type);
        if (arrayList != null) {
            synchronized (arrayList) {
                if (!arrayList.contains(listener)) {
                    arrayList.add(listener);
                }
            }
        }
    }

    public void onNotifyCommonEvent(String type, C19948512ue c19948512ue) {
        Intrinsics.checkNotNullParameter(type, "type");
        ArrayList<InterfaceC19936012sd> arrayList = this.LIZIZ.get(type);
        if (arrayList != null && (!arrayList.isEmpty())) {
            ArrayList arrayList2 = new ArrayList();
            synchronized (arrayList) {
                arrayList2.addAll(arrayList);
            }
            C20011913Bq.LIZ(new RunnableC19937412sr(arrayList2, type, c19948512ue));
        }
    }
}
