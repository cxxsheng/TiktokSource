package com.ss.android.ugc.aweme.servicimpl.aicreation.camera.component.recordprogress;

import X.C08VT;
import X.C689040Qtf;
import X.C692300Qyv;
import X.InterfaceC419010GOi;
import X.InterfaceC680880QgV;
import X.InterfaceC684500QmL;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.objectcontainer.ObjectContainer;
import com.heytap.mcssdk.constant.MessageConstant;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.RecordCameraFlowRefactor;
import com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressScene;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class AIGCRecordControlScene extends StoryBaseRecordControlProgressScene {
    @Override // com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressScene
    public final int LLJJL() {
        return R.id.e7m;
    }

    @Override // com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressScene
    public final int LLJLIL() {
        return R.id.e7n;
    }

    @Override // com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressScene
    public final int LLLII() {
        return R.id.dma;
    }

    @Override // com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressScene
    public final int LLLIILIL() {
        return R.id.y4o;
    }

    @Override // com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressScene
    public final int LLLIIL() {
        if (RecordCameraFlowRefactor.LIZIZ()) {
            return R.id.ajv;
        }
        return R.id.r8w;
    }

    @Override // com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressScene, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        ((InterfaceC684500QmL) this.a.LJII(null, InterfaceC684500QmL.class)).yH().observe(this, new C08VT() { // from class: X.0QzV
            @Override // androidx.lifecycle.Observer
            public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
            }
        });
        Object objLJII = this.a.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        ((InterfaceC419010GOi) objLJII).IE0(InterfaceC680880QgV.class, new ALambdaS900S0100000_16(this, 400));
        Intrinsics.checkNotNullExpressionValue(requireViewById(R.id._21c_res_0x7f0abc5c), "requireViewById(...)");
    }

    @Override // com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressScene, com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2d78, container, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCRecordControlScene(ObjectContainer diContainer, C692300Qyv progressMaxDuration, C692300Qyv progressClipAnchors, C692300Qyv progressClipWithStitch, C692300Qyv retakeState, C692300Qyv retakeVideoContext, C692300Qyv retakeProgressClipAnchors, C692300Qyv retakeProgressClipWithStitch, C692300Qyv progressSegmentVisible, C689040Qtf c689040Qtf) {
        super(diContainer, progressMaxDuration, progressClipAnchors, progressClipWithStitch, retakeState, retakeVideoContext, retakeProgressClipAnchors, retakeProgressClipWithStitch, progressSegmentVisible, c689040Qtf, null, MessageConstant.CommandId.COMMAND_BASE);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(progressMaxDuration, "progressMaxDuration");
        Intrinsics.checkNotNullParameter(progressClipAnchors, "progressClipAnchors");
        Intrinsics.checkNotNullParameter(progressClipWithStitch, "progressClipWithStitch");
        Intrinsics.checkNotNullParameter(retakeState, "retakeState");
        Intrinsics.checkNotNullParameter(retakeVideoContext, "retakeVideoContext");
        Intrinsics.checkNotNullParameter(retakeProgressClipAnchors, "retakeProgressClipAnchors");
        Intrinsics.checkNotNullParameter(retakeProgressClipWithStitch, "retakeProgressClipWithStitch");
        Intrinsics.checkNotNullParameter(progressSegmentVisible, "progressSegmentVisible");
    }
}
