package com.ss.android.ugc.aweme.feed.chapter;

import X.C1025120cfr;
import X.C1075280dyl;
import X.C19U2;
import X.C19UD;
import X.C21588019Tv;
import X.C21588119Tw;
import X.C21629519e6;
import X.C410410FwK;
import X.C792950Uws;
import X.C818150VwQ;
import X.InterfaceC1058130dX6;
import X.InterfaceC1058140dX7;
import X.InterfaceC1659530tB6;
import X.InterfaceC2209508eQ;
import Y.ACListenerS18S0200000_4;
import Y.AObserverS249S0100000_19;
import Y.AObserverS382S0200000_1;
import android.app.Activity;
import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.ContentConsumptionViewHolderDelegate;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.settings.GeneralVideoScalingSettings;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.ChapterInfo;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS403S0000000_44;
import kotlin.jvm.internal.ALambdaS256S0300000_33;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.ALambdaS961S0100000_24;
import kotlin.jvm.internal.ALambdaS970S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes40.dex */
public final class FeedChapterDetailPresenter extends C818150VwQ {
    @Override // X.C818150VwQ
    public final void unBindSafe() {
        super.unBindSafe();
        this.videoItemParams.getClass();
        getQuery().gone();
        EventBusWrapper.unregister(this);
    }

