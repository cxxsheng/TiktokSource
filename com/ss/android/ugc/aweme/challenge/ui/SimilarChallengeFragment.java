package com.ss.android.ugc.aweme.challenge.ui;

import X.C1IUN;
import X.C2248108ke;
import X.InterfaceC1330760kcp;
import X.InterfaceC1331000kdD;
import X.InterfaceC1331770keS;
import X.InterfaceC1512505pI;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS165S0100000_28;
import android.content.Context;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.challenge.model.SearchChallenge;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class SimilarChallengeFragment extends AmeBaseFragment implements InterfaceC1330760kcp, InterfaceC1331000kdD, InterfaceC1512505pI {
    public Challenge c;
    public RecyclerView e;
    public DmtStatusView f;
    public InterfaceC1331770keS j;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 51));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(201));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 50));
    public boolean k = true;
    public final String l = "相似话题";

    @Override // X.InterfaceC1330760kcp
    public final void LLLLZLL() {
    }

    @Override // X.InterfaceC1330760kcp
    public final boolean Ul() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/challenge/ui/SimilarChallengeFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SimilarChallengeFragment";
    }

    @Override // X.InterfaceC1330760kcp
    public final void r6(String str) {
    }

    @Override // X.InterfaceC1330760kcp, X.InterfaceC1324000kRv
    public final View LJJI() {
        return this.e;
    }

    @Override // X.InterfaceC1330760kcp
    public final boolean T1() {
        return this.k;
    }

    @Override // X.InterfaceC1331000kdD
    public final String getTitle() {
        return this.l;
    }

    @Override // X.InterfaceC1330760kcp
    public final void K8() {
        ((RecyclerView.LayoutManager) this.h.getValue()).scrollToPosition(0);
    }

    public final C2248108ke wV() {
        return (C2248108ke) this.g.getValue();
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        String challengeName;
        SimilarChallengeViewModel similarChallengeViewModel = (SimilarChallengeViewModel) this.d.getValue();
        Challenge challenge = this.c;
        if (challenge != null) {
            challengeName = challenge.getChallengeName();
        } else {
            challengeName = null;
        }
        similarChallengeViewModel.b.setValue(4);
        if (challengeName != null && challengeName.length() != 0) {
            similarChallengeViewModel.loadData(challengeName);
        } else {
            similarChallengeViewModel.b.setValue(7);
        }
    }

    @Override // X.InterfaceC1330760kcp
    public final void refresh() {
        String challengeName;
        SimilarChallengeViewModel similarChallengeViewModel = (SimilarChallengeViewModel) this.d.getValue();
        Challenge challenge = this.c;
        if (challenge != null) {
            challengeName = challenge.getChallengeName();
        } else {
            challengeName = null;
        }
        similarChallengeViewModel.b.setValue(0);
        if (challengeName != null && challengeName.length() != 0) {
            similarChallengeViewModel.loadData(challengeName);
        } else {
            similarChallengeViewModel.b.setValue(3);
        }
    }

    public final DmtTextView uV(int i) {
        Context context = getContext();
        if (context == null) {
            return null;
        }
        DmtTextView dmtTextView = new DmtTextView(new ContextThemeWrapper(context, R.style.__res_0x7f120720));
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0616f0));
        dmtTextView.setText(i);
        return dmtTextView;
    }

    public final void xV(int i) {
        ViewGroup.LayoutParams layoutParams;
        DmtStatusView dmtStatusView = this.f;
        ViewGroup.MarginLayoutParams marginLayoutParams = null;
        if (dmtStatusView != null) {
            layoutParams = dmtStatusView.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.topMargin = (i / 2) - ((int) UIUtils.dip2Px(getContext(), 72.0f));
        }
        DmtStatusView dmtStatusView2 = this.f;
        if (dmtStatusView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtStatusView2, marginLayoutParams);
        }
    }

    public final List<SearchChallenge> vV(List<SearchChallenge> list) {
        String cid;
        ArrayList arrayList = new ArrayList();
        for (SearchChallenge searchChallenge : list) {
            SearchChallenge searchChallenge2 = searchChallenge;
            Challenge challengeLIZ = searchChallenge2.LIZ();
            if (challengeLIZ == null || challengeLIZ.getUserCount() != 0) {
                Challenge challengeLIZ2 = searchChallenge2.LIZ();
                if (challengeLIZ2 == null || challengeLIZ2.getViewCount() != 0) {
                    Challenge challengeLIZ3 = searchChallenge2.LIZ();
                    String cid2 = null;
                    if (challengeLIZ3 != null) {
                        cid = challengeLIZ3.getCid();
                    } else {
                        cid = null;
                    }
                    Challenge challenge = this.c;
                    if (challenge != null) {
                        cid2 = challenge.getCid();
                    }
                    if (!Intrinsics.areEqual(cid, cid2)) {
                        arrayList.add(searchChallenge);
                    }
                }
            }
        }
        if (!arrayList.isEmpty()) {
            return arrayList;
        }
        return list;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Serializable serializable;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        Challenge challenge = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("challenge");
        } else {
            serializable = null;
        }
        if (serializable instanceof Challenge) {
            challenge = (Challenge) serializable;
        }
        this.c = challenge;
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wp_);
        this.e = recyclerView;
        if (recyclerView != null) {
            recyclerView.setAdapter(wV());
        }
        RecyclerView recyclerView2 = this.e;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager((RecyclerView.LayoutManager) this.h.getValue());
        }
        wV().o = this;
        this.f = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zk__res_0x7f0aa6dc);
        DmtTextView dmtTextViewUV = uV(R.string.__res_0x7f115413);
        if (dmtTextViewUV != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextViewUV, new ACListenerS40S0100000_2(this, 1530));
        }
        DmtStatusView dmtStatusView = this.f;
        if (dmtStatusView != null) {
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
            builderCreateDefaultBuilder.setEmptyView(uV(R.string.__res_0x7f1110c6));
            builderCreateDefaultBuilder.setErrorView(dmtTextViewUV);
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        }
        ((SimilarChallengeViewModel) this.d.getValue()).c.observe(this, new AObjectS165S0100000_28(this, 11));
        if (C1IUN.LIZJ.LJLLILLLL()) {
            refresh();
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0658, viewGroup, false);
    }
}
