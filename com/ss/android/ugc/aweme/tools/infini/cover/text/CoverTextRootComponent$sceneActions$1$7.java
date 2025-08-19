package com.ss.android.ugc.aweme.tools.infini.cover.text;

import X.C2274291DtI;
import X.C767190TwQ;
import X.InterfaceC741680SwN;
import com.ss.android.ugc.aweme.property.TextTemplateStickerTransformOpt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.cover.CoverExtKt;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class CoverTextRootComponent$sceneActions$1$7 extends FunctionReferenceImpl implements Function0<Float> {
    public CoverTextRootComponent$sceneActions$1$7(Object obj) {
        super(0, obj, CoverTextRootComponent.class, "getCanvasWidth", "getCanvasWidth()F", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Float invoke() {
        float f;
        int iIntValue;
        CoverTextRootComponent coverTextRootComponent = (CoverTextRootComponent) this.receiver;
        coverTextRootComponent.getClass();
        C767190TwQ c767190TwQLIZIZ = CoverExtKt.LIZIZ(C2274291DtI.LJFF(coverTextRootComponent), coverTextRootComponent.getCreationData(), coverTextRootComponent.F0().RA(), coverTextRootComponent.A);
        if (c767190TwQLIZIZ != null) {
            f = c767190TwQLIZIZ.LJI;
        } else {
            f = 1.0f;
        }
        InterfaceC741680SwN interfaceC741680SwNRA = coverTextRootComponent.F0().RA();
        boolean zLIZ = TextTemplateStickerTransformOpt.LIZ();
        if (InfiniPackDataReviewerExtKt.LJJIJIL(interfaceC741680SwNRA.getData())) {
            iIntValue = interfaceC741680SwNRA.getData().getSyntheticData().getCanvasWidthOnSurface();
        } else if (zLIZ) {
            iIntValue = interfaceC741680SwNRA.getEditor().LJIIJ().LJJIII().getPreviewInfo().getCanvasWidthOnSurface();
        } else {
            iIntValue = coverTextRootComponent.E0().getFirst().intValue();
        }
        return Float.valueOf((f * iIntValue) - UIUtils.dip2Px(BaseSticker.H));
    }
}
