package com.ss.android.ugc.aweme.tools.external.recentdelete.feed;

import X.InterfaceC1659530tB6;
import Y.ACListenerS9S0300000_8;
import Y.AConsumerS96S0100000_8;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.tools.external.recentdelete.network.RecentDeleteActionResponse;
import com.ss.android.ugc.aweme.tools.external.recentdelete.network.RecentDeleteActionType;
import com.ss.android.ugc.aweme.tools.external.recentdelete.network.RecentDeleteAwemeApiRx;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.ALambdaS5S1101100_8;

/* loaded from: classes54.dex */
public final class RecentDeleteDetailFeedBottomPresenter extends QPresenter {
    public final IDetailFeedContext<FeedParam> a;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(345));

    public RecentDeleteDetailFeedBottomPresenter(IDetailFeedContext<FeedParam> iDetailFeedContext) {
        this.a = iDetailFeedContext;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        InterfaceC1659530tB6 feedContextNullable;
        IFeedViewHolder currentViewHolderP;
        Aweme aweme;
        IDetailFeedContext<FeedParam> iDetailFeedContext = this.a;
        if (iDetailFeedContext != null && (feedContextNullable = iDetailFeedContext.getFeedContextNullable()) != null && (currentViewHolderP = feedContextNullable.getCurrentViewHolderP()) != null && (aweme = currentViewHolderP.getAweme()) != null) {
            View viewViewNullable = getQuery().find(R.id.fu8).viewNullable();
            if (viewViewNullable != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewViewNullable, new ACListenerS9S0300000_8(viewViewNullable, this, aweme, 10));
            }
            View viewViewNullable2 = getQuery().find(R.id.vpy).viewNullable();
            if (viewViewNullable2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewViewNullable2, new ACListenerS9S0300000_8(viewViewNullable2, this, aweme, 11));
            }
        }
    }

    public final void T(int i, String str) {
        Aweme aweme;
        Observable<RecentDeleteActionResponse> observableQueryDeleteRecycleAction;
        Observable<RecentDeleteActionResponse> observableSubscribeOn;
        Observable<RecentDeleteActionResponse> observableObserveOn;
        AwemeStatus status;
        FragmentActivity activity;
        Context baseContext;
        FragmentActivity activity2;
        InterfaceC1659530tB6 feedContextNullable;
        IFeedViewHolder currentViewHolderP;
        long jCurrentTimeMillis = System.currentTimeMillis();
        IDetailFeedContext<FeedParam> iDetailFeedContext = this.a;
        String string = null;
        if (iDetailFeedContext != null && (feedContextNullable = iDetailFeedContext.getFeedContextNullable()) != null && (currentViewHolderP = feedContextNullable.getCurrentViewHolderP()) != null) {
            aweme = currentViewHolderP.getAweme();
        } else {
            aweme = null;
        }
        if (aweme != null && (status = aweme.getStatus()) != null && status.getDisableSoftRecovery() == 1 && i == RecentDeleteActionType.RESTORE.getValue()) {
            IDetailFeedContext<FeedParam> iDetailFeedContext2 = this.a;
            if (iDetailFeedContext2 != null && (activity = iDetailFeedContext2.getActivity()) != null && (baseContext = activity.getBaseContext()) != null) {
                IDetailFeedContext<FeedParam> iDetailFeedContext3 = this.a;
                if (iDetailFeedContext3 != null && (activity2 = iDetailFeedContext3.getActivity()) != null) {
                    string = activity2.getString(R.string.__res_0x7f11739d);
                }
                DuxToast.showText(baseContext, string);
                return;
            }
            return;
        }
        RecentDeleteAwemeApiRx recentDeleteAwemeApiRx = (RecentDeleteAwemeApiRx) this.b.getValue();
        if (recentDeleteAwemeApiRx != null && (observableQueryDeleteRecycleAction = recentDeleteAwemeApiRx.queryDeleteRecycleAction(FormatExtensionKtKt.toJSONString(CollectionsKt__CollectionsKt.mutableListOf(str)), i)) != null && (observableSubscribeOn = observableQueryDeleteRecycleAction.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
            observableObserveOn.subscribe(new AConsumerS96S0100000_8(new ALambdaS5S1101100_8(this, str, i, jCurrentTimeMillis, 0), 39), new AConsumerS96S0100000_8(new ALambdaS5S1101100_8(this, jCurrentTimeMillis, str, i, 1), 39));
        }
    }
}
