package com.ss.android.ugc.aweme.sticker.generic.model;

import X.C0G8Q;
import X.C1825690xV6;
import X.C1826830xWw;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class GenericEffectPanelModelKt {
    public static final GenericEffectPanelModel toGenericEffectPanelModel(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        if (GenericTemplateExtKt.isGenericTemplate(effect)) {
            return new C1826830xWw(GenericTemplateExtKt.toGenericTemplate(effect));
        }
        return new C0G8Q(effect);
    }

    public static final Effect getEffect(GenericEffectPanelModel genericEffectPanelModel) {
        Intrinsics.checkNotNullParameter(genericEffectPanelModel, "<this>");
        if (genericEffectPanelModel instanceof C1826830xWw) {
            return ((C1826830xWw) genericEffectPanelModel).LJIIIIZZ;
        }
        if (genericEffectPanelModel instanceof C0G8Q) {
            return ((C0G8Q) genericEffectPanelModel).LJIIIIZZ;
        }
        if (genericEffectPanelModel instanceof C1825690xV6) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final String getId(Effect effect) {
        CKGenericTemplateModel genericTemplateModel;
        String template_id;
        Intrinsics.checkNotNullParameter(effect, "<this>");
        if (GenericTemplateExtKt.isGenericTemplate(effect)) {
            GenericTemplate genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect);
            if (genericTemplate == null || (genericTemplateModel = genericTemplate.getGenericTemplateModel()) == null || (template_id = genericTemplateModel.getTemplate_id()) == null) {
                return "";
            }
            return template_id;
        }
        return effect.getId();
    }

    public static final String getModelId(Effect effect) {
        CKGenericTemplateModel genericTemplateModel;
        String template_id;
        Intrinsics.checkNotNullParameter(effect, "<this>");
        if (GenericTemplateExtKt.isGenericTemplate(effect)) {
            GenericTemplate genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect);
            if (genericTemplate == null || (genericTemplateModel = genericTemplate.getGenericTemplateModel()) == null || (template_id = genericTemplateModel.getTemplate_id()) == null) {
                return "";
            }
            return template_id;
        }
        return effect.getEffectId();
    }
}
