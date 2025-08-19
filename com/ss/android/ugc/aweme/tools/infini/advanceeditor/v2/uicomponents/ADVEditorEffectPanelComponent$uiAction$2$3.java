package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents;

import X.C0SRW;
import X.C0T5S;
import X.C0U83;
import X.C1G59;
import X.C680150QfK;
import X.C694510R5y;
import X.C700680RTr;
import X.C708970Rki;
import X.C709000Rkl;
import X.C718060RzN;
import X.C728960Sbr;
import android.os.Bundle;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.dispatcher.request.RequestSource;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModelKt;
import com.ss.android.ugc.aweme.sticker.slideslip.ApplyEffectConfig;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EnableEditSlideApplyPreviewFPSMonitor;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.EditSlideGenericPerfMonitor;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes31.dex */
public /* synthetic */ class ADVEditorEffectPanelComponent$uiAction$2$3 extends FunctionReferenceImpl implements Function1<C709000Rkl<GenericEffectPanelModel>, Unit> {
    public ADVEditorEffectPanelComponent$uiAction$2$3(Object obj) {
        super(1, obj, ADVEditorEffectPanelComponent.class, "selectEffect", "selectEffect(Lcom/ss/android/ugc/aweme/sticker/view/internal/viewmodels/StickerSelectRequest;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C709000Rkl<GenericEffectPanelModel> c709000Rkl) {
        invoke2(c709000Rkl);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C709000Rkl<GenericEffectPanelModel> p0) {
        List<Effect> listEmptyList;
        String name;
        Effect effect;
        String strLJIIIIZZ;
        C0T5S c0t5s;
        CKGenericTemplateModel genericTemplateModel;
        Intrinsics.checkNotNullParameter(p0, "p0");
        ADVEditorEffectPanelComponent aDVEditorEffectPanelComponent = (ADVEditorEffectPanelComponent) this.receiver;
        aDVEditorEffectPanelComponent.getClass();
        Effect effect2 = GenericEffectPanelModelKt.getEffect(p0.LIZ);
        if (effect2 != null) {
            C718060RzN c718060RzN = C718060RzN.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[selectEffect] name:");
            sb.append(effect2.getName());
            sb.append(" id:");
            sb.append(effect2.getEffectId());
            C1G59.LJIILJJIL(c718060RzN, "effect", StringBuilderCache.release(sb));
            C680150QfK c680150QfK = aDVEditorEffectPanelComponent.p;
            KProperty<?>[] kPropertyArr = ADVEditorEffectPanelComponent.F;
            C694510R5y c694510R5yCK0 = ((C0SRW) c680150QfK.getValue(aDVEditorEffectPanelComponent, kPropertyArr[14])).cK0();
            Float fValueOf = null;
            if ((c694510R5yCK0 instanceof C694510R5y) && c694510R5yCK0 != null) {
                C0SRW.I1.getClass();
                c694510R5yCK0.LJI(TuplesKt.to(effect2, 0));
            }
            int i = p0.LIZIZ;
            RequestSource requestSource = RequestSource.UI_CLICK;
            if (p0.LJFF) {
                listEmptyList = aDVEditorEffectPanelComponent.x0().WQ(p0);
            } else {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            Bundle bundle = p0.LJI;
            int i2 = p0.LIZJ;
            GenericEffectCategoryModel currentCategoryModel = aDVEditorEffectPanelComponent.x0().fp0().getCurrentCategoryModel();
            if (currentCategoryModel != null) {
                name = currentCategoryModel.getName();
            } else {
                name = null;
            }
            C700680RTr c700680RTrLIZIZ = C708970Rki.LIZIZ(effect2, i, requestSource, listEmptyList, bundle, aDVEditorEffectPanelComponent.v, p0.LJII, i2, name, true, false, false, null, 3584);
            aDVEditorEffectPanelComponent.E = c700680RTrLIZIZ;
            Effect effect3 = c700680RTrLIZIZ.LIZ;
            boolean zX4 = aDVEditorEffectPanelComponent.x0().x4(effect3);
            EditSlideGenericPerfMonitor.LJIJ(System.currentTimeMillis(), effect3, zX4);
            GenericEffectPanelModel currentEffect = aDVEditorEffectPanelComponent.x0().fp0().getCurrentEffect();
            if (currentEffect != null) {
                effect = GenericEffectPanelModelKt.getEffect(currentEffect);
            } else {
                effect = null;
            }
            C728960Sbr c728960SbrFm = aDVEditorEffectPanelComponent.A0().fm();
            long jCurrentTimeMillis = System.currentTimeMillis();
            ApplyEffectConfig applyEffectConfig = new ApplyEffectConfig("main_panel", "click", c700680RTrLIZIZ.LIZIZ, false, 0L, 0, false, 192);
            GenericTemplate genericTemplate = GenericTemplateExtKt.toGenericTemplate(c700680RTrLIZIZ.LIZ);
            if (genericTemplate != null && (genericTemplateModel = genericTemplate.getGenericTemplateModel()) != null) {
                strLJIIIIZZ = C0U83.LJIIIIZZ(genericTemplateModel);
            } else {
                strLJIIIIZZ = null;
            }
            if (EnableEditSlideApplyPreviewFPSMonitor.LIZ() && (c0t5s = (C0T5S) ((InfiniWindowsPreviewApi) aDVEditorEffectPanelComponent.e.getValue(aDVEditorEffectPanelComponent, kPropertyArr[1])).oP0().getValue()) != null) {
                fValueOf = Float.valueOf(c0t5s.LIZ);
            }
            c728960SbrFm.LJIILLIIL(effect3, jCurrentTimeMillis, applyEffectConfig, effect, zX4, null, strLJIIIIZZ, fValueOf, null);
            aDVEditorEffectPanelComponent.x0().z().LJFF(c700680RTrLIZIZ);
        }
    }
}
