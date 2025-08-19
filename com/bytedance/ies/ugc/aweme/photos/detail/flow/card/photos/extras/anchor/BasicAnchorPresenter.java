package com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.extras.anchor;

import X.AbstractC1071590dso;
import X.C1071470dsc;
import X.C1075030dyM;
import X.InterfaceC1068150dnG;
import X.InterfaceC1071440dsZ;
import X.ViewOnLayoutChangeListenerC1071230dsE;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.bytedance.ies.ugc.aweme.photos.ab.PhotosFlowPageOpenOpt3AB;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes18.dex */
public final class BasicAnchorPresenter extends AbstractC1071590dso {
    public static final C1071470dsc k = new C1071470dsc();
    public static final int l = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 46));
    public final OwnerViewModelLazy j = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1075030dyM.class), new ALambdaS855S0100000_24((InterfaceC1068150dnG) this, 47), null);

    @Override // X.AbstractC1077990e38
    public final void LJJIIZ() {
        if (!PhotosFlowPageOpenOpt3AB.LIZ.getDelayBasicAnchor()) {
            ((InterfaceC1071440dsZ) this.i.getValue()).getRootView();
        }
        LJJIFFI().addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC1071230dsE(new BasicAnchorPresenter$onInit$1(k)));
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x014c  */
    @Override // X.AbstractC1077990e38
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIJZLJL() {
        /*
            Method dump skipped, instructions count: 356
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.extras.anchor.BasicAnchorPresenter.LJJIIJZLJL():void");
    }
}
