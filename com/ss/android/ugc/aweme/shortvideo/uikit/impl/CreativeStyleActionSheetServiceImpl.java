package com.ss.android.ugc.aweme.shortvideo.uikit.impl;

import X.C0S0Z;
import X.C718450S0a;
import X.C718470S0c;
import X.InterfaceC703660Rc9;
import X.InterfaceC718480S0d;
import android.content.DialogInterface;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import com.bytedance.dux.sheet.DuxActionSheet;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.impl.UIKitEventMonitorHelper$actionSheetMonitor$1;
import kotlin.jvm.internal.ALambdaS954S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class CreativeStyleActionSheetServiceImpl implements InterfaceC718480S0d {
    @Override // X.InterfaceC718480S0d
    public final InterfaceC703660Rc9 LIZ(final C0S0Z builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        DuxActionSheet.Companion companion = DuxActionSheet.Companion;
        DuxActionSheet.DuxActionSheetBuilder duxActionSheetBuilder = new DuxActionSheet.DuxActionSheetBuilder();
        C718450S0a c718450S0a = builder.LIZ;
        String str = c718450S0a.LIZ;
        String str2 = c718450S0a.LIZIZ;
        duxActionSheetBuilder.LIZ = str;
        duxActionSheetBuilder.LIZIZ = str2;
        for (C718470S0c c718470S0c : c718450S0a.LJ) {
            if (c718470S0c.LIZJ) {
                String str3 = c718470S0c.LIZ;
                if (str3 != null) {
                    duxActionSheetBuilder.addHighlightAction(str3, new ALambdaS954S0100000_17(c718470S0c, 46));
                }
            } else {
                duxActionSheetBuilder.addAction(c718470S0c.LIZ, c718470S0c.LIZIZ, new ALambdaS954S0100000_17(c718470S0c, 47));
            }
        }
        View.OnClickListener onClickListener = builder.LIZ.LIZJ;
        if (onClickListener != null) {
            duxActionSheetBuilder.LJ = onClickListener;
        }
        final DuxActionSheet duxActionSheetBuild = duxActionSheetBuilder.build();
        DialogInterface.OnDismissListener onDismissListener = builder.LIZ.LIZLLL;
        if (onDismissListener != null) {
            duxActionSheetBuild.addOnDismissListener(onDismissListener);
        }
        return new InterfaceC703660Rc9() { // from class: X.0S0b
            @Override // X.InterfaceC703660Rc9
            public final void dismiss() {
                C718450S0a c718450S0a2 = builder.LIZ;
                CreativeMonitorExperiment.LJII("av_uikit", new UIKitEventMonitorHelper$actionSheetMonitor$1(c718450S0a2.LJ.size(), c718450S0a2.LJFF, 2));
                duxActionSheetBuild.dismiss();
            }

            @Override // X.InterfaceC703660Rc9
            public final void show(FragmentManager manager, String tag) {
                Intrinsics.checkNotNullParameter(manager, "manager");
                Intrinsics.checkNotNullParameter(tag, "tag");
                C718450S0a c718450S0a2 = builder.LIZ;
                CreativeMonitorExperiment.LJII("av_uikit", new UIKitEventMonitorHelper$actionSheetMonitor$1(c718450S0a2.LJ.size(), c718450S0a2.LJFF, 1));
                duxActionSheetBuild.show(manager, tag);
            }
        };
    }
}
