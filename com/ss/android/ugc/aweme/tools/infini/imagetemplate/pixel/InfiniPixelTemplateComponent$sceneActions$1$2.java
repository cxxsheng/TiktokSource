package com.ss.android.ugc.aweme.tools.infini.imagetemplate.pixel;

import X.C0SFO;
import X.C0U6A;
import X.C0U87;
import X.C733480Sj9;
import X.C760580Tll;
import X.InterfaceC733950Sju;
import com.ss.android.ugc.aweme.note.NoteMobUtils;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.tools.sticker.info.InfoStickerBizModel;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class InfiniPixelTemplateComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function0<Unit> {
    public InfiniPixelTemplateComponent$sceneActions$1$2(Object obj) {
        super(0, obj, InfiniPixelTemplateComponent.class, "save", "save()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        String templateId;
        InterfaceC733950Sju interfaceC733950SjuInvoke;
        List<BaseSticker> listLJLLI;
        C733480Sj9 c733480Sj9;
        C0SFO c0sfo;
        InfoStickerBizModel infoStickerBizModel;
        InfiniPixelTemplateComponent infiniPixelTemplateComponent = (InfiniPixelTemplateComponent) this.receiver;
        C0U6A c0u6aX0 = infiniPixelTemplateComponent.X0();
        Function0<InterfaceC733950Sju> value = infiniPixelTemplateComponent.E0().ce().getValue();
        if (value != null && (interfaceC733950SjuInvoke = value.invoke()) != null && (listLJLLI = interfaceC733950SjuInvoke.LJLLI()) != null) {
            for (BaseSticker baseSticker : listLJLLI) {
                if (baseSticker.LJJLI() == 0 && (baseSticker instanceof C733480Sj9) && (c733480Sj9 = (C733480Sj9) baseSticker) != null && (c0sfo = c733480Sj9.L) != null && (infoStickerBizModel = c0sfo.LIZIZ) != null) {
                    infoStickerBizModel.getInPixelTemplate();
                }
            }
        }
        NoteMobUtils.LJJJZ(infiniPixelTemplateComponent.getCreationData(), c0u6aX0.LIZ, c0u6aX0.LIZIZ, c0u6aX0.LIZJ, c0u6aX0.LIZLLL, CreationReviewerExtKt.T(infiniPixelTemplateComponent.getCreationData()), CreationReviewerExtKt.U(infiniPixelTemplateComponent.getCreationData()), CreationReviewerExtKt.V(infiniPixelTemplateComponent.getCreationData()), CreationReviewerExtKt.I(infiniPixelTemplateComponent.getCreationData()), CreationReviewerExtKt.LLILLJJLI(infiniPixelTemplateComponent.getCreationData()));
        infiniPixelTemplateComponent.A0();
        ArrayList<String> arrayList = new ArrayList<>();
        List<C0U87> list = infiniPixelTemplateComponent.x;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                SlideGenericTemplateModel slideGenericTemplateModelLJIIL = C760580Tll.LJIIL(((C0U87) it.next()).LIZ);
                if (slideGenericTemplateModelLJIIL == null || (templateId = slideGenericTemplateModelLJIIL.getTemplateId()) == null) {
                    templateId = "";
                }
                arrayList.add(templateId);
            }
        }
        infiniPixelTemplateComponent.F0().onTemplatesApplyEvent(arrayList);
    }
}
