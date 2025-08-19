package com.ss.android.ugc.aweme.teen.profile.awemelist.favorite;

import X.AbstractC1304410jwK;
import X.C1305040jxL;
import X.C1305070jxO;
import X.C1305130jxU;
import X.InterfaceC1305120jxT;
import Y.AObjectS165S0100000_28;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.MtEmptyView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.DiggChangeEvent;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.SubscribeAndBlockEvent;
import com.ss.android.ugc.aweme.teen.profile.awemelist.TeenAwemeListFragment;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes22.dex */
public final class TeenLikeAwemeListFragment extends TeenAwemeListFragment {
    public final int v;
    public final AObjectS165S0100000_28 w;

    @Override // com.ss.android.ugc.aweme.teen.profile.awemelist.TeenAwemeListFragment, com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/teen/profile/awemelist/favorite/TeenLikeAwemeListFragment";
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.awemelist.TeenAwemeListFragment, com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TeenLikeAwemeListFragment";
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.awemelist.TeenAwemeListFragment
    public final int AV() {
        return this.v;
    }

    public final C1305040jxL NV() {
        AbstractC1304410jwK abstractC1304410jwK = this.o;
        if (abstractC1304410jwK instanceof C1305040jxL) {
            return (C1305040jxL) abstractC1304410jwK;
        }
        return null;
    }

    public TeenLikeAwemeListFragment() {
        super(2);
        this.v = 10;
        this.w = new AObjectS165S0100000_28(this, 204);
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.awemelist.TeenAwemeListFragment
    public final void FV() {
        super.FV();
        DmtStatusView statusView = getStatusView();
        if (statusView != null) {
            UiExtKt.LIZLLL(statusView, AFLambdaS386S0000000_28.get$arr$(186));
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.awemelist.TeenAwemeListFragment, com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        MutableLiveData<C1305130jxU<Aweme>> mutableLiveData;
        super.onDestroyView();
        AbstractC1304410jwK abstractC1304410jwK = this.o;
        if (abstractC1304410jwK != null && (mutableLiveData = abstractC1304410jwK.w) != null) {
            mutableLiveData.removeObserver(this.w);
        }
    }

    public final void PV() {
        Integer value;
        MutableLiveData<String> mutableLiveData;
        String value2;
        AbstractC1304410jwK abstractC1304410jwK = this.o;
        if (abstractC1304410jwK != null && (value = abstractC1304410jwK.d.getValue()) != null) {
            int i = -2;
            if (value.intValue() != -2) {
                i = 0;
                if (abstractC1304410jwK.Yk1().isEmpty()) {
                    C1305040jxL c1305040jxLNV = NV();
                    if (c1305040jxLNV != null && (mutableLiveData = c1305040jxLNV.z) != null && (value2 = mutableLiveData.getValue()) != null) {
                        if (value2.length() > 0) {
                            i = -3;
                        } else {
                            i = -1;
                        }
                    } else {
                        return;
                    }
                }
            }
            IV(Integer.valueOf(i));
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onChangeCollectEvent(C1305070jxO event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C1305040jxL c1305040jxLNV = NV();
        if (c1305040jxLNV != null) {
            c1305040jxLNV.onChangeCollectEvent(event);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSubscribeAndBlockEvent(SubscribeAndBlockEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C1305040jxL c1305040jxLNV = NV();
        if (c1305040jxLNV != null) {
            c1305040jxLNV.onSubscribeAndBlockEvent(event);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onVideoDiggEvent(DiggChangeEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C1305040jxL c1305040jxLNV = NV();
        if (c1305040jxLNV != null) {
            c1305040jxLNV.onVideoDiggEvent(event);
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.awemelist.TeenAwemeListFragment
    public final void HV(Bundle bundle) {
        MutableLiveData<String> mutableLiveData;
        MutableLiveData<C1305130jxU<Aweme>> mutableLiveData2;
        this.o = (AbstractC1304410jwK) ViewModelProviders.of(this).get(C1305040jxL.class);
        super.HV(bundle);
        AbstractC1304410jwK abstractC1304410jwK = this.o;
        if (abstractC1304410jwK != null && (mutableLiveData2 = abstractC1304410jwK.w) != null) {
            mutableLiveData2.observeForever(this.w);
        }
        C1305040jxL c1305040jxLNV = NV();
        if (c1305040jxLNV != null && (mutableLiveData = c1305040jxLNV.z) != null) {
            mutableLiveData.observe(this, new AObjectS165S0100000_28(this, 205));
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.awemelist.TeenAwemeListFragment
    /* renamed from: OV, reason: merged with bridge method [inline-methods] */
    public final void IV(Integer num) {
        C1305040jxL c1305040jxLNV;
        MutableLiveData<String> mutableLiveData;
        String value;
        if (num != null) {
            if (num.intValue() == 0) {
                DmtStatusView statusView = getStatusView();
                if (statusView != null) {
                    statusView.reset(true);
                    return;
                }
                return;
            }
            if (num.intValue() == -2) {
                DmtStatusView statusView2 = getStatusView();
                if (statusView2 == null) {
                    return;
                }
                statusView2.showError();
                return;
            }
            if (num.intValue() == -1) {
                DmtStatusView statusView3 = getStatusView();
                if (statusView3 == null) {
                    return;
                }
                statusView3.showEmpty();
                return;
            }
            if (num.intValue() != -3 || (c1305040jxLNV = NV()) == null || (mutableLiveData = c1305040jxLNV.z) == null || (value = mutableLiveData.getValue()) == null) {
                return;
            }
            MtEmptyView mtEmptyViewLIZ = MtEmptyView.LIZ(getActivity());
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getContext());
            CharSequence text = zV(R.string.__res_0x7f11896c).getText();
            DmtDefaultStatus dmtDefaultStatus = builder.LIZ;
            dmtDefaultStatus.LJ = text;
            dmtDefaultStatus.LJIILJJIL = true;
            builder.LIZJ(value);
            mtEmptyViewLIZ.setStatus(builder.build());
            DmtStatusView.Builder builder2 = this.n;
            if (builder2 != null) {
                builder2.LJFF(mtEmptyViewLIZ);
            }
            DmtStatusView statusView4 = getStatusView();
            if (statusView4 != null) {
                DmtStatusView.Builder builder3 = this.n;
                if (builder3 != null) {
                    builder3.useDefaultLoadingView();
                } else {
                    builder3 = null;
                }
                statusView4.setBuilder(builder3);
            }
            DmtStatusView statusView5 = getStatusView();
            if (statusView5 != null) {
                statusView5.setUseScreenHeight(UiExtKt.LJIIIIZZ(R.dimen.__res_0x7f070aa1));
            }
            DmtStatusView statusView6 = getStatusView();
            if (statusView6 == null) {
                return;
            }
            statusView6.showError2();
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.awemelist.TeenAwemeListFragment, com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        uV(new InterfaceC1305120jxT() { // from class: X.0jxE
            @Override // X.InterfaceC1305120jxT
            public final void S2(boolean z) {
                C1305040jxL c1305040jxLNV;
                if (z && (c1305040jxLNV = this.a.NV()) != null) {
                    if (c1305040jxLNV.C) {
                        c1305040jxLNV.al1();
                    }
                    c1305040jxLNV.C = false;
                }
            }
        });
    }
}
