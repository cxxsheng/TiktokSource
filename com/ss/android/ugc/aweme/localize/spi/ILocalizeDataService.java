package com.ss.android.ugc.aweme.localize.spi;

import X.C377280Ejz;
import X.C377380Ek9;
import X.C377860Ekv;
import X.C378090ElI;
import X.InterfaceC377530EkO;
import X.InterfaceC377850Eku;
import X.InterfaceC377920El1;
import X.InterfaceC378160ElP;
import X.InterfaceC378580Em5;
import kotlin.coroutines.Continuation;

/* loaded from: classes54.dex */
public interface ILocalizeDataService {
    <V extends InterfaceC377530EkO> InterfaceC378580Em5<V> LIZ(Class<V> cls);

    <V extends InterfaceC377530EkO> InterfaceC378160ElP<V> LIZIZ(Class<V> cls);

    InterfaceC377920El1 LIZJ(String str);

    <V> Object LIZLLL(C377280Ejz<V> c377280Ejz, C377860Ekv c377860Ekv, Continuation<? super C378090ElI<C377380Ek9<V>>> continuation);

    InterfaceC377850Eku eventService();
}
