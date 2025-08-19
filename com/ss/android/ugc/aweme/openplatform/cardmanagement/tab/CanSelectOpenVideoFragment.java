package com.ss.android.ugc.aweme.openplatform.cardmanagement.tab;

import X.C059S;
import X.C0B5U;
import X.C0BD5;
import X.C0BON;
import X.C290550BKg;
import X.C510450JtI;
import X.InterfaceC290560BKh;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.PopupToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.openplatform.cardmanagement.ProductionViewModel;
import com.ss.android.ugc.aweme.openplatform.cardmanagement.mixed.VideoMixedView;
import com.ss.android.ugc.aweme.openplatform.cardmanagement.model.SelectSource;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS521S0200000_49;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class CanSelectOpenVideoFragment extends BaseOpenVideoLoadMoreFragment {
    @Override // com.ss.android.ugc.aweme.openplatform.cardmanagement.tab.BaseOpenVideoLoadMoreFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/openplatform/cardmanagement/tab/CanSelectOpenVideoFragment";
    }

    @Override // com.ss.android.ugc.aweme.openplatform.cardmanagement.tab.BaseOpenVideoLoadMoreFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "CanSelectOpenVideoFragment";
    }

    @Override // com.ss.android.ugc.aweme.openplatform.cardmanagement.tab.BaseOpenVideoLoadMoreFragment
    public final void refresh() {
        uV().sendRequest(1);
    }

    @Override // com.ss.android.ugc.aweme.openplatform.cardmanagement.tab.BaseOpenVideoLoadMoreFragment
    public final void BV() {
        uV().sendRequest(1);
        xV().p.observe(getViewLifecycleOwner(), new C510450JtI(new ALambdaS933S0100000_49(this, 222)));
    }

    @Override // com.ss.android.ugc.aweme.openplatform.cardmanagement.tab.BaseOpenVideoLoadMoreFragment
    public final void AV() {
        final VideoMixedView videoMixedView = (VideoMixedView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id.slh);
        RecyclerView selectRecyclerView = videoMixedView.getSelectRecyclerView();
        final C0BD5 c0bd5 = new C0BD5(wV());
        c0bd5.b = new C0B5U() { // from class: X.1EJ8
            @Override // X.C0B5U
            public final void LIZ(C0BOG openVideo) {
                Intrinsics.checkNotNullParameter(openVideo, "openVideo");
                this.LIZ.CV(openVideo);
            }
        };
        selectRecyclerView.setAdapter(c0bd5);
        new ItemTouchHelper(new C0BON(c0bd5)).attachToRecyclerView(selectRecyclerView);
        videoMixedView.LIZ(wV().LIZIZ.size(), false);
        videoMixedView.setConfirmListener(new C059S() { // from class: X.0lih
            @Override // X.C059S
            public final void onClick(int i) {
                if (i != 1) {
                    if (i == 3) {
                        PopupToast.LIZJ((PopupToast) this.LIZ.c.getValue(), this.LIZ.xV().l, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, 0, 10);
                    }
                } else {
                    ProductionViewModel productionViewModelXV = this.LIZ.xV();
                    FragmentActivity fragmentActivityRequireActivity = this.LIZ.requireActivity();
                    Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                    productionViewModelXV.fl1(fragmentActivityRequireActivity);
                    this.LIZ.xV().bl1("dysdk_video_manage_click", AFLambdaS387S0000000_29.get$arr$(BalanceExecutionNormalLow.ID));
                }
            }
        });
        xV().f11473m.observe(getViewLifecycleOwner(), new C510450JtI(new ALambdaS521S0200000_49(videoMixedView, this, 38)));
        C290550BKg c290550BKgWV = wV();
        InterfaceC290560BKh interfaceC290560BKh = new InterfaceC290560BKh() { // from class: X.1EJF
            @Override // X.C0BOO
            public final void LIZJ(SelectSource source) {
                Intrinsics.checkNotNullParameter(source, "source");
            }

            @Override // X.C0BOO
            public final void LJ(SelectSource source) {
                Intrinsics.checkNotNullParameter(source, "source");
            }

            @Override // X.InterfaceC290560BKh
            public final void LIZ(C0BOG openVideo, SelectSource source) {
                Intrinsics.checkNotNullParameter(openVideo, "openVideo");
                Intrinsics.checkNotNullParameter(source, "source");
                videoMixedView.LIZ(this.wV().LIZIZ.size(), false);
            }

            @Override // X.InterfaceC290560BKh
            public final void LIZLLL(C0BOG openVideo, SelectSource source) {
                Intrinsics.checkNotNullParameter(openVideo, "openVideo");
                Intrinsics.checkNotNullParameter(source, "source");
                videoMixedView.LIZ(this.wV().LIZIZ.size(), false);
            }

            @Override // X.C0BOO
            public final void LIZIZ(int i, int i2, SelectSource source) {
                Intrinsics.checkNotNullParameter(source, "source");
                c0bd5.notifyItemMoved(i, i2);
            }
        };
        c290550BKgWV.getClass();
        c290550BKgWV.LIZJ.add(interfaceC290560BKh);
    }
}
