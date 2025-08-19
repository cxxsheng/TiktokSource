package com.bytedance.ies.ugc.aweme.photos.detail.flow.page.core;

import X.AbstractC1071370dsS;
import X.C039S;
import X.C1071640dst;
import X.InterfaceC1068150dnG;
import Y.AObjectS162S0100000_24;
import android.content.res.Resources;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;

/* loaded from: classes18.dex */
public final class CardDeletePresenter extends AbstractC1071370dsS {
    public final OwnerViewModelLazy h = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1071640dst.class), new ALambdaS855S0100000_24((InterfaceC1068150dnG) this, 133), null);
    public final AObjectS162S0100000_24 i = new AObjectS162S0100000_24(this, 6);

    @Override // X.AbstractC1077990e38
    public final boolean LJJIIJ() {
        return true;
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIJZLJL() {
        ((C1071640dst) this.h.getValue()).b.LJ(this.i);
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIJ() {
        ((C1071640dst) this.h.getValue()).b.removeObserver(this.i);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onCommonDislike(C039S event) throws JSONException, Resources.NotFoundException {
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        Aweme aweme = event.LIZ;
        if (aweme != null && (aid = aweme.getAid()) != null && aid.length() != 0 && Intrinsics.areEqual(aid, LJJIJL().getAwemeId())) {
            this.i.onChanged(aid);
        }
    }
}
