package com.ss.android.ugc.aweme.im.picker.params.provided.render;

import X.C0MQM;
import X.C0MQN;
import X.C0MQP;
import X.C0MQR;
import X.C0MQS;
import X.C1740710vI2;
import X.C1842120xvb;
import X.InterfaceC1838040xp1;
import X.InterfaceC572350MQc;
import android.content.Context;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.picker.params.provided.DefaultConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* loaded from: classes6.dex */
public class DefaultHeadRender implements C0MQR {
    public InterfaceC1838040xp1 LIZ;
    public final CoroutineScope LIZIZ = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
    public final MutableSharedFlow<C0MQM> LIZJ = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
    public final Map<String, C0MQN> LIZLLL;

    @Override // X.C0MQR
    public InterfaceC572350MQc LIZIZ() {
        return null;
    }

    @Override // X.C0MQR
    public boolean LIZLLL() {
        return !(this instanceof C0MQS);
    }

    @Override // X.C0MQR
    public final MutableSharedFlow<C0MQM> LJFF() {
        return this.LIZJ;
    }

    public DefaultHeadRender() {
        int i = 0;
        IMLog2.LJIIJ(IMModuleTag.CONTACT_PICKER, "getDefaultHeadMap", null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        DefaultConfig.HeadEnum headEnum = DefaultConfig.HeadEnum.RECENT;
        linkedHashMap.put(headEnum.getHeadId(), new C0MQN(headEnum.getHeadId(), C1740710vI2.LIZJ().getString(R.string.__res_0x7f114738), (C0MQP) null, 12));
        DefaultConfig.HeadEnum headEnum2 = DefaultConfig.HeadEnum.FRIEND;
        linkedHashMap.put(headEnum2.getHeadId(), new C0MQN(headEnum2.getHeadId(), C1740710vI2.LIZJ().getString(R.string.__res_0x7f113fef), (C0MQP) null, 12));
        DefaultConfig.HeadEnum headEnum3 = DefaultConfig.HeadEnum.DEFAULT;
        linkedHashMap.put(headEnum3.getHeadId(), new C0MQN(headEnum3.getHeadId(), "#", (C0MQP) null, 12));
        ArrayList arrayList = new ArrayList();
        do {
            arrayList.add(String.valueOf((char) (i + 65)));
            i++;
        } while (i < 26);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            linkedHashMap.put(str, new C0MQN(str, str, (C0MQP) null, 12));
        }
        this.LIZLLL = linkedHashMap;
    }

    @Override // X.C0MQR
    public final void LIZ(InterfaceC1838040xp1 interfaceC1838040xp1) {
        this.LIZ = interfaceC1838040xp1;
    }

    @Override // X.C0MQR
    public Map<String, C0MQN> LJ(List<C1842120xvb> modelList) {
        Intrinsics.checkNotNullParameter(modelList, "modelList");
        return this.LIZLLL;
    }

    @Override // X.C0MQR
    public void LIZJ(Context context, C0MQN headInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(headInfo, "headInfo");
        BuildersKt__Builders_commonKt.launch$default(this.LIZIZ, null, null, new DefaultHeadRender$onSelectAll$1(this, headInfo, null), 3, null);
    }
}
