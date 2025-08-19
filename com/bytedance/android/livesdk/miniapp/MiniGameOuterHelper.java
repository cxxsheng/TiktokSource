package com.bytedance.android.livesdk.miniapp;

import X.C1460160nzX;
import X.C1460190nza;
import X.C1817306xM;
import X.InterfaceC1460300nzl;
import X.InterfaceC1462190o2o;
import android.content.Context;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarBroadcastFunction;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.BottomToolbarViewModel;
import com.bytedance.android.livesdk.config.setting.NewCommonSlotOpt;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class MiniGameOuterHelper implements InterfaceC1462190o2o {
    public final Context LIZ;
    public final long LIZIZ;
    public final DataCenter LIZJ;
    public final boolean LIZLLL;

    @Override // X.InterfaceC1462190o2o
    public final void LIZIZ() {
        DataCenter dataCenter = this.LIZJ;
        if (dataCenter != null) {
            Object c1460190nza = dataCenter.get("data_live_mini_app_commerce_status");
            if (c1460190nza == null) {
                c1460190nza = new C1460190nza();
            }
            C1460190nza c1460190nza2 = (C1460190nza) c1460190nza;
            c1460190nza2.LJIIIIZZ = true;
            dataCenter.lambda$put$1("data_live_mini_app_commerce_status", c1460190nza2);
        }
    }

    public final void LIZJ(ToolbarBroadcastFunction toolbarBroadcastFunction) {
        C1460190nza c1460190nzaLIZ = C1460160nzX.LIZ(this.LIZJ);
        c1460190nzaLIZ.LJIIJ = false;
        c1460190nzaLIZ.LJIILIIL = false;
        c1460190nzaLIZ.LJIIL = false;
        c1460190nzaLIZ.LJI = false;
        c1460190nzaLIZ.LJIIIIZZ = true;
        c1460190nzaLIZ.LJIIIZ = false;
        c1460190nzaLIZ.LJIIJJI = false;
        c1460190nzaLIZ.LJII = false;
        c1460190nzaLIZ.LJIILJJIL = false;
        Intrinsics.checkNotNullParameter(toolbarBroadcastFunction, "<set-?>");
        c1460190nzaLIZ.LJIILL = toolbarBroadcastFunction;
        DataCenter dataCenter = this.LIZJ;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_live_mini_app_commerce_status", c1460190nzaLIZ);
        }
    }

    @Override // X.InterfaceC1462190o2o
    public final void LIZ(final Function0<Unit> pass, final Function0<Unit> unpass) {
        ToolbarBroadcastFunction toolbarBroadcastFunction;
        ToolbarBroadcastFunction toolbarBroadcastFunction2;
        ToolbarBroadcastFunction toolbarBroadcastFunction3;
        Intrinsics.checkNotNullParameter(pass, "pass");
        Intrinsics.checkNotNullParameter(unpass, "unpass");
        if (this.LIZLLL) {
            toolbarBroadcastFunction = ToolbarBroadcastFunction.MINI_GAME;
        } else {
            toolbarBroadcastFunction = ToolbarBroadcastFunction.LITTLE_GAME;
        }
        C1460190nza c1460190nzaLIZ = C1460160nzX.LIZ(this.LIZJ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("try to show dialog: ");
        sb.append(c1460190nzaLIZ);
        ALogger.d("OpenPlatformLog/MiniAppOuterHelper", StringBuilderCache.release(sb));
        if (NewCommonSlotOpt.LIZIZ()) {
            BottomToolbarViewModel bottomToolbarViewModelLIZ = C1817306xM.LIZ(this.LIZJ);
            if (bottomToolbarViewModelLIZ != null) {
                bottomToolbarViewModelLIZ.Zk1(this.LIZ, this.LIZIZ, toolbarBroadcastFunction, new InterfaceC1460300nzl() { // from class: X.0nzd
                    @Override // X.InterfaceC1460300nzl
                    public final /* synthetic */ void LIZ() {
                    }

                    @Override // X.InterfaceC1460300nzl
                    public final /* synthetic */ void onConfirmClick() {
                    }

                    @Override // X.InterfaceC1460300nzl
                    public final void onCancelClick() {
                        unpass.invoke();
                    }

                    @Override // X.InterfaceC1460300nzl
                    public final void LIZIZ(C1888507Lc from, C1888507Lc to, boolean z) {
                        Intrinsics.checkNotNullParameter(from, "from");
                        Intrinsics.checkNotNullParameter(to, "to");
                        if (z) {
                            pass.invoke();
                        } else {
                            unpass.invoke();
                        }
                    }
                });
                return;
            }
            return;
        }
        if (c1460190nzaLIZ.LJII() == 1) {
            toolbarBroadcastFunction2 = ToolbarBroadcastFunction.TRANSFORM_WIDGET;
        } else if (c1460190nzaLIZ.LJFF() == 1) {
            toolbarBroadcastFunction2 = ToolbarBroadcastFunction.MINI_APP;
        } else if (c1460190nzaLIZ.LIZIZ() == 1) {
            toolbarBroadcastFunction2 = ToolbarBroadcastFunction.COMMERCE;
        } else if (c1460190nzaLIZ.LJIIIZ() == 1) {
            toolbarBroadcastFunction2 = ToolbarBroadcastFunction.WELFARE;
        } else if (c1460190nzaLIZ.LIZLLL() == 1) {
            toolbarBroadcastFunction2 = ToolbarBroadcastFunction.GROUP_PURCHASE;
        } else if (c1460190nzaLIZ.LIZJ() == 1) {
            toolbarBroadcastFunction2 = ToolbarBroadcastFunction.GAME_PROMOTE;
        } else if (c1460190nzaLIZ.LJ() == 1) {
            toolbarBroadcastFunction2 = ToolbarBroadcastFunction.MIX_MINI_APP;
        } else if (c1460190nzaLIZ.LJI() == 1) {
            toolbarBroadcastFunction2 = ToolbarBroadcastFunction.MINI_GAME;
        } else {
            boolean z = LiveFlavorUtils.isDouyin;
            ALogger.d("OpenPlatformLog/MiniAppOuterHelper", "from == null");
            pass.invoke();
            LIZJ(toolbarBroadcastFunction);
        }
        if (toolbarBroadcastFunction2 != null && toolbarBroadcastFunction2 != (toolbarBroadcastFunction3 = ToolbarBroadcastFunction.MINI_GAME)) {
            ToolbarBroadcastFunction toolbarBroadcastFunction4 = c1460190nzaLIZ.LJIILL;
            if (toolbarBroadcastFunction4 == ToolbarBroadcastFunction.COMMERCE && !c1460190nzaLIZ.LIZIZ && toolbarBroadcastFunction2 != ToolbarBroadcastFunction.GAME_PROMOTE) {
                ALogger.d("OpenPlatformLog/MiniAppOuterHelper", "last trigger is commerce but no permission.");
                pass.invoke();
                LIZJ(toolbarBroadcastFunction);
                return;
            } else if (toolbarBroadcastFunction4 == toolbarBroadcastFunction3) {
                pass.invoke();
                return;
            } else {
                C1460160nzX.LIZLLL(this.LIZ, c1460190nzaLIZ, this.LIZIZ, toolbarBroadcastFunction2, toolbarBroadcastFunction, new ALambdaS861S0100000_30(pass, (Function0<Unit>) 691), new ALambdaS503S0200000_30(this, toolbarBroadcastFunction, 148), new ALambdaS861S0100000_30(unpass, (Function0<Unit>) 692));
                return;
            }
        }
        ALogger.d("OpenPlatformLog/MiniAppOuterHelper", "from == null");
        pass.invoke();
        LIZJ(toolbarBroadcastFunction);
    }

    public /* synthetic */ MiniGameOuterHelper(Context context, long j, DataCenter dataCenter) {
        this(context, j, dataCenter, true);
    }

    public MiniGameOuterHelper(Context context, long j, DataCenter dataCenter, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = j;
        this.LIZJ = dataCenter;
        this.LIZLLL = z;
    }
}
