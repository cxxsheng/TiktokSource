package com.bytedance.ies.ugc.aweme.classroom.note;

import android.content.Context;
import android.content.DialogInterface;
import com.GlobalProxyLancet;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.dialog.base.AbstractDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS957S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class NoteCommitDialogHelper {
    public final Context LIZ;
    public final Function0<Unit> LIZIZ;
    public NoteCommitDialogHelper$createDoubleBallLoadingDialog$dialog$1 LIZJ;
    public AbstractDialog LIZLLL;

    public final void LIZ() {
        AbstractDialog abstractDialog = this.LIZLLL;
        if (abstractDialog != null) {
            abstractDialog.dismiss();
        }
        NoteCommitDialogHelper$createDoubleBallLoadingDialog$dialog$1 noteCommitDialogHelper$createDoubleBallLoadingDialog$dialog$1 = this.LIZJ;
        if (noteCommitDialogHelper$createDoubleBallLoadingDialog$dialog$1 != null) {
            noteCommitDialogHelper$createDoubleBallLoadingDialog$dialog$1.dismiss();
        }
        this.LIZLLL = null;
        this.LIZJ = null;
    }

    public final void LIZIZ() {
        AbstractDialog abstractDialog = this.LIZLLL;
        if (abstractDialog != null && abstractDialog.isShowing()) {
            return;
        }
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(this.LIZ);
        duxAlertDialogBuilder.title("确定要退出笔记吗？");
        duxAlertDialogBuilder.message("当前笔记暂未保存");
        duxAlertDialogBuilder.horizontalButton();
        DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, "我再想想", (DialogInterface.OnClickListener) null, (ButtonStyleController.TextColorType) null, 4, (Object) null);
        duxAlertDialogBuilder.positiveButton("确定", new ALambdaS957S0100000_20(this, 11));
        duxAlertDialogBuilder.cancelable(true);
        DuxAlertDialog duxAlertDialogBuild = duxAlertDialogBuilder.build();
        this.LIZLLL = duxAlertDialogBuild;
        if (duxAlertDialogBuild != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(duxAlertDialogBuild);
        }
    }

    public NoteCommitDialogHelper(Context context, Function0<Unit> onCommitDialogCancel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onCommitDialogCancel, "onCommitDialogCancel");
        this.LIZ = context;
        this.LIZIZ = onCommitDialogCancel;
    }
}
