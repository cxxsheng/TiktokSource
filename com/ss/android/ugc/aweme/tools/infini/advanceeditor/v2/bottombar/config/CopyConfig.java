package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.config;

import X.C680160QfL;
import X.C680170QfM;
import X.C724500SNh;
import X.C725040SPj;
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
public final class CopyConfig extends AbsBottomBarItemConfig {
    public static final /* synthetic */ KProperty<Object>[] s;
    public final ObjectContainer n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final C680160QfL r;

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final String LJIIIIZZ() {
        return "复制";
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final int LJIIJ() {
        return R.drawable.__res_0x7f0825bb;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final String LJIILIIL() {
        return "复制";
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final boolean LJIILL() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final BottomBarLocalPosition LJIIJJI() {
        return BottomBarLocalPosition.COPY;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.n;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(CopyConfig.class, "effectLogicApi", "getEffectLogicApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/logiccomponent/ADVEditorEffectLogicApi;", 0);
        Reflection.property1(propertyReference1Impl);
        s = new KProperty[]{propertyReference1Impl};
    }

    public CopyConfig(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.n = diContainer;
        this.o = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(221));
        this.p = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(220));
        this.q = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(219));
        this.r = C680170QfM.LIZIZ(diContainer, InterfaceC725170SPw.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final void onClick(View view) {
        BottomBarMenu bottomBarMenu = (BottomBarMenu) LIZJ().tN().getValue();
        if (bottomBarMenu == null) {
            return;
        }
        switch (C725040SPj.LIZ[bottomBarMenu.ordinal()]) {
            case 1:
                LIZJ().uC0().LIZIZ((C724500SNh) this.o.getValue());
                break;
            case 2:
                LIZJ().uC0().LIZIZ((C724500SNh) this.p.getValue());
                break;
            case 3:
            case 4:
                LIZJ().aT0().LIZIZ((C724500SNh) this.q.getValue());
                break;
            case 5:
            case 6:
                InterfaceC725170SPw interfaceC725170SPw = (InterfaceC725170SPw) this.r.getValue(this, s[0]);
                if (interfaceC725170SPw != null) {
                    interfaceC725170SPw.lt0();
                    break;
                }
                break;
        }
    }
}
