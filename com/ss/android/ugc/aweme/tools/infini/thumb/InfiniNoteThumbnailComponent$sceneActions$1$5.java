package com.ss.android.ugc.aweme.tools.infini.thumb;

import X.C2402131Iu0;
import X.C425680Gfr;
import X.InterfaceC741680SwN;
import com.ss.android.ugc.aweme.editSticker.model.CoverPublishModel;
import com.ss.android.ugc.aweme.editSticker.model.EffectTextModel;
import com.ss.android.ugc.aweme.property.QuickSwitchEditMultiMaterialOptiUIScroll;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGesturesApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS9S0202000_18;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public /* synthetic */ class InfiniNoteThumbnailComponent$sceneActions$1$5 extends FunctionReferenceImpl implements Function3<InterfaceC741680SwN, Integer, Integer, Unit> {
    public InfiniNoteThumbnailComponent$sceneActions$1$5(Object obj) {
        super(3, obj, InfiniNoteThumbnailComponent.class, "onSwapEnd", "onSwapEnd(Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniPack;II)V", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC741680SwN interfaceC741680SwN, Integer num, Integer num2) {
        invoke(interfaceC741680SwN, num.intValue(), num2.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(InterfaceC741680SwN p0, int i, int i2) {
        boolean z;
        Intrinsics.checkNotNullParameter(p0, "p0");
        InfiniNoteThumbnailComponent infiniNoteThumbnailComponent = (InfiniNoteThumbnailComponent) this.receiver;
        infiniNoteThumbnailComponent.getClass();
        if (QuickSwitchEditMultiMaterialOptiUIScroll.LIZ()) {
            ThumbnailChangeCountDownTimerManager.LIZ();
        }
        if (i != i2) {
            z = true;
        } else {
            z = false;
        }
        System.currentTimeMillis();
        infiniNoteThumbnailComponent.s0().rV("swap", false);
        if (z) {
            infiniNoteThumbnailComponent.s0().K81(InfiniWindowsPreviewApi.PackFrom.THUMB_SWAP_END, true, infiniNoteThumbnailComponent.w, new ALambdaS9S0202000_18(infiniNoteThumbnailComponent, i, i2, p0, 1));
            if (i == 0 || i2 == 0) {
                infiniNoteThumbnailComponent.getCreationData().getPublishModel().setCoverPublishModel(new CoverPublishModel(new EffectTextModel(false, null, null, null, null), -1.0f, 0.0f, 0.0f, null, false, 0.0f, -1, false, null, null, 0, -1.0f, -1.0f, false));
                infiniNoteThumbnailComponent.getCreationData().getPublishModel().setCoverImagePath(infiniNoteThumbnailComponent.vd0().LJJIJLIJ().get(0).getData().getCoverUrl());
            }
            InfiniThumbnailMobUtils.LIZJ(infiniNoteThumbnailComponent.getCreationData(), new C425680Gfr(i2, i, 0, infiniNoteThumbnailComponent.d));
        } else {
            if (infiniNoteThumbnailComponent.v) {
                if (infiniNoteThumbnailComponent.w) {
                    infiniNoteThumbnailComponent.s0().rW(C2402131Iu0.LIZIZ);
                }
            } else {
                infiniNoteThumbnailComponent.s0().j70(p0, false, true, infiniNoteThumbnailComponent.w, false, false, null, InfiniWindowsPreviewApi.PackFrom.THUMB_SWAP_END);
            }
            InfiniThumbnailMobUtils.LIZIZ(infiniNoteThumbnailComponent.getCreationData(), 0);
        }
        ((InfiniGesturesApi) infiniNoteThumbnailComponent.h.getValue(infiniNoteThumbnailComponent, InfiniNoteThumbnailComponent.y[4])).Kv(InfiniGesturesApi.GesturesMode.NORMAL);
    }
}
