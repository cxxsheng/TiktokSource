package com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.preview;

import X.C07VW;
import X.C1704906fE;
import X.C2557409tR;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidSceneScope;
import com.bytedance.android.livesdkapi.depend.model.live.episode.CameraPaidInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.pay.TicketData;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class PaidCameraPreviewMaskView extends C07VW {
    public final Lazy B;

    @Override // X.C07VW
    public final List<String> LJIILIIL() {
        return null;
    }

    @Override // X.C07VW
    public final List<String> LJIIIZ() {
        IImageModel iImageModel;
        VSCameraInfo vSCameraInfoLJIILLIIL = C1704906fE.LJI().LJIILLIIL(this.a.getPaidScopeDataProvider().getDataCenter());
        if (vSCameraInfoLJIILLIIL != null && (iImageModel = vSCameraInfoLJIILLIIL.cover) != null) {
            return iImageModel.getUrls();
        }
        return null;
    }

    @Override // X.C07VW
    public final String LJIILJJIL() {
        VSCameraInfo vSCameraInfoLJIILLIIL = C1704906fE.LJI().LJIILLIIL(this.a.getPaidScopeDataProvider().getDataCenter());
        if (vSCameraInfoLJIILLIIL != null) {
            return vSCameraInfoLJIILLIIL.title;
        }
        return null;
    }

    @Override // X.C07VW
    public final TicketData.PaidLivePriceInfoV2 LJIIJJI() {
        String str;
        C2557409tR c2557409tR;
        C2557409tR c2557409tR2;
        TicketData.PaidLivePriceInfoV2 paidLivePriceInfoV2 = new TicketData.PaidLivePriceInfoV2();
        CameraPaidInfo cameraPaidInfo = (CameraPaidInfo) this.B.getValue();
        String str2 = null;
        if (cameraPaidInfo != null && (c2557409tR2 = cameraPaidInfo.d) != null) {
            str = c2557409tR2.b;
        } else {
            str = null;
        }
        paidLivePriceInfoV2.amount = str;
        CameraPaidInfo cameraPaidInfo2 = (CameraPaidInfo) this.B.getValue();
        if (cameraPaidInfo2 != null && (c2557409tR = cameraPaidInfo2.d) != null) {
            str2 = c2557409tR.c;
        }
        paidLivePriceInfoV2.currency = str2;
        return paidLivePriceInfoV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaidCameraPreviewMaskView(IPaidSceneScope scope) {
        super(scope);
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(scope, 422));
    }
}
