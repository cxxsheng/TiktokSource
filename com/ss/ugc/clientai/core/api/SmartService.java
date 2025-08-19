package com.ss.ugc.clientai.core.api;

import X.AnonymousClass1331;
import X.AnonymousClass1336;
import X.C19948512ue;
import X.C20011913Bq;
import X.InterfaceC19956812vz;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public abstract class SmartService {
    public static final /* synthetic */ int d = 0;
    public final ArrayList<InterfaceC19956812vz> a;
    public SmartServiceConfig b;
    public final String c;

    public interface Callback {
        void onSmartResult(SmartOutputData smartOutputData);
    }

    public C19948512ue LIZLLL(String method, C19948512ue c19948512ue) {
        Intrinsics.checkNotNullParameter(method, "method");
        return null;
    }

    public boolean LJI() {
        return true;
    }

    public abstract SmartOutputData LJII();

    public void LJIIIZ() {
    }

    public void LJIIJJI(long j, SmartInputData smartInputData, Callback callback) {
    }

    public abstract boolean enable();

    public SmartOutputData runSync(SmartInputData smartInputData) {
        return null;
    }

    public void LJFF(SmartServiceConfig smartServiceConfig) {
        this.b = smartServiceConfig;
    }

    public final void LJIIJ(InterfaceC19956812vz interfaceC19956812vz) {
        if (interfaceC19956812vz != null) {
            synchronized (this.a) {
                this.a.remove(interfaceC19956812vz);
            }
        }
    }

    public SmartService(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.c = name;
        this.a = new ArrayList<>();
    }

    public void LIZIZ(InterfaceC19956812vz interfaceC19956812vz) {
        if (interfaceC19956812vz != null) {
            synchronized (this.a) {
                if (!this.a.contains(interfaceC19956812vz)) {
                    this.a.add(interfaceC19956812vz);
                }
            }
        }
    }

    public final void LJIIIIZZ(SmartOutputData smartOutputData) {
        ArrayList arrayList;
        if (!this.a.isEmpty()) {
            synchronized (this.a) {
                arrayList = new ArrayList(this.a);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((InterfaceC19956812vz) it.next()).LJIIZILJ(smartOutputData);
            }
        }
    }

    public final void runAsync(SmartInputData smartInputData, Callback callback) {
        LJIIJJI(0L, smartInputData, callback);
    }

    public final List<AnonymousClass1331> LJIILIIL(List<? extends SmartInputData> list, SmartInputData smartInputData) {
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            SmartInputData smartInputData2 = (SmartInputData) ((ArrayList) list).get(i);
            if (smartInputData2 != null && smartInputData != null) {
                smartInputData2.LJ(smartInputData);
            }
            SmartOutputData smartOutputDataRunSync = runSync(smartInputData2);
            if (smartOutputDataRunSync != null) {
                smartOutputDataRunSync.LIZLLL(Integer.valueOf(i), "batch_index");
            }
            arrayList.add(new AnonymousClass1331(smartInputData2, smartOutputDataRunSync));
        }
        return arrayList;
    }

    public final void LIZJ(final List<? extends SmartInputData> batchInputs, final int i, final ArrayList<AnonymousClass1331> batchResults, final AnonymousClass1336 anonymousClass1336) {
        Intrinsics.checkNotNullParameter(batchInputs, "batchInputs");
        Intrinsics.checkNotNullParameter(batchResults, "batchResults");
        if (i >= 0 && i < batchInputs.size() && i < batchResults.size()) {
            runAsync(batchInputs.get(i), new Callback() { // from class: X.1330
                @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                public final void onSmartResult(SmartOutputData smartOutputData) {
                    if (smartOutputData != null) {
                        smartOutputData.LIZLLL(Integer.valueOf(i), "batch_index");
                    }
                    ((AnonymousClass1331) batchResults.get(i)).LIZIZ = smartOutputData;
                    int i2 = i + 1;
                    if (i2 < batchInputs.size() && i2 < batchResults.size()) {
                        this.LIZ.LIZJ(batchInputs, i2, batchResults, anonymousClass1336);
                        return;
                    }
                    AnonymousClass1336 anonymousClass13362 = anonymousClass1336;
                    if (anonymousClass13362 == null) {
                        return;
                    }
                    anonymousClass13362.LIZ(batchResults);
                }
            });
        } else if (anonymousClass1336 != null) {
            anonymousClass1336.LIZ(batchResults);
        }
    }

    public final void LJIIL(long j, final List<? extends SmartInputData> list, SmartInputData smartInputData, final AnonymousClass1336 anonymousClass1336) {
        final ArrayList<AnonymousClass1331> arrayList = new ArrayList<>();
        ArrayList arrayList2 = (ArrayList) list;
        if (arrayList2.isEmpty()) {
            anonymousClass1336.LIZ(arrayList);
            return;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            SmartInputData smartInputData2 = (SmartInputData) arrayList2.get(i);
            if (smartInputData2 != null && smartInputData != null) {
                smartInputData2.LJ(smartInputData);
            }
            arrayList.add(new AnonymousClass1331(smartInputData2, null));
        }
        if (j > 0) {
            C20011913Bq.LIZIZ(j, new Runnable() { // from class: X.1335
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZJ(list, 0, arrayList, anonymousClass1336);
                }
            });
        } else {
            LIZJ(list, 0, arrayList, anonymousClass1336);
        }
    }
}
