package com.ss.android.ugc.aweme.task.core.api;

import X.C1103970ej2;
import X.C1110640etn;
import X.InterfaceC1103990ej4;
import X.InterfaceC784100Uib;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes19.dex */
public interface ITaskService {
    boolean LIZ(ITask iTask);

    List<ITask> LIZIZ(String str);

    void LIZJ(ITask iTask);

    C1110640etn LIZLLL(String str, String str2);

    boolean LJ(ITask iTask);

    List LJFF();

    <T> T LJI(Class<T> cls, boolean z);

    void LJII(ITask iTask);

    void LJIIIIZZ(ITask iTask);

    C1103970ej2 LJIIIZ(ITask iTask);

    void LJIIJ(String str, Map<String, ? extends Object> map);

    boolean LJIIJJI(ITask iTask, InterfaceC784100Uib interfaceC784100Uib);

    List LJIIL();

    List LJIILIIL();

    InterfaceC1103990ej4 LJIILJJIL(String str);

    ITask LJIILL(ITask iTask);

    void LJIILLIIL(ITask iTask);

    ITask LJIIZILJ(String str);

    String LJIJ();

    boolean LJIJI(ITask iTask, InterfaceC784100Uib interfaceC784100Uib);

    void LJIJJ();

    boolean LJIJJLI(ITask iTask);

    void LJIL(ITask iTask);

    void LJJ(ITask iTask);

    void LJJI(ITask iTask);

    void LJJIFFI(Map<Object, ? extends Object> map, IUploadCallback iUploadCallback, String str, String str2);

    ITaskParser getTaskParser();

    void init();

    void onSendEvent(String str, HashMap<String, Object> map);
}
