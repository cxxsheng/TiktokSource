package com.ss.android.ugc.aweme.tools.infini.unifyeditor.navigation;

import X.AbstractC2274651Dts;
import X.C01JG;
import X.C1248604np;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC680210QfQ;
import X.InterfaceC767670TxC;
import Y.AObjectS288S0100000_18;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorApi;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.crop.UnifyEditorCropPreviewApi;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class UnifyEditorTopNavigationComponent extends UIStateComponent<InterfaceC767670TxC, C01JG, C1248604np> implements InterfaceC767670TxC, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final int c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final Lazy h;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C01JG> getDefaultStates() {
        return (UnifyEditorTopNavigationComponent$defaultStates$1) new Function0<C01JG>() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.navigation.UnifyEditorTopNavigationComponent$defaultStates$1
            /* JADX WARN: Type inference failed for: r0v0, types: [X.01JG] */
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C01JG invoke() {
                return new Object() { // from class: X.01JG
                    public final String LIZ = "";

                    public final int hashCode() {
                        return Objects.hash(this.LIZ);
                    }

                    public final String toString() {
                        return CheckNpe.toStringFormat("UnifyEditorTopNavigationState:%s", this.LIZ);
                    }

                    public final boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (!(obj instanceof C01JG)) {
                            return false;
                        }
                        return CheckNpe.checkEqual(new Object[]{((C01JG) obj).LIZ}, new Object[]{this.LIZ});
                    }
                };
            }
        };
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1248604np> getSceneActions() {
        return new ALambdaS849S0100000_18(this, 822);
    }

    public final CreationData getCreationData() {
        return (CreationData) this.g.getValue(this, i[3]);
    }

    public final UnifyEditorTopNavigationScene s0() {
        return (UnifyEditorTopNavigationScene) this.h.getValue();
    }

    public final UnifyEditorApi t0() {
        return (UnifyEditorApi) this.d.getValue(this, i[0]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        t0().yf0().observe(this, new AObjectS288S0100000_18(this, 182));
        t0().Y6().observe(this, new AObjectS288S0100000_18(this, 183));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(UnifyEditorTopNavigationComponent.class, "unifyEditorApi", "getUnifyEditorApi()Lcom/ss/android/ugc/aweme/tools/infini/unifyeditor/UnifyEditorApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(UnifyEditorTopNavigationComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(UnifyEditorTopNavigationComponent.class, "cropPreviewApi", "getCropPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/unifyeditor/previewgesture/crop/UnifyEditorCropPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(UnifyEditorTopNavigationComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl4);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    public final void u0(Integer num) {
        int iIntValue;
        if (this.a.isShowing(s0())) {
            AbstractC2274651Dts abstractC2274651Dts = this.a;
            UnifyEditorTopNavigationScene unifyEditorTopNavigationSceneS0 = s0();
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = R.anim.__res_0x7f01048f;
            }
            abstractC2274651Dts.hide(unifyEditorTopNavigationSceneS0, iIntValue);
        }
    }

    public final void x0(Integer num) {
        boolean zIsAdded = this.a.isAdded(s0());
        int iIntValue = R.anim.fade_in;
        if (zIsAdded && !this.a.isShowing(s0())) {
            AbstractC2274651Dts abstractC2274651Dts = this.a;
            UnifyEditorTopNavigationScene unifyEditorTopNavigationSceneS0 = s0();
            if (num != null) {
                iIntValue = num.intValue();
            }
            abstractC2274651Dts.show(unifyEditorTopNavigationSceneS0, iIntValue);
            return;
        }
        AbstractC2274651Dts abstractC2274651Dts2 = this.a;
        int i2 = this.c;
        UnifyEditorTopNavigationScene unifyEditorTopNavigationSceneS02 = s0();
        String name = s0().getClass().getName();
        if (num != null) {
            iIntValue = num.intValue();
        }
        abstractC2274651Dts2.add(i2, unifyEditorTopNavigationSceneS02, name, iIntValue);
    }

    public UnifyEditorTopNavigationComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = R.id._3s4_res_0x7f0ac15f;
        this.d = C680170QfM.LIZ(diContainer, UnifyEditorApi.class);
        this.e = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.f = C680170QfM.LIZ(diContainer, UnifyEditorCropPreviewApi.class);
        this.g = C680170QfM.LIZ(diContainer, CreationData.class);
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 821));
    }
}
