package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.config;

import X.C680160QfL;
import X.C680170QfM;
import X.C724500SNh;
import X.C725110SPq;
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
public final class ApplyCurrentConfig extends AbsBottomBarItemConfig {
    public static final /* synthetic */ KProperty<Object>[] r;
    public final ObjectContainer n;
    public final Lazy o;
    public final Lazy p;
    public final C680160QfL q;

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final String LJIIIIZZ() {
        return "应用到本段";
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final int LJIIJ() {
        return R.drawable.__res_0x7f0825ba;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final String LJIILIIL() {
        return "应用到本段";
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final boolean LJIILL() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final BottomBarLocalPosition LJIIJJI() {
        return BottomBarLocalPosition.APPLY_CURRENT;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.n;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ApplyCurrentConfig.class, "effectLogicApi", "getEffectLogicApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/logiccomponent/ADVEditorEffectLogicApi;", 0);
        Reflection.property1(propertyReference1Impl);
        r = new KProperty[]{propertyReference1Impl};
    }

    public ApplyCurrentConfig(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.n = diContainer;
        this.o = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(218));
        this.p = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(217));
        this.q = C680170QfM.LIZIZ(diContainer, InterfaceC725170SPw.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final void onClick(View view) {
        InterfaceC725170SPw interfaceC725170SPw;
        BottomBarMenu bottomBarMenu = (BottomBarMenu) LIZJ().tN().getValue();
        if (bottomBarMenu != null) {
            int i = C725110SPq.LIZ[bottomBarMenu.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if ((i != 3 && i != 4) || (interfaceC725170SPw = (InterfaceC725170SPw) this.q.getValue(this, r[0])) == null) {
                        return;
                    }
                    interfaceC725170SPw.Xg0();
                    return;
                }
                LIZJ().uC0().LIZIZ((C724500SNh) this.p.getValue());
                return;
            }
            LIZJ().uC0().LIZIZ((C724500SNh) this.o.getValue());
        }
    }
}
