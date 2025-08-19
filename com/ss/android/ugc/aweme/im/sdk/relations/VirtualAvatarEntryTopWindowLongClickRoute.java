package com.ss.android.ugc.aweme.im.sdk.relations;

import X.C1849320y7D;
import X.C1866710yZG;
import Y.ACListenerS258S0200000_36;
import Y.ACListenerS558S0100000_36;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class VirtualAvatarEntryTopWindowLongClickRoute extends BaseActionbarRoute {
    public DmtDialog dialog;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public /* bridge */ /* synthetic */ Object doAction(Context context, String str, Bundle bundle) {
        m923doAction(context, str, bundle);
        return Unit.INSTANCE;
    }

    /* renamed from: doAction, reason: collision with other method in class */
    public void m923doAction(Context context, String url, Bundle bundle) {
        String string;
        String string2;
        int i;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("event_type", "remove_guide");
        c1849320y7D.LJJIFFI("type", "avatar_guide");
        C1866710yZG.LJFF("online_board_cell_long_press_more", c1849320y7D.builder());
        DmtDialog.Builder builder = new DmtDialog.Builder(context);
        String string3 = null;
        if (context != null) {
            string = context.getString(R.string.__res_0x7f114cdf);
        } else {
            string = null;
        }
        builder.setTitle(string);
        if (context != null) {
            if (PlatformAbility.LIZIZ.getXrtcAwemeService().LJJJ()) {
                i = R.string.__res_0x7f113d1e;
            } else {
                i = R.string.__res_0x7f113d1d;
            }
            string2 = context.getString(i);
        } else {
            string2 = null;
        }
        builder.setMessage(string2);
        if (context != null) {
            string3 = context.getString(R.string.__res_0x7f113d15);
        }
        builder.setPositiveButton(string3, new ACListenerS258S0200000_36(context, this, 6));
        builder.setNegativeButton(R.string.__res_0x7f113d1c, new ACListenerS558S0100000_36(this, 17));
        builder.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.0y81
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
            }
        });
        DmtDialog dmtDialogCreate = builder.create();
        this.dialog = dmtDialogCreate;
        if (dmtDialogCreate != null) {
            dmtDialogCreate.showDmtDialog();
        }
    }
}
