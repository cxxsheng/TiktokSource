package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.search.presenter;

import X.C818150VwQ;
import X.ViewOnLayoutChangeListenerC900903Xg;
import Y.AObjectS141S0100000_1;
import android.net.Uri;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeExecutor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModeServiceImpl;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.search.presenter.FeedAISearchEntrancePresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.AiSearchStruct;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes12.dex */
public final class FeedAISearchEntrancePresenter extends C818150VwQ {
    public final View a;
    public View b;
    public View c;
    public View d;
    public Aweme e;
    public final Lazy f;
    public final AObjectS141S0100000_1 g;
    public final AObjectS141S0100000_1 h;
    public final ViewOnLayoutChangeListenerC900903Xg i;

    @Override // X.C818150VwQ
    public final void unBindSafe() {
        Fragment fragment;
        QLiveData<Boolean> qLiveData;
        super.unBindSafe();
        this.a.removeOnLayoutChangeListener(this.i);
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) this.f.getValue();
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b) != null) {
            qLiveData.removeObserver(this.h);
        }
        ICleanModeExecutor iCleanModeExecutorLJJIIJ = CleanModeServiceImpl.LJJIIJ();
        VideoItemParams videoItemParams = this.videoItemParams;
        String eventType = null;
        if (videoItemParams != null) {
            fragment = videoItemParams.fragment;
            eventType = videoItemParams.getEventType();
        } else {
            fragment = null;
        }
        iCleanModeExecutorLJJIIJ.removeHolderCleanObserver(fragment, eventType, this.g);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.03Xg] */
    public FeedAISearchEntrancePresenter(View mLeftAboveContainer) {
        Intrinsics.checkNotNullParameter(mLeftAboveContainer, "mLeftAboveContainer");
        this.a = mLeftAboveContainer;
        this.f = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS832S0100000_1(this, 226));
        this.g = new AObjectS141S0100000_1(this, 33);
        this.h = new AObjectS141S0100000_1(this, 34);
        this.i = new View.OnLayoutChangeListener() { // from class: X.03Xg
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                int height;
                FeedAISearchEntrancePresenter feedAISearchEntrancePresenter = this.a;
                if (feedAISearchEntrancePresenter.e != null) {
                    View view2 = feedAISearchEntrancePresenter.b;
                    int height2 = 0;
                    if (view2 != null) {
                        height = view2.getHeight();
                    } else {
                        height = 0;
                    }
                    View view3 = feedAISearchEntrancePresenter.a;
                    if (view3 != null) {
                        height2 = view3.getHeight();
                    }
                    int iRoundToInt = height - height2;
                    float f = 124;
                    if (iRoundToInt < MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
                        iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    }
                    View view4 = feedAISearchEntrancePresenter.c;
                    if (view4 != null) {
                        ViewGroup.LayoutParams layoutParams = view4.getLayoutParams();
                        if (layoutParams != null) {
                            layoutParams.height = iRoundToInt;
                        } else {
                            layoutParams = null;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, layoutParams);
                    }
                }
            }
        };
    }

    public final void T(String str) {
        String eventType;
        Aweme aweme;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        VideoItemParams videoItemParams = this.videoItemParams;
        String aid = null;
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
        } else {
            eventType = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
        VideoItemParams videoItemParams2 = this.videoItemParams;
        if (videoItemParams2 != null && (aweme = videoItemParams2.getAweme()) != null) {
            aid = aweme.getAid();
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParam("ai_chat_button_position", "ai_publish_view_more");
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.search.presenter.FeedAISearchEntrancePresenter", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.search.presenter.FeedAISearchEntrancePresenter", "mobAIEvent", "(Ljava/lang/String;)V", "0");
    }

    public final void U(String str) {
        String str2;
        String eventType;
        String aid;
        String uid;
        Aweme aweme;
        Aweme aweme2;
        User author;
        Aweme aweme3;
        AiSearchStruct aiSearchStruct;
        Aweme aweme4 = this.e;
        if (aweme4 == null || (aiSearchStruct = aweme4.aiSearchStruct) == null || (str2 = aiSearchStruct.aiSearchShareReplaySchema) == null) {
            str2 = "";
        }
        String queryParameter = Uri.parse(str2).getQueryParameter("search_keyword");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        VideoItemParams videoItemParams = this.videoItemParams;
        Integer numValueOf = null;
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
        } else {
            eventType = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
        eventMapBuilderNewBuilder.appendParam("search_keyword", queryParameter);
        VideoItemParams videoItemParams2 = this.videoItemParams;
        if (videoItemParams2 != null && (aweme3 = videoItemParams2.getAweme()) != null) {
            aid = aweme3.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        VideoItemParams videoItemParams3 = this.videoItemParams;
        if (videoItemParams3 != null && (aweme2 = videoItemParams3.getAweme()) != null && (author = aweme2.getAuthor()) != null) {
            uid = author.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", uid);
        VideoItemParams videoItemParams4 = this.videoItemParams;
        if (videoItemParams4 != null && (aweme = videoItemParams4.getAweme()) != null) {
            numValueOf = Integer.valueOf(aweme.getAwemeType());
        }
        eventMapBuilderNewBuilder.appendParam("aweme_type", numValueOf);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.search.presenter.FeedAISearchEntrancePresenter", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.search.presenter.FeedAISearchEntrancePresenter", "mobEvent", "(Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00b6  */
    @Override // X.C818150VwQ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindSafe(com.ss.android.ugc.aweme.kiwi.model.QModel r5) {
        /*
            r4 = this;
            super.onBindSafe(r5)
            if (r5 != 0) goto L6
            return
        L6:
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r4.videoItemParams
            if (r0 == 0) goto Lae
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto Lae
            r4.e = r0
            com.ss.android.ugc.aweme.awemeservice.api.IAwemeService r1 = com.ss.android.ugc.aweme.awemeservice.AwemeService.LJIJI()
            if (r1 == 0) goto L1d
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.e
            r1.LLIIIZ(r0)
        L1d:
            android.view.View r1 = r4.getView()
            r3 = 0
            if (r1 == 0) goto Lbd
            r0 = 2131363557(0x7f0a06e5, float:1.8346926E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
        L2b:
            r4.b = r0
            android.view.View r1 = r4.getView()
            if (r1 == 0) goto Lba
            r0 = 2131363556(0x7f0a06e4, float:1.8346924E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
        L3a:
            r4.d = r0
            android.view.View r1 = r4.getView()
            if (r1 == 0) goto L52
            r0 = 2131407846(0x7f0ab3e6, float:1.8436755E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            android.widget.TextView r1 = (android.widget.TextView) r1
            if (r1 == 0) goto L52
            java.lang.String r0 = "查看原文"
            r1.setText(r0)
        L52:
            android.view.View r1 = r4.getView()
            if (r1 == 0) goto Lb8
            r0 = 2131363558(0x7f0a06e6, float:1.8346928E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
        L5f:
            r4.c = r0
            android.view.View r2 = r4.d
            if (r2 == 0) goto L6e
            Y.ACListenerS46S0100000_9 r1 = new Y.ACListenerS46S0100000_9
            r0 = 5
            r1.<init>(r4, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
        L6e:
            boolean r0 = com.ss.android.ugc.aweme.experiment.ViewLeakFixV3.LIZ()
            if (r0 == 0) goto Laf
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r4.videoItemParams
            if (r0 == 0) goto Lb6
            X.0cfr r2 = r0.feedItemFragment
        L7a:
            com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeExecutor r1 = com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModeServiceImpl.LJJIIJ()
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r4.videoItemParams
            if (r0 == 0) goto L86
            java.lang.String r3 = r0.getEventType()
        L86:
            Y.AObjectS141S0100000_1 r0 = r4.g
            r1.observeHolderClean(r2, r3, r0)
            android.view.View r1 = r4.a
            X.03Xg r0 = r4.i
            r1.addOnLayoutChangeListener(r0)
            kotlin.Lazy r0 = r4.f
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM r0 = (com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM) r0
            if (r0 == 0) goto Lae
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<java.lang.Boolean> r2 = r0.b
            if (r2 == 0) goto Lae
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r4.videoItemParams
            X.0cfr r1 = r0.feedItemFragment
            java.lang.String r0 = "feedItemFragment"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            Y.AObjectS141S0100000_1 r0 = r4.h
            r2.observe(r1, r0)
        Lae:
            return
        Laf:
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r4.videoItemParams
            if (r0 == 0) goto Lb6
            androidx.fragment.app.Fragment r2 = r0.fragment
            goto L7a
        Lb6:
            r2 = r3
            goto L7a
        Lb8:
            r0 = r3
            goto L5f
        Lba:
            r0 = r3
            goto L3a
        Lbd:
            r0 = r3
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.search.presenter.FeedAISearchEntrancePresenter.onBindSafe(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }
}
