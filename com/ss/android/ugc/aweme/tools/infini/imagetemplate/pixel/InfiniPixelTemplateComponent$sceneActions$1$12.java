package com.ss.android.ugc.aweme.tools.infini.imagetemplate.pixel;

import X.C0U9G;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.ss.android.ugc.aweme.note.NoteMobUtils;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public /* synthetic */ class InfiniPixelTemplateComponent$sceneActions$1$12 extends FunctionReferenceImpl implements Function1<C0U9G, Unit> {
    public InfiniPixelTemplateComponent$sceneActions$1$12(Object obj) {
        super(1, obj, InfiniPixelTemplateComponent.class, "moItemShow", "moItemShow(Lcom/ss/android/ugc/aweme/tools/infini/imagetemplate/bean/Template;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C0U9G c0u9g) {
        invoke2(c0u9g);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C0U9G p0) {
        String template_id;
        String title;
        GenericTemplate genericTemplate;
        CKGenericTemplateModel genericTemplateModel;
        GenericTemplate genericTemplate2;
        CKGenericTemplateModel genericTemplateModel2;
        Intrinsics.checkNotNullParameter(p0, "p0");
        InfiniPixelTemplateComponent infiniPixelTemplateComponent = (InfiniPixelTemplateComponent) this.receiver;
        infiniPixelTemplateComponent.getClass();
        if (!p0.LJI) {
            CreationData creationData = infiniPixelTemplateComponent.getCreationData();
            Effect effect = p0.LIZLLL;
            GenericTemplate genericTemplate3 = null;
            if (effect != null && (genericTemplate2 = GenericTemplateExtKt.toGenericTemplate(effect)) != null && (genericTemplateModel2 = genericTemplate2.getGenericTemplateModel()) != null) {
                template_id = genericTemplateModel2.getTemplate_id();
            } else {
                template_id = null;
            }
            String str = p0.LIZIZ;
            Effect effect2 = p0.LIZLLL;
            if (effect2 != null && (genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect2)) != null && (genericTemplateModel = genericTemplate.getGenericTemplateModel()) != null) {
                title = genericTemplateModel.getTitle();
            } else {
                title = null;
            }
            Boolean bool = Boolean.FALSE;
            Effect effect3 = p0.LIZLLL;
            if (effect3 != null) {
                genericTemplate3 = GenericTemplateExtKt.toGenericTemplate(effect3);
            }
            NoteMobUtils.LJJLI(creationData, "template_detail_page", template_id, str, title, bool, genericTemplate3);
            p0.LJI = true;
        }
    }
}
