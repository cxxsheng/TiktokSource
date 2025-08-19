package com.ss.android.ugc.route_monitor.api;

import X.AbstractC1252760ib1;
import X.C01UM;
import X.C1253450ic8;
import X.C1253730ica;
import X.InterfaceC1251290iYe;
import X.InterfaceC1252720iax;
import X.InterfaceC1252730iay;
import X.InterfaceC1253100ibZ;
import X.InterfaceC1254360idb;
import android.app.Application;
import com.ss.android.ugc.route_monitor.impl.route_in.config.RouteInMonitorConfig;
import java.util.List;

/* loaded from: classes21.dex */
public interface IRouteLazyConfig {
    AbstractC1252760ib1 LIZ();

    boolean LIZIZ();

    List<InterfaceC1252730iay> LIZJ();

    <T> List<T> LIZLLL();

    C1253450ic8 LJ();

    List<InterfaceC1253100ibZ> LJFF();

    List<InterfaceC1251290iYe> LJI();

    List<InterfaceC1254360idb> LJII();

    C01UM LJIIIIZZ();

    List<C1253730ica> LJIIIZ();

    List<InterfaceC1252720iax> LJIIJ();

    RouteInMonitorConfig LJIIJJI();

    Application getApplication();

    boolean isDebug();
}
