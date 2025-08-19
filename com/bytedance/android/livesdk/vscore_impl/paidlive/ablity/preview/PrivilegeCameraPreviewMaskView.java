package com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.preview;

import X.C07VW;
import X.C1704906fE;
import android.widget.TextView;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidSceneScope;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.pay.TicketData;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class PrivilegeCameraPreviewMaskView extends C07VW {
    public final Lazy B;

    @Override // X.C07VW
    public final List<String> LJIILIIL() {
        return null;
    }

    @Override // X.C07VW
    public final TicketData.PaidLivePriceInfoV2 LJIIJJI() {
        TextView textView = this.l;
        if (textView != null) {
            UtilityKotlinExtentionsKt.LJIJI(textView);
            return null;
        }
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrivilegeCameraPreviewMaskView(IPaidSceneScope scope) {
        super(scope);
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 423));
    }
}
