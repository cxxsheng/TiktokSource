package com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.lynxDiamonds;

import X.AbstractC999390c0M;
import X.C20741315zE;
import X.C992410bp6;
import X.C998980bzh;
import X.InterfaceC983800bbD;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyHalfDialogManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bizmodule.common.moving.reminder.GrouponTabMovingReminder;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbyDiamondLynxCard;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.diamond.NearbySkylightDiamondPresenterV2;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbySkylightLynxModule extends AbstractC999390c0M<C992410bp6> {
    public final NearbyHalfDialogManager LJ;
    public final InterfaceC983800bbD LJFF;
    public final Lazy LJI;

    @Override // X.AbstractC999390c0M
    public final NearbySkylightDiamondPresenterV2 LIZ() {
        return (NearbySkylightDiamondPresenterV2) this.LJI.getValue();
    }

    @Override // X.AbstractC999390c0M
    public final View LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d26cf, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    @Override // X.AbstractC999390c0M
    public final boolean LIZJ(C992410bp6 c992410bp6) {
        boolean z = GrouponTabMovingReminder.LJII;
        if (!((Boolean) C998980bzh.LJI().getFirst()).booleanValue()) {
            if (C20741315zE.LIZ(NearbyPageType.TAB_NEARBY)) {
                String str = c992410bp6.LJII;
                if (str != null) {
                    if (str.length() <= 0) {
                        return false;
                    }
                } else {
                    List<? extends NearbyDiamondLynxCard> list = c992410bp6.LJI;
                    if (list != null && !list.isEmpty()) {
                        return true;
                    }
                    return false;
                }
            } else {
                List<? extends NearbyDiamondLynxCard> list2 = c992410bp6.LJI;
                if (list2 != null) {
                    return true ^ list2.isEmpty();
                }
                return false;
            }
        }
        return true;
    }

    public NearbySkylightLynxModule(NearbyHalfDialogManager halfDialogManager, InterfaceC983800bbD nearbyContext) {
        Intrinsics.checkNotNullParameter(halfDialogManager, "halfDialogManager");
        Intrinsics.checkNotNullParameter(nearbyContext, "nearbyContext");
        this.LJ = halfDialogManager;
        this.LJFF = nearbyContext;
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 290));
    }
}
