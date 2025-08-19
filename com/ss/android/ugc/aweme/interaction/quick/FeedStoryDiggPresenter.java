package com.ss.android.ugc.aweme.interaction.quick;

import X.C03CV;
import X.C14C3;
import X.C818150VwQ;
import X.InterfaceC1067880dmp;
import Y.AObserverS272S0100000_44;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.component.digg.GlobalDiggStateManager;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.interaction.quick.FeedStoryDiggPresenter;
import com.ss.android.ugc.aweme.interaction.quick.view.FeedStoryMultiDiggView;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.FriendInteractionDiggStruct;
import com.ss.ugc.aweme.FriendInteractionInfoStruct;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS155S0110000_44;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class FeedStoryDiggPresenter extends C818150VwQ {
    public FeedStoryMultiDiggView a;
    public LinearLayout b;

    @Override // X.C818150VwQ
    public final void unBindSafe() {
        super.unBindSafe();
    }

    public final void T() {
        String eventType;
        int diggCount;
        List<FriendInteractionDiggStruct> diggList;
        Aweme aweme;
        AwemeStatistics statistics;
        C03CV c03cv = C03CV.LIZIZ;
        VideoItemParams videoItemParams = this.videoItemParams;
        Aweme aweme2 = null;
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
        } else {
            eventType = null;
        }
        VideoItemParams videoItemParams2 = this.videoItemParams;
        if (videoItemParams2 != null) {
            aweme2 = videoItemParams2.getAweme();
        }
        VideoItemParams videoItemParams3 = this.videoItemParams;
        int size = 1;
        if (videoItemParams3 != null && (aweme = videoItemParams3.getAweme()) != null && (statistics = aweme.getStatistics()) != null) {
            diggCount = (int) statistics.getDiggCount();
        } else {
            diggCount = 1;
        }
        FeedStoryMultiDiggView feedStoryMultiDiggView = this.a;
        if (feedStoryMultiDiggView != null && (diggList = feedStoryMultiDiggView.getDiggList()) != null) {
            size = diggList.size();
        }
        c03cv.LIZ(aweme2, Integer.valueOf(Math.max(diggCount, size)), eventType, "like_list", "show");
    }

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        ((FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment)).z4.observe(fragment, new AObserverS272S0100000_44(this, 32));
        WeakHashMap<InterfaceC1067880dmp, C14C3> weakHashMap = GlobalDiggStateManager.LIZ;
        GlobalDiggStateManager.LIZIZ(new InterfaceC1067880dmp() { // from class: com.ss.android.ugc.aweme.interaction.quick.FeedStoryDiggPresenter.observeVM.2
            @Override // X.InterfaceC1067880dmp
            public final void LIZIZ(Set<String> aids, boolean z) {
                String aid;
                List<FriendInteractionDiggStruct> diggList;
                Intrinsics.checkNotNullParameter(aids, "aids");
                FeedStoryDiggPresenter feedStoryDiggPresenter = FeedStoryDiggPresenter.this;
                for (String str : aids) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onDiggStateUpdate [");
                    sb.append(str);
                    sb.append("], ");
                    Aweme aweme = feedStoryDiggPresenter.videoItemParams.getAweme();
                    String aid2 = null;
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    sb.append(aid);
                    sb.append(", ");
                    sb.append(z);
                    StringBuilderCache.release(sb);
                    Aweme aweme2 = feedStoryDiggPresenter.videoItemParams.getAweme();
                    if (aweme2 != null) {
                        aid2 = aweme2.getAid();
                    }
                    if (Intrinsics.areEqual(str, aid2)) {
                        FeedStoryMultiDiggView feedStoryMultiDiggView = feedStoryDiggPresenter.a;
                        if (feedStoryMultiDiggView != null && (diggList = feedStoryMultiDiggView.getDiggList()) != null) {
                            for (Object obj : diggList) {
                                if (Intrinsics.areEqual(((FriendInteractionDiggStruct) obj).userId, AccountProxyService.userService().getCurUserId())) {
                                    if (obj != null) {
                                        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS155S0110000_44(feedStoryDiggPresenter, z, 1));
                                    } else {
                                        return;
                                    }
                                }
                            }
                            return;
                        }
                        return;
                    }
                }
            }
        }, this.videoItemParams.fragment);
        ((FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment)).s.observe(fragment, new AObserverS272S0100000_44(this, 33));
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        final VideoItemParams videoItemParams;
        List<FriendInteractionDiggStruct> listEmptyList;
        FriendInteractionInfoStruct friendInteractionInfoStruct;
        super.onBindSafe(qModel);
        this.b = (LinearLayout) getQuery().find(R.id.igt).viewNullable();
        if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null) {
            Aweme aweme = videoItemParams.getAweme();
            if (aweme == null || (friendInteractionInfoStruct = aweme.interactiveInfo) == null || (listEmptyList = friendInteractionInfoStruct.diggList) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            FeedStoryMultiDiggView feedStoryMultiDiggView = new FeedStoryMultiDiggView(getQContext().context());
            VideoItemParams videoItemParams2 = this.videoItemParams;
            Intrinsics.checkNotNullExpressionValue(videoItemParams2, "videoItemParams");
            feedStoryMultiDiggView.LIZLLL(videoItemParams2, listEmptyList);
            this.a = feedStoryMultiDiggView;
            TimonTransmit.android_view_View_post(getView(), new Runnable() { // from class: X.19eR
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    FriendInteractionInfoStruct friendInteractionInfoStruct2;
                    Aweme aweme2 = videoItemParams.getAweme();
                    List<FriendInteractionDiggStruct> list = null;
                    if (aweme2 != null && (friendInteractionInfoStruct2 = aweme2.interactiveInfo) != null) {
                        list = friendInteractionInfoStruct2.diggList;
                    }
                    if (C1748690vUu.LIZIZ(list)) {
                        LinearLayout linearLayout = this.b;
                        if ((linearLayout instanceof ViewGroup) && linearLayout != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
                        }
                        FeedStoryDiggPresenter feedStoryDiggPresenter = this;
                        LinearLayout linearLayout2 = feedStoryDiggPresenter.b;
                        if ((linearLayout2 instanceof ViewGroup) && linearLayout2 != null) {
                            linearLayout2.addView(feedStoryDiggPresenter.a);
                            return;
                        }
                        return;
                    }
                    LinearLayout linearLayout3 = this.b;
                    if (!(linearLayout3 instanceof ViewGroup) || linearLayout3 == null) {
                        return;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout3);
                }
            });
        }
    }
}
