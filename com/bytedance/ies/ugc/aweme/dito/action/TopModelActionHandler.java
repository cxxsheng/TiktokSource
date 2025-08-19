package com.bytedance.ies.ugc.aweme.dito.action;

import X.C1911490zjU;
import X.C1911940zkD;
import X.C1911970zkG;
import android.text.TextUtils;
import com.bytedance.ies.ugc.aweme.cube.api.model.PublishEventKt;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.event.action.IDitoActionHandlerSpi;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import com.vivo.push.BuildConfig;
import java.util.Map;
import kotlin.collections.IndexedValue;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class TopModelActionHandler implements IDitoActionHandlerSpi {
    public final String a = "top_model";

    public static TopModelActionHandler LIZ() {
        return new TopModelActionHandler();
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.event.action.IDitoActionHandlerSpi
    public final String getType() {
        return this.a;
    }

    @Override // X.InterfaceC1912050zkO
    public final String getName() {
        return C1911970zkG.LIZ(this);
    }

    @Override // X.InterfaceC1912050zkO
    public final boolean LJJIIZ(DitoViewModel viewModel, C1911940zkD ditoAction) {
        String string;
        Object obj;
        String str;
        BaseDitoModel<?> value;
        Object obj2;
        int iIntValue;
        Boolean bool;
        Integer num;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(ditoAction, "ditoAction");
        Map<String, Object> map = ditoAction.LJII;
        Object obj3 = null;
        if (map != null) {
            string = PublishEventKt.getString(map, "dito_trace_session_id");
        } else {
            string = null;
        }
        boolean zBooleanValue = false;
        if (!TextUtils.isEmpty(string) && !TextUtils.equals(viewModel.y.get("dito_trace_session_id"), string)) {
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
        viewModel.getClass();
        IndexedValue<BaseDitoModel<?>> indexedValueLJFF = viewModel.LJFF(str, "body");
        if (indexedValueLJFF == null || (value = indexedValueLJFF.getValue()) == null) {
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
        viewModel.g.LJLIIL().setValue(new C1911490zjU(value, iIntValue, zBooleanValue, 0.0f, 0, false, false, false, null, BuildConfig.VERSION_CODE));
        return true;
    }
}
