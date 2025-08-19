package com.ss.android.ugc.aweme.tools.infini.imagetemplate.pixel;

import X.AbstractC2401761ItP;
import X.C0U7V;
import X.C0U83;
import X.C0U9G;
import X.C0U9H;
import X.C760580Tll;
import X.C771720U8x;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.ss.android.ugc.aweme.note.NoteMobUtils;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public /* synthetic */ class InfiniPixelTemplateComponent$sceneActions$1$6 extends FunctionReferenceImpl implements Function0<Unit> {
    public InfiniPixelTemplateComponent$sceneActions$1$6(Object obj) {
        super(0, obj, InfiniPixelTemplateComponent.class, "cleanTemplate", "cleanTemplate()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        GenericTemplate genericTemplateLJIILLIIL;
        String template_id;
        String categoryName;
        boolean z;
        CKGenericTemplateModel genericTemplateModel;
        CKGenericTemplateModel genericTemplateModel2;
        String str;
        List<C0U9H> list;
        Object next;
        String template_id2;
        GenericTemplate genericTemplate;
        CKGenericTemplateModel genericTemplateModel3;
        final InfiniPixelTemplateComponent infiniPixelTemplateComponent = (InfiniPixelTemplateComponent) this.receiver;
        String title = null;
        if (infiniPixelTemplateComponent.f13397O && (str = infiniPixelTemplateComponent.P) != null) {
            C771720U8x c771720U8x = infiniPixelTemplateComponent.z;
            if (c771720U8x != null && (list = c771720U8x.LIZ) != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    List<C0U9G> list2 = ((C0U9H) it.next()).LIZJ;
                    if (list2 != null) {
                        Iterator<T> it2 = list2.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                next = it2.next();
                                Effect effect = ((C0U9G) next).LIZLLL;
                                if (effect != null && (genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect)) != null && (genericTemplateModel3 = genericTemplate.getGenericTemplateModel()) != null) {
                                    template_id2 = genericTemplateModel3.getTemplate_id();
                                } else {
                                    template_id2 = null;
                                }
                                if (Intrinsics.areEqual(template_id2, str)) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        C0U9G c0u9g = (C0U9G) next;
                        if (c0u9g != null) {
                            Effect effect2 = c0u9g.LIZLLL;
                            if (effect2 != null) {
                                genericTemplateLJIILLIIL = GenericTemplateExtKt.toGenericTemplate(effect2);
                            } else {
                                return;
                            }
                        }
                    }
                }
                return;
            }
            return;
        }
        genericTemplateLJIILLIIL = C760580Tll.LJIILLIIL(infiniPixelTemplateComponent.T0().RA());
        if (genericTemplateLJIILLIIL != null) {
            CreationData creationData = infiniPixelTemplateComponent.getCreationData();
            GenericTemplate genericTemplate2 = GenericTemplateExtKt.toGenericTemplate(genericTemplateLJIILLIIL);
            if (genericTemplate2 != null && (genericTemplateModel2 = genericTemplate2.getGenericTemplateModel()) != null) {
                template_id = genericTemplateModel2.getTemplate_id();
            } else {
                template_id = null;
            }
            SlideGenericTemplateModel slideGenericTemplateModelLJIIL = C760580Tll.LJIIL(infiniPixelTemplateComponent.T0().RA());
            if (slideGenericTemplateModelLJIIL != null) {
                categoryName = slideGenericTemplateModelLJIIL.getCategoryName();
            } else {
                categoryName = null;
            }
            GenericTemplate genericTemplate3 = GenericTemplateExtKt.toGenericTemplate(genericTemplateLJIILLIIL);
            if (genericTemplate3 != null && (genericTemplateModel = genericTemplate3.getGenericTemplateModel()) != null) {
                title = genericTemplateModel.getTitle();
            }
            Boolean bool = Boolean.FALSE;
            boolean zIsPixelImageTemplateTypeOfGeneric = GenericTemplateExtKt.isPixelImageTemplateTypeOfGeneric(genericTemplateLJIILLIIL);
            GenericTemplate genericTemplate4 = GenericTemplateExtKt.toGenericTemplate(genericTemplateLJIILLIIL);
            if (genericTemplate4 != null && C0U83.LIZJ(genericTemplate4)) {
                z = true;
            } else {
                z = false;
            }
            NoteMobUtils.LJI(creationData, "template_detail_page", template_id, categoryName, title, bool, zIsPixelImageTemplateTypeOfGeneric, true, z, null, 512);
            infiniPixelTemplateComponent.setState(new ALambdaS902S0100000_18(infiniPixelTemplateComponent.u0(C760580Tll.LIZIZ(infiniPixelTemplateComponent.U0().r5()), C760580Tll.LIZJ(infiniPixelTemplateComponent.U0().r5()), true), (Pair<? extends AbstractC2401761ItP, Boolean>) 686));
            infiniPixelTemplateComponent.T0().dl(infiniPixelTemplateComponent.T0().RA(), new C0U7V() { // from class: X.0U88
                @Override // X.C0U7V
                public final void onFail(Integer num, String msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                }

                @Override // X.C0U7V
                public final void LIZ(InterfaceC741680SwN interfaceC741680SwN) {
                    infiniPixelTemplateComponent.z0(interfaceC741680SwN);
                }
            });
        }
    }
}
