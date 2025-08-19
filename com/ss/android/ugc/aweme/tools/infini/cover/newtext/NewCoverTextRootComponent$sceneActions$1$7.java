package com.ss.android.ugc.aweme.tools.infini.cover.newtext;

import X.C2274291DtI;
import X.C680150QfK;
import X.C767190TwQ;
import X.InterfaceC741680SwN;
import X.InterfaceC771440U7v;
import android.content.Context;
import com.ss.android.ugc.aweme.property.TextTemplateStickerTransformOpt;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.cover.CoverExtKt;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public /* synthetic */ class NewCoverTextRootComponent$sceneActions$1$7 extends FunctionReferenceImpl implements Function0<Float> {
    public NewCoverTextRootComponent$sceneActions$1$7(Object obj) {
        super(0, obj, NewCoverTextRootComponent.class, "getCanvasWidth", "getCanvasWidth()F", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Float invoke() {
        float f;
        int iIntValue;
        NewCoverTextRootComponent newCoverTextRootComponent = (NewCoverTextRootComponent) this.receiver;
        newCoverTextRootComponent.getClass();
        Context contextLJFF = C2274291DtI.LJFF(newCoverTextRootComponent);
        CreationData creationData = newCoverTextRootComponent.getCreationData();
        C680150QfK c680150QfK = newCoverTextRootComponent.j;
        KProperty<?>[] kPropertyArr = NewCoverTextRootComponent.P;
        C767190TwQ c767190TwQLIZIZ = CoverExtKt.LIZIZ(contextLJFF, creationData, ((InterfaceC771440U7v) c680150QfK.getValue(newCoverTextRootComponent, kPropertyArr[6])).RA(), newCoverTextRootComponent.f13246J);
        if (c767190TwQLIZIZ != null) {
            f = c767190TwQLIZIZ.LJI;
        } else {
            f = 1.0f;
        }
        InterfaceC741680SwN interfaceC741680SwNRA = ((InterfaceC771440U7v) newCoverTextRootComponent.j.getValue(newCoverTextRootComponent, kPropertyArr[6])).RA();
        boolean zLIZ = TextTemplateStickerTransformOpt.LIZ();
        if (InfiniPackDataReviewerExtKt.LJJIJIL(interfaceC741680SwNRA.getData())) {
            iIntValue = interfaceC741680SwNRA.getData().getSyntheticData().getCanvasWidthOnSurface();
        } else if (zLIZ) {
            iIntValue = interfaceC741680SwNRA.getEditor().LJIIJ().LJJIII().getPreviewInfo().getCanvasWidthOnSurface();
        } else {
            iIntValue = newCoverTextRootComponent.D0().getFirst().intValue();
        }
        return Float.valueOf((f * iIntValue) - UIUtils.dip2Px(BaseSticker.H));
    }
}
