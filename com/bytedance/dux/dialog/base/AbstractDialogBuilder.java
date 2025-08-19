package com.bytedance.dux.dialog.base;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.base.AbstractDialog;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public abstract class AbstractDialogBuilder<D extends AbstractDialog> {
    public DialogInterface.OnDismissListener LIZ;
    public DialogInterface.OnShowListener LIZIZ;
    public View.OnClickListener LIZJ;
    public DialogInterface.OnCancelListener LIZLLL;
    public Function0<Boolean> LJ;
    public boolean LJFF;
    public boolean LJI;
    public AbstractDialog.CloseIconStyle LJII;
    public Pair<Integer, Integer> LJIIIIZZ;

    public abstract DuxAlertDialog LIZ();

    public final void show() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(build());
    }

    public final D build() {
        DuxAlertDialog duxAlertDialogLIZ = LIZ();
        duxAlertDialogLIZ.setCloseIconEnabled(this.LJI, this.LIZJ);
        duxAlertDialogLIZ.setCancelable(this.LJFF);
        duxAlertDialogLIZ.applyCloseIconStyle(this.LJII, this.LJIIIIZZ.getFirst(), this.LJIIIIZZ.getSecond());
        duxAlertDialogLIZ.setBackPressedCallback(this.LJ);
        return duxAlertDialogLIZ;
    }

    public AbstractDialogBuilder<D> cancelable(boolean z) {
        this.LJFF = z;
        return this;
    }

    public final AbstractDialogBuilder<D> onCancel(DialogInterface.OnCancelListener onCancelListener) {
        Intrinsics.checkNotNullParameter(onCancelListener, "onCancelListener");
        this.LIZLLL = onCancelListener;
        return this;
    }

    public final AbstractDialogBuilder<D> onDismiss(DialogInterface.OnDismissListener onDismissListener) {
        Intrinsics.checkNotNullParameter(onDismissListener, "onDismissListener");
        this.LIZ = onDismissListener;
        return this;
    }

    public AbstractDialogBuilder(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LJFF = true;
        this.LJII = AbstractDialog.CloseIconStyle.DARK;
        this.LJIIIIZZ = TuplesKt.to(null, null);
    }

    public static void LIZJ(AbstractDialogBuilder abstractDialogBuilder, boolean z) {
        abstractDialogBuilder.LJI = z;
        abstractDialogBuilder.LIZJ = null;
    }

    public static void LIZIZ(AbstractDialogBuilder abstractDialogBuilder, AbstractDialog.CloseIconStyle style) {
        abstractDialogBuilder.getClass();
        Intrinsics.checkNotNullParameter(style, "style");
        abstractDialogBuilder.LJII = style;
        abstractDialogBuilder.LJIIIIZZ = TuplesKt.to(null, null);
    }
}
