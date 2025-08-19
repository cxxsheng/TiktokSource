package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.config;

import X.C0SMM;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C724500SNh;
import X.C724990SPe;
import X.InterfaceC725170SPw;
import X.InterfaceC741680SwN;
import android.view.View;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.BottomBarLocalPosition;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.BottomBarMenu;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.DataBindingBizType;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class DeleteConfig extends AbsBottomBarItemConfig {
    public static final /* synthetic */ KProperty<Object>[] w;
    public final ObjectContainer n;
    public final C680150QfK o;
    public final C680150QfK p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f13138t;
    public final Lazy u;
    public final C680160QfL v;

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final String LJIIIIZZ() {
        return "删除";
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final int LJIIJ() {
        return R.drawable.__res_0x7f0825bd;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final String LJIILIIL() {
        return "删除";
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final boolean LJIILL() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final BottomBarLocalPosition LJIIJJI() {
        return BottomBarLocalPosition.DELETE;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.n;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(DeleteConfig.class, "infiniWindowsPreviewApi", "getInfiniWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(DeleteConfig.class, "dataBindingApi", "getDataBindingApi()Lcom/ss/android/ugc/aweme/tools/infini/core/databinding/InfiniDataBindingApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(DeleteConfig.class, "effectLogicApi", "getEffectLogicApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/logiccomponent/ADVEditorEffectLogicApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        w = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public DeleteConfig(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.n = diContainer;
        this.o = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.p = C680170QfM.LIZ(diContainer, C0SMM.class);
        this.q = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(226));
        this.r = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(222));
        this.s = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(224));
        this.f13138t = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(225));
        this.u = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(223));
        this.v = C680170QfM.LIZIZ(diContainer, InterfaceC725170SPw.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final void onClick(View view) throws Exception {
        BottomBarMenu bottomBarMenu = (BottomBarMenu) LIZJ().tN().getValue();
        if (bottomBarMenu == null) {
            return;
        }
        switch (C724990SPe.LIZ[bottomBarMenu.ordinal()]) {
            case 1:
                LIZJ().fB0().LIZIZ((C724500SNh) this.q.getValue());
                C680150QfK c680150QfK = this.o;
                KProperty<?>[] kPropertyArr = w;
                InterfaceC741680SwN interfaceC741680SwNR5 = ((InfiniWindowsPreviewApi) c680150QfK.getValue(this, kPropertyArr[0])).r5();
                if (interfaceC741680SwNR5.getEditor().LJIIIIZZ().LJJIIJZLJL().size() != interfaceC741680SwNR5.getEditor().LIZ.LJIIIZ().LJJJLL().LJJLIIIJLLLLLLLZ().size()) {
                    ((C0SMM) this.p.getValue(this, kPropertyArr[1])).vY(interfaceC741680SwNR5, "delete_video", DataBindingBizType.TYPE_FILTER);
                    break;
                }
                break;
            case 2:
            case 3:
            case 4:
                LIZJ().aT0().LIZIZ((C724500SNh) this.r.getValue());
                break;
            case 5:
                LIZJ().uC0().LIZIZ((C724500SNh) this.s.getValue());
                break;
            case 6:
                LIZJ().uC0().LIZIZ((C724500SNh) this.f13138t.getValue());
                break;
            case 7:
                LIZJ().uC0().LIZIZ((C724500SNh) this.u.getValue());
                break;
            case 8:
            case 9:
                InterfaceC725170SPw interfaceC725170SPw = (InterfaceC725170SPw) this.v.getValue(this, w[2]);
                if (interfaceC725170SPw != null) {
                    interfaceC725170SPw.CH();
                    break;
                }
                break;
        }
    }
}
