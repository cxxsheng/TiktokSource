package com.bytedance.ies.android.loki_base;

import X.C1519400pX5;
import X.C1525440pgp;
import X.C1553790qQY;
import X.C1574080qxH;
import X.C1574240qxX;
import X.C1574470qxu;
import X.C1574750qyM;
import X.C1574940qyf;
import X.InterfaceC1519340pWz;
import X.InterfaceC1559530qZo;
import X.InterfaceC1574150qxO;
import android.content.Context;
import com.bytedance.ies.android.loki_api.host.IHostResourceLoadDepend;
import com.bytedance.ies.android.loki_base.lifecycle.ComponentLifecycleWrapper;
import java.util.List;
import java.util.Map;

/* loaded from: classes26.dex */
public interface ILokiContextHolder {
    Map<String, InterfaceC1519340pWz> LIZ();

    Map<String, List<String>> LIZIZ();

    boolean LIZJ();

    C1553790qQY LIZLLL();

    C1574240qxX LJ();

    C1574750qyM LJFF();

    String LJI();

    InterfaceC1574150qxO LJII();

    ComponentLifecycleWrapper LJIIIIZZ();

    C1525440pgp LJIIIZ();

    C1519400pX5 LJIIJ();

    C1574080qxH LJIIJJI();

    InterfaceC1559530qZo LJIIL();

    C1574470qxu getContainerInfo();

    Context getContext();

    C1574940qyf getData();

    IHostResourceLoadDepend getHostResourceLoadDepend();

    List<Object> getLynxBehaviors();
}
