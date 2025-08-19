package com.ss.android.ugc.aweme.tools.infini.imagetemplate.pixel;

import X.C0U7Z;
import X.C0U9G;
import X.C0U9H;
import X.C771720U8x;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.ss.android.ugc.aweme.note.NoteMobUtils;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS46S0100100_18;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Ref;

/* loaded from: classes11.dex */
public /* synthetic */ class InfiniPixelTemplateComponent$sceneActions$1$7 extends FunctionReferenceImpl implements Function0<Unit> {
    public InfiniPixelTemplateComponent$sceneActions$1$7(Object obj) {
        super(0, obj, InfiniPixelTemplateComponent.class, "useAllPack", "useAllPack()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.ss.android.ugc.aweme.tools.infini.imagetemplate.pixel.InfiniPixelTemplateComponent$useAllPack$2] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        List<C0U9H> listEmptyList;
        boolean zIsPixelImageTemplateTypeOfGeneric;
        String title;
        String template_id;
        String str;
        Effect effect;
        GenericTemplate genericTemplate;
        CKGenericTemplateModel genericTemplateModel;
        Effect effect2;
        GenericTemplate genericTemplate2;
        CKGenericTemplateModel genericTemplateModel2;
        T next;
        final InfiniPixelTemplateComponent infiniPixelTemplateComponent = (InfiniPixelTemplateComponent) this.receiver;
        infiniPixelTemplateComponent.getClass();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C771720U8x c771720U8x = infiniPixelTemplateComponent.z;
        if (c771720U8x == null || (listEmptyList = c771720U8x.LIZ) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        Iterator<C0U9H> it = listEmptyList.iterator();
        do {
            zIsPixelImageTemplateTypeOfGeneric = false;
            title = null;
            if (!it.hasNext()) {
                break;
            }
            List<C0U9G> list = it.next().LIZJ;
            if (list != null) {
                Iterator<T> it2 = list.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (((C0U9G) next).LIZJ) {
                            break;
                        }
                    } else {
                        next = 0;
                        break;
                    }
                }
            } else {
                next = 0;
            }
            objectRef.element = next;
        } while (next == 0);
        InfiniPixelTemplateComponent.c1(infiniPixelTemplateComponent, false, 3);
        infiniPixelTemplateComponent.T0().XM((C0U9G) objectRef.element, new C0U7Z() { // from class: com.ss.android.ugc.aweme.tools.infini.imagetemplate.pixel.InfiniPixelTemplateComponent$useAllPack$2
            @Override // X.C0U7Z
            public final void success() {
                InfiniPixelTemplateComponent infiniPixelTemplateComponent2 = infiniPixelTemplateComponent;
                infiniPixelTemplateComponent2.getClass();
                ThreadExtensionKt.LIZLLL(0L, new ALambdaS849S0100000_18(infiniPixelTemplateComponent2, 710));
                CreativeMonitorExperiment.LJII("note_image_template_download_and_apply_to_all", new ALambdaS46S0100100_18(jCurrentTimeMillis, (long) objectRef, (Ref.ObjectRef<C0U9G>) 13));
                InfiniPixelTemplateComponent infiniPixelTemplateComponent3 = infiniPixelTemplateComponent;
                infiniPixelTemplateComponent3.getClass();
                ThreadExtensionKt.LIZLLL(0L, new ALambdaS847S0100000_16(infiniPixelTemplateComponent3, 1047));
            }
        });
        CreationData creationData = infiniPixelTemplateComponent.getCreationData();
        C0U9G c0u9g = (C0U9G) objectRef.element;
        if (c0u9g != null && (effect2 = c0u9g.LIZLLL) != null && (genericTemplate2 = GenericTemplateExtKt.toGenericTemplate(effect2)) != null && (genericTemplateModel2 = genericTemplate2.getGenericTemplateModel()) != null) {
            template_id = genericTemplateModel2.getTemplate_id();
        } else {
            template_id = null;
        }
        C0U9G c0u9g2 = (C0U9G) objectRef.element;
        if (c0u9g2 != null) {
            str = c0u9g2.LIZIZ;
            Effect effect3 = c0u9g2.LIZLLL;
            if (effect3 != null && (genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect3)) != null && (genericTemplateModel = genericTemplate.getGenericTemplateModel()) != null) {
                title = genericTemplateModel.getTitle();
            }
        } else {
            str = null;
        }
        Boolean bool = Boolean.FALSE;
        C0U9G c0u9g3 = (C0U9G) objectRef.element;
        if (c0u9g3 != null && (effect = c0u9g3.LIZLLL) != null) {
            zIsPixelImageTemplateTypeOfGeneric = GenericTemplateExtKt.isPixelImageTemplateTypeOfGeneric(effect);
        }
        NoteMobUtils.LJFF(creationData, template_id, str, title, bool, zIsPixelImageTemplateTypeOfGeneric);
    }
}
