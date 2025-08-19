package com.ss.android.ugc.aweme.sticker.slideslip;

import X.C0RHL;
import X.C0ROC;
import X.C0RQX;
import X.C0RTQ;
import X.C696780REr;
import X.C700060RRh;
import X.C701360RWh;
import X.C701690RXo;
import X.InterfaceC1826580xWX;
import X.InterfaceC697230RGk;
import android.content.Context;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.favorite.FavoriteViewStickerHandler;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class SlideSlipBottomStickerComponentKt {
    public static final boolean LIZ(C0RHL c0rhl) {
        C0ROC c0rocA;
        List<InterfaceC1826580xWX> listLIZJ;
        if (c0rhl == null || (c0rocA = c0rhl.A()) == null || (listLIZJ = c0rocA.LIZJ()) == null) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLIZJ) {
            if (!(obj instanceof FavoriteViewStickerHandler) && !(obj instanceof C0RTQ) && !(obj instanceof C696780REr)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (((InterfaceC1826580xWX) it.next()).isShow()) {
                return true;
            }
        }
        return false;
    }

    public static final void LIZIZ(InterfaceC697230RGk interfaceC697230RGk, Context context) {
        C701360RWh c701360RWh;
        List<String> children;
        Intrinsics.checkNotNullParameter(interfaceC697230RGk, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Effect effectLIZLLL = C700060RRh.LIZLLL(interfaceC697230RGk);
        if (effectLIZLLL == null || (c701360RWh = C701690RXo.LJ().LJFF) == null || c701360RWh.LIZJ) {
            return;
        }
        if ((C0RQX.LJJII(effectLIZLLL) && (children = effectLIZLLL.getChildren()) != null && children.contains(c701360RWh.LIZIZ)) || Intrinsics.areEqual(effectLIZLLL.getEffectId(), c701360RWh.LIZIZ)) {
            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f116153, context);
            CreativeMonitorExperiment.LJII("show_task_activity_warn_toast", new ALambdaS900S0100000_16(c701360RWh, 864));
        } else {
            c701360RWh.LIZJ = true;
        }
    }
}
