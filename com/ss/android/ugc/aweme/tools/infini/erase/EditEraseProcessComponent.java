package com.ss.android.ugc.aweme.tools.infini.erase;

import X.C1355030lFy;
import X.C1375760lnP;
import X.C1375770lnQ;
import X.C1375900lnd;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC1375750lnO;
import X.InterfaceC1375780lnR;
import X.InterfaceC1375810lnU;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.erase.logic.SplitResultManager;
import com.ss.android.ugc.aweme.tools.infini.erase.logic.UploadSourceManager;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes24.dex */
public final class EditEraseProcessComponent extends LogicComponent<InterfaceC1375810lnU> implements InterfaceC680210QfQ, InterfaceC1375810lnU, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final String f;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.f;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(EditEraseProcessComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        g = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.InterfaceC1375810lnU
    public final void R51() {
        SplitResultManager splitResultManager = (SplitResultManager) this.c.getValue();
        CompositeDisposable compositeDisposable = splitResultManager.LIZIZ;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        ((HashMap) splitResultManager.LIZJ.getValue()).clear();
        splitResultManager.LIZIZ().clear();
        C1355030lFy c1355030lFy = (C1355030lFy) this.e.getValue();
        ((LinkedHashMap) c1355030lFy.LIZ).clear();
        c1355030lFy.LIZIZ.clear();
        UploadSourceManager uploadSourceManager = (UploadSourceManager) this.d.getValue();
        CompositeDisposable compositeDisposable2 = uploadSourceManager.LIZIZ;
        if (compositeDisposable2 != null) {
            compositeDisposable2.dispose();
        }
        ((HashMap) uploadSourceManager.LIZJ.getValue()).clear();
        uploadSourceManager.LIZIZ().clear();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        SplitResultManager splitResultManager = (SplitResultManager) this.c.getValue();
        CompositeDisposable compositeDisposable = splitResultManager.LIZIZ;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        ((HashMap) splitResultManager.LIZJ.getValue()).clear();
        splitResultManager.LIZIZ().clear();
        ((HashMap) splitResultManager.LJ.getValue()).clear();
        C1355030lFy c1355030lFy = (C1355030lFy) this.e.getValue();
        ((LinkedHashMap) c1355030lFy.LIZ).clear();
        c1355030lFy.LIZIZ.clear();
        UploadSourceManager uploadSourceManager = (UploadSourceManager) this.d.getValue();
        CompositeDisposable compositeDisposable2 = uploadSourceManager.LIZIZ;
        if (compositeDisposable2 != null) {
            compositeDisposable2.dispose();
        }
        ((HashMap) uploadSourceManager.LIZJ.getValue()).clear();
        uploadSourceManager.LIZIZ().clear();
        ((HashMap) uploadSourceManager.LJ.getValue()).clear();
    }

    @Override // X.InterfaceC1375810lnU
    public final C1375900lnd Hw(String cacheKey) {
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        SplitResultManager splitResultManager = (SplitResultManager) this.c.getValue();
        splitResultManager.getClass();
        return (C1375900lnd) ((HashMap) splitResultManager.LJ.getValue()).get(cacheKey);
    }

    public EditEraseProcessComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, CreationData.class);
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 933));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 932));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 931));
        this.f = "InfiniEraseProcessComponent";
    }

    @Override // X.InterfaceC1375810lnU
    public final void Ab0(C1375760lnP requestParams, InterfaceC1375750lnO interfaceC1375750lnO) {
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        ((UploadSourceManager) this.d.getValue()).LIZ(requestParams, interfaceC1375750lnO);
    }

    @Override // X.InterfaceC1375810lnU
    public final void Wu0(C1375770lnQ reqParams, InterfaceC1375780lnR interfaceC1375780lnR) {
        Intrinsics.checkNotNullParameter(reqParams, "reqParams");
        ((SplitResultManager) this.c.getValue()).LIZ(reqParams, interfaceC1375780lnR);
    }
}
