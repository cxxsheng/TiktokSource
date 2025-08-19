package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.mob;

import X.C03B7;
import X.C1068800doJ;
import X.C1670810tTI;
import X.C787702vg;
import X.InterfaceC1992507kW;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autonext.AutoNextViewModel;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.experiment.PhonePIPExperiment;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.helper.PadPIPHelper;
import com.ss.android.ugc.aweme.feed.trackevent.TrackNodeExtension;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PadPIPExtension implements TrackNodeExtension {
    public static volatile PadPIPExtension a;

    public static PadPIPExtension LJJIIJ() {
        if (a == null) {
            synchronized (PadPIPExtension.class) {
                if (a == null) {
                    a = new PadPIPExtension();
                }
            }
        }
        return a;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return C787702vg.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.trackevent.TrackNodeExtension
    public final void LJIILL(C03B7 params, Aweme aweme, IFeedViewHolder viewHolder) {
        String str;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if (IPadCommonServiceDelegate.INSTANCE.isPad() || PhonePIPExperiment.LIZ()) {
            PadPIPHelper.LIZ.getClass();
            boolean zLIZJ = PadPIPHelper.LIZJ();
            String str2 = ProfileManager.VERSION;
            if (!zLIZJ) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            C1068800doJ.LIZ(params, "is_small_window", str, InterfaceC1992507kW.LIZ);
            C1068800doJ.LIZ(params, "small_window_enter_method", PadPIPHelper.LJIILL.getValue(), InterfaceC1992507kW.LIZ);
            C1670810tTI c1670810tTI = AutoNextViewModel.e;
            Context context = viewHolder.getContext();
            c1670810tTI.getClass();
            AutoNextViewModel autoNextViewModelLIZ = C1670810tTI.LIZ(context);
            if (autoNextViewModelLIZ == null || !autoNextViewModelLIZ.Zk1()) {
                str2 = "0";
            }
            C1068800doJ.LIZ(params, "is_auto_slide_on", str2, InterfaceC1992507kW.LIZ);
        }
    }
}
