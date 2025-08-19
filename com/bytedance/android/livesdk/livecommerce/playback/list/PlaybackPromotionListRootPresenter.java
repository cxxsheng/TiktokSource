package com.bytedance.android.livesdk.livecommerce.playback.list;

import X.C0OG0;
import X.C0OGN;
import X.C0OGP;
import X.C2330211G3c;
import Y.ACListenerS51S0100000_14;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.arch.viewmodel.QStateViewModel;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.livesdk.livecommerce.view.ECLoadingStateView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes7.dex */
public final class PlaybackPromotionListRootPresenter extends QFragmentPresenter {
    public final Lazy a;
    public View b;
    public ECLoadingStateView c;
    public View d;

    /* renamed from: com.bytedance.android.livesdk.livecommerce.playback.list.PlaybackPromotionListRootPresenter$onBind$3, reason: invalid class name */
    public /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function1<C0OGP, Unit> {
        public AnonymousClass3(Object obj) {
            super(1, obj, PlaybackPromotionListRootPresenter.class, "logPromotionListShowEvent", "logPromotionListShowEvent(Lcom/bytedance/android/livesdk/livecommerce/playback/list/PlaybackPromotionListEvent$PromotionListShowEvent;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C0OGP c0ogp) {
            invoke2(c0ogp);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(C0OGP p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            QFragmentPresenter qFragmentPresenter = (QFragmentPresenter) this.receiver;
            qFragmentPresenter.getClass();
            C0OG0 c0og0 = C0OG0.LIZ;
            String pageId = BtmSDK.INSTANCE.getPageId(PageFinder.via(qFragmentPresenter.getFragment()));
            HashMap map = new HashMap();
            map.put("ecom_entrance_form", "replay_list_card");
            C0OG0.LIZJ("livesdk_replay_live_list_show", "a1.b351259.c272383.d86782", pageId, map);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlaybackPromotionListRootPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 144));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        this.b = getQuery().find(R.id.i4h).view();
        ECLoadingStateView eCLoadingStateView = (ECLoadingStateView) getQuery().find(R.id.tj6).view();
        eCLoadingStateView.setRetryClickListener(new ACListenerS51S0100000_14(this, 8));
        this.c = eCLoadingStateView;
        this.d = getQuery().find(R.id.i4i).view();
        C2330211G3c.LIZJ((QStateViewModel) this.a.getValue(), getQContext().lifecycleOwner(), Reflection.getOrCreateKotlinClass(C0OGN.class), new ALambdaS898S0100000_14(this, 93));
        C2330211G3c.LIZJ((QStateViewModel) this.a.getValue(), ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), Reflection.getOrCreateKotlinClass(C0OGP.class), new AnonymousClass3(this));
    }
}
