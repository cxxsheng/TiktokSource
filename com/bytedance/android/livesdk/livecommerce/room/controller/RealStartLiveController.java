package com.bytedance.android.livesdk.livecommerce.room.controller;

import X.C20601215cd;
import X.C2344351Gj0;
import X.C624970OWm;
import X.C625110OXa;
import X.InterfaceC2344371Gj2;
import X.InterfaceC2344421Gj7;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.constraint.ECStartLivePreviewButtonCommerce;
import com.bytedance.android.ec.adapter.api.state.ECUserState;
import com.bytedance.android.livesdk.livecommerce.room.LiveRoomProvider;
import com.bytedance.android.livesdk.livecommerce.room.widgets.start_live.StartLivePromotionButton;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class RealStartLiveController implements InterfaceC2344421Gj7 {
    public StartLivePromotionButton LIZ;
    public boolean LIZIZ;
    public InterfaceC2344371Gj2 LIZJ;
    public Context LIZLLL;
    public ECUserState LJ;

    @Override // X.InterfaceC2344421Gj7
    public final void onCreate() {
    }

    @Override // X.InterfaceC2344421Gj7
    public final void onDestroyView() {
    }

    @Override // X.InterfaceC2344421Gj7
    public final void onStart() {
    }

    @Override // X.InterfaceC2344421Gj7
    public final void onStop() {
    }

    @Override // X.InterfaceC2344421Gj7
    public final void onDestroy() {
        if (EComABUtils.isLiveStartMemoryLeakSwitch()) {
            this.LIZLLL = null;
        }
        LiveRoomProvider.INSTANCE.clearStartLiveControllerRef();
    }

    @Override // X.InterfaceC2344421Gj7
    public final void onViewCreated() {
        Context context = this.LIZLLL;
        Intrinsics.checkNotNull(context);
        InterfaceC2344371Gj2 interfaceC2344371Gj2 = this.LIZJ;
        InterfaceC2344371Gj2 interfaceC2344371Gj22 = null;
        if (interfaceC2344371Gj2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("handler");
            interfaceC2344371Gj2 = null;
        }
        StartLivePromotionButton startLivePromotionButton = new StartLivePromotionButton(context, interfaceC2344371Gj2, new ALambdaS873S0100000_42(this, 7));
        this.LIZ = startLivePromotionButton;
        this.LIZIZ = false;
        InterfaceC2344371Gj2 interfaceC2344371Gj23 = this.LIZJ;
        if (interfaceC2344371Gj23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("handler");
        } else {
            interfaceC2344371Gj22 = interfaceC2344371Gj23;
        }
        interfaceC2344371Gj22.LJ(startLivePromotionButton, ECStartLivePreviewButtonCommerce.INSTANCE);
        if (this.LJ != null) {
            LIZIZ();
        }
    }

    public final void LIZIZ() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        Bundle extra;
        Bundle extra2;
        StartLivePromotionButton startLivePromotionButton = this.LIZ;
        if (startLivePromotionButton != null) {
            ECUserState eCUserState = this.LJ;
            if (eCUserState != null && eCUserState.isLogin()) {
                z = true;
            } else {
                z = false;
            }
            ECUserState eCUserState2 = this.LJ;
            if (eCUserState2 != null && (extra2 = eCUserState2.getExtra()) != null && extra2.getBoolean(ECUserState.Companion.getEXTRA_BOOL_ENABLE_SHOW_COMMERCE_SALE())) {
                z2 = true;
            } else {
                z2 = false;
            }
            ECUserState eCUserState3 = this.LJ;
            if (eCUserState3 != null && (extra = eCUserState3.getExtra()) != null && extra.getBoolean(ECUserState.Companion.getEXTRA_BOOL_HAS_LAST_ROOM())) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!C624970OWm.LJI() ? z2 || z3 : !C625110OXa.LIZJ(Boolean.TRUE)) {
                z4 = true;
            } else {
                z4 = false;
            }
            InterfaceC2344371Gj2 interfaceC2344371Gj2 = null;
            if (z && z4) {
                if (!this.LIZIZ) {
                    InterfaceC2344371Gj2 interfaceC2344371Gj22 = this.LIZJ;
                    if (interfaceC2344371Gj22 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("handler");
                    } else {
                        interfaceC2344371Gj2 = interfaceC2344371Gj22;
                    }
                    interfaceC2344371Gj2.LIZ(startLivePromotionButton);
                    this.LIZIZ = true;
                    C20601215cd c20601215cd = new C20601215cd();
                    c20601215cd.LIZLLL("biz_name", "开播前购物车图标");
                    c20601215cd.LJII();
                    return;
                }
                return;
            }
            if (!this.LIZIZ) {
                return;
            }
            InterfaceC2344371Gj2 interfaceC2344371Gj23 = this.LIZJ;
            if (interfaceC2344371Gj23 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("handler");
            } else {
                interfaceC2344371Gj2 = interfaceC2344371Gj23;
            }
            interfaceC2344371Gj2.LJII(startLivePromotionButton);
            this.LIZIZ = false;
        }
    }

    @Override // X.InterfaceC2344421Gj7
    public final void LIZ(C2344351Gj0 handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.LIZJ = handler;
    }

    @Override // X.InterfaceC2344421Gj7
    public final void onContextAttached(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZLLL = context;
    }

    @Override // X.InterfaceC2344421Gj7
    public final void onUserInfoChanged(ECUserState userState) {
        Intrinsics.checkNotNullParameter(userState, "userState");
        this.LJ = userState;
        LIZIZ();
    }
}
