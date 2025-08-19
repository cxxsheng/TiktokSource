package com.ss.android.ugc.aweme.share.improve.strategy;

import X.AbstractC20673315oG;
import X.C20658115lo;
import X.C20670715nq;
import android.content.Context;
import android.content.DialogInterface;
import com.GlobalProxyLancet;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.ss.android.ugc.aweme.share.utils.ShareHelper;
import com.ss.android.ugc.aweme.sharer.ForwardChannel;
import com.ss.android.ugc.aweme.sharer.IntentChannel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ForbiddenChannel extends ForwardChannel {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForbiddenChannel(IntentChannel channel) {
        super(channel);
        Intrinsics.checkNotNullParameter(channel, "channel");
    }

    @Override // com.ss.android.ugc.aweme.sharer.AbstractChannel, X.InterfaceC1094210eTI
    public final boolean LJI(Context context, AbstractC20673315oG content) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        C20670715nq c20670715nqLIZJ = ShareHelper.LIZJ(key(), ShareHelper.LIZLLL());
        Intrinsics.checkNotNull(c20670715nqLIZJ);
        builder.setMessage(c20670715nqLIZJ.LIZIZ());
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(builder.create());
        EventBusWrapper.post(new C20658115lo(true));
        builder.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: X.15ln
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                EventBusWrapper.post(new C20658115lo(false));
            }
        });
        return true;
    }
}
