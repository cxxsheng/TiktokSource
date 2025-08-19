package com.bytedance.android.shopping.store.tabkit.bridge;

import X.AbstractC603760NfP;
import X.C603250Nea;
import X.C603390Neo;
import X.InterfaceC604270NgE;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.browser.IExternalHybridServiceAdapter;
import com.bytedance.android.ec.adapter.api.browser.IExternalJsBridgeMethodInjectorAdapter;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class TabKitBridge {
    public static final ArrayList<ECBaseBridgeMethod> LJFF = new ArrayList<>();
    public final C603250Nea LIZ;
    public final ArrayList<Function1<C603390Neo, AbstractC603760NfP>> LIZIZ;
    public final Lazy LIZJ;
    public final IExternalJsBridgeMethodInjectorAdapter LIZLLL;
    public InterfaceC604270NgE LJ;

    public TabKitBridge(C603250Nea viewModel) {
        IExternalJsBridgeMethodInjectorAdapter externalJsBridgeMethodInjectorAdapter;
        IExternalHybridServiceAdapter iExternaHybridService;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.LIZ = viewModel;
        ArrayList<Function1<C603390Neo, AbstractC603760NfP>> arrayList = new ArrayList<>();
        this.LIZIZ = arrayList;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 534));
        IAdapterService iAdapterService = (IAdapterService) ECServiceManager.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService != null && (iExternaHybridService = iAdapterService.getIExternaHybridService()) != null) {
            externalJsBridgeMethodInjectorAdapter = iExternaHybridService.getExternalJsBridgeMethodInjectorAdapter();
        } else {
            externalJsBridgeMethodInjectorAdapter = null;
        }
        this.LIZLLL = externalJsBridgeMethodInjectorAdapter;
        arrayList.add(new ALambdaS898S0100000_14(this, 359));
        arrayList.add(new ALambdaS898S0100000_14(this, 361));
        arrayList.add(new ALambdaS898S0100000_14(this, 362));
        arrayList.add(new ALambdaS898S0100000_14(this, 363));
        arrayList.add(new ALambdaS898S0100000_14(this, 364));
        arrayList.add(new ALambdaS898S0100000_14(this, 365));
        arrayList.add(new ALambdaS898S0100000_14(this, 366));
        arrayList.add(new ALambdaS898S0100000_14(this, 367));
        arrayList.add(new ALambdaS898S0100000_14(this, 368));
        arrayList.add(new ALambdaS898S0100000_14(this, 350));
        arrayList.add(new ALambdaS898S0100000_14(this, 351));
        arrayList.add(new ALambdaS898S0100000_14(this, 352));
        arrayList.add(new ALambdaS898S0100000_14(this, 353));
        arrayList.add(new ALambdaS898S0100000_14(this, 354));
        arrayList.add(AFLambdaS368S0000000_14.get$arr$(177));
        arrayList.add(new ALambdaS898S0100000_14(this, 355));
        arrayList.add(new ALambdaS898S0100000_14(this, 356));
        arrayList.add(new ALambdaS898S0100000_14(this, 357));
        arrayList.add(new ALambdaS898S0100000_14(this, 358));
        arrayList.add(new ALambdaS898S0100000_14(this, 360));
    }
}
