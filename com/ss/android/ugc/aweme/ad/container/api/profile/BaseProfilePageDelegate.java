package com.ss.android.ugc.aweme.ad.container.api.profile;

import X.C1550730qLc;
import X.C1569680qqB;
import X.InterfaceC1550750qLe;
import android.view.View;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public abstract class BaseProfilePageDelegate implements InterfaceC1550750qLe {
    public final C1569680qqB LIZ;
    public final Lazy LIZIZ;

    public void LIZ() {
    }

    public boolean LIZIZ() {
        return false;
    }

    public void LIZLLL() {
    }

    public void LJ() {
    }

    public void LJFF() {
    }

    public void LJII() {
    }

    public void LJIIIIZZ(IKitViewService iKitViewService) {
    }

    public void LJIIIZ() {
    }

    public void LJIIJ() {
    }

    public void LJIIJJI() {
    }

    public void LJIIL(int i, int i2) {
    }

    public void LJIILIIL() {
    }

    public void LJIILL(View view) {
    }

    @Override // X.InterfaceC1550750qLe
    public void onBackEvent() {
        C1550730qLc.onBackEvent(this);
    }

    public void LIZJ() {
        LJ();
        LIZLLL();
    }

    public void LJI(SchemaModelUnion schemaModelUnion) {
        Intrinsics.checkNotNullParameter(schemaModelUnion, "schemaModelUnion");
    }

    public void LJIILJJIL(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
    }

    public BaseProfilePageDelegate(C1569680qqB delegateModel) {
        Intrinsics.checkNotNullParameter(delegateModel, "delegateModel");
        this.LIZ = delegateModel;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 262));
    }
}
