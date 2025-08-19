package com.ss.android.ugc.aweme.homepage.edit.pintop.ui;

import X.C1BYS;
import X.InterfaceC1223740hqD;
import X.InterfaceC21314718Ms;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.ss.android.ugc.aweme.homepage.edit.PinTopDismissReason;
import com.ss.android.ugc.aweme.snackbar_control.NoticeBiz;
import java.util.Iterator;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class PinTopNormalSnackBar extends AbsPinTopUI {
    public final DuxPopupNotice LIZLLL;

    @Override // com.ss.android.ugc.aweme.homepage.edit.pintop.ui.AbsPinTopUI
    public final boolean LIZIZ() {
        return this.LIZLLL.isShowing();
    }

    @Override // com.ss.android.ugc.aweme.homepage.edit.pintop.ui.AbsPinTopUI
    public final void LIZLLL() {
        if (LIZIZ()) {
            return;
        }
        this.LIZLLL.show();
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC1223740hqD) it.next()).onShow();
        }
    }

    @Override // com.ss.android.ugc.aweme.homepage.edit.pintop.ui.AbsPinTopUI
    public final void LIZ(PinTopDismissReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (!LIZIZ()) {
            return;
        }
        this.LIZLLL.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC1223740hqD) it.next()).LJFF(reason);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PinTopNormalSnackBar(FragmentActivity context, C1BYS config) {
        int iIntValue;
        long j;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
        DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(context, new NoticeBiz() { // from class: X.19Dc
        });
        builder.setFixBreakPointChange(true);
        builder.setUseButtonStyleAtEnd(true);
        builder.setCloseLastNotice(true);
        View view = new View(context);
        view.setVisibility(8);
        builder.setLeftView(view);
        String str = config.LIZIZ;
        builder.setLeftTitle(str == null ? "" : str);
        builder.setRightTextAttrs(new ALambdaS518S0200000_46(config, this, 107));
        builder.setRightIconAttrs(new ALambdaS890S0100000_6(this, 691));
        Integer num = config.LIZJ;
        if (num == null) {
            iIntValue = 10;
        } else {
            if (num.intValue() == 0) {
                j = Long.MAX_VALUE;
                builder.setDuration(j);
                builder.setHideCallback(new InterfaceC21314718Ms() { // from class: X.1BYb
                    @Override // X.InterfaceC21314718Ms
                    public final void LIZIZ(DuxPopupNotice duxPopupNotice, DuxPopupNotice.HideReason hideReason) {
                        C1460505gu.LIZ(duxPopupNotice, hideReason);
                    }

                    @Override // X.InterfaceC21314718Ms
                    public final void LIZ(DuxPopupNotice obj, DuxPopupNotice.HideReason reason) {
                        Intrinsics.checkNotNullParameter(obj, "obj");
                        Intrinsics.checkNotNullParameter(reason, "reason");
                        if (reason == DuxPopupNotice.HideReason.HIDE_AUTO) {
                            Iterator<T> it = this.LIZ.LIZIZ.iterator();
                            while (it.hasNext()) {
                                ((InterfaceC1223740hqD) it.next()).LJFF(PinTopDismissReason.DISMISS_AUTO);
                            }
                        }
                    }
                });
                this.LIZLLL = builder.build();
            }
            iIntValue = num.intValue();
        }
        j = iIntValue * 1000;
        builder.setDuration(j);
        builder.setHideCallback(new InterfaceC21314718Ms() { // from class: X.1BYb
            @Override // X.InterfaceC21314718Ms
            public final void LIZIZ(DuxPopupNotice duxPopupNotice, DuxPopupNotice.HideReason hideReason) {
                C1460505gu.LIZ(duxPopupNotice, hideReason);
            }

            @Override // X.InterfaceC21314718Ms
            public final void LIZ(DuxPopupNotice obj, DuxPopupNotice.HideReason reason) {
                Intrinsics.checkNotNullParameter(obj, "obj");
                Intrinsics.checkNotNullParameter(reason, "reason");
                if (reason == DuxPopupNotice.HideReason.HIDE_AUTO) {
                    Iterator<T> it = this.LIZ.LIZIZ.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC1223740hqD) it.next()).LJFF(PinTopDismissReason.DISMISS_AUTO);
                    }
                }
            }
        });
        this.LIZLLL = builder.build();
    }
}
