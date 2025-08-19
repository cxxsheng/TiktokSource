package com.ss.android.ugc.aweme.tools.infini.cover.template;

import X.C0U9G;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.ss.android.ugc.aweme.note.NoteMobUtils;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public /* synthetic */ class CoverTemplateComponent$sceneActions$1$10 extends FunctionReferenceImpl implements Function2<C0U9G, Integer, Unit> {
    public CoverTemplateComponent$sceneActions$1$10(Object obj) {
        super(2, obj, CoverTemplateComponent.class, "mobTemplateShow", "mobTemplateShow(Lcom/ss/android/ugc/aweme/tools/infini/imagetemplate/bean/Template;I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(C0U9G c0u9g, Integer num) {
        invoke(c0u9g, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C0U9G p0, int i) {
        String template_id;
        GenericTemplate genericTemplate;
        CKGenericTemplateModel genericTemplateModel;
        GenericTemplate genericTemplate2;
        CKGenericTemplateModel genericTemplateModel2;
        String template_id2;
        GenericTemplate genericTemplate3;
        CKGenericTemplateModel genericTemplateModel3;
        Intrinsics.checkNotNullParameter(p0, "p0");
        CoverTemplateComponent coverTemplateComponent = (CoverTemplateComponent) this.receiver;
        if (coverTemplateComponent.I0()) {
            CreationData creationData = coverTemplateComponent.getCreationData();
            String str = p0.LIZIZ;
            if (str == null) {
                str = "";
            }
            Effect effect = p0.LIZLLL;
            if (effect == null || (genericTemplate3 = GenericTemplateExtKt.toGenericTemplate(effect)) == null || (genericTemplateModel3 = genericTemplate3.getGenericTemplateModel()) == null || (template_id2 = genericTemplateModel3.getTemplate_id()) == null) {
                template_id2 = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            NoteMobUtils.LJJI(creationData, str, template_id2, i);
            return;
        }
        CreationData creationData2 = coverTemplateComponent.getCreationData();
        Effect effect2 = p0.LIZLLL;
        String title = null;
        if (effect2 != null && (genericTemplate2 = GenericTemplateExtKt.toGenericTemplate(effect2)) != null && (genericTemplateModel2 = genericTemplate2.getGenericTemplateModel()) != null) {
            template_id = genericTemplateModel2.getTemplate_id();
        } else {
            template_id = null;
        }
        String str2 = p0.LIZIZ;
        Effect effect3 = p0.LIZLLL;
        if (effect3 != null && (genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect3)) != null && (genericTemplateModel = genericTemplate.getGenericTemplateModel()) != null) {
            title = genericTemplateModel.getTitle();
        }
        NoteMobUtils.LJJJJI(creationData2, template_id, str2, title);
    }
}
