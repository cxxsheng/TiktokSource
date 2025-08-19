package com.bytedance.locallife.dito.common.action;

import X.C1911500zjV;
import X.C1911960zkF;
import X.C1911980zkH;
import X.C556101zQ;
import android.text.TextUtils;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.event.action.IDitoActionHandlerSpi;
import com.bytedance.locallife.dito.model.BaseDitoModel;
import com.vivo.push.BuildConfig;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class TopModelActionHandler implements IDitoActionHandlerSpi {
    public final String a = "top_model";

    @Override // com.bytedance.locallife.dito.event.action.IDitoActionHandlerSpi
    public final String getType() {
        return this.a;
    }

    @Override // X.InterfaceC1912060zkP
    public final String getName() {
        return C1911980zkH.LIZ(this);
    }

    @Override // X.InterfaceC1912060zkP
    public final boolean LJJIFFI(DitoViewModel viewModel, C1911960zkF ditoAction) {
        String strLIZ;
        Object obj;
        String str;
        Object obj2;
        int iIntValue;
        Boolean bool;
        Integer num;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(ditoAction, "ditoAction");
        Map<String, Object> map = ditoAction.LJII;
        Object obj3 = null;
        if (map != null) {
            strLIZ = C556101zQ.LIZ(map, "dito_trace_session_id");
        } else {
            strLIZ = null;
        }
        boolean zBooleanValue = false;
        if (!TextUtils.isEmpty(strLIZ) && !TextUtils.equals(viewModel.z.get("dito_trace_session_id"), strLIZ)) {
            return false;
        }
        Map<String, Object> map2 = ditoAction.LJII;
        if (map2 != null) {
            obj = map2.get("component_name");
        } else {
            obj = null;
        }
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        BaseDitoModel baseDitoModelLJFF = DitoViewModel.LJFF(viewModel, str);
        if (baseDitoModelLJFF == null) {
            return false;
        }
        Map<String, Object> map3 = ditoAction.LJII;
        if (map3 != null) {
            obj2 = map3.get("contentOffset");
        } else {
            obj2 = null;
        }
        if ((obj2 instanceof Integer) && (num = (Integer) obj2) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        Map<String, Object> map4 = ditoAction.LJII;
        if (map4 != null) {
            obj3 = map4.get("overlap_with_float_header");
        }
        if ((obj3 instanceof Boolean) && (bool = (Boolean) obj3) != null) {
            zBooleanValue = bool.booleanValue();
        }
        viewModel.g.LJLIL().setValue(new C1911500zjV(baseDitoModelLJFF, iIntValue, zBooleanValue, 0.0f, 0, false, false, false, null, BuildConfig.VERSION_CODE));
        return true;
    }
}
