package com.ss.android.ugc.aweme.tools.infini.unifyeditor.sidebar;

import X.AbstractC2274651Dts;
import X.C680150QfK;
import X.C680170QfM;
import X.C767920Txb;
import X.C767930Txc;
import X.C767980Txh;
import X.InterfaceC767660TxB;
import Y.AObjectS288S0100000_18;
import com.bytedance.als.ui.state.MutableStateContainer;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorApi;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems.AbsUnifyEditorFunctionalItem;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems.BaseUnifyEditorFunctionalItemContainerComponent;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class UnifyEditorSidebarComponent extends BaseUnifyEditorFunctionalItemContainerComponent<InterfaceC767660TxB> implements InterfaceC767660TxB {
    public static final /* synthetic */ KProperty<Object>[] j;
    public final ObjectContainer c;
    public final AbstractC2274651Dts d;
    public final int e;
    public final C680150QfK f;
    public final MutableStateContainer<C767930Txc> g;
    public final Function0<C767980Txh> h;
    public final Lazy i;

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems.BaseUnifyEditorFunctionalItemContainerComponent, X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.c;
    }

    public final UnifyEditorSidebarScene s0() {
        return (UnifyEditorSidebarScene) this.i.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(UnifyEditorSidebarComponent.class, "unifyEditorApi", "getUnifyEditorApi()Lcom/ss/android/ugc/aweme/tools/infini/unifyeditor/UnifyEditorApi;", 0);
        Reflection.property1(propertyReference1Impl);
        j = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems.BaseUnifyEditorFunctionalItemContainerComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        C680150QfK c680150QfK = this.f;
        KProperty<?>[] kPropertyArr = j;
        ((UnifyEditorApi) c680150QfK.getValue(this, kPropertyArr[0])).Y6().observe(this, new AObjectS288S0100000_18(this, 209));
        ((UnifyEditorApi) this.f.getValue(this, kPropertyArr[0])).eK().observe(this, new AObjectS288S0100000_18(this, 210));
    }

    @Override // X.InterfaceC767910Txa
    public final void Gx(C767920Txb item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.g.LIZLLL(new ALambdaS491S0200000_18(this, item, 266));
    }

    public final void t0(Integer num) {
        int iIntValue;
        if (this.d.isShowing(s0())) {
            AbstractC2274651Dts abstractC2274651Dts = this.d;
            UnifyEditorSidebarScene unifyEditorSidebarSceneS0 = s0();
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = R.anim.__res_0x7f01048f;
            }
            abstractC2274651Dts.hide(unifyEditorSidebarSceneS0, iIntValue);
        }
        this.g.LIZLLL(AFLambdaS375S0000000_18.get$arr$(321));
    }

    public final void u0(Integer num) {
        boolean zIsAdded = this.d.isAdded(s0());
        int iIntValue = R.anim.fade_in;
        if (zIsAdded) {
            AbstractC2274651Dts abstractC2274651Dts = this.d;
            UnifyEditorSidebarScene unifyEditorSidebarSceneS0 = s0();
            if (num != null) {
                iIntValue = num.intValue();
            }
            abstractC2274651Dts.show(unifyEditorSidebarSceneS0, iIntValue);
        } else {
            AbstractC2274651Dts abstractC2274651Dts2 = this.d;
            int i = this.e;
            UnifyEditorSidebarScene unifyEditorSidebarSceneS02 = s0();
            String name = s0().getClass().getName();
            if (num != null) {
                iIntValue = num.intValue();
            }
            abstractC2274651Dts2.add(i, unifyEditorSidebarSceneS02, name, iIntValue);
        }
        this.g.LIZLLL(AFLambdaS375S0000000_18.get$arr$(322));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnifyEditorSidebarComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene, Function1 installInternalItems) {
        super(installInternalItems, diContainer);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(installInternalItems, "installInternalItems");
        this.c = diContainer;
        this.d = parentScene;
        this.e = R.id._3s3_res_0x7f0ac15e;
        this.f = C680170QfM.LIZ(diContainer, UnifyEditorApi.class);
        List<AbsUnifyEditorFunctionalItem> list = getState().LIZ;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((AbsUnifyEditorFunctionalItem) obj).LJIIIZ()) {
                arrayList.add(obj);
            }
        }
        this.g = new MutableStateContainer<>(new C767930Txc(false, arrayList, null));
        this.h = AFLambdaS316S0000000_18.get$arr$(681);
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 874));
    }
}
