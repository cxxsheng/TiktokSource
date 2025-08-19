package com.ss.android.ugc.aweme.tools.infini.cover.template;

import com.ss.android.ugc.aweme.property.VideoCoverEditCoverTemplateHistoryAB;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class CoverTemplateComponent$sceneActions$1$8 extends FunctionReferenceImpl implements Function0<Unit> {
    public CoverTemplateComponent$sceneActions$1$8(Object obj) {
        super(0, obj, CoverTemplateComponent.class, "autoSelect", "autoSelect()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        InfiniPackData infiniPackData;
        InfiniEditEffectData editPageEffectData;
        SlideGenericTemplateModel slideGenericTemplateModel;
        CoverTemplateComponent coverTemplateComponent = (CoverTemplateComponent) this.receiver;
        if (coverTemplateComponent.n == null && (infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) coverTemplateComponent.getCreationData().getEditorData().getPackData())) != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel()) != null) {
            String categoryId = slideGenericTemplateModel.getCategoryId();
            String templateId = slideGenericTemplateModel.getTemplateId();
            if (categoryId != null && categoryId.length() > 0 && templateId != null && templateId.length() > 0) {
                coverTemplateComponent.s0(categoryId, templateId);
            } else if (VideoCoverEditCoverTemplateHistoryAB.LIZ() && coverTemplateComponent.N0()) {
                coverTemplateComponent.P0(1, true);
                coverTemplateComponent.setState(AFLambdaS375S0000000_18.get$arr$(211));
            } else {
                coverTemplateComponent.P0(0, true);
            }
        }
    }
}
