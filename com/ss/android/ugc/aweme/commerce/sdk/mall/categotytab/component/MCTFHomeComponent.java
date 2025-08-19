package com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.component;

import X.C039G;
import X.C0N2L;
import X.C0N2Q;
import X.C0N2V;
import X.C0N68;
import X.C0N6B;
import X.C0O4K;
import X.C585360Mqp;
import X.C588060MvB;
import X.C592960N7j;
import X.InterfaceC582490MmC;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import com.bytedance.android.shopping.api.mall.IECNativeHomeContainer;
import com.bytedance.android.shopping.api.mall.categorytab.CategoryTabId;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseViewComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallPageState;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.home.MallHomeFragment;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class MCTFHomeComponent extends MallBaseViewComponent<C592960N7j, MCTFMiddleware> implements C0N68 {
    public static final /* synthetic */ Collection e;
    public MallHomeFragment d;

    static {
        ArrayList arrayList = new ArrayList(1);
        e = arrayList;
        arrayList.add(new C0O4K(201, 0, MallPageState.ON_CREATE, false, "onCreate"));
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseViewComponent, X.InterfaceC202376140l
    public final View LJJJIL(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return parent;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent, X.C0O4J
    public final Collection<C0O4K<MallPageState>> getComponentMessages() {
        return e;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent, X.C0O4J
    public final String key() {
        return "MCTFHomeComponent";
    }

    @Override // X.C0N68
    public final MallHomeFragment uI() {
        return LJFF();
    }

    @Override // X.C0N68
    public final Fragment xi() {
        MallHomeFragment mallHomeFragmentLJFF = LJFF();
        if (mallHomeFragmentLJFF != null) {
            return mallHomeFragmentLJFF.vs();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final MallHomeFragment LJFF() {
        Fragment fragmentLJLLL;
        if (this.d == null) {
            C0N6B c0n6bLIZJ = ((MCTFMiddleware) LIZLLL()).LIZIZ.LIZJ();
            MallHomeFragment mallHomeFragment = null;
            if (c0n6bLIZJ != null) {
                fragmentLJLLL = c0n6bLIZJ.LJLLL(CategoryTabId.HOME.getId());
            } else {
                fragmentLJLLL = null;
            }
            if (fragmentLJLLL instanceof MallHomeFragment) {
                mallHomeFragment = (MallHomeFragment) fragmentLJLLL;
            }
            this.d = mallHomeFragment;
        }
        return this.d;
    }

    @Override // X.C0N68
    public final C588060MvB ix() {
        ActivityResultCaller activityResultCallerVs;
        C588060MvB c588060MvBSe;
        IECNativeHomeContainer iECNativeHomeContainer;
        MallHomeFragment mallHomeFragmentLJFF = LJFF();
        if (mallHomeFragmentLJFF != null) {
            activityResultCallerVs = mallHomeFragmentLJFF.vs();
        } else {
            activityResultCallerVs = null;
        }
        if ((activityResultCallerVs instanceof IECNativeHomeContainer) && (iECNativeHomeContainer = (IECNativeHomeContainer) activityResultCallerVs) != null) {
            c588060MvBSe = iECNativeHomeContainer.se();
        } else {
            c588060MvBSe = null;
        }
        if (!(c588060MvBSe instanceof C588060MvB)) {
            return null;
        }
        return c588060MvBSe;
    }

    @Override // X.C0N68
    public final void Cp(String containerId) {
        IECNativeHomeContainer iECNativeHomeContainer;
        InterfaceC582490MmC interfaceC582490MmCPe;
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        MallHomeFragment mallHomeFragmentLJFF = LJFF();
        ActivityResultCaller activityResultCallerVs = null;
        if (mallHomeFragmentLJFF != null) {
            activityResultCallerVs = mallHomeFragmentLJFF.vs();
        }
        if ((activityResultCallerVs instanceof IECNativeHomeContainer) && (iECNativeHomeContainer = (IECNativeHomeContainer) activityResultCallerVs) != null && (interfaceC582490MmCPe = iECNativeHomeContainer.Pe()) != null) {
            interfaceC582490MmCPe.LLL(containerId);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0N68
    public final Pair<Boolean, String> k7(JSONObject taskObj) {
        ActivityResultCaller activityResultCallerVs;
        IECNativeHomeContainer iECNativeHomeContainer;
        InterfaceC582490MmC interfaceC582490MmCPe;
        Intrinsics.checkNotNullParameter(taskObj, "taskObj");
        JSONObject jSONObjectOptJSONObject = taskObj.optJSONObject("popup_config");
        if (jSONObjectOptJSONObject == null) {
            return null;
        }
        C0N2Q.LIZ.getClass();
        C0N2L c0n2lLIZJ = C0N2Q.LIZJ(taskObj);
        C0N2V c0n2vLIZ = C0N2Q.LIZ(jSONObjectOptJSONObject);
        if (c0n2vLIZ == null) {
            return null;
        }
        if (c0n2lLIZJ.e && !((MCTFMiddleware) LIZLLL()).LJIIJ.LIZ()) {
            return TuplesKt.to(Boolean.FALSE, "mall_is_not_visible_now");
        }
        if ((c0n2lLIZJ.c || c0n2vLIZ.getType() == 2) && !((MCTFMiddleware) LIZLLL()).LJIIJ.LIZ()) {
            return TuplesKt.to(Boolean.FALSE, "page is not visible");
        }
        MallHomeFragment mallHomeFragmentLJFF = LJFF();
        if (mallHomeFragmentLJFF != null) {
            activityResultCallerVs = mallHomeFragmentLJFF.vs();
        } else {
            activityResultCallerVs = null;
        }
        if (!(activityResultCallerVs instanceof IECNativeHomeContainer) || (iECNativeHomeContainer = (IECNativeHomeContainer) activityResultCallerVs) == null || (interfaceC582490MmCPe = iECNativeHomeContainer.Pe()) == null) {
            return null;
        }
        return C0N2Q.LIZIZ(interfaceC582490MmCPe, c0n2lLIZJ, c0n2vLIZ, null);
    }

    @Override // X.C0N68
    public final void zK(String eventName, Map map) {
        IECNativeHomeContainer iECNativeHomeContainer;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        MallHomeFragment mallHomeFragmentLJFF = LJFF();
        ActivityResultCaller activityResultCallerVs = null;
        if (mallHomeFragmentLJFF != null) {
            activityResultCallerVs = mallHomeFragmentLJFF.vs();
        }
        if ((activityResultCallerVs instanceof IECNativeHomeContainer) && (iECNativeHomeContainer = (IECNativeHomeContainer) activityResultCallerVs) != null) {
            iECNativeHomeContainer.sd(eventName, map, false);
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent
    public final void LJ(int i, Bundle bundle, C039G c039g) {
        if (i == 201) {
            C585360Mqp.LIZ(C0N68.class, this);
        }
    }
}