    public final void W() {
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null && videoItemParams.getAweme() != null && videoItemParams.getEventType() != null && videoItemParams.LLIIIILZ()) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult();
            } else {
                callScope.getCallResult();
                throw new KotlinNothingValueException();
            }
        }
        getQuery().find(R.id.elj).visible();
    }

    public final void T() {
        String eventType;
        String str;
        String aid;
        C21588019Tv c21588019Tv = C21588019Tv.LIZ;
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
        } else {
            eventType = null;
        }
        Aweme aweme = this.videoItemParams.getAweme();
        c21588019Tv.getClass();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String str2 = "";
        if (eventType == null) {
            eventType = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
        if (aweme != null && (aid = aweme.getAid()) != null) {
            str2 = aid;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str2);
        C19UD.LIZ.getClass();
        boolean zLJI = C19UD.LJI(aweme);
        String str3 = ProfileManager.VERSION;
        if (!zLJI) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_auto_chapter", str);
        if (!C19UD.LJII(aweme)) {
            str3 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_knowledge_point", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("chapter_ai_details_bar_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "mobChapterAiDetailBarShow", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
    }

    public final void V(int i) {
        TextView textView = (TextView) getQuery().find(R.id.eli).viewNullable();
        if (textView != null) {
            textView.setContentDescription(getQContext().context().getString(i));
            textView.setText(i);
        }
        View viewViewNullable = getQuery().viewNullable();
        if (viewViewNullable != null) {
            viewViewNullable.setContentDescription(getQContext().context().getString(i));
        }
    }

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        super.observeVM(fragment);
        QContext qContext = getQContext();
        C1025120cfr feedItemFragment = this.videoItemParams.feedItemFragment;
        Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) qContext.vmOfFragment(FeedItemFragmentVM.class, feedItemFragment);
        QLiveData<Boolean> qLiveData = feedItemFragmentVM.b;
        C1025120cfr feedItemFragment2 = this.videoItemParams.feedItemFragment;
        Intrinsics.checkNotNullExpressionValue(feedItemFragment2, "feedItemFragment");
        C792950Uws.LIZIZ(qLiveData, feedItemFragment2, getComponentContext(), new AObserverS249S0100000_19(this, 16));
        QLiveData<Boolean> qLiveData2 = feedItemFragmentVM.t6;
        C1025120cfr feedItemFragment3 = this.videoItemParams.feedItemFragment;
        Intrinsics.checkNotNullExpressionValue(feedItemFragment3, "feedItemFragment");
        qLiveData2.observe(feedItemFragment3, new AObserverS382S0200000_1(this, feedItemFragmentVM, 2));
    }

    @Subscribe
    public final void onPopChapterDialogEvent(C410410FwK event) {
        FeedItemFragmentVM feedVM;
        QLiveData<Boolean> qLiveData;
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event.LIZ, this.videoItemParams.getAweme().getAid())) {
            Disposable disposable = ChapterUtil.LIZ;
            if (ChapterUtil.LJFF(this.videoItemParams.getAweme())) {
                if (event.LIZIZ) {
                    IFeedViewHolder currentViewHolderP = this.videoItemParams.mFeedContext.getCurrentViewHolderP();
                    if (currentViewHolderP != null && (feedVM = currentViewHolderP.getFeedVM()) != null && (qLiveData = feedVM.t6) != null) {
                        qLiveData.postValue(Boolean.TRUE);
                        return;
                    }
                    return;
                }
                U(this, null, null, 3);
            }
        }
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        Intent intent;
        super.onBindSafe(qModel);
        Activity activityLIZIZ = IMExtensionsKt.LIZIZ(getQContext().context());
        if (activityLIZIZ != null && (intent = activityLIZIZ.getIntent()) != null && intent.getIntExtra("show_chapter_panel_force", 0) == 1) {
            U(this, null, new ALambdaS928S0100000_44(this, 105), 1);
        }
        View viewViewNullable = getQuery().viewNullable();
        if (viewViewNullable != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewViewNullable, new ACListenerS18S0200000_4(viewViewNullable, this, 136));
        }
        Aweme aweme = this.videoItemParams.getAweme();
        if (C21629519e6.LJJLIIJ(aweme)) {
            EventBusWrapper.register(this);
        }
        List<ChapterInfo> moreChapterList = aweme.getMoreChapterList();
        if (moreChapterList != null && !moreChapterList.isEmpty()) {
            getQuery().visible();
        } else {
            getQuery().gone();
        }
        Disposable disposable = ChapterUtil.LIZ;
        if (ChapterUtil.LJII(aweme)) {
            W();
            V(R.string.__res_0x7f1119f2);
        } else {
            W();
            V(R.string.__res_0x7f1119fc);
        }
    }

    public static void U(FeedChapterDetailPresenter feedChapterDetailPresenter, String str, Function1 function1, int i) {
        ContentConsumptionViewHolderDelegate contentConsumptionViewHolderDelegate;
        OnShowHeightChangeListener onShowHeightChangeListener;
        InterfaceC2209508eQ onCommentTransYStartListener;
        InterfaceC1058130dX6 onPanelHeightChangeListener;
        Function2 aLambdaS970S0100000_33;
        IFeedViewHolder currentViewHolderP;
        AFLambdaS403S0000000_44 aFLambdaS403S0000000_44 = function1;
        InterfaceC1058140dX7 onPanelTransYStartListener = null;
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            aFLambdaS403S0000000_44 = AFLambdaS403S0000000_44.get$arr$(132);
        }
        Aweme aweme = feedChapterDetailPresenter.videoItemParams.getAweme();
        VideoItemParams videoItemParams = feedChapterDetailPresenter.videoItemParams;
        String str2 = "";
        ChapterUtil.LIZJ(aweme, "");
        videoItemParams.LJJLIIIJJI(aweme);
        InterfaceC1659530tB6 interfaceC1659530tB6 = feedChapterDetailPresenter.videoItemParams.mFeedContext;
        if (interfaceC1659530tB6 != null && (currentViewHolderP = interfaceC1659530tB6.getCurrentViewHolderP()) != null) {
            contentConsumptionViewHolderDelegate = (ContentConsumptionViewHolderDelegate) currentViewHolderP.getDelegateP(ContentConsumptionViewHolderDelegate.class);
        } else {
            contentConsumptionViewHolderDelegate = null;
        }
        FragmentActivity fragmentActivityActivity = feedChapterDetailPresenter.getQContext().activity();
        C19U2 c19u2 = ChapterListDialogFragment.Companion;
        FragmentManager supportFragmentManager = fragmentActivityActivity.getSupportFragmentManager();
        VideoItemParams videoItemParams2 = feedChapterDetailPresenter.videoItemParams;
        if (contentConsumptionViewHolderDelegate != null) {
            onShowHeightChangeListener = contentConsumptionViewHolderDelegate.getOnShowHeightChangeListener(AFLambdaS403S0000000_44.get$arr$(133));
            onCommentTransYStartListener = contentConsumptionViewHolderDelegate.getOnCommentTransYStartListener(null);
            onPanelHeightChangeListener = contentConsumptionViewHolderDelegate.getOnPanelHeightChangeListener(null);
            onPanelTransYStartListener = contentConsumptionViewHolderDelegate.getOnPanelTransYStartListener(null);
        } else {
            onShowHeightChangeListener = null;
            onCommentTransYStartListener = null;
            onPanelHeightChangeListener = null;
        }
        if (StringExtKt.isNotNullOrEmpty(str)) {
            if (str != null) {
                str2 = str;
            }
        } else if (Intrinsics.areEqual(feedChapterDetailPresenter.videoItemParams.getEventType(), "system_message")) {
            str = "from_schema";
            str2 = str;
        }
        if (GeneralVideoScalingSettings.LIZ()) {
            aLambdaS970S0100000_33 = new ALambdaS961S0100000_24(contentConsumptionViewHolderDelegate, 47);
        } else {
            aLambdaS970S0100000_33 = new ALambdaS970S0100000_33(feedChapterDetailPresenter, 29);
        }
        C21588119Tw c21588119Tw = new C21588119Tw(0, null, aLambdaS970S0100000_33, 0, false, str2, new ALambdaS256S0300000_33(aweme, (Aweme) aFLambdaS403S0000000_44, (Function1<? super C1075280dyl, Unit>) feedChapterDetailPresenter, (FeedChapterDetailPresenter) 8), 111);
        c19u2.getClass();
        C19U2.LIZ(supportFragmentManager, c21588119Tw, videoItemParams2, onShowHeightChangeListener, onCommentTransYStartListener, onPanelHeightChangeListener, onPanelTransYStartListener);
    }
}
