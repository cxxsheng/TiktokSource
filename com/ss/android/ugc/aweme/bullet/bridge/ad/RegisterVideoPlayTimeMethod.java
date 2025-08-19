package com.ss.android.ugc.aweme.bullet.bridge.ad;

import X.AbstractC1506330pC0;
import X.C1569040qp9;
import X.C1573590qwU;
import X.C1573600qwV;
import X.C1673830tYA;
import X.C18RX;
import X.InterfaceC21326018Rb;
import X.InterfaceC21510018zv;
import X.InterfaceC537170KvI;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.core.model.context.IContextProvider;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.ss.android.ugc.aweme.commercialize.ab.RegisterVideoPlayTimeExp;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS267S0300000_44;
import kotlin.jvm.internal.ALambdaS90S0100100_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class RegisterVideoPlayTimeMethod extends AbstractC1506330pC0 {
    public final boolean a;

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "ad.registerVideoPlayTime";
    }

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RegisterVideoPlayTimeMethod(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        Lazy lazy = RegisterVideoPlayTimeExp.LIZ;
        this.a = ((Boolean) RegisterVideoPlayTimeExp.LIZ.getValue()).booleanValue();
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        Fragment fragment;
        InterfaceC21326018Rb value;
        InterfaceC21510018zv interfaceC21510018zvLJ;
        C1569040qp9 c1569040qp9;
        C1673830tYA<InterfaceC21326018Rb> c1673830tYA;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        IContextProvider provider = getContextProviderFactory().getProvider(Fragment.class);
        if (provider != null) {
            fragment = (Fragment) provider.provideInstance();
        } else {
            fragment = null;
        }
        C1573600qwV c1573600qwVLIZ = C1573590qwU.LIZ(fragment);
        if (c1573600qwVLIZ != null && (c1673830tYA = c1573600qwVLIZ.a) != null) {
            value = c1673830tYA.getValue();
        } else {
            value = null;
        }
        IContextProvider provider2 = getContextProviderFactory().getProvider(C1569040qp9.class);
        if (provider2 != null && (c1569040qp9 = (C1569040qp9) provider2.provideInstance()) != null) {
            interfaceC21510018zvLJ = c1569040qp9.LJ();
        } else {
            interfaceC21510018zvLJ = null;
        }
        if (value != null) {
            long jOptLong = params.optLong("duration", -1L);
            JSONArray jSONArrayOptJSONArray = params.optJSONArray("duration_list");
            if (jOptLong >= 0) {
                value.LIZ(new C18RX(new ALambdaS90S0100100_44(this, jOptLong, 0), new ALambdaS267S0300000_44(this, interfaceC21510018zvLJ, value, 7)));
                iReturn.onSuccess(null);
                return;
            } else {
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    int length = jSONArrayOptJSONArray.length();
                    for (int i = 0; i < length; i++) {
                        value.LIZ(new C18RX(new ALambdaS90S0100100_44(this, JSONArrayProtectorUtils.getLong(jSONArrayOptJSONArray, i), 1), new ALambdaS267S0300000_44(this, interfaceC21510018zvLJ, value, 8)));
                    }
                    iReturn.onSuccess(null);
                    return;
                }
                iReturn.onFailed(-1, "params is invalid");
                return;
            }
        }
        iReturn.onFailed(-1, "scheduler is NULL");
    }
}
