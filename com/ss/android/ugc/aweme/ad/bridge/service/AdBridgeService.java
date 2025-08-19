package com.ss.android.ugc.aweme.ad.bridge.service;

import X.C1553420qPx;
import X.InterfaceC1552240qO3;
import X.InterfaceC1553390qPu;
import android.util.LongSparseArray;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes26.dex */
public final class AdBridgeService implements InterfaceC1552240qO3 {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final C1553420qPx depend$delegate = new C1553420qPx();

    @Override // X.InterfaceC1552240qO3
    public InterfaceC1553390qPu getDepend() {
        return this.depend$delegate.getValue(this, $$delegatedProperties[0]);
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(AdBridgeService.class, "depend", "getDepend()Lcom/ss/android/ugc/aweme/ad/bridge/api/IAdBridgeDepend;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        $$delegatedProperties = new KProperty[]{mutablePropertyReference1Impl};
    }

    public void setDepend(InterfaceC1553390qPu interfaceC1553390qPu) {
        C1553420qPx c1553420qPx = this.depend$delegate;
        KProperty<Object> property = $$delegatedProperties[0];
        c1553420qPx.getClass();
        Intrinsics.checkNotNullParameter(property, "property");
        synchronized (c1553420qPx) {
            c1553420qPx.a = interfaceC1553390qPu;
            c1553420qPx.b = true;
        }
    }

    @Override // X.InterfaceC1552240qO3
    public List<IBridgeMethod> provideBridges(ContextProviderFactory contextProviderFactory, long j) {
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        LongSparseArray<ArrayList<Function1<ContextProviderFactory, IBridgeMethod>>> longSparseArray = PublicBridgeProvider.LIZ;
        ArrayList arrayList = new ArrayList();
        while (j > 0) {
            ArrayList<Function1<ContextProviderFactory, IBridgeMethod>> arrayList2 = PublicBridgeProvider.LIZ.get(j);
            if (arrayList2 != null) {
                Iterator<Function1<ContextProviderFactory, IBridgeMethod>> it = arrayList2.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().invoke(contextProviderFactory));
                }
            }
            j <<= 8;
        }
        return arrayList;
    }

    @Override // X.InterfaceC1552240qO3
    public List<IBridgeMethod> providerLegacyBridges(ContextProviderFactory contextProviderFactory, List<String> bridgeNames) {
        IBridgeMethod iBridgeMethodInvoke;
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        Intrinsics.checkNotNullParameter(bridgeNames, "bridgeNames");
        LongSparseArray<ArrayList<Function1<ContextProviderFactory, IBridgeMethod>>> longSparseArray = PublicBridgeProvider.LIZ;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = bridgeNames.iterator();
        while (it.hasNext()) {
            Function1<ContextProviderFactory, IBridgeMethod> function1 = PublicBridgeProvider.LIZIZ.get(it.next());
            if (function1 != null && (iBridgeMethodInvoke = function1.invoke(contextProviderFactory)) != null) {
                arrayList.add(iBridgeMethodInvoke);
            }
        }
        return arrayList;
    }
}
