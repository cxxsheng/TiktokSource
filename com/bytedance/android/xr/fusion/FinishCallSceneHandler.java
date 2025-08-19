package com.bytedance.android.xr.fusion;

import X.C1822560xQ3;
import android.app.Dialog;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class FinishCallSceneHandler {
    public final Context LIZ;
    public final XrRoomInfo LIZIZ;

    static {
        new Object() { // from class: X.0x9c
        };
    }

    public FinishCallSceneHandler(XrAvCallActivity context, XrRoomInfo roomInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        this.LIZ = context;
        this.LIZIZ = roomInfo;
    }

    public final void LIZ(int i, final Function1<? super Integer, Unit> handleResult) {
        Intrinsics.checkNotNullParameter(handleResult, "handleResult");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "FinishCallSceneHandler", "handle.", 1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isOnlyHost size = ");
        sb.append(this.LIZIZ.LJIILJJIL());
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "FinishCallSceneHandler", StringBuilderCache.release(sb), 1);
        if (this.LIZIZ.LJIILJJIL() == 1) {
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "FinishCallSceneHandler", "handle. isOnlyHost", 1);
            handleResult.invoke(1);
            return;
        }
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "FinishCallSceneHandler", "handle. isMultiOnTheCall", 1);
        Context context = this.LIZ;
        String string = context.getResources().getString(i);
        String string2 = this.LIZ.getResources().getString(R.string.__res_0x7f11ba02);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = this.LIZ.getResources().getString(R.string.__res_0x7f11b9ff);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new XrInteractExitConfirmDialog(context, string, "", string3, string2, new Function1<Dialog, Unit>() { // from class: com.bytedance.android.xr.fusion.FinishCallSceneHandler$handle$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Dialog dialog) {
                Dialog it = dialog;
                Intrinsics.checkNotNullParameter(it, "it");
                it.dismiss();
                handleResult.invoke(2);
                return Unit.INSTANCE;
            }
        }, (FinishCallSceneHandler$handle$2) new Function1<Dialog, Unit>() { // from class: com.bytedance.android.xr.fusion.FinishCallSceneHandler$handle$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Dialog dialog) {
                Dialog it = dialog;
                Intrinsics.checkNotNullParameter(it, "it");
                it.dismiss();
                return Unit.INSTANCE;
            }
        }));
    }
}
