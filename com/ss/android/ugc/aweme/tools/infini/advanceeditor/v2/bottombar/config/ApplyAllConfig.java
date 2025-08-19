package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.config;

import X.C680160QfL;
import X.C680170QfM;
import X.C724500SNh;
import X.C725100SPp;
import X.InterfaceC725170SPw;
import android.view.View;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.BottomBarLocalPosition;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.BottomBarMenu;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class ApplyAllConfig extends AbsBottomBarItemConfig {
    public static final /* synthetic */ KProperty<Object>[] r;
    public final ObjectContainer n;
    public final Lazy o;
    public final Lazy p;
    public final C680160QfL q;

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final int LJIIJ() {
        return R.drawable.__res_0x7f0825b9;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final boolean LJIILL() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final BottomBarLocalPosition LJIIJJI() {
        return BottomBarLocalPosition.APPLY_ALL;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.n;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ApplyAllConfig.class, "effectLogicApi", "getEffectLogicApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/logiccomponent/ADVEditorEffectLogicApi;", 0);
        Reflection.property1(propertyReference1Impl);
        r = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final String LJIIIIZZ() {
        return LJ().getResources().getText(R.string.__res_0x7f11032b, "应用到全片").toString();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final String LJIILIIL() {
        return LJ().getResources().getText(R.string.__res_0x7f11032b, "应用到全片").toString();
    }

    public ApplyAllConfig(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.n = diContainer;
        this.o = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(216));
        this.p = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(215));
        this.q = C680170QfM.LIZIZ(diContainer, InterfaceC725170SPw.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final void onClick(View view) {
        InterfaceC725170SPw interfaceC725170SPw;
        BottomBarMenu bottomBarMenu = (BottomBarMenu) LIZJ().tN().getValue();
        if (bottomBarMenu != null) {
            int i = C725100SPp.LIZ[bottomBarMenu.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if ((i != 3 && i != 4) || (interfaceC725170SPw = (InterfaceC725170SPw) this.q.getValue(this, r[0])) == null) {
                        return;
                    }
                    interfaceC725170SPw.oD();
                    return;
                }
                LIZJ().uC0().LIZIZ((C724500SNh) this.p.getValue());
                return;
            }
            LIZJ().uC0().LIZIZ((C724500SNh) this.o.getValue());
        }
    }
}
