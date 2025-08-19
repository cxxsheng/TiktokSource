package com.ss.android.ugc.aweme.school.detail.tabs;

import X.C0XKJ;
import X.C21629419e5;
import X.C2258008mF;
import X.C858810Xfo;
import X.C858820Xfp;
import X.C858850Xfs;
import X.C858860Xft;
import Y.ACListenerS40S0100000_2;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ezlist.EzListConfig;
import com.bytedance.ies.ezlist.adapter.EzListAdapter;
import com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.school.detail.holders.SchoolDetailFlowCommonHolder;
import com.ss.android.ugc.aweme.school.detail.holders.SchoolDetailFlowHolderManager;
import com.ss.android.ugc.aweme.school.detail.holders.SchoolDetailFooterViewHolder;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes14.dex */
public final class SchoolDetailContentFragment extends C858820Xfp {
    public RecyclerView d;
    public C858860Xft e;
    public DmtStatusView f;
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 649));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 650));
    public C858810Xfo j;

    @Override // X.C858820Xfp, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/school/detail/tabs/SchoolDetailContentFragment";
    }

    @Override // X.C858820Xfp, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SchoolDetailContentFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        uV(false);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        uV(true);
    }

    public final C0XKJ wV() {
        return (C0XKJ) this.h.getValue();
    }

    public final void LLILZLL() {
        if (wV().getData().size() > 0) {
            return;
        }
        vV(3);
        C858810Xfo c858810Xfo = this.j;
        if (c858810Xfo != null) {
            EzListAdapter.LLLLLJIL(c858810Xfo);
        }
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        uV(z);
    }

    public final void uV(boolean z) {
        if (z && getUserVisibleHintCompat() && this.d != null) {
            LLILZLL();
            C858860Xft c858860Xft = this.e;
            if (c858860Xft != null) {
                CommentService.LIZ.getClass();
                if (!CommentServiceImpl.LLLL().LLIIIZ(c858860Xft.LIZ.getContext())) {
                    c858860Xft.LIZ();
                    return;
                }
                return;
            }
            return;
        }
        C858860Xft c858860Xft2 = this.e;
        if (c858860Xft2 == null) {
            return;
        }
        c858860Xft2.LIZJ();
        c858860Xft2.LIZJ = false;
    }

    public final void vV(int i) {
        DmtStatusView dmtStatusView;
        DmtStatusView dmtStatusView2 = this.f;
        if (dmtStatusView2 != null) {
            dmtStatusView2.reset();
        }
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    if (i == 4 && (dmtStatusView = this.f) != null) {
                        dmtStatusView.reset();
                        return;
                    }
                    return;
                }
                DmtStatusView dmtStatusView3 = this.f;
                if (dmtStatusView3 == null) {
                    return;
                }
                dmtStatusView3.showLoading();
                return;
            }
            DmtStatusView dmtStatusView4 = this.f;
            if (dmtStatusView4 == null) {
                return;
            }
            dmtStatusView4.showEmpty();
            return;
        }
        DmtStatusView dmtStatusView5 = this.f;
        if (dmtStatusView5 == null) {
            return;
        }
        dmtStatusView5.showError();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void moveToIndex(C21629419e5 event) {
        Aweme aweme;
        String aid;
        String aid2;
        Intrinsics.checkNotNullParameter(event, "event");
        if (getUserVisibleHintCompat() && event.LIZ == 21) {
            Object obj = event.LIZIZ;
            if (obj instanceof Aweme) {
                aweme = (Aweme) obj;
            } else {
                aweme = null;
            }
            Iterator<C858850Xfs> it = wV().getData().getData().iterator();
            int i = 0;
            while (true) {
                if (it.hasNext()) {
                    Aweme aweme2 = it.next().LIZ;
                    if (aweme2 != null) {
                        aid = aweme2.getAid();
                    } else {
                        aid = null;
                    }
                    if (aweme != null) {
                        aid2 = aweme.getAid();
                    } else {
                        aid2 = null;
                    }
                    if (Intrinsics.areEqual(aid, aid2)) {
                        break;
                    } else {
                        i++;
                    }
                } else {
                    i = -1;
                    break;
                }
            }
            Integer numValueOf = Integer.valueOf(i);
            if (numValueOf.intValue() >= 0) {
                int iIntValue = numValueOf.intValue();
                RecyclerView recyclerView = this.d;
                if (recyclerView != null) {
                    recyclerView.scrollToPosition(iIntValue);
                }
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onInternalEvent(C21629419e5 c21629419e5) {
        Integer numValueOf;
        String aid;
        if (c21629419e5 != null && (numValueOf = Integer.valueOf(c21629419e5.LIZ)) != null && numValueOf.intValue() == 2) {
            Object obj = c21629419e5.LIZIZ;
            if ((obj instanceof String) && obj != null) {
                for (Object obj2 : wV().getPaging().LIZJ().LIZIZ) {
                    Aweme aweme = ((C858850Xfs) obj2).LIZ;
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    if (Intrinsics.areEqual(aid, obj)) {
                        if (obj2 != null) {
                            wV().getPaging().LIZJ().remove(obj2);
                            return;
                        }
                        return;
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0Xfo, androidx.recyclerview.widget.RecyclerView$Adapter] */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        EventBusWrapper.register(this);
        this.d = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zcm);
        this.f = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ww8);
        RecyclerView recyclerView = this.d;
        if (recyclerView != null) {
            this.e = new C858860Xft(this, recyclerView);
            final C0XKJ c0xkjWV = wV();
            final C858860Xft c858860Xft = this.e;
            ?? r3 = new EzListAdapter<Long, C858850Xfs>(c0xkjWV, c858860Xft, this) { // from class: X.0Xfo

                /* renamed from: m, reason: collision with root package name */
                public final C858860Xft f2444m;

                @Override // com.bytedance.ies.ezlist.adapter.multi.EzMultiTypeAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
                public final /* bridge */ /* synthetic */ void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
                    onViewAttachedToWindow((EzViewHolder<Object>) viewHolder);
                }

                @Override // com.bytedance.ies.ezlist.adapter.multi.EzMultiTypeAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
                public final /* bridge */ /* synthetic */ void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
                    onViewDetachedFromWindow((EzViewHolder<Object>) viewHolder);
                }

                @Override // com.bytedance.ies.ezlist.adapter.multi.EzMultiTypeAdapter
                public final void onViewAttachedToWindow(EzViewHolder<Object> holder) {
                    C858860Xft c858860Xft2;
                    AbstractC858890Xfw abstractC858890XfwK2;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    super.onViewAttachedToWindow(holder);
                    if ((holder instanceof SchoolDetailFlowCommonHolder) && (c858860Xft2 = this.f2444m) != null && (abstractC858890XfwK2 = ((SchoolDetailFlowCommonHolder) holder).k2()) != null) {
                        abstractC858890XfwK2.LIZ = 0;
                        c858860Xft2.LIZLLL.add(abstractC858890XfwK2);
                    }
                }

                @Override // com.bytedance.ies.ezlist.adapter.multi.EzMultiTypeAdapter
                public final void onViewDetachedFromWindow(EzViewHolder<Object> holder) {
                    C858860Xft c858860Xft2;
                    AbstractC858890Xfw abstractC858890XfwK2;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    super.onViewDetachedFromWindow(holder);
                    if ((holder instanceof SchoolDetailFlowCommonHolder) && (c858860Xft2 = this.f2444m) != null && (abstractC858890XfwK2 = ((SchoolDetailFlowCommonHolder) holder).k2()) != null) {
                        c858860Xft2.LIZLLL.remove(abstractC858890XfwK2);
                        C858860Xft.LIZLLL(abstractC858890XfwK2);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(new EzListConfig(new C847730X7g(3), null, SchoolDetailFooterViewHolder.class, null, null, null, null, 122), this);
                    Intrinsics.checkNotNullParameter(c0xkjWV, "vm");
                    Intrinsics.checkNotNullParameter(this, "fragment");
                    this.f2444m = c858860Xft;
                }
            };
            new SchoolDetailFlowHolderManager(r3).LIZ();
            this.j = r3;
            RecyclerView recyclerView2 = this.d;
            if (recyclerView2 != 0) {
                recyclerView2.setAdapter(r3);
                recyclerView2.setLayoutManager(new LinearLayoutManager(recyclerView2.getContext()));
            }
            DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = (DoubleBallSwipeRefreshLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s73);
            if (doubleBallSwipeRefreshLayout != null) {
                doubleBallSwipeRefreshLayout.setEnabled(false);
            }
            DmtDefaultStatus dmtDefaultStatusLIZIZ = C2258008mF.LIZIZ(getActivity(), new ACListenerS40S0100000_2(this, 3654));
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getContext());
            builder.LIZLLL(R.drawable.__res_0x7f0840be);
            builder.LJFF("暂无内容");
            builder.LIZJ(" ");
            DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
            builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusLIZIZ);
            builderCreateDefaultBuilder.setEmptyViewStatus(dmtDefaultStatusBuild);
            builderCreateDefaultBuilder.useDefaultLoadingView();
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            layoutParams.gravity = 17;
            builderCreateDefaultBuilder.LJIIJ(layoutParams);
            DmtStatusView dmtStatusView = this.f;
            if (dmtStatusView != null) {
                dmtStatusView.setBuilder(builderCreateDefaultBuilder);
            }
        }
        C858810Xfo c858810Xfo = this.j;
        if (c858810Xfo != null) {
            c858810Xfo.observeViewModel(wV());
        }
        wV().observeLoadSuccess(new SchoolDetailContentFragment$initViewModel$1(this, null));
        wV().observeLoadError(new SchoolDetailContentFragment$initViewModel$2(this, null));
        uV(true);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d4598, viewGroup, false);
    }
}
