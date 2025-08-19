package com.bytedance.ies.ugc.aweme.photos.detail.flow.page.component;

import X.C0G0D;
import X.C1071640dst;
import X.C1072310dty;
import X.InterfaceC1071960dtP;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import com.bytedance.ies.ugc.aweme.horizon.mob.PhotosStatistics;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.extend.AbsFlowPageComponent;
import com.bytedance.ies.ugc.aweme.photos.detail.slides.utils.SlidesUtils;
import com.bytedance.ies.ugc.aweme.photos.mob.EndMultiPhotoConsumeEvent$Params;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesDetailParams;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes18.dex */
public final class EndMultiPhotoConsumePhotosComponent extends AbsFlowPageComponent {
    public final Lazy d;

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.page.extend.AbsFlowPageComponent, X.InterfaceC1072050dtY
    public final void onFinish() {
        int i;
        String eventType;
        CommentService.LIZ.getClass();
        Pair<Integer, Integer> pairLLL = CommentServiceImpl.LLLL().LLL(this.a.getFragment().getActivity(), LIZIZ().getEventType(), LIZJ().getAid());
        int iIntValue = pairLLL.getFirst().intValue() + pairLLL.getSecond().intValue();
        SlidesDetailParams slidesDetailParamsLIZIZ = LIZIZ();
        Aweme awemeLIZJ = LIZJ();
        C1072310dty c1072310dtyZk1 = ((C1071640dst) this.d.getValue()).Zk1(LIZJ().getAid());
        if (c1072310dtyZk1 != null) {
            i = c1072310dtyZk1.LIZLLL;
        } else {
            i = LIZJ().photosCurPos;
        }
        String eventType2 = null;
        if (slidesDetailParamsLIZIZ != null) {
            eventType = slidesDetailParamsLIZIZ.getEventType();
        } else {
            eventType = null;
        }
        if (slidesDetailParamsLIZIZ != null) {
            eventType2 = slidesDetailParamsLIZIZ.getEventType();
        }
        PhotosStatistics.LIZ(new EndMultiPhotoConsumeEvent$Params(awemeLIZJ, eventType, C0G0D.LJI(SlidesUtils.LIZLLL(awemeLIZJ, eventType2)), i + 1, true, false, "graphic_minidetail", iIntValue, BalanceExecutionNormalLow.ID));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EndMultiPhotoConsumePhotosComponent(InterfaceC1071960dtP pageContext) {
        super(pageContext);
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        Fragment fragment = this.a.getFragment();
        this.d = FragmentViewModelLazyKt.createViewModelLazy(fragment, Reflection.getOrCreateKotlinClass(C1071640dst.class), new ALambdaS855S0100000_24(new ALambdaS855S0100000_24(fragment, NitaOptAB.OPEN_ALL), 128), null);
    }
}
