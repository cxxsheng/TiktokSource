package com.ss.android.ugc.aweme.tools.infini.aienhance.utils;

import X.C0GC5;
import X.C680150QfK;
import X.C680170QfM;
import X.C760310TlK;
import X.C760730Tm0;
import X.C767610Tx6;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC732090Sgu;
import X.InterfaceC741680SwN;
import X.InterfaceC764340Trp;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipCropDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTransformDecoration;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* loaded from: classes11.dex */
public final class CropSupportDataComponent extends LogicComponent<InterfaceC764340Trp> implements InterfaceC764340Trp, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final Lazy c;
    public final MutableLiveData<C760730Tm0> d;
    public final String e;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC764340Trp
    public final MutableLiveData Rl0() {
        return this.d;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.e;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(CropSupportDataComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        f = new KProperty[]{propertyReference1Impl};
    }

    public CropSupportDataComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, CreationData.class);
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 408));
        this.d = new MutableLiveData<>();
        this.e = "CropAiDataComponent";
    }

    @Override // X.InterfaceC764340Trp
    public final boolean ou0(InterfaceC741680SwN pack) {
        InterfaceC732090Sgu interfaceC732090Sgu;
        Object next;
        Object next2;
        Intrinsics.checkNotNullParameter(pack, "pack");
        Float fValueOf = null;
        if (InfiniPackDataReviewerExtKt.LJJJLZIJ(pack.getData())) {
            if (InfiniPackDataReviewerExtKt.LJJLI(pack.getData())) {
                Iterator<T> it = pack.getEditor().LJIIJ().LLJ().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next2 = it.next();
                        if (((InterfaceC732090Sgu) next2).getResourceInfo().getSecond().intValue() == 1) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                interfaceC732090Sgu = (InterfaceC732090Sgu) next2;
            } else {
                Iterator<T> it2 = pack.getEditor().LJIIJ().LLJ().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (((InterfaceC732090Sgu) next).getResourceInfo().getSecond().intValue() == 3) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                interfaceC732090Sgu = (InterfaceC732090Sgu) next;
            }
        } else {
            interfaceC732090Sgu = (InterfaceC732090Sgu) CollectionsKt___CollectionsKt.first((List) pack.getEditor().LJIIJ().LLJ());
        }
        if (interfaceC732090Sgu != null) {
            ClipTransformDecoration clipTransformDecorationLJIL = interfaceC732090Sgu.LJIL();
            ClipCropDecoration clipCropDecorationLJJJ = interfaceC732090Sgu.LJJJ();
            if (clipCropDecorationLJJJ != null && C760310TlK.LIZ(clipCropDecorationLJJJ)) {
                return true;
            }
            if (clipTransformDecorationLJIL != null) {
                if (clipTransformDecorationLJIL.isMirrorX()) {
                    return true;
                }
                if (clipTransformDecorationLJIL != null) {
                    if (clipTransformDecorationLJIL.isMirrorY()) {
                        return true;
                    }
                    if (clipTransformDecorationLJIL != null) {
                        fValueOf = Float.valueOf(clipTransformDecorationLJIL.getFunctionRotation());
                    }
                }
            }
        }
        if (!Intrinsics.areEqual(fValueOf, 0.0f)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC764340Trp
    public final void fS0(InterfaceC741680SwN pack, C767610Tx6 state, float f2) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(state, "state");
        pack.getData().getAiCommonData().setCropScale(f2);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(new C0GC5(CoroutineExceptionHandler.Key)), null, new CropSupportDataComponent$saveCropOriginPath$2(this, pack, state, null), 2, null);
    }
}
