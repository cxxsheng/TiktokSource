package com.ss.android.ugc.aweme.memories.player.widgets;

import X.C1373670lk2;
import X.C1386710m54;
import X.C1387700m6f;
import X.ViewOnTouchListenerC1302204wT;
import Y.ACListenerS43S0100000_6;
import Y.AObserverS382S0200000_1;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.memories.player.model.MemoriesFeedParams;
import com.ss.android.ugc.aweme.memories.utils.MemoriesPlayerMob;
import com.ss.android.ugc.aweme.memories.utils.MemoriesTimer;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.UIConfig;
import java.util.Arrays;
import java.util.LinkedHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS542S0200000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes24.dex */
public final class MemoriesTopUIPresenter extends DetailFeedQPresenter<MemoriesFeedParams> {
    public Aweme a;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        T(false);
        super.onUnBind();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoriesTopUIPresenter(IDetailFeedContext<MemoriesFeedParams> detailFeedContext) {
        super(detailFeedContext);
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
    }

    public final void T(boolean z) {
        String aid;
        Aweme aweme = this.a;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return;
        }
        String str = String.format("clean_mode_%s", Arrays.copyOf(new Object[]{aid}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        if (z) {
            MemoriesTimer.LIZ(str).LIZJ();
        } else {
            if (!z) {
                C1386710m54 c1386710m54 = (C1386710m54) ((LinkedHashMap) MemoriesTimer.LIZ).get(str);
                if (c1386710m54 == null) {
                    return;
                }
                MemoriesPlayerMob.LJIIIIZZ(c1386710m54.LIZ());
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [T, android.view.View, java.lang.Object] */
    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter
    public final void onFirstBind(QModel qModel) {
        Aweme wrappedOriginalAweme;
        String playerTitle;
        FeedItemFragmentVM feedVM;
        QLiveData<Pair<Integer, Boolean>> qLiveData;
        UIConfig ui;
        super.onFirstBind(qModel);
        C1387700m6f.LIZ("memories MemoriesTopUIPresenter:onFirstBind");
        IFeedViewHolder currentViewHolderP = getDetailFeedContext().getFeedContext().getCurrentViewHolderP();
        if (currentViewHolderP != null) {
            wrappedOriginalAweme = currentViewHolderP.getWrappedOriginalAweme();
        } else {
            wrappedOriginalAweme = null;
        }
        this.a = wrappedOriginalAweme;
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.gl0);
        LaunchConfig launchConfig = getFeedParam().getLaunchConfig();
        if (launchConfig == null || (ui = launchConfig.getUi()) == null || (playerTitle = ui.getPlayerTitle()) == null) {
            playerTitle = "往年今日";
        }
        textView.setText(playerTitle);
        textView.setContentDescription(textView.getText());
        textView.setClickable(true);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.dqe);
        Intrinsics.checkNotNull(Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        objectRef.element = Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setAlpha(0.0f);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.m_2_res_0x7f0a5902);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ViewOnTouchListenerC1302204wT(100L));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS43S0100000_6(this, 523));
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._2oo_res_0x7f0aba5c);
        textView2.setVisibility(8);
        textView2.getPaint().setFakeBoldText(true);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(textView2, new ViewOnTouchListenerC1302204wT(100L));
        Intrinsics.checkNotNull(textView2);
        C1373670lk2.LIZLLL(textView2, new ALambdaS542S0200000_17(textView2, this, 13));
        IFeedViewHolder currentViewHolderP2 = getDetailFeedContext().getFeedContext().getCurrentViewHolderP();
        if (currentViewHolderP2 != null && (feedVM = currentViewHolderP2.getFeedVM()) != null && (qLiveData = feedVM.f6) != null) {
            qLiveData.observe(getDetailFeedContext().getActivity(), new AObserverS382S0200000_1(this, objectRef, 8));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0037  */
    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBind(com.ss.android.ugc.aweme.kiwi.model.QModel r13) {
        /*
            Method dump skipped, instructions count: 344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.player.widgets.MemoriesTopUIPresenter.onBind(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }
}
