package com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.style;

import X.AbstractC1371610lgi;
import X.AbstractC2201941Azt;
import X.AbstractC714320RtL;
import X.C0U1U;
import X.C0U1W;
import X.C1371280lgB;
import X.C1395270mIs;
import X.C1IGZ;
import X.InterfaceC1371220lg5;
import X.InterfaceC1371250lg8;
import X.InterfaceC769530U0m;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.EffectTextManager;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.EffectTextViewModel;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.style.TextStyleScene;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.view.TextStyleEditLayout;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class TextStyleScene extends AbstractC2201941Azt implements C1IGZ {
    public final EffectTextManager a;

    public TextStyleScene(EffectTextManager effectTextManager) {
        this.a = effectTextManager;
    }

    @Override // X.C1IGZ
    public final void LJJIJIIJI(String layerID) {
        Intrinsics.checkNotNullParameter(layerID, "layerID");
    }

    @Override // X.C1IGZ
    public final void LJJIJIL(AbstractC1371610lgi lastLayer) {
        Intrinsics.checkNotNullParameter(lastLayer, "lastLayer");
    }

    @Override // X.C1IGZ
    public final void LJJJI(String layerID) {
        Intrinsics.checkNotNullParameter(layerID, "layerID");
    }

    @Override // X.C1IGZ
    public final void LLIIL(AbstractC1371610lgi layer) {
        Intrinsics.checkNotNullParameter(layer, "layer");
    }

    @Override // X.C1IGZ
    public final void LLJI(AbstractC1371610lgi layer) {
        Intrinsics.checkNotNullParameter(layer, "layer");
    }

    @Override // X.C1IGZ
    public final void LJJIJIIJIL(AbstractC1371610lgi layer, AbstractC1371610lgi abstractC1371610lgi) {
        Intrinsics.checkNotNullParameter(layer, "layer");
        if (layer instanceof AbstractC714320RtL) {
            C1395270mIs.LIZJ(0L, new ALambdaS554S0200000_29(this, layer, 56));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        InterfaceC769530U0m interfaceC769530U0m;
        C0U1U c0u1uLJIJI;
        EffectTextManager effectTextManager;
        EffectTextViewModel effectTextViewModel;
        MutableLiveData<Pair<C1371280lgB, Boolean>> mutableLiveData;
        List<C0U1W> list;
        EffectTextViewModel effectTextViewModel2;
        MutableLiveData<AbstractC1371610lgi> mutableLiveData2;
        InterfaceC769530U0m interfaceC769530U0m2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (view instanceof TextStyleEditLayout) {
            EffectTextManager effectTextManager2 = this.a;
            if (effectTextManager2 != null && (interfaceC769530U0m2 = effectTextManager2.b) != null) {
                interfaceC769530U0m2.LJII((InterfaceC1371250lg8) view);
            }
            TextStyleEditLayout textStyleEditLayout = (TextStyleEditLayout) view;
            textStyleEditLayout.setTextStyleChangeListener(new InterfaceC1371220lg5() { // from class: X.0lgT
                @Override // X.InterfaceC1371220lg5
                public final void LIZJ(C1371280lgB style) {
                    EffectTextViewModel effectTextViewModel3;
                    MutableLiveData<Pair<C1371280lgB, Boolean>> mutableLiveData3;
                    Intrinsics.checkNotNullParameter(style, "style");
                    EffectTextManager effectTextManager3 = this.LIZ.a;
                    if (effectTextManager3 != null && (effectTextViewModel3 = effectTextManager3.c) != null && (mutableLiveData3 = effectTextViewModel3.e) != null) {
                        mutableLiveData3.setValue(TuplesKt.to(style, Boolean.FALSE));
                    }
                }

                @Override // X.InterfaceC1371220lg5
                public final void LJ(C1371280lgB style) {
                    EffectTextViewModel effectTextViewModel3;
                    MutableLiveData<Pair<C1371280lgB, Boolean>> mutableLiveData3;
                    Intrinsics.checkNotNullParameter(style, "style");
                    EffectTextManager effectTextManager3 = this.LIZ.a;
                    if (effectTextManager3 != null && (effectTextViewModel3 = effectTextManager3.c) != null && (mutableLiveData3 = effectTextViewModel3.e) != null) {
                        mutableLiveData3.setValue(TuplesKt.to(style, Boolean.TRUE));
                    }
                }

                @Override // X.InterfaceC1371220lg5
                public final void LIZIZ(InterfaceC1371260lg9 record) {
                    EffectTextViewModel effectTextViewModel3;
                    MutableLiveData<AbstractC1371610lgi> mutableLiveData3;
                    AbstractC1371610lgi value;
                    C1371470lgU c1371470lgU;
                    Intrinsics.checkNotNullParameter(record, "record");
                    EffectTextManager effectTextManager3 = this.LIZ.a;
                    if (effectTextManager3 != null && (effectTextViewModel3 = effectTextManager3.c) != null && (mutableLiveData3 = effectTextViewModel3.j) != null && (value = mutableLiveData3.getValue()) != null) {
                        TextStyleScene textStyleScene = this.LIZ;
                        AbstractC1371610lgi abstractC1371610lgiLJIIIIZZ = textStyleScene.a.b.LJIJI().LJIIIIZZ(value.LIZ);
                        if (abstractC1371610lgiLJIIIIZZ != null) {
                            if (abstractC1371610lgiLJIIIIZZ instanceof C1371560lgd) {
                                c1371470lgU = new C1371470lgU(((C1371560lgd) abstractC1371610lgiLJIIIIZZ).LJIILJJIL.LIZ(), 1);
                            } else {
                                C1371280lgB c1371280lgBLIZ = null;
                                if (!(abstractC1371610lgiLJIIIIZZ instanceof C1371550lgc)) {
                                    return;
                                }
                                C1371550lgc c1371550lgc = (C1371550lgc) abstractC1371610lgiLJIIIIZZ;
                                C1371490lgW c1371490lgW = new C1371490lgW(c1371550lgc.LJIILJJIL, c1371550lgc.LJIILL);
                                C1371280lgB c1371280lgB = (C1371280lgB) CollectionsKt___CollectionsKt.firstOrNull((List) c1371550lgc.LJIILIIL);
                                if (c1371280lgB != null) {
                                    c1371280lgBLIZ = c1371280lgB.LIZ();
                                }
                                c1371470lgU = new C1371470lgU(c1371490lgW, c1371280lgBLIZ);
                            }
                            textStyleScene.a.b.LJIILLIIL(new C1371480lgV(abstractC1371610lgiLJIIIIZZ.LIZ, record, c1371470lgU));
                        }
                    }
                }
            });
            EffectTextManager effectTextManager3 = this.a;
            if ((effectTextManager3 == null || (effectTextViewModel2 = effectTextManager3.c) == null || (mutableLiveData2 = effectTextViewModel2.j) == null || mutableLiveData2.getValue() == null) && (effectTextManager = this.a) != null && (effectTextViewModel = effectTextManager.c) != null && (mutableLiveData = effectTextViewModel.e) != null) {
                mutableLiveData.setValue(TuplesKt.to(textStyleEditLayout.getMCurrentTextStyle$tools_creative_camera_edit_release(), Boolean.TRUE));
            }
            EffectTextManager effectTextManager4 = this.a;
            if (effectTextManager4 != null && (list = effectTextManager4.f) != null) {
                ((ArrayList) list).add(view);
            }
        }
        EffectTextManager effectTextManager5 = this.a;
        if (effectTextManager5 != null && (interfaceC769530U0m = effectTextManager5.b) != null && (c0u1uLJIJI = interfaceC769530U0m.LJIJI()) != null) {
            c0u1uLJIJI.LJIIIZ(this);
        }
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d202e, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
