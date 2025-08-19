package com.ss.android.ugc.aweme.template.text;

import X.AbstractC2274651Dts;
import X.InterfaceC1360600lOx;
import X.InterfaceC1381200lwB;
import android.os.Bundle;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.nleimage.jni.Layer;
import com.bytedance.ies.nleimage.jni.NLEImageSwigJNI;
import com.bytedance.ies.nleimage.jni.TextLayer;
import com.bytedance.ies.nleimage.jni.TextTemplateLayer;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.template.text.TemplateTextLayerEditScene;
import com.ss.android.ugc.gamora.scene.KeyEventScene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class TemplateTextLayerEditScene extends KeyEventScene {
    public final ObjectContainer c;
    public final InterfaceC1381200lwB d;
    public final Lazy e;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.c;
    }

    @Override // com.ss.android.ugc.gamora.scene.KeyEventScene
    public final boolean onBackPressed() {
        AbstractC2274651Dts abstractC2274651Dts;
        Scene parentScene = getParentScene();
        if ((parentScene instanceof AbstractC2274651Dts) && (abstractC2274651Dts = (AbstractC2274651Dts) parentScene) != null && abstractC2274651Dts.isShowing(this)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.gamora.scene.KeyEventScene, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        ((TextLayerInputLayout) this.e.getValue()).setInputLayoutListener(new InterfaceC1360600lOx() { // from class: X.0lw8
            @Override // X.InterfaceC1360600lOx
            public final void LIZ() {
            }

            @Override // X.InterfaceC1360600lOx
            public final void LIZJ(Layer layer) {
                this.LIZ.d.LIZIZ();
            }

            @Override // X.InterfaceC1360600lOx
            public final void LIZLLL(Layer layer) {
                this.LIZ.d.LIZ();
            }

            @Override // X.InterfaceC1360600lOx
            public final void LIZIZ(Layer layer, Editable editable) {
                String string;
                TextTemplateLayer textTemplateLayerLJIILIIL;
                if (layer != null && editable != null && (string = editable.toString()) != null) {
                    C0SD9 c0sd9Invoke = this.LIZ.d.LIZJ().invoke();
                    if (c0sd9Invoke != null) {
                        String strLJIIIIZZ = layer.LJIIIIZZ();
                        if (Intrinsics.areEqual(strLJIIIIZZ, NLEImageSwigJNI.TextLayer_typeName_get())) {
                            TextLayer textLayerLJIILIIL = TextLayer.LJIILIIL(layer);
                            if (textLayerLJIILIIL != null) {
                                NLEImageSwigJNI.TextLayer_setText(textLayerLJIILIIL.LIZJ, textLayerLJIILIIL, string);
                                c0sd9Invoke.LJJIJIIJIL(textLayerLJIILIIL);
                                c0sd9Invoke.LJIIJ(false);
                            }
                        } else if (Intrinsics.areEqual(strLJIIIIZZ, NLEImageSwigJNI.TextTemplateLayer_typeName_get()) && (textTemplateLayerLJIILIIL = TextTemplateLayer.LJIILIIL(layer)) != null) {
                            NLEImageSwigJNI.TextTemplateLayer_setText(textTemplateLayerLJIILIIL.LIZJ, textTemplateLayerLJIILIIL, 0, string);
                            c0sd9Invoke.LJJIJIIJIL(textTemplateLayerLJIILIIL);
                            c0sd9Invoke.LJIIJ(false);
                        }
                    }
                    TemplateTextLayerEditScene templateTextLayerEditScene = this.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[afterTextChange] layer: ");
                    sb.append(layer.LJIIIIZZ());
                    sb.append(" id:");
                    sb.append(layer.LIZJ());
                    sb.append(" input: ");
                    sb.append(string);
                    StringBuilderCache.release(sb);
                    templateTextLayerEditScene.getClass();
                    C1G59.LJFF(C1370670lfC.LIZIZ, "TemplateTextLayerEditScene");
                }
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateTextLayerEditScene(ObjectContainer diContainer, InterfaceC1381200lwB callback) {
        super(diContainer);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.c = diContainer;
        this.d = callback;
        this.e = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS860S0100000_29(this, 757));
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0324, container, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
