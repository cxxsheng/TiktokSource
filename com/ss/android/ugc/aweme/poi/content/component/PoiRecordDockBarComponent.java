package com.ss.android.ugc.aweme.poi.content.component;

import X.AbstractC2274651Dts;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC686490QpY;
import X.InterfaceC686530Qpc;
import X.InterfaceC686840Qq7;
import X.InterfaceC688260QsP;
import X.InterfaceC688860QtN;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.RecordCKBeautyMigrateAllBusiness;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class PoiRecordDockBarComponent extends LogicComponent<InterfaceC688260QsP> implements InterfaceC688260QsP, InterfaceC680210QfQ {
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final int c;
    public boolean d;
    public final Lazy e;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    public final void s0() {
        if (!this.d) {
            return;
        }
        Scene sceneFindSceneByTag = this.a.findSceneByTag("PoiRecordDockBarScene");
        if (sceneFindSceneByTag != null) {
            this.a.hide(sceneFindSceneByTag);
        }
        this.d = false;
    }

    @Override // X.InterfaceC688260QsP
    public final void Cn0() {
        if (this.d) {
            return;
        }
        if (this.a.findSceneByTag("PoiRecordDockBarScene") == null) {
            this.a.add(this.c, (Scene) this.e.getValue(), "PoiRecordDockBarScene");
        } else {
            this.a.show((Scene) this.e.getValue());
        }
        this.d = true;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        whenReady(this, InterfaceC686840Qq7.class, new ALambdaS900S0100000_16(this, 330));
        if (RecordCKBeautyMigrateAllBusiness.enable()) {
            whenReady(this, InterfaceC686530Qpc.class, new ALambdaS900S0100000_16(this, 332));
            whenReady(this, InterfaceC688860QtN.class, new ALambdaS900S0100000_16(this, 334));
        } else {
            whenReady(this, InterfaceC686490QpY.class, new ALambdaS900S0100000_16(this, 336));
        }
    }

    public PoiRecordDockBarComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = R.id.voi;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 395));
    }
}
