package com.ss.android.ugc.aweme.tools.infini.text;

import X.C098S;
import X.C0SPH;
import X.C1383040lz9;
import X.C2274291DtI;
import X.C692300Qyv;
import X.C740530SuW;
import X.C762210ToO;
import X.InterfaceC740770Suu;
import android.content.res.Resources;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.infini.text.util.TextMobUtilKt;
import com.ss.android.ugc.aweme.tools.infini.text.util.TextMonitorKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.sticker.texttemplate.TextTemplateEffectHelper;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS6S0002000_17;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniEditTextPanelBottomAreaComponent$sceneActions$1$5 extends FunctionReferenceImpl implements Function4<Effect, Integer, Integer, InterfaceC740770Suu, Unit> {
    public InfiniEditTextPanelBottomAreaComponent$sceneActions$1$5(Object obj) {
        super(4, obj, InfiniEditTextPanelBottomAreaComponent.class, "changeTextTemplate", "changeTextTemplate(Lcom/ss/android/ugc/effectmanager/effect/model/Effect;IILcom/ss/android/ugc/aweme/tools/infini/text/view/InfiniNewTextTemplateListAdapter$TextTemplateLoadingListener;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Unit invoke(Effect effect, Integer num, Integer num2, InterfaceC740770Suu interfaceC740770Suu) throws Resources.NotFoundException {
        invoke(effect, num.intValue(), num2.intValue(), interfaceC740770Suu);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void invoke(final Effect p0, final int i, final int i2, final InterfaceC740770Suu p3) throws Resources.NotFoundException {
        String str;
        Boolean bool;
        String str2;
        Effect effect;
        C692300Qyv c692300QyvY6;
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p3, "p3");
        final InfiniEditTextPanelBottomAreaComponent infiniEditTextPanelBottomAreaComponent = (InfiniEditTextPanelBottomAreaComponent) this.receiver;
        infiniEditTextPanelBottomAreaComponent.getClass();
        String id = p0.getId();
        C740530SuW c740530SuW = infiniEditTextPanelBottomAreaComponent.E;
        if (c740530SuW == null || (str = c740530SuW.LJI) == null) {
            str = "";
        }
        C0SPH c0sphB0 = infiniEditTextPanelBottomAreaComponent.B0();
        String effectId = null;
        if (c0sphB0 != null && (c692300QyvY6 = c0sphB0.Y6()) != null) {
            bool = (Boolean) c692300QyvY6.getValue();
        } else {
            bool = null;
        }
        if (C098S.LIZIZ(bool)) {
            str2 = "clip_edit_page";
        } else {
            str2 = "video_edit_page";
        }
        TextMobUtilKt.LJIIZILJ(id, str, str2);
        C740530SuW c740530SuW2 = infiniEditTextPanelBottomAreaComponent.E;
        if (c740530SuW2 != null && (effect = c740530SuW2.LIZ) != null) {
            effectId = effect.getEffectId();
        }
        if (Intrinsics.areEqual(effectId, p0.getEffectId())) {
            infiniEditTextPanelBottomAreaComponent.z0("click_template");
            return;
        }
        infiniEditTextPanelBottomAreaComponent.F = p0;
        TextTemplateEffectHelper textTemplateEffectHelper = (TextTemplateEffectHelper) infiniEditTextPanelBottomAreaComponent.g.getValue();
        textTemplateEffectHelper.getClass();
        final boolean zLIZ = C1383040lz9.LIZ(textTemplateEffectHelper.LIZJ, p0.getEffectId());
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (!zLIZ) {
            p3.onLoading();
        }
        infiniEditTextPanelBottomAreaComponent.N0().qx0(false);
        if (C762210ToO.LIZ(p0)) {
            ((TextTemplateEffectHelper) infiniEditTextPanelBottomAreaComponent.g.getValue()).LIZJ(p0, new Function1<String, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelBottomAreaComponent$changeTextTemplate$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(String str3) {
                    String msg = str3;
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    TextMonitorKt.LIZIZ(infiniEditTextPanelBottomAreaComponent.getCreationData(), false, jCurrentTimeMillis, zLIZ);
                    InfiniEditTextPanelBottomAreaComponent infiniEditTextPanelBottomAreaComponent2 = infiniEditTextPanelBottomAreaComponent;
                    infiniEditTextPanelBottomAreaComponent2.getClass();
                    CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f118afc, C2274291DtI.LJFF(infiniEditTextPanelBottomAreaComponent2));
                    infiniEditTextPanelBottomAreaComponent2.N0().qx0(true);
                    p3.LIZJ();
                    return Unit.INSTANCE;
                }
            }, AFLambdaS365S0000000_12.get$arr$(891), new Function4<Effect, String, List<String>, List<String>, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelBottomAreaComponent$changeTextTemplate$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(4);
                }

                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(Effect effect2, String str3, List<String> list, List<String> list2) {
                    Effect effect3 = effect2;
                    String dependString = str3;
                    List<String> resId = list;
                    List<String> resPath = list2;
                    Intrinsics.checkNotNullParameter(effect3, "effect");
                    Intrinsics.checkNotNullParameter(dependString, "dependString");
                    Intrinsics.checkNotNullParameter(resId, "resId");
                    Intrinsics.checkNotNullParameter(resPath, "resPath");
                    TextMonitorKt.LIZIZ(infiniEditTextPanelBottomAreaComponent.getCreationData(), true, jCurrentTimeMillis, zLIZ);
                    infiniEditTextPanelBottomAreaComponent.setState(new ALambdaS6S0002000_17(i, i2, 5));
                    infiniEditTextPanelBottomAreaComponent.N0().su(false);
                    infiniEditTextPanelBottomAreaComponent.A0(jCurrentTimeMillis, effect3, dependString, resId, resPath, i, p3);
                    return Unit.INSTANCE;
                }
            });
        } else {
            ((TextTemplateEffectHelper) infiniEditTextPanelBottomAreaComponent.g.getValue()).LIZIZ(p0, new Function2<String, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelBottomAreaComponent$changeTextTemplate$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(String str3, Integer num) {
                    String msg = str3;
                    num.intValue();
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    TextMonitorKt.LIZIZ(infiniEditTextPanelBottomAreaComponent.getCreationData(), false, jCurrentTimeMillis, zLIZ);
                    InfiniEditTextPanelBottomAreaComponent infiniEditTextPanelBottomAreaComponent2 = infiniEditTextPanelBottomAreaComponent;
                    infiniEditTextPanelBottomAreaComponent2.getClass();
                    CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f118afc, C2274291DtI.LJFF(infiniEditTextPanelBottomAreaComponent2));
                    infiniEditTextPanelBottomAreaComponent2.N0().qx0(true);
                    p3.LIZJ();
                    return Unit.INSTANCE;
                }
            }, AFLambdaS365S0000000_12.get$arr$(892), new Function4<Effect, String, List<String>, List<String>, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelBottomAreaComponent$changeTextTemplate$6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(4);
                }

                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(Effect effect2, String str3, List<String> list, List<String> list2) {
                    String dependString = str3;
                    List<String> resId = list;
                    List<String> resPath = list2;
                    Intrinsics.checkNotNullParameter(effect2, "<unused var>");
                    Intrinsics.checkNotNullParameter(dependString, "dependString");
                    Intrinsics.checkNotNullParameter(resId, "resId");
                    Intrinsics.checkNotNullParameter(resPath, "resPath");
                    TextMonitorKt.LIZIZ(infiniEditTextPanelBottomAreaComponent.getCreationData(), true, jCurrentTimeMillis, zLIZ);
                    infiniEditTextPanelBottomAreaComponent.setState(new ALambdaS6S0002000_17(i, i2, 6));
                    infiniEditTextPanelBottomAreaComponent.N0().su(false);
                    infiniEditTextPanelBottomAreaComponent.A0(jCurrentTimeMillis, p0, dependString, resId, resPath, i, p3);
                    return Unit.INSTANCE;
                }
            });
        }
    }
}
