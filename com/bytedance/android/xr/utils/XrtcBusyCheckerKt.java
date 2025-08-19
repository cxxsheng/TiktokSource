package com.bytedance.android.xr.utils;

import X.C1827570xY8;
import X.InterfaceC1813980xCD;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.statemachine.RoomState;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS939S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XrtcBusyCheckerKt {
    public static final void LIZ(Context context, C1827570xY8 c1827570xY8, XrRoomInfo xrRoomInfo, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03) {
        String strLIZ;
        String strLIZIZ;
        String strLIZJ;
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
        String strLIZLLL = null;
        if (c1827570xY8 != null) {
            strLIZLLL = c1827570xY8.LIZLLL();
        }
        String str = "";
        if (strLIZLLL == null) {
            strLIZLLL = "";
        }
        duxAlertDialogBuilder.title(strLIZLLL);
        if (c1827570xY8 == null || (strLIZ = c1827570xY8.LIZ()) == null) {
            strLIZ = "";
        }
        duxAlertDialogBuilder.message(strLIZ);
        if (c1827570xY8 == null || (strLIZIZ = c1827570xY8.LIZIZ()) == null) {
            strLIZIZ = "";
        }
        duxAlertDialogBuilder.positiveButton(strLIZIZ, new ALambdaS939S0100000_2(function0, (Function0<Unit>) 14));
        if (c1827570xY8 != null && (strLIZJ = c1827570xY8.LIZJ()) != null) {
            str = strLIZJ;
        }
        duxAlertDialogBuilder.negativeButton(str, new ALambdaS939S0100000_2(function02, (Function0<Unit>) 15));
        final DuxAlertDialog duxAlertDialogBuild = duxAlertDialogBuilder.build();
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuild);
        function03.invoke();
        if (xrRoomInfo != null) {
            xrRoomInfo.LJJJI(new InterfaceC1813980xCD() { // from class: X.0xRe
                @Override // X.InterfaceC1813980xCD
                public final void LJ(RoomState fromState, RoomState toState, Object obj) {
                    Intrinsics.checkNotNullParameter(fromState, "fromState");
                    Intrinsics.checkNotNullParameter(toState, "toState");
                    if (toState == RoomState.END && duxAlertDialogBuild.isShowing()) {
                        final DuxAlertDialog duxAlertDialog = duxAlertDialogBuild;
                        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0xRf
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                duxAlertDialog.dismiss();
                            }
                        });
                    }
                }

                @Override // X.InterfaceC1813980xCD
                public final void LJFF(XrRoomInfo xrRoomInfo2, RoomState roomState, RoomState roomState2, Object obj) {
                    C1442905e4.LIZ(xrRoomInfo2, roomState, roomState2);
                }
            });
        }
    }
}
