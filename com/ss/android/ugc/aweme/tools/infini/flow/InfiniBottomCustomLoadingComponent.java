package com.ss.android.ugc.aweme.tools.infini.flow;

import X.AbstractC2274651Dts;
import X.C0U8H;
import X.C1385690m3Q;
import X.C1385700m3R;
import X.C677600QbD;
import X.InterfaceC1385680m3P;
import X.InterfaceC1882870yzK;
import X.InterfaceC680210QfQ;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class InfiniBottomCustomLoadingComponent extends UISlotComponent<InterfaceC1385680m3P, C677600QbD, C1385690m3Q, C1385700m3R> implements InterfaceC1385680m3P, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public final ObjectContainer a;
    public final C677600QbD b;

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "InfiniBottomCustomLoadingComponent";
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final Function0<C677600QbD> getSceneInstance() {
        return new ALambdaS860S0100000_29(this, 982);
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1385690m3Q> getDefaultStates() {
        return AFLambdaS327S0000000_29.get$arr$(678);
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1385700m3R> getSceneActions() {
        return AFLambdaS327S0000000_29.get$arr$(679);
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        if (this.a.LIZLLL(C0U8H.class)) {
            whenReadyOrThrowInternal(this.a, C0U8H.class, new ALambdaS913S0100000_29(this, 880));
        }
        if (this.a.LIZLLL(EditSlideSlipBottomStickerApi.class)) {
            whenReadyOrThrowInternal(this.a, EditSlideSlipBottomStickerApi.class, new ALambdaS913S0100000_29(this, 881));
        }
        show();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0QbD, com.bytedance.als.ui.UIScene] */
    public InfiniBottomCustomLoadingComponent(AbstractC2274651Dts parent, ObjectContainer diContainer) {
        super(parent);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        ?? r0 = new UIScene<C1385690m3Q, C1385700m3R>(parent, diContainer) { // from class: X.0QbD
            public View a;

            {
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(diContainer, "diContainer");
            }

            @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
            public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(container, "container");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2e02, container, false);
                this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
                return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            }
        };
        attachStateAndAction(r0);
        this.b = r0;
    }
}
