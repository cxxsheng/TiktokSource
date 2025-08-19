package com.bytedance.android.shopping.store.home;

import X.C0NRT;
import X.C599400NWd;
import X.InterfaceC598110NRe;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.store.lifecycle.ECStorePerfMonitor;
import com.bytedance.android.shopping.store.tabkit.TabKitTabFragment;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS845S0100000_14;

/* loaded from: classes7.dex */
public abstract class ECStoreModuleBinderFragment extends TabKitTabFragment implements InterfaceC598110NRe {
    public boolean g;
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 361));
    public final Lazy h = LazyKt__LazyJVMKt.lazy((ECStoreModuleBinderFragment$mainHandler$2) new Function0<Handler>() { // from class: com.bytedance.android.shopping.store.home.ECStoreModuleBinderFragment$mainHandler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "ECStoreModuleBinderFragment$mainHandler$2_invoke");
            return transmitHandler;
        }
    });
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 360));

    public abstract void BV();

    @Override // com.bytedance.android.shopping.store.tabkit.TabKitTabFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/shopping/store/home/ECStoreModuleBinderFragment";
    }

    @Override // com.bytedance.android.shopping.store.tabkit.TabKitTabFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ECStoreModuleBinderFragment";
    }

    public final ECStoreViewModel CV() {
        return (ECStoreViewModel) this.f.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        C599400NWd c599400NWd;
        super.onPause();
        ECStorePerfMonitor eCStorePerfMonitor = CV().L4;
        if (eCStorePerfMonitor != null && (c599400NWd = eCStorePerfMonitor.LJIIJ) != null) {
            c599400NWd.LIZIZ();
        }
    }

    @Override // X.InterfaceC598110NRe
    public final void bindModule() {
        if (this.g) {
            return;
        }
        if (getView() != null) {
            this.g = true;
            BV();
        } else {
            ((Handler) this.h.getValue()).post((C0NRT) this.j.getValue());
        }
    }
}
