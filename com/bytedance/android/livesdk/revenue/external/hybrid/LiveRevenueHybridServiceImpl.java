package com.bytedance.android.livesdk.revenue.external.hybrid;

import X.AbstractC1428950nBC;
import X.C07VH;
import X.C1428940nBB;
import X.C1428980nBF;
import X.InterfaceC1428520nAV;
import X.InterfaceC1428990nBG;
import X.InterfaceC1429000nBH;
import com.bytedance.android.annie.api.data.subscribe.BaseDataObsProvider;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.google.gson.Gson;
import io.reactivex.disposables.Disposable;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.ALambdaS967S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class LiveRevenueHybridServiceImpl implements InterfaceC1428520nAV, C07VH {
    public final Map<String, Function2<Gson, Object, InterfaceC1428990nBG>> a = new LinkedHashMap();
    public final Map<String, Function3<Gson, DataCenter, Object, InterfaceC1429000nBH>> b = new LinkedHashMap();
    public final Map<DataCenter, C1428940nBB> c = new LinkedHashMap();

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1428520nAV
    public final synchronized void P(DataCenter dataCenter) {
        Map<String, Disposable> map;
        Collection collectionValues;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        C1428940nBB c1428940nBBRemove = this.c.remove(dataCenter);
        if (c1428940nBBRemove != null && (map = c1428940nBBRemove.LIZIZ) != null && (collectionValues = ((LinkedHashMap) map).values()) != null) {
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                ((Disposable) it.next()).dispose();
            }
        }
    }

    @Override // X.InterfaceC1428520nAV
    public final synchronized void x0(Gson gson, Function1<? super BaseDataObsProvider<?>, ? extends Disposable> register) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(register, "register");
        for (Map.Entry entry : ((LinkedHashMap) this.a).entrySet()) {
            final String str = (String) entry.getKey();
            Function2 function2 = (Function2) entry.getValue();
            C1428980nBF c1428980nBF = new C1428980nBF();
            final InterfaceC1428990nBG interfaceC1428990nBG = (InterfaceC1428990nBG) function2.invoke(gson, c1428980nBF);
            AbstractC1428950nBC abstractC1428950nBC = new AbstractC1428950nBC(str, interfaceC1428990nBG) { // from class: X.0nBD
                public final String c;
                public final InterfaceC1428990nBG d;

                @Override // com.bytedance.android.annie.api.data.subscribe.BaseDataObsProvider, com.bytedance.android.annie.api.data.subscribe.IDataProvider
                public final String key() {
                    return this.c;
                }

                @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
                public final Object LIZJ() {
                    return this.d.LIZ();
                }

                {
                    Intrinsics.checkNotNullParameter(str, "key");
                    Intrinsics.checkNotNullParameter(interfaceC1428990nBG, "state");
                    this.c = str;
                    this.d = interfaceC1428990nBG;
                }
            };
            abstractC1428950nBC.b = c1428980nBF;
            new ALambdaS914S0100000_30(abstractC1428950nBC, 1163);
            register.invoke(abstractC1428950nBC);
        }
    }

    @Override // X.InterfaceC1428520nAV
    public final synchronized void t1(Gson gson, DataCenter dataCenter, Function1<? super BaseDataObsProvider<?>, ? extends Disposable> register) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(register, "register");
        C1428940nBB c1428940nBB = new C1428940nBB(gson, dataCenter, new ALambdaS967S0100000_30(register, (Function1<? super BaseDataObsProvider<?>, ? extends Disposable>) 106));
        for (Map.Entry entry : ((LinkedHashMap) this.b).entrySet()) {
            final String str = (String) entry.getKey();
            Function3 function3 = (Function3) entry.getValue();
            C1428980nBF c1428980nBF = new C1428980nBF();
            final InterfaceC1429000nBH interfaceC1429000nBH = (InterfaceC1429000nBH) function3.invoke(gson, dataCenter, c1428980nBF);
            AbstractC1428950nBC abstractC1428950nBC = new AbstractC1428950nBC(str, interfaceC1429000nBH) { // from class: X.0nBE
                public final String c;
                public final InterfaceC1429000nBH d;

                @Override // com.bytedance.android.annie.api.data.subscribe.BaseDataObsProvider, com.bytedance.android.annie.api.data.subscribe.IDataProvider
                public final String key() {
                    return this.c;
                }

                @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
                public final Object LIZJ() {
                    return this.d.LIZ();
                }

                {
                    Intrinsics.checkNotNullParameter(str, "key");
                    Intrinsics.checkNotNullParameter(interfaceC1429000nBH, "state");
                    this.c = str;
                    this.d = interfaceC1429000nBH;
                }
            };
            abstractC1428950nBC.b = c1428980nBF;
            new ALambdaS914S0100000_30(abstractC1428950nBC, 1163);
            c1428940nBB.LIZIZ.put(str, register.invoke(abstractC1428950nBC));
        }
        this.c.put(dataCenter, c1428940nBB);
    }
}
