package com.bytedance.locallife.dito.common.provider;

import X.C1906260zb3;
import X.C1908930zfM;
import X.C1910330zhc;
import X.InterfaceC1908820zfB;
import android.content.Context;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.model.BaseDitoModel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS417S0000000_4;
import kotlin.jvm.internal.AFLambdaS436S0000000_23;
import kotlin.jvm.internal.AFLambdaS450S0000000_37;

/* loaded from: classes32.dex */
public final class DitoBaseViewProvider implements InterfaceC1908820zfB {
    public final Map<String, C1906260zb3> LIZ;

    @Override // X.InterfaceC1908820zfB
    public final Map<String, C1906260zb3> LIZ() {
        return this.LIZ;
    }

    public DitoBaseViewProvider() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("default_nav_toolbar", new C1906260zb3(AFLambdaS417S0000000_4.get$arr$(19), AFLambdaS450S0000000_37.get$arr$(4)));
        linkedHashMap.put("dito_toolbar", new C1906260zb3(AFLambdaS436S0000000_23.get$arr$(5), AFLambdaS436S0000000_23.get$arr$(6)));
        linkedHashMap.put("default_status_view", new C1906260zb3(AFLambdaS450S0000000_37.get$arr$(5), AFLambdaS450S0000000_37.get$arr$(6)));
        linkedHashMap.put("default_load_more", new C1906260zb3(AFLambdaS450S0000000_37.get$arr$(7), AFLambdaS450S0000000_37.get$arr$(8)));
        linkedHashMap.put("auto_event_view", new C1906260zb3(AFLambdaS417S0000000_4.get$arr$(20), AFLambdaS436S0000000_23.get$arr$(2)));
        linkedHashMap.put("dito_space_view", new C1906260zb3(AFLambdaS417S0000000_4.get$arr$(18), AFLambdaS436S0000000_23.get$arr$(3)));
        linkedHashMap.put("dito_general_placeholder", new C1906260zb3(AFLambdaS450S0000000_37.get$arr$(3), AFLambdaS436S0000000_23.get$arr$(4)));
        this.LIZ = linkedHashMap;
    }

    @Override // X.InterfaceC1908820zfB
    public final BaseDitoModel<?> LIZJ(DitoViewModel ditoViewModel, C1910330zhc c1910330zhc) {
        return C1908930zfM.LIZ(ditoViewModel, c1910330zhc, this);
    }

    @Override // X.InterfaceC1908820zfB
    public final BaseDitoView<?> LIZIZ(Context context, C1910330zhc c1910330zhc, DitoViewModel ditoViewModel, BaseDitoModel<?> baseDitoModel) {
        return C1908930zfM.LIZIZ(this, context, c1910330zhc, ditoViewModel, baseDitoModel);
    }
}
