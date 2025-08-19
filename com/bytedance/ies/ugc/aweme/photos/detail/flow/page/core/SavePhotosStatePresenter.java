package com.bytedance.ies.ugc.aweme.photos.detail.flow.page.core;

import X.AbstractC1071370dsS;
import X.C0G0D;
import X.C0UPX;
import X.C1071660dsv;
import X.C1072200dtn;
import X.C867403Kj;
import X.InterfaceC1068150dnG;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes18.dex */
public final class SavePhotosStatePresenter extends AbstractC1071370dsS {
    public final OwnerViewModelLazy h = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1071660dsv.class), new ALambdaS855S0100000_24(this, 136), null);
    public final OwnerViewModelLazy i = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1072200dtn.class), new ALambdaS855S0100000_24((InterfaceC1068150dnG) this, 137), null);

    @Override // X.AbstractC1077990e38
    public final void LJJIIJZLJL() {
        Boolean boolValueOf;
        C0UPX photosStateDetailConfig = LJJIJIL().LIZ.getPhotosStateDetailConfig();
        if (photosStateDetailConfig != null) {
            boolValueOf = Boolean.valueOf(photosStateDetailConfig.LIZ);
        } else {
            boolValueOf = null;
        }
        if (!C0G0D.LIZLLL(boolValueOf)) {
            return;
        }
        ((C1071660dsv) this.h.getValue()).h.LIZLLL(getOwner(), new C867403Kj(new ALambdaS908S0100000_24(this, 70)));
    }
}
