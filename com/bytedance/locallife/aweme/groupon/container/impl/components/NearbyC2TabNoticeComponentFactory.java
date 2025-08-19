package com.bytedance.locallife.aweme.groupon.container.impl.components;

import X.AbstractC981210bX2;
import X.C975920bOV;
import X.C981240bX5;
import X.InterfaceC973680bKt;
import X.InterfaceC980940bWb;
import X.InterfaceC988370bia;
import android.os.Bundle;
import android.view.View;
import com.bytedance.locallife.aweme.groupon.experiment.GrouponRefreshRefactorExp;
import com.ss.android.ugc.aweme.bizmodule.common.tabnotice.TabNoticeComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyC2TabNoticeComponentFactory implements INearbyC2ComponentFactory {
    public static NearbyC2TabNoticeComponentFactory LIZJ() {
        return new NearbyC2TabNoticeComponentFactory();
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.components.INearbyC2ComponentFactory
    public final String getId() {
        return "com.ss.android.ugc.aweme.container.c2.c2_impl.components.NearbyC2TabNoticeComponent";
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.components.INearbyC2ComponentFactory
    public final int priority() {
        return C981240bX5.LIZ();
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.components.INearbyC2ComponentFactory
    public final boolean LIZIZ(InterfaceC973680bKt nearbyC2Context) {
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        return C975920bOV.LIZ(nearbyC2Context.getPageType());
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.components.INearbyC2ComponentFactory
    public final InterfaceC988370bia LIZ(final InterfaceC973680bKt nearbyC2Context, final InterfaceC980940bWb pageAbility) {
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        Intrinsics.checkNotNullParameter(pageAbility, "pageAbility");
        return new AbstractC981210bX2(nearbyC2Context, pageAbility) { // from class: X.0bO6
            public TabNoticeComponent i;
            public InterfaceC981130bWu j;

            @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
            public final void onDestroy() {
                TabNoticeComponent tabNoticeComponent = this.i;
                if (tabNoticeComponent != null) {
                    tabNoticeComponent.onDestroy();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(nearbyC2Context, pageAbility);
                Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
                Intrinsics.checkNotNullParameter(pageAbility, "pageAbility");
            }

            @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
            public final void onViewCreated(View view, Bundle bundle) {
                InterfaceC981130bWu interfaceC981130bWuLJ;
                Intrinsics.checkNotNullParameter(view, "view");
                super.onViewCreated(view, bundle);
                InterfaceC981650bXk interfaceC981650bXkLIZ = this.a.LIZ();
                InterfaceC981130bWu interfaceC981130bWu = null;
                if (interfaceC981650bXkLIZ != null) {
                    interfaceC981130bWuLJ = interfaceC981650bXkLIZ.LJ();
                } else {
                    interfaceC981130bWuLJ = null;
                }
                Intrinsics.checkNotNull(interfaceC981130bWuLJ);
                this.j = interfaceC981130bWuLJ;
                InterfaceC973680bKt interfaceC973680bKt = this.a;
                InterfaceC981130bWu interfaceC981130bWu2 = this.j;
                if (interfaceC981130bWu2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("c2Container");
                } else {
                    interfaceC981130bWu = interfaceC981130bWu2;
                }
                TabNoticeComponent tabNoticeComponent = new TabNoticeComponent(interfaceC973680bKt, interfaceC981130bWu);
                if (GrouponRefreshRefactorExp.LIZIZ()) {
                    InterfaceC975600bNz interfaceC975600bNzLJIIIIZZ = this.a.LJIIIIZZ();
                    if (interfaceC975600bNzLJIIIIZZ != null) {
                        interfaceC975600bNzLJIIIIZZ.LIZ(tabNoticeComponent.LIZ());
                    }
                } else {
                    InterfaceC975600bNz interfaceC975600bNzLJIIIIZZ2 = this.a.LJIIIIZZ();
                    if (interfaceC975600bNzLJIIIIZZ2 != null) {
                        interfaceC975600bNzLJIIIIZZ2.LJI(tabNoticeComponent.LLIZ());
                    }
                }
                this.i = tabNoticeComponent;
            }
        };
    }
}
