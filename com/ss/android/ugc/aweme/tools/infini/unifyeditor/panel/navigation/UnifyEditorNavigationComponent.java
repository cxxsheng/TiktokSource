package com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.navigation;

import X.AbstractC2274651Dts;
import X.AbstractC767830TxS;
import X.C059O;
import X.C513180Jxh;
import X.C680150QfK;
import X.C680170QfM;
import X.C766110Tug;
import X.C767790TxO;
import X.C767920Txb;
import X.C767940Txd;
import X.InterfaceC767810TxQ;
import Y.AObjectS288S0100000_18;
import com.bytedance.als.ui.state.MutableStateContainer;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorApi;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems.BaseUnifyEditorFunctionalItemContainerComponent;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.UnifyEditorPanelRootScene;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.crop.UnifyEditorCropPreviewApi;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class UnifyEditorNavigationComponent extends BaseUnifyEditorFunctionalItemContainerComponent<InterfaceC767810TxQ> implements InterfaceC767810TxQ {
    public static final /* synthetic */ KProperty<Object>[] k;
    public final AbstractC2274651Dts c;
    public final ObjectContainer d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final MutableStateContainer<C767940Txd> h;
    public final Function0<C059O> i;
    public final Lazy j;

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems.BaseUnifyEditorFunctionalItemContainerComponent, X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.d;
    }

    public final UnifyEditorNavigationScene s0() {
        return (UnifyEditorNavigationScene) this.j.getValue();
    }

    public final UnifyEditorApi t0() {
        return (UnifyEditorApi) this.e.getValue(this, k[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(UnifyEditorNavigationComponent.class, "unifyEditorApi", "getUnifyEditorApi()Lcom/ss/android/ugc/aweme/tools/infini/unifyeditor/UnifyEditorApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(UnifyEditorNavigationComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(UnifyEditorNavigationComponent.class, "cropPreviewApi", "getCropPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/unifyeditor/previewgesture/crop/UnifyEditorCropPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        k = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems.BaseUnifyEditorFunctionalItemContainerComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        x0(null);
        t0().eK().observe(this, new AObjectS288S0100000_18(this, 201));
        t0().yf0().observe(this, new AObjectS288S0100000_18(this, 202));
        t0().bL0().observe(this, new C513180Jxh(new ALambdaS902S0100000_18(this, 877)));
    }

    @Override // X.InterfaceC767910Txa
    public final void Gx(C767920Txb item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.h.LIZLLL(new ALambdaS902S0100000_18(item, 878));
    }

    public final void u0(Integer num) {
        int iIntValue;
        if (this.c.isShowing(s0())) {
            AbstractC2274651Dts abstractC2274651Dts = this.c;
            UnifyEditorNavigationScene unifyEditorNavigationSceneS0 = s0();
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = R.anim.__res_0x7f01048f;
            }
            abstractC2274651Dts.hide(unifyEditorNavigationSceneS0, iIntValue);
        }
    }

    public final void x0(Integer num) {
        boolean zIsAdded = this.c.isAdded(s0());
        int iIntValue = R.anim.fade_in;
        if (zIsAdded && !this.c.isShowing(s0())) {
            AbstractC2274651Dts abstractC2274651Dts = this.c;
            UnifyEditorNavigationScene unifyEditorNavigationSceneS0 = s0();
            if (num != null) {
                iIntValue = num.intValue();
            }
            abstractC2274651Dts.show(unifyEditorNavigationSceneS0, iIntValue);
            return;
        }
        AbstractC2274651Dts abstractC2274651Dts2 = this.c;
        UnifyEditorNavigationScene unifyEditorNavigationSceneS02 = s0();
        String name = s0().getClass().getName();
        if (num != null) {
            iIntValue = num.intValue();
        }
        abstractC2274651Dts2.add(R.id._3sz_res_0x7f0ac15a, unifyEditorNavigationSceneS02, name, iIntValue);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnifyEditorNavigationComponent(ObjectContainer diContainer, UnifyEditorPanelRootScene parentScene, Function1 installInternalItems) {
        super(installInternalItems, diContainer);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(installInternalItems, "installInternalItems");
        this.c = parentScene;
        this.d = diContainer;
        this.e = C680170QfM.LIZ(diContainer, UnifyEditorApi.class);
        this.f = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.g = C680170QfM.LIZ(diContainer, UnifyEditorCropPreviewApi.class);
        this.h = new MutableStateContainer<>(new C767940Txd(CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC767830TxS[]{C767790TxO.LIZIZ, new AbstractC767830TxS() { // from class: X.0TxP
        }, C766110Tug.LIZIZ}), null, 1));
        this.i = new ALambdaS849S0100000_18(this, 860);
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 862));
    }
}
