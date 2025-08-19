package com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.player;

import X.AbstractC1071590dso;
import X.C1075030dyM;
import X.C1214150hak;
import X.C1663080tGp;
import X.C506640Jn9;
import X.InterfaceC1068150dnG;
import X.InterfaceC1656750t6c;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes28.dex */
public final class PhotoIndexViewPresenter extends AbstractC1071590dso {
    public InterfaceC1656750t6c i;
    public final OwnerViewModelLazy j = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1663080tGp.class), new ALambdaS864S0100000_33(this, 79), null);
    public final OwnerViewModelLazy k = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1075030dyM.class), new ALambdaS864S0100000_33((InterfaceC1068150dnG) this, 80), null);

    @Override // X.AbstractC1077990e38
    public final void LJJIJ() {
        InterfaceC1656750t6c interfaceC1656750t6c = this.i;
        if (interfaceC1656750t6c != null) {
            interfaceC1656750t6c.LJLLL();
        }
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIJZLJL() {
        ViewGroup viewGroup;
        View viewLJJII = LJJII(R.id.tbe);
        InterfaceC1656750t6c interfaceC1656750t6c = null;
        if ((viewLJJII instanceof ViewGroup) && (viewGroup = (ViewGroup) viewLJJII) != null) {
            InterfaceC1656750t6c interfaceC1656750t6cLJJJJZI = PhotosService.LIZIZ.LJJJJZI(viewGroup);
            if (interfaceC1656750t6cLJJJJZI != null) {
                interfaceC1656750t6cLJJJJZI.LLZIL(LJJJI(), new PhotoIndexViewPresenter$initIndexViewIfNeed$1$1(this));
                interfaceC1656750t6cLJJJJZI.J0();
                interfaceC1656750t6cLJJJJZI.LLJJJJLIIL(PageSessionHandleDelay.DEFAULT);
                C1214150hak.LJIIIIZZ(interfaceC1656750t6cLJJJJZI.getContainer(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                interfaceC1656750t6c = interfaceC1656750t6cLJJJJZI;
            }
            this.i = interfaceC1656750t6c;
            ((C1075030dyM) this.k.getValue()).j.LJFF(getOwner(), new C506640Jn9(new ALambdaS917S0100000_33(this, 68)));
            ((C1075030dyM) this.k.getValue()).k.LIZLLL(getOwner(), new C506640Jn9(new ALambdaS917S0100000_33(this, 69)));
            ((C1663080tGp) this.j.getValue()).e.LJFF(getOwner(), new C506640Jn9(new ALambdaS917S0100000_33(this, 70)));
        }
    }
}
