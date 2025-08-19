package com.bytedance.ies.xbridge.base.runtime.depend;

import X.InterfaceC1019140cWD;
import X.InterfaceC1499570p16;
import X.InterfaceC1499850p1Y;
import X.InterfaceC531520KmB;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import kotlin.Unit;

/* loaded from: classes26.dex */
public interface IHostOpenDepend {
    Unit getGeckoInfo(String str, String str2, InterfaceC1499850p1Y interfaceC1499850p1Y);

    void registerGeckoUpdateListener(String str, InterfaceC531520KmB interfaceC531520KmB);

    void scanCode(XContextProviderFactory xContextProviderFactory, boolean z, InterfaceC1499570p16 interfaceC1499570p16);

    void unRegisterGeckoUpdateListener(String str);

    Unit updateGecko(String str, String str2, InterfaceC1019140cWD interfaceC1019140cWD, boolean z);
}
