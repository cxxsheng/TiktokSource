package com.bytedance.android.livesdk.miniapp;

import X.C1460160nzX;
import X.C1460190nza;
import X.C1817306xM;
import X.InterfaceC1460300nzl;
import X.InterfaceC1462190o2o;
import android.content.Context;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarBroadcastFunction;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.BottomToolbarViewModel;
import com.bytedance.android.livesdk.config.setting.NewCommonSlotOpt;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class MiniAppOuterHelper implements InterfaceC1462190o2o {
    public final Context LIZ;
    public final long LIZIZ;
    public final DataCenter LIZJ;

    @Override // X.InterfaceC1462190o2o
    public final void LIZIZ() {
        DataCenter dataCenter = this.LIZJ;
        if (dataCenter != null) {
            Object c1460190nza = dataCenter.get("data_live_mini_app_commerce_status");
            if (c1460190nza == null) {
                c1460190nza = new C1460190nza();
            }
            C1460190nza c1460190nza2 = (C1460190nza) c1460190nza;
            c1460190nza2.LJIIIZ = true;
            dataCenter.lambda$put$1("data_live_mini_app_commerce_status", c1460190nza2);
        }
    }

    public final void LIZJ(ToolbarBroadcastFunction toolbarBroadcastFunction) {
        C1460190nza c1460190nzaLIZ = C1460160nzX.LIZ(this.LIZJ);
        c1460190nzaLIZ.LJIIJ = false;
        c1460190nzaLIZ.LJIILIIL = false;
        c1460190nzaLIZ.LJIIL = false;
        c1460190nzaLIZ.LJI = false;
        c1460190nzaLIZ.LJIIIIZZ = false;
        c1460190nzaLIZ.LJIIIZ = true;
        c1460190nzaLIZ.LJIIJJI = false;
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
        Intrinsics.checkNotNullParameter(pass, "pass");
        Intrinsics.checkNotNullParameter(unpass, "unpass");
        ToolbarBroadcastFunction toolbarBroadcastFunction2 = ToolbarBroadcastFunction.MIX_MINI_APP;
        C1460190nza c1460190nzaLIZ = C1460160nzX.LIZ(this.LIZJ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("try to show dialog: ");
        sb.append(c1460190nzaLIZ);
        ALogger.d("OpenPlatformLog/MiniAppOuterHelper", StringBuilderCache.release(sb));
        if (NewCommonSlotOpt.LIZIZ()) {
            BottomToolbarViewModel bottomToolbarViewModelLIZ = C1817306xM.LIZ(this.LIZJ);
            if (bottomToolbarViewModelLIZ != null) {
                bottomToolbarViewModelLIZ.Zk1(this.LIZ, this.LIZIZ, toolbarBroadcastFunction2, new InterfaceC1460300nzl() { // from class: X.0nzc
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
            toolbarBroadcastFunction = ToolbarBroadcastFunction.TRANSFORM_WIDGET;
        } else if (c1460190nzaLIZ.LJFF() == 1) {
            toolbarBroadcastFunction = ToolbarBroadcastFunction.MINI_APP;
        } else if (c1460190nzaLIZ.LIZIZ() == 1) {
            toolbarBroadcastFunction = ToolbarBroadcastFunction.COMMERCE;
        } else if (c1460190nzaLIZ.LJIIIZ() == 1) {
            toolbarBroadcastFunction = ToolbarBroadcastFunction.WELFARE;
        } else if (c1460190nzaLIZ.LIZLLL() == 1) {
            toolbarBroadcastFunction = ToolbarBroadcastFunction.GROUP_PURCHASE;
        } else if (c1460190nzaLIZ.LIZJ() == 1) {
            toolbarBroadcastFunction = ToolbarBroadcastFunction.GAME_PROMOTE;
        } else if (c1460190nzaLIZ.LJ() == 1) {
            toolbarBroadcastFunction = toolbarBroadcastFunction2;
        } else {
            if (c1460190nzaLIZ.LJI() == 1) {
                toolbarBroadcastFunction = ToolbarBroadcastFunction.MINI_GAME;
            }
            ALogger.d("OpenPlatformLog/MiniAppOuterHelper", "from == null");
            pass.invoke();
            LIZJ(toolbarBroadcastFunction2);
        }
        if (toolbarBroadcastFunction != null && toolbarBroadcastFunction != toolbarBroadcastFunction2) {
            ToolbarBroadcastFunction toolbarBroadcastFunction3 = c1460190nzaLIZ.LJIILL;
            if (toolbarBroadcastFunction3 == ToolbarBroadcastFunction.COMMERCE && !c1460190nzaLIZ.LIZIZ && toolbarBroadcastFunction != ToolbarBroadcastFunction.GAME_PROMOTE) {
                ALogger.d("OpenPlatformLog/MiniAppOuterHelper", "last trigger is commerce but no permission.");
                pass.invoke();
                LIZJ(toolbarBroadcastFunction2);
                return;
            } else if (toolbarBroadcastFunction3 == toolbarBroadcastFunction2) {
                pass.invoke();
                return;
            } else {
                C1460160nzX.LIZLLL(this.LIZ, c1460190nzaLIZ, this.LIZIZ, toolbarBroadcastFunction, toolbarBroadcastFunction2, new ALambdaS861S0100000_30(pass, (Function0<Unit>) 689), new ALambdaS503S0200000_30(this, toolbarBroadcastFunction2, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO), new ALambdaS861S0100000_30(unpass, (Function0<Unit>) 690));
                return;
            }
        }
        ALogger.d("OpenPlatformLog/MiniAppOuterHelper", "from == null");
        pass.invoke();
        LIZJ(toolbarBroadcastFunction2);
    }

    public MiniAppOuterHelper(Context context, DataCenter dataCenter, long j) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZ = context;
        this.LIZIZ = j;
        this.LIZJ = dataCenter;
    }
}
