package com.bytedance.android.shopping.api.mall;

import X.C2068807wp;
import X.C583450Mnk;
import X.C584120Mop;
import X.C589610Mxg;
import X.InterfaceC587780Muj;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridConfigDTO;
import com.bytedance.forest.model.RequestParams;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;

/* loaded from: classes7.dex */
public interface IECNativeDataEngine {
    void LIZ(Map<String, ? extends Object> map);

    void LIZIZ(Object obj);

    void LIZJ();

    void LIZLLL(int i);

    void LJ(long j);

    void LJFF(String str, Function4<? super Boolean, ? super Throwable, ? super String, ? super byte[], Unit> function4);

    void LJI(C589610Mxg c589610Mxg, C2068807wp c2068807wp);

    void LJII(long j, String str);

    void LJIIIIZZ(C584120Mop c584120Mop);

    void LJIIIZ();

    void LJIIJ(long j);

    void LJIIJJI(Function5<? super Boolean, ? super Throwable, ? super String, ? super Long, ? super ECHybridConfigDTO, Unit> function5);

    void LJIIL();

    void LJIILIIL(long j);

    void LJIILJJIL(long j, String str, boolean z);

    void LJIILL(boolean z, C2068807wp c2068807wp);

    void LJIILLIIL(RequestParams requestParams, Function5 function5);

    void LJIIZILJ(Function1<? super C583450Mnk, C583450Mnk> function1);

    void LJIJ(RequestParams requestParams, InterfaceC587780Muj interfaceC587780Muj);

    void LJIJI();

    String getCacheByApiKey(String str);

    void initDataEngine(String str, Map<String, ? extends Object> map);

    boolean isReady();

    void onBundleError(long j, Integer num);

    void onBundleStart(long j);

    void onFirstScreen(long j);

    void onLeave(int i, long j);

    void onLoadStart(long j);

    void onNetEnd(long j);

    void onNetError(long j, Integer num, String str);

    void onNetStart(long j);

    void onOpenTime(long j);

    void onReport(int i);
}
