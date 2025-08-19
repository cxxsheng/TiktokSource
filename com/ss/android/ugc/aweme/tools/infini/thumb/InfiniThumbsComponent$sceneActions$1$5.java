package com.ss.android.ugc.aweme.tools.infini.thumb;

import X.C2402131Iu0;
import X.C407750Fs2;
import X.C425680Gfr;
import X.InterfaceC730580SeT;
import X.InterfaceC741680SwN;
import com.ss.android.ugc.aweme.editSticker.model.CoverPublishModel;
import com.ss.android.ugc.aweme.editSticker.model.EffectTextModel;
import com.ss.android.ugc.aweme.property.QuickSwitchEditMultiMaterialOptiUIScroll;
import com.ss.android.ugc.aweme.tools.infini.core.mode.EditKitModeChangeBizList;
import com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeChain;
import com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeScene;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGesturesApi;
import com.ss.android.ugc.aweme.tools.infini.maintrack.modechange.PublishCoverRefreshModelNode;
import com.ss.android.ugc.aweme.tools.infini.maintrack.modechange.ThumbMoveEditorNode;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS9S0202000_18;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public /* synthetic */ class InfiniThumbsComponent$sceneActions$1$5 extends FunctionReferenceImpl implements Function3<InterfaceC741680SwN, Integer, Integer, Unit> {
    public InfiniThumbsComponent$sceneActions$1$5(Object obj) {
        super(3, obj, InfiniThumbsComponent.class, "onSwapEnd", "onSwapEnd(Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniPack;II)V", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC741680SwN interfaceC741680SwN, Integer num, Integer num2) {
        invoke(interfaceC741680SwN, num.intValue(), num2.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(InterfaceC741680SwN p0, int i, int i2) {
        boolean z;
        Intrinsics.checkNotNullParameter(p0, "p0");
        InfiniThumbsComponent infiniThumbsComponent = (InfiniThumbsComponent) this.receiver;
        infiniThumbsComponent.getClass();
        if (QuickSwitchEditMultiMaterialOptiUIScroll.LIZ()) {
            ThumbnailChangeCountDownTimerManager.LIZ();
        }
        int i3 = 0;
        if (i != i2) {
            z = true;
        } else {
            z = false;
        }
        System.currentTimeMillis();
        infiniThumbsComponent.B0().rV("swap", false);
        if (z) {
            C407750Fs2 c407750Fs2 = EditKitModeChangeBizList.LIZ;
            ModeChangeScene.THUMB thumb = ModeChangeScene.THUMB.LIZIZ;
            if (EditKitModeChangeBizList.LIZ(thumb)) {
                ModeChangeChain modeChangeChain = new ModeChangeChain(thumb, infiniThumbsComponent.b);
                ModeChangeChain.LIZ(modeChangeChain, new ThumbMoveEditorNode(modeChangeChain, p0, i, i2, infiniThumbsComponent.T));
                if (i == 0 || i2 == 0) {
                    ModeChangeChain.LIZ(modeChangeChain, new PublishCoverRefreshModelNode(modeChangeChain));
                }
                InterfaceC730580SeT interfaceC730580SeTX0 = infiniThumbsComponent.x0();
                if (interfaceC730580SeTX0 != null) {
                    interfaceC730580SeTX0.rG(modeChangeChain);
                }
            } else {
                infiniThumbsComponent.B0().K81(InfiniWindowsPreviewApi.PackFrom.THUMB_SWAP_END, true, infiniThumbsComponent.T, new ALambdaS9S0202000_18(infiniThumbsComponent, i, i2, p0, 2));
                if (i == 0 || i2 == 0) {
                    infiniThumbsComponent.getCreationData().getPublishModel().setCoverPublishModel(new CoverPublishModel(new EffectTextModel(false, null, null, null, null), -1.0f, 0.0f, 0.0f, null, false, 0.0f, -1, false, null, null, 0, -1.0f, -1.0f, false));
                    infiniThumbsComponent.getCreationData().getPublishModel().setCoverImagePath(infiniThumbsComponent.vd0().LJJIJLIJ().get(0).getData().getCoverUrl());
                }
            }
            InfiniThumbnailMobUtils.LIZJ(infiniThumbsComponent.getCreationData(), new C425680Gfr(i2, i, 0, infiniThumbsComponent.y));
        } else {
            if (infiniThumbsComponent.S) {
                if (infiniThumbsComponent.T) {
                    infiniThumbsComponent.B0().rW(C2402131Iu0.LIZIZ);
                }
            } else {
                i3 = 0;
                infiniThumbsComponent.B0().j70(p0, false, true, infiniThumbsComponent.T, false, false, null, InfiniWindowsPreviewApi.PackFrom.THUMB_SWAP_END);
            }
            InfiniThumbnailMobUtils.LIZIZ(infiniThumbsComponent.getCreationData(), i3);
        }
        infiniThumbsComponent.t0().Kv(InfiniGesturesApi.GesturesMode.NORMAL);
        infiniThumbsComponent.Ie0().LJFF(new Triple<>(Integer.valueOf(i), Integer.valueOf(i2), p0));
    }
}
