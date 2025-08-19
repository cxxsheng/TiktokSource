package com.bytedance.helios.sdk.jsb;

import X.AbstractC1248690iUS;
import X.C1247580iSf;
import X.C1249210iVI;
import X.InterfaceC1247570iSe;
import com.bytedance.helios.sdk.HeliosEnvImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class JsbEventFetcherImpl extends AbstractC1248690iUS {
    public final LinkedList<C1249210iVI> mJsbEventList = new LinkedList<>();

    public JsbEventFetcherImpl() {
        C1247580iSf.LIZLLL = this;
    }

    private final long getDELAYED_MILLS() {
        HeliosEnvImpl heliosEnvImpl = HeliosEnvImpl.get();
        Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl, "HeliosEnvImpl.get()");
        return heliosEnvImpl.LJIIL.LJIIJJI().LIZJ();
    }

    private final long getTIMEOUT_MILLS() {
        HeliosEnvImpl heliosEnvImpl = HeliosEnvImpl.get();
        Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl, "HeliosEnvImpl.get()");
        return heliosEnvImpl.LJIIL.LJIIJJI().LIZ();
    }

    @Override // X.AbstractC1248690iUS
    public List<C1249210iVI> getJsbEvents() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        for (int size = this.mJsbEventList.size() - 1; size >= 0; size--) {
            C1249210iVI c1249210iVI = this.mJsbEventList.get(size);
            Intrinsics.checkExpressionValueIsNotNull(c1249210iVI, "mJsbEventList[i]");
            C1249210iVI c1249210iVI2 = c1249210iVI;
            if (jCurrentTimeMillis - c1249210iVI2.d > getTIMEOUT_MILLS() + getDELAYED_MILLS()) {
                break;
            }
            arrayList.add(c1249210iVI2);
        }
        return arrayList;
    }

    public final C1249210iVI removeTimeOutEvents() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ListIterator<C1249210iVI> listIterator = this.mJsbEventList.listIterator();
        Intrinsics.checkExpressionValueIsNotNull(listIterator, "mJsbEventList.listIterator()");
        C1249210iVI next = null;
        while (listIterator.hasNext()) {
            next = listIterator.next();
            if (jCurrentTimeMillis - next.d < getTIMEOUT_MILLS()) {
                break;
            }
            listIterator.remove();
        }
        return next;
    }

    @Override // X.AbstractC1248690iUS
    public void addJsbEvent(final C1249210iVI c1249210iVI) {
        Map<String, Set<InterfaceC1247570iSe>> map = C1247580iSf.LIZ;
        C1247580iSf.LIZIZ.post(new Runnable() { // from class: X.0iUR
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.removeTimeOutEvents();
                this.a.mJsbEventList.add(c1249210iVI);
            }
        });
    }
}
