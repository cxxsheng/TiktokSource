package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents;

import X.C0SRW;
import X.C1G59;
import X.C694510R5y;
import X.C700310RSg;
import X.C708970Rki;
import X.C709000Rkl;
import X.C718060RzN;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.dispatcher.request.RequestSource;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModelKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public /* synthetic */ class ADVEditorEffectPanelComponent$uiAction$2$4 extends FunctionReferenceImpl implements Function1<C709000Rkl<GenericEffectPanelModel>, Unit> {
    public ADVEditorEffectPanelComponent$uiAction$2$4(Object obj) {
        super(1, obj, ADVEditorEffectPanelComponent.class, "unSelectEffect", "unSelectEffect(Lcom/ss/android/ugc/aweme/sticker/view/internal/viewmodels/StickerSelectRequest;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C709000Rkl<GenericEffectPanelModel> c709000Rkl) {
        invoke2(c709000Rkl);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C709000Rkl<GenericEffectPanelModel> p0) {
        C700310RSg c700310RSgLIZLLL;
        String name;
        String id;
        Effect effect;
        Intrinsics.checkNotNullParameter(p0, "p0");
        ADVEditorEffectPanelComponent aDVEditorEffectPanelComponent = (ADVEditorEffectPanelComponent) this.receiver;
        aDVEditorEffectPanelComponent.getClass();
        Effect effect2 = GenericEffectPanelModelKt.getEffect(p0.LIZ);
        if (effect2 != null) {
            c700310RSgLIZLLL = C708970Rki.LIZLLL(effect2, p0.LIZIZ, RequestSource.UI_CLICK, p0.LJI);
        } else {
            c700310RSgLIZLLL = null;
        }
        C718060RzN c718060RzN = C718060RzN.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[unSelectEffect] current effect name:");
        Effect effectNi1 = aDVEditorEffectPanelComponent.z0().ni1();
        if (effectNi1 != null) {
            name = effectNi1.getName();
        } else {
            name = null;
        }
        sb.append(name);
        sb.append(" id:");
        Effect effectNi12 = aDVEditorEffectPanelComponent.z0().ni1();
        if (effectNi12 != null) {
            id = effectNi12.getId();
        } else {
            id = null;
        }
        sb.append(id);
        C1G59.LJIILJJIL(c718060RzN, "effect", StringBuilderCache.release(sb));
        C694510R5y c694510R5yCK0 = ((C0SRW) aDVEditorEffectPanelComponent.p.getValue(aDVEditorEffectPanelComponent, ADVEditorEffectPanelComponent.F[14])).cK0();
        if ((c694510R5yCK0 instanceof C694510R5y) && c694510R5yCK0 != null) {
            if (c700310RSgLIZLLL != null) {
                effect = c700310RSgLIZLLL.LIZ;
            } else {
                effect = null;
            }
            C0SRW.I1.getClass();
            c694510R5yCK0.LJI(TuplesKt.to(effect, -1));
        }
        if (c700310RSgLIZLLL != null) {
            aDVEditorEffectPanelComponent.E = null;
            aDVEditorEffectPanelComponent.x0().z().LJFF(c700310RSgLIZLLL);
        }
    }
}
