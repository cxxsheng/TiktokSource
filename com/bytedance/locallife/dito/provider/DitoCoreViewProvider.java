package com.bytedance.locallife.dito.provider;

import X.C1906260zb3;
import X.C1908930zfM;
import X.C1910330zhc;
import X.InterfaceC1906290zb6;
import X.InterfaceC1908820zfB;
import android.content.Context;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.model.BaseDitoModel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS417S0000000_4;
import kotlin.jvm.internal.AFLambdaS450S0000000_37;

/* loaded from: classes32.dex */
public final class DitoCoreViewProvider implements InterfaceC1908820zfB {
    public final Map<String, InterfaceC1906290zb6> LIZ;

    @Override // X.InterfaceC1908820zfB
    public final Map<String, InterfaceC1906290zb6> LIZ() {
        return this.LIZ;
    }

    public DitoCoreViewProvider() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("dito_empty_space_view", new C1906260zb3(AFLambdaS417S0000000_4.get$arr$(21), AFLambdaS450S0000000_37.get$arr$(13)));
        linkedHashMap.put("dito_view_pager", new C1906260zb3(AFLambdaS450S0000000_37.get$arr$(14), AFLambdaS450S0000000_37.get$arr$(15)));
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
