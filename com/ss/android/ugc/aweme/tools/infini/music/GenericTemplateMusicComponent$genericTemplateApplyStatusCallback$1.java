package com.ss.android.ugc.aweme.tools.infini.music;

import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS542S0200000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;

/* loaded from: classes10.dex */
public final class GenericTemplateMusicComponent$genericTemplateApplyStatusCallback$1 {
    public final /* synthetic */ GenericTemplateMusicComponent LIZ;

    public GenericTemplateMusicComponent$genericTemplateApplyStatusCallback$1(GenericTemplateMusicComponent genericTemplateMusicComponent) {
        this.LIZ = genericTemplateMusicComponent;
    }

    public final void LIZ(CKGenericTemplateModel cKGenericTemplateModel) {
        String template_id;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("afterRemove ");
        String title = null;
        if (cKGenericTemplateModel != null) {
            template_id = cKGenericTemplateModel.getTemplate_id();
        } else {
            template_id = null;
        }
        sb.append(template_id);
        sb.append("  ");
        if (cKGenericTemplateModel != null) {
            title = cKGenericTemplateModel.getTitle();
        }
        sb.append(title);
        StringBuilderCache.release(sb);
        GenericTemplateMusicComponent genericTemplateMusicComponent = this.LIZ;
        ALambdaS901S0100000_17 aLambdaS901S0100000_17 = new ALambdaS901S0100000_17(genericTemplateMusicComponent, 505);
        genericTemplateMusicComponent.getClass();
        ThreadUtilsKt.runOnMainThread(new ALambdaS542S0200000_17((Function1) aLambdaS901S0100000_17, (Function1<? super CKGenericTemplateModel, Unit>) cKGenericTemplateModel, (CKGenericTemplateModel) 74));
    }

    public final void LIZIZ(CKGenericTemplateModel cKGenericTemplateModel) {
        String template_id;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("beforeApply ");
        String title = null;
        if (cKGenericTemplateModel != null) {
            template_id = cKGenericTemplateModel.getTemplate_id();
        } else {
            template_id = null;
        }
        sb.append(template_id);
        sb.append("  ");
        if (cKGenericTemplateModel != null) {
            title = cKGenericTemplateModel.getTitle();
        }
        sb.append(title);
        StringBuilderCache.release(sb);
        GenericTemplateMusicComponent genericTemplateMusicComponent = this.LIZ;
        ALambdaS490S0200000_17 aLambdaS490S0200000_17 = new ALambdaS490S0200000_17(cKGenericTemplateModel, genericTemplateMusicComponent, 319);
        genericTemplateMusicComponent.getClass();
        ThreadUtilsKt.runOnMainThread(new ALambdaS542S0200000_17((Function1) aLambdaS490S0200000_17, (Function1<? super CKGenericTemplateModel, Unit>) cKGenericTemplateModel, (CKGenericTemplateModel) 74));
    }
}
