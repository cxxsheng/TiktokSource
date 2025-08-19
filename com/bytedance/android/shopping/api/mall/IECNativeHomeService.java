package com.bytedance.android.shopping.api.mall;

import X.C0NFI;
import X.C0NFJ;
import X.C583070Mn8;
import X.C585820MrZ;
import X.C585860Mrd;
import X.InterfaceC584010Moe;
import android.content.Context;
import com.bytedance.android.shopping.mall.homepage.ECMallFragment;
import com.bytedance.android.shopping.mall.homepage.init.MallInitTaskManager;
import com.bytedance.android.shopping.mall.homepage.pagecard.monitor.MallDeliveryMonitor;
import com.bytedance.android.shopping.mall.homepage.tools.DataEngineWrapper;
import com.bytedance.android.shopping.mall.homepage.tools.NativeMallGeckoHelper;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes7.dex */
public interface IECNativeHomeService {
    void LIZ(String str);

    void LIZIZ(C0NFI c0nfi);

    InterfaceC584010Moe LIZJ(String str);

    C585860Mrd LIZLLL();

    MallDeliveryMonitor LJ();

    NativeMallGeckoHelper LJFF();

    void LJI(String str, Function2<? super String, ? super Boolean, Unit> function2);

    void LJII(C0NFJ c0nfj);

    MallInitTaskManager LJIIIIZZ();

    void LJIIIZ();

    C585820MrZ LJIIJ(C583070Mn8 c583070Mn8);

    void LJIIJJI(Context context);

    void LJIIL(String str);

    List<Object> LJIILIIL(String str, String str2);

    DataEngineWrapper getDataEngine(String str);

    ECMallFragment getFragment();
}
