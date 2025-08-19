package com.ss.android.ugc.aweme.utils;

import X.AbstractC2139608Jr;
import X.InterfaceC1288740jX3;
import X.InterfaceC1288750jX4;
import android.view.Window;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.horizon.view.HandyViewPager;
import dmt.viewpager.DmtViewPager;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* loaded from: classes28.dex */
public interface FpsMonitor {
    RealFpsMonitor LIZ(Object obj, String str);

    void LIZIZ(AbstractC2139608Jr abstractC2139608Jr);

    RealFpsMonitor LIZJ(Function0 function0);

    void LIZLLL();

    void LJ(HandyViewPager handyViewPager);

    void LJFF(DmtViewPager dmtViewPager, InterfaceC1288750jX4 interfaceC1288750jX4);

    RealFpsMonitor LJI(Map map);

    void LJII(long j);

    void LJIIIIZZ(long j);

    RealFpsMonitor LJIIIZ(InterfaceC1288740jX3 interfaceC1288740jX3);

    void LJIIJ(ViewPager viewPager);

    void LLI(Window window);

    Object getExtra(String str);

    FpsMonitor putExtra(String str, Object obj);

    FpsMonitor setMonitorListener(IFpsMonitorListener iFpsMonitorListener);

    void start();

    void startRecyclerView(RecyclerView recyclerView);

    void stop();
}
