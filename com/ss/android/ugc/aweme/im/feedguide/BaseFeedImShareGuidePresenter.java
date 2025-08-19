package com.ss.android.ugc.aweme.im.feedguide;

import X.AbstractC1079860e69;
import X.C03CW;
import X.C08WR;
import X.C08XK;
import X.C098S;
import X.C0FEA;
import X.C0FF8;
import X.C1025120cfr;
import X.C1082790eAs;
import X.C1082860eAz;
import X.C1105000ekh;
import X.C1118880f75;
import X.C1653150t0o;
import X.C1653160t0p;
import X.C1723450uqC;
import X.C1729700v0H;
import X.C1744080vNT;
import X.C1748520vUd;
import X.C1750190vXK;
import X.C1754050vdY;
import X.C1838770xqC;
import X.C1838840xqJ;
import X.C1845760y1T;
import X.C1845850y1c;
import X.C1846160y27;
import X.C1855070yGU;
import X.C1856410yIe;
import X.C1865690yXc;
import X.C1D94;
import X.C1D9J;
import X.C21594819Wl;
import X.C21620319cc;
import X.C21621719cq;
import X.C21643019gH;
import X.C2248961CtX;
import X.C2253641D2p;
import X.C396430FZm;
import X.C559630LqQ;
import X.C568800MCl;
import X.C580120MiN;
import X.C784110Uic;
import X.C788740Uq5;
import X.C840820Wrt;
import X.C968710bCs;
import X.InterfaceC1082820eAv;
import X.InterfaceC1659530tB6;
import X.InterfaceC781030Ude;
import X.InterfaceC788720Uq3;
import X.InterfaceC788750Uq6;
import X.InterpolatorC827910WTa;
import Y.ACListenerS18S0200000_4;
import Y.ACListenerS6S0300000_4;
import Y.AConsumerS128S0100000_41;
import Y.AContinuationS692S0100000_48;
import Y.AObserverS274S0100000_48;
import Y.AUListenerS162S0300000_4;
import Y.AUListenerS192S0100000_4;
import Y.AUListenerS20S0101000_1;
import Y.AUListenerS211S0200000_4;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import bolts.Task;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.live.core.view.MaxWidthLinearLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.api.exp.ImFastShareClickToSharePanel;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.IPitayaCore;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.bean.PTYTaskConfig;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.bytedance.pitaya.api.mutilinstance.HostSetupWatcher;
import com.bytedance.pitaya.api.mutilinstance.LiteHostSetupWatcher;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.common.utils.UExKt;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.im.infra.utils.IMExtKt;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.abtest.MusicABTest;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.bottomaction.BottomActionTracker;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.bottomaction.ab.BottomActionReverseConfig;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.utils.MusicCardExtKt;
import com.ss.android.ugc.aweme.im.abtest.IMFeedGuideBigFontV2Exp;
import com.ss.android.ugc.aweme.im.compatible.LegacyLoggerKt;
import com.ss.android.ugc.aweme.im.extension.UnitExtensionKt;
import com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter;
import com.ss.android.ugc.aweme.im.feedguide.FeedImShareGuidePriority;
import com.ss.android.ugc.aweme.im.feedguide.mob.FeedImShareGuideStatistics;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.IncentiveChatEntranceSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMFeedShareGuideBarExperiment;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.ImUserActiveServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.view.ActiveStatusViewHolderHolder;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.sdk.utils.TimeUtils;
import com.ss.android.ugc.aweme.im.service.model.ChooseMode;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.ChatRelation;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.share.ShareServiceImpl;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.task.core.impl.TaskServiceImpl;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.effectmanager.common.ConcurrentHashSet;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS125S0201000_36;
import kotlin.jvm.internal.ALambdaS259S0300000_36;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public abstract class BaseFeedImShareGuidePresenter extends AbstractC1079860e69 {
    public static volatile boolean isQuerySharePanelTopKGroupSuccess;
    public String conversationId;
    public String currentAid;
    public C1856410yIe feedImShareGuideNewMobData;
    public boolean hasValidShareSuccess;
    public boolean incentiveShareLargeAdapted;
    public Boolean isImContactActive;
    public boolean isIncentiveBtnShowing;
    public boolean isPitayaPullForce;
    public InterfaceC1082820eAv mActiveStatusViewHolder;
    public FeedItemFragmentVM mFeedItemViewModel;
    public boolean mHasInitView;
    public View mIncentiveShareLayout;
    public View mLayout;
    public View mShareMultiLayout;
    public View mShareSingleLayout;
    public final String mobBtnName;
    public boolean multiShareLargeAdapted;
    public int multiShareViewHeightPx;
    public boolean needShowDyliteSocialCoin;
    public InterfaceC788720Uq3 priorityInterceptor;
    public C1105000ekh shareVideoInfo;
    public boolean singleShareLargeAdapted;
    public int singleShareViewHeightPx;
    public int uiState;
    public static final C1D9J Companion = new Object() { // from class: X.1D9J
    };
    public static String lastShowAid = "";
    public static String lastPiyataAid = "";
    public static final InterfaceC788750Uq6 feedImShareGuidePriorityManager = new InterfaceC788750Uq6() { // from class: X.0Uq2
        public final Map<String, Map<FeedImShareGuidePriority, Set<InterfaceC788720Uq3>>> LIZ = new ConcurrentHashMap();

        @Override // X.InterfaceC788750Uq6
        public final void LIZIZ(InterfaceC788720Uq3 interceptor) {
            Intrinsics.checkNotNullParameter(interceptor, "interceptor");
            interceptor.reset();
            String strType = interceptor.type();
            if (strType == null) {
                return;
            }
            Map concurrentHashMap = (Map) ((ConcurrentHashMap) this.LIZ).get(strType);
            if (concurrentHashMap == null) {
                concurrentHashMap = new ConcurrentHashMap();
            }
            ((ConcurrentHashMap) this.LIZ).put(strType, concurrentHashMap);
            FeedImShareGuidePriority feedImShareGuidePriorityPriority = interceptor.priority();
            Object concurrentHashSet = concurrentHashMap.get(feedImShareGuidePriorityPriority);
            if (concurrentHashSet == null) {
                concurrentHashSet = new ConcurrentHashSet();
            }
            concurrentHashMap.put(feedImShareGuidePriorityPriority, concurrentHashSet);
            Set set = (Set) concurrentHashMap.get(feedImShareGuidePriorityPriority);
            if (set != null) {
                set.add(interceptor);
            }
        }

        @Override // X.InterfaceC788750Uq6
        public final void LIZJ(InterfaceC788720Uq3 interceptor) {
            Intrinsics.checkNotNullParameter(interceptor, "interceptor");
            if (interceptor.type() == null) {
                return;
            }
            Map map = (Map) ((ConcurrentHashMap) this.LIZ).get(interceptor.type());
            if (map == null) {
                return;
            }
            FeedImShareGuidePriority feedImShareGuidePriorityPriority = interceptor.priority();
            Set set = (Set) map.get(feedImShareGuidePriorityPriority);
            if (set == null) {
                return;
            }
            set.remove(interceptor);
            if (set.isEmpty()) {
                map.remove(feedImShareGuidePriorityPriority);
            }
            if (map.isEmpty()) {
                Map<String, Map<FeedImShareGuidePriority, Set<InterfaceC788720Uq3>>> map2 = this.LIZ;
                TypeIntrinsics.asMutableMap(map2).remove(interceptor.type());
            }
        }

        @Override // X.InterfaceC788750Uq6
        public final boolean LIZ(VideoItemParams videoItemParams, InterfaceC788720Uq3 interceptor) {
            Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
            Intrinsics.checkNotNullParameter(interceptor, "interceptor");
            if (videoItemParams.getAweme() == null) {
                return false;
            }
            Map map = (Map) ((ConcurrentHashMap) this.LIZ).get(interceptor.type());
            if (map == null) {
                return false;
            }
            FeedImShareGuidePriority feedImShareGuidePriorityPriority = interceptor.priority();
            for (Map.Entry entry : map.entrySet()) {
                FeedImShareGuidePriority feedImShareGuidePriority = (FeedImShareGuidePriority) entry.getKey();
                Set set = (Set) entry.getValue();
                if (feedImShareGuidePriority.greaterThan(feedImShareGuidePriorityPriority)) {
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC788720Uq3) it.next()).LIZ(videoItemParams);
                    }
                }
            }
            return false;
        }
    };
    public String lastPiyataAid$1 = "";
    public String currentAwemeId = "";
    public String pitayaTraceId = "";
    public final String selfUid = String.valueOf(C568800MCl.LIZLLL());
    public final Runnable changeColorRunnable = new Runnable() { // from class: X.08fU
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            View view;
            if (this.a.getUiState() == 2 && IMFeedShareGuideBarExperiment.LIZJ() && (view = this.a.mShareSingleLayout) != null) {
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setCornerRadius(FunctoolsKt.LIZJ(8));
                view.setBackground(gradientDrawable);
                ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(C579310Mh4.LIZIZ(R.color.__res_0x7f060078)), Integer.valueOf(C579310Mh4.LIZIZ(R.color.__res_0x7f060156)));
                valueAnimatorOfObject.setDuration(300L);
                valueAnimatorOfObject.addUpdateListener(new AUListenerS192S0100000_4(gradientDrawable, 106));
                valueAnimatorOfObject.start();
            }
        }
    };
    public final Runnable autoHideRunnable = new Runnable() { // from class: X.0yJi
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            if (this.a.getUiState() == 2) {
                this.a.hideWithAnimation(false);
            }
        }
    };
    public final String btnName = "friend_fast_share";

    public void doSpecialTaskAfterShareComplete() {
    }

    public abstract boolean enableRunTask();

    public abstract PTYTaskData getPTYTaskData();

    public abstract boolean meetPitayaGuideBtnType();

    public boolean needObserveToPrepareShow() {
        return true;
    }

    public void onShowed() {
    }

    public boolean shouldShowAfterPriority(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return false;
    }

    private final void addTestView() {
    }

    public final String getBtnName() {
        return this.btnName;
    }

    public final int getMultiShareViewHeightPx() {
        return this.multiShareViewHeightPx;
    }

    public InterfaceC788720Uq3 getPriorityInterceptor() {
        return this.priorityInterceptor;
    }

    public final int getSingleShareViewHeightPx() {
        return this.singleShareViewHeightPx;
    }

    public final int getUiState() {
        return this.uiState;
    }

    public final boolean isIncentiveBtnShowing() {
        return this.isIncentiveBtnShowing;
    }

    private final void checkRealShow() {
        View view = this.mLayout;
        if (view != null) {
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.08FT
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View view2;
                    View view3 = this.a.mLayout;
                    if (view3 != null && view3.getVisibility() == 0) {
                        View view4 = this.a.mLayout;
                        Object parent = null;
                        if (view4 != null) {
                            parent = view4.getParent();
                        }
                        if ((parent instanceof ViewGroup) && (view2 = (View) parent) != null && view2.getVisibility() == 0) {
                            this.a.doRealShow();
                        }
                    }
                }
            }, 500L);
        }
    }

    private final boolean shouldRunPitaya() {
        if (!C968710bCs.LIZIZ()) {
            return true;
        }
        return meetPitayaGuideBtnType();
    }

    public final Aweme getCurrentAweme() {
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null) {
            return videoItemParams.getAweme();
        }
        return null;
    }

    @Override // X.AbstractC1079860e69, X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public void mustUnbind() {
        super.mustUnbind();
        InterfaceC788720Uq3 priorityInterceptor = getPriorityInterceptor();
        if (priorityInterceptor != null) {
            feedImShareGuidePriorityManager.LIZJ(priorityInterceptor);
        }
    }

    private final void checkRealGoldShow() {
        if (this.needShowDyliteSocialCoin) {
            tryShowSocialGoldCoin();
        }
        Task.delay(200L).continueWith(new AContinuationS692S0100000_48(this, 4), Task.UI_THREAD_EXECUTOR);
    }

    private final int getCurPosition() {
        InterfaceC1659530tB6 interfaceC1659530tB6;
        IFeedDataContext iFeedDataContextFeedDataContext;
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (iFeedDataContextFeedDataContext = interfaceC1659530tB6.feedDataContext()) != null) {
            return iFeedDataContextFeedDataContext.getCurrentPosition();
        }
        return -1;
    }

    private final boolean isPitayaReady() {
        if (!LiteHostSetupWatcher.INSTANCE.isLiteHostSetup() && !HostSetupWatcher.INSTANCE.isHostSetup()) {
            return false;
        }
        return true;
    }

    private final void setTvPrefix() {
        TextView textView;
        if (IMFeedGuideBigFontV2Exp.LIZ() && (textView = (TextView) getQuery().find(R.id._2zm_res_0x7f0abc15).viewNullable()) != null) {
            C21643019gH.LIZLLL(textView);
        }
    }

    public int animationHeight() {
        String strLIZ;
        if (!IMFeedShareGuideBarExperiment.LIZJ()) {
            Set<String> set = C1118880f75.LIZ;
            C1105000ekh c1105000ekh = this.shareVideoInfo;
            if (c1105000ekh != null) {
                strLIZ = c1105000ekh.LIZ();
            } else {
                strLIZ = null;
            }
            if (!CollectionsKt___CollectionsKt.contains(set, strLIZ)) {
                return this.multiShareViewHeightPx;
            }
        }
        return this.singleShareViewHeightPx;
    }

    public void onEnterPage() {
        this.uiState = 0;
        Set<String> set = C1118880f75.LIZ;
        C1118880f75.LIZ(this.videoItemParams.getAweme().getAid(), false);
    }

    public void onLeavePage() {
        View view = this.mLayout;
        if (view != null) {
            TimonTransmit.android_view_View_removeCallbacks(view, this.changeColorRunnable);
        }
        View view2 = this.mLayout;
        if (view2 != null) {
            TimonTransmit.android_view_View_removeCallbacks(view2, this.autoHideRunnable);
        }
    }

    public void reset() {
        View view = this.mLayout;
        if (view != null) {
            TimonTransmit.android_view_View_removeCallbacks(view, this.changeColorRunnable);
        }
        View view2 = this.mLayout;
        if (view2 != null) {
            TimonTransmit.android_view_View_removeCallbacks(view2, this.autoHideRunnable);
        }
        View view3 = this.mLayout;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        this.uiState = 0;
    }

    public void resetBtnInfo() {
        View view = this.mIncentiveShareLayout;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.mShareSingleLayout;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        View view3 = this.mShareMultiLayout;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        resetIncentiveInfo();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, kotlin.Unit] */
    public final void tryHideSocialGoldCoin() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, kotlin.Unit] */
    public final void tryShowSocialGoldCoin() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    private final void resetIncentiveInfo() {
        this.shareVideoInfo = null;
        this.hasValidShareSuccess = false;
        this.isIncentiveBtnShowing = false;
        this.videoItemParams.getAweme().putOtherParams("incentive_coin_task_id", "");
        Set<String> set = C1118880f75.LIZ;
        C1118880f75.LIZ(this.videoItemParams.getAweme().getAid(), false);
    }

    private final void storeGroupFrequenceIfQuerySuccess() {
        IMLog iMLog = IMLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseFeedImShareGuidePresenterresetTopKGroupFrequencyAndStatusInSharePanelIfQuerySuccess isQuerySharePanelTopKGroupSuccess is ");
        sb.append(isQuerySharePanelTopKGroupSuccess);
        C21643019gH.LIZ(iMLog, StringBuilderCache.release(sb));
        if (isQuerySharePanelTopKGroupSuccess) {
            setGroupFeedShareGuideBarFreqTimeS(NetworkUtils.getServerTime());
            isQuerySharePanelTopKGroupSuccess = false;
        }
    }

    public void bindPriorityInterceptor() {
        String aid;
        VideoItemParams videoItemParams = this.videoItemParams;
        Intrinsics.checkNotNullExpressionValue(videoItemParams, "videoItemParams");
        if (shouldShowAfterPriority(videoItemParams) && (aid = this.videoItemParams.getAweme().getAid()) != null) {
            setPriorityInterceptor(getPriorityInterceptor(aid));
            InterfaceC788720Uq3 priorityInterceptor = getPriorityInterceptor();
            if (priorityInterceptor != null) {
                feedImShareGuidePriorityManager.LIZIZ(priorityInterceptor);
            }
        }
    }

    public final boolean canShow() {
        String aid;
        Aweme aweme;
        Aweme aweme2;
        VideoItemParams videoItemParams = this.videoItemParams;
        String aid2 = null;
        if (videoItemParams != null && (aweme2 = videoItemParams.getAweme()) != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        if (!C2248961CtX.LIZ(getShareBtnShowKey(aid))) {
            VideoItemParams videoItemParams2 = this.videoItemParams;
            if (videoItemParams2 != null && (aweme = videoItemParams2.getAweme()) != null) {
                aid2 = aweme.getAid();
            }
            if (Intrinsics.areEqual(aid2, lastShowAid)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final boolean checkRealVisible() {
        View view;
        View view2 = this.mLayout;
        if (view2 == null || view2.getVisibility() != 0) {
            return false;
        }
        View view3 = this.mLayout;
        Object parent = null;
        if (view3 != null) {
            parent = view3.getParent();
        }
        if (!(parent instanceof ViewGroup) || (view = (View) parent) == null || view.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    public final void openSharePanel() {
        C1653160t0p c1653160t0p = new C1653160t0p();
        c1653160t0p.LIZ(this.videoItemParams.LJJIZ());
        c1653160t0p.LIZIZ = "click_share_to_friend";
        C1653150t0o c1653150t0o = new C1653150t0o(c1653160t0p);
        QContext qContext = getQContext();
        C1025120cfr feedItemFragment = this.videoItemParams.feedItemFragment;
        Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
        ((FeedItemFragmentVM) qContext.vmOfFragment(FeedItemFragmentVM.class, feedItemFragment)).F5.postValue(c1653150t0o);
        hideWithAnimation(true);
        tryMobClickMoreButton();
        tryMobFeedButtonClick();
    }

    public final void resetIncentiveFrequencyControl() {
        C1754050vdY.LJ().LIZ.storeLong("key_incentive_btn_show_time", 0L);
        C1754050vdY.LJ().LIZ.storeInt("key_incentive_btn_unclicked_times", 0);
        C1754050vdY.LJ().LIZ.storeInt("key_incentive_btn_unclicked_times_one_day", 0);
        C1754050vdY.LJ().LIZ.storeInt("key_incentive_btn_unclicked_times_one_hour", 0);
    }

    public final void tryMobFeedButtonClick() {
        Lazy lazy = BottomActionTracker.LIZ;
        String str = this.mobBtnName;
        Aweme aweme = this.videoItemParams.getAweme();
        String eventType = this.videoItemParams.getEventType();
        String str2 = this.conversationId;
        if (str2 == null) {
            str2 = "";
        }
        BottomActionTracker.LIZIZ(str, aweme, eventType, "btn", "social", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("conversation_id", str2)), false, false, null);
    }

    @Override // X.C818150VwQ
    public void unBindSafe() {
        String aid;
        super.unBindSafe();
        reset();
        tryHideSocialGoldCoin();
        Aweme aweme = this.videoItemParams.getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        C2248961CtX.LIZJ(getShareBtnShowKey(aid), FeedImQuickShareBtnShowState.UNBIND, -1, null);
    }

    public BaseFeedImShareGuidePresenter() {
        this.mobBtnName = ((Boolean) ImFastShareClickToSharePanel.LIZ.getValue()).booleanValue() ? "share_panel_invoke" : "friend_fast_share";
        this.singleShareViewHeightPx = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.multiShareViewHeightPx = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    private final void modifyShareIcon() {
        int i;
        if (IMFeedGuideBigFontV2Exp.LIZ()) {
            int i2 = C08WR.LIZ[C21620319cc.LIZIZ.LIZIZ().ordinal()];
            if (i2 != 1) {
                if (i2 != 2 && i2 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                i = 18;
            } else {
                i = 16;
            }
            View viewViewNullable = getQuery().find(R.id.x3h).viewNullable();
            if (viewViewNullable != null) {
                ViewGroup.LayoutParams layoutParams = viewViewNullable.getLayoutParams();
                layoutParams.width = UExKt.LIZIZ(i);
                layoutParams.height = UExKt.LIZIZ(i);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewViewNullable, layoutParams);
                ECDensityUtil eCDensityUtil = ECDensityUtil.INSTANCE;
                IMExtKt.LJIIL(eCDensityUtil.getDp(4), viewViewNullable);
                UnitExtensionKt.setMargins(viewViewNullable, eCDensityUtil.getDp(8), 0, eCDensityUtil.getDp(4), 0);
            }
        }
    }

    private final void tryMobClickMoreButton() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_method", "click_share_to_friend");
        eventMapBuilderNewBuilder.appendParam("enter_from", this.videoItemParams.getEventType());
        eventMapBuilderNewBuilder.appendParam("author_id", this.videoItemParams.getAweme().getAuthorUid());
        eventMapBuilderNewBuilder.appendParam("aweme_type", this.videoItemParams.getAweme().getAwemeType());
        Aweme aweme = this.videoItemParams.getAweme();
        Intrinsics.checkNotNullExpressionValue(aweme, "getAweme(...)");
        eventMapBuilderNewBuilder.appendParam("group_id", aidSafe(aweme));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_more_button", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter", "com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter", "tryMobClickMoreButton", "()V", "0");
    }

    public void doRealShow() {
        View view;
        tryMobFeedButtonShow(false);
        lastShowAid = this.videoItemParams.getAweme().getAid();
        C1105000ekh c1105000ekh = this.shareVideoInfo;
        if (c1105000ekh != null) {
            Set<String> set = C1118880f75.LIZ;
            if (CollectionsKt___CollectionsKt.contains(C1118880f75.LIZ, c1105000ekh.LIZ()) && (view = this.mIncentiveShareLayout) != null && view.getVisibility() == 0) {
                setIncentiveCoinInfo(c1105000ekh);
                logCoinShareBtn("show", c1105000ekh.LIZ(), c1105000ekh.LIZLLL);
                return;
            }
        }
        addShowPoint();
        storeGroupFrequenceIfQuerySuccess();
    }

    private final void setIncentiveShowTime() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = C1754050vdY.LJ().LIZ.getLong("key_incentive_btn_show_time", 0L);
        if (jCurrentTimeMillis - TimeUtils.getCurrentTimestampZone(j) > 86400000) {
            C1754050vdY.LJ().LIZ.storeInt("key_incentive_btn_unclicked_times_one_day", 0);
        }
        if (jCurrentTimeMillis - TimeUtils.getCurrentHourTimestampZone(j) > 3600000) {
            C1754050vdY.LJ().LIZ.storeInt("key_incentive_btn_unclicked_times_one_hour", 0);
        }
        C1754050vdY.LJ().LIZ.storeLong("key_incentive_btn_show_time", jCurrentTimeMillis);
        C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
        c1754050vdYLJ.LIZ.storeInt("key_incentive_btn_unclicked_times", c1754050vdYLJ.LIZ.getInt("key_incentive_btn_unclicked_times", 0) + 1);
        C1754050vdY c1754050vdYLJ2 = C1754050vdY.LJ();
        c1754050vdYLJ2.LIZ.storeInt("key_incentive_btn_unclicked_times_one_day", c1754050vdYLJ2.LIZ.getInt("key_incentive_btn_unclicked_times_one_day", 0) + 1);
        C1754050vdY c1754050vdYLJ3 = C1754050vdY.LJ();
        c1754050vdYLJ3.LIZ.storeInt("key_incentive_btn_unclicked_times_one_hour", c1754050vdYLJ3.LIZ.getInt("key_incentive_btn_unclicked_times_one_hour", 0) + 1);
    }

    /* JADX WARN: Type inference failed for: r0v19, types: [T, kotlin.Unit] */
    public final void addShowPoint() {
        String eventType;
        String aid;
        String str;
        Aweme aweme;
        Aweme aweme2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        VideoItemParams videoItemParams = this.videoItemParams;
        String aid2 = null;
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
        } else {
            eventType = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
        Aweme aweme3 = this.videoItemParams.getAweme();
        Intrinsics.checkNotNullExpressionValue(aweme3, "getAweme(...)");
        eventMapBuilderNewBuilder.appendParam("group_id", aidSafe(aweme3));
        if (this.isPitayaPullForce) {
            str = "2";
        } else {
            String str2 = this.currentAwemeId;
            VideoItemParams videoItemParams2 = this.videoItemParams;
            if (videoItemParams2 != null && (aweme = videoItemParams2.getAweme()) != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(str2, aid)) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
        }
        eventMapBuilderNewBuilder.appendParam("is_pitaya_pull", str);
        String str3 = this.currentAwemeId;
        VideoItemParams videoItemParams3 = this.videoItemParams;
        if (videoItemParams3 != null && (aweme2 = videoItemParams3.getAweme()) != null) {
            aid2 = aweme2.getAid();
        }
        if (Intrinsics.areEqual(str3, aid2) && IMExtensionsKt.isNonNullOrEmpty(this.pitayaTraceId)) {
            eventMapBuilderNewBuilder.appendParam("pitaya_trace_id", this.pitayaTraceId);
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        addMobParam(eventMapBuilderNewBuilder);
        addNewShareToFriendSectionShowMobParam(eventMapBuilderNewBuilder);
        if (C098S.LIZIZ(this.isImContactActive)) {
            eventMapBuilderNewBuilder.appendParam("is_online", ProfileManager.VERSION);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("share_to_friend_section_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter", "com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter", "addShowPoint", "()V", "0");
    }

    /* JADX WARN: Type inference failed for: r0v22, types: [T, kotlin.Unit] */
    public final void clickPrefixViewToShare() {
        C1653160t0p c1653160t0p = new C1653160t0p();
        c1653160t0p.LIZ(this.videoItemParams.LJJIZ());
        c1653160t0p.LIZIZ = "click_share_to_friend_more";
        C1653150t0o c1653150t0o = new C1653150t0o(c1653160t0p);
        QContext qContext = getQContext();
        C1025120cfr feedItemFragment = this.videoItemParams.feedItemFragment;
        Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
        ((FeedItemFragmentVM) qContext.vmOfFragment(FeedItemFragmentVM.class, feedItemFragment)).F5.postValue(c1653150t0o);
        hideWithAnimation(true);
        String eventType = this.videoItemParams.getEventType();
        tryMobFeedButtonClick();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
        eventMapBuilderNewBuilder.appendParam("author_id", this.videoItemParams.getAweme().getAuthorUid());
        Aweme aweme = this.videoItemParams.getAweme();
        Intrinsics.checkNotNullExpressionValue(aweme, "getAweme(...)");
        eventMapBuilderNewBuilder.appendParam("group_id", aidSafe(aweme));
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        addMobParam(eventMapBuilderNewBuilder);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        if (C098S.LIZIZ(this.isImContactActive)) {
            eventMapBuilderNewBuilder.appendParam("is_online", ProfileManager.VERSION);
        }
        eventMapBuilderNewBuilder.appendParam("click_type", "share_panel");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("share_to_friend_section_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter", "com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter", "clickPrefixViewToShare", "()V", "0");
    }

    public void showWithAnimation() {
        String aid;
        Aweme aweme;
        IMLog.LIZIZ("BaseFeedImShareGuidePresenter", " showWithAnimation() called");
        final View view = this.mLayout;
        if (view == null) {
            return;
        }
        if (view.getVisibility() == 0) {
            Object obj = FeedImShareGuideStatistics.LIZ;
            VideoItemParams videoItemParams = this.videoItemParams;
            if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            FeedImShareGuideStatistics.LIZ("content_view_visible", aid, null, null, null, getClass().getSimpleName(), 28);
            return;
        }
        C2248961CtX.LIZJ(getShareBtnShowKey(this.videoItemParams.getAweme().getAid()), FeedImQuickShareBtnShowState.SHOWN, getCurPosition(), null);
        view.setVisibility(0);
        modifyLayoutMarginStart((int) FunctoolsKt.LIZJ(12));
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS211S0200000_4(this, view, 18));
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.07uh
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                view.getLayoutParams().height = this.animationHeight();
                this.onShowed();
            }
        });
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(200L);
        animatorSet.play(valueAnimatorOfFloat).with(objectAnimatorOfFloat);
        animatorSet.start();
        addTestView();
        checkRealGoldShow();
        checkRealShow();
    }

    public final void setMultiShareViewHeightPx(int i) {
        this.multiShareViewHeightPx = i;
    }

    public final void setPitayaTraceId(String str) {
        this.pitayaTraceId = str;
    }

    public void setPriorityInterceptor(InterfaceC788720Uq3 interfaceC788720Uq3) {
        this.priorityInterceptor = interfaceC788720Uq3;
    }

    public final void setSingleShareViewHeightPx(int i) {
        this.singleShareViewHeightPx = i;
    }

    public final void setUiState(int i) {
        this.uiState = i;
    }

    public final void setCurrentAwemeId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.currentAwemeId = str;
    }

    private final String aidSafe(Aweme aweme) {
        String aid = aweme.getAid();
        if (aid == null) {
            return "";
        }
        return aid;
    }

    private final void clickIncentiveBtnToInvokeSharePanel(C1105000ekh c1105000ekh) {
        View view = this.mLayout;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS18S0200000_4(this, c1105000ekh, BuildConfig.VERSION_CODE));
        }
    }

    public void addMobParam(EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        eventMapBuilder.appendParam("show_type", "quick_share");
    }

    public C788740Uq5 getPriorityInterceptor(final String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        return new C788740Uq5(aid) { // from class: X.0Uq4
            @Override // X.InterfaceC788720Uq3
            public final FeedImShareGuidePriority priority() {
                return FeedImShareGuidePriority.MEDIUM_PRIORITY;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                new InterfaceC788720Uq3(aid) { // from class: X.0Uq5
                    public final String LIZ;

                    @Override // X.InterfaceC788720Uq3
                    public final void LIZ(VideoItemParams videoItemParams) {
                        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
                    }

                    @Override // X.InterfaceC788720Uq3
                    public final void reset() {
                    }

                    @Override // X.InterfaceC788720Uq3
                    public final String type() {
                        return this.LIZ;
                    }

                    {
                        Intrinsics.checkNotNullParameter(aid, "type");
                        this.LIZ = aid;
                    }
                };
                Intrinsics.checkNotNullParameter(aid, "type");
            }
        };
    }

    public final String getShareBtnShowKey(String str) {
        FeedImShareGuidePresenter.Companion.getClass();
        return C1D94.LIZJ(this, str);
    }

    public final void setGroupFeedShareGuideBarFreqTimeS(long j) {
        IMKevaConfig.Companion.getClass();
        C1750190vXK.LIZ().setGroupFeedShareGuideBarFreqTimeS(j);
    }

    @Override // X.InterfaceC816740Vu9
    @Deprecated(message = "复写这个方法请注意，可能会覆盖掉优先级判断逻辑")
    public boolean shouldShow(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return shouldShow(videoItemParams, null);
    }

    private final void gradientAnimationForCoin(final View view) {
        if (view != null) {
            view.setAlpha(0.0f);
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (view != null) {
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.07sD
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ValueAnimator valueAnimatorOfFloat = ObjectAnimator.ofFloat(0.0f, 1.0f);
                    Ref.BooleanRef booleanRef2 = booleanRef;
                    BaseFeedImShareGuidePresenter baseFeedImShareGuidePresenter = this;
                    View view2 = view;
                    valueAnimatorOfFloat.setDuration(400L);
                    valueAnimatorOfFloat.setInterpolator(new InterpolatorC827910WTa(0.4f, 0.0f, 0.2f, 1.0f));
                    valueAnimatorOfFloat.addUpdateListener(new AUListenerS162S0300000_4(booleanRef2, baseFeedImShareGuidePresenter, view2, 0));
                    valueAnimatorOfFloat.start();
                }
            }, PageSessionHandleDelay.DEFAULT);
        }
    }

    private final boolean isGroupChat(IMContact iMContact) {
        IMConversation iMConversation;
        if (iMContact instanceof IMConversation) {
            iMConversation = (IMConversation) iMContact;
        } else {
            iMConversation = null;
        }
        if (iMConversation == null || IMEnum.ConversationType.GROUP_CHAT != iMConversation.getConversationType()) {
            return false;
        }
        return true;
    }

    private final boolean isValid(Conversation conversation) {
        if (!conversation.isGroupChat() || C1838840xqJ.LIZIZ.LIZJ().LJIIJ(conversation)) {
            return false;
        }
        return true;
    }

    private final void modifyIncentiveLayoutParams(int i) {
        ViewGroup.LayoutParams layoutParams;
        View view = this.mIncentiveShareLayout;
        if (view != null) {
            layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = i;
            }
        } else {
            layoutParams = null;
        }
        View view2 = this.mIncentiveShareLayout;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
        }
    }

    private final void modifyLayoutMarginStart(int i) {
        ViewGroup.LayoutParams layoutParams;
        View view = this.mLayout;
        ViewGroup.MarginLayoutParams marginLayoutParams = null;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.setMarginStart(i);
        }
        View view2 = this.mLayout;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, marginLayoutParams);
        }
    }

    private final boolean setAndNotRunPitayaAid(String str) {
        if (!C968710bCs.LIZIZ() || str == null) {
            return false;
        }
        boolean zAreEqual = Intrinsics.areEqual(this.lastPiyataAid$1, str);
        this.lastPiyataAid$1 = str;
        return zAreEqual;
    }

    private final void setIncentiveCoinInfo(C1105000ekh c1105000ekh) {
        String str;
        this.isIncentiveBtnShowing = true;
        setIncentiveShowTime();
        if (c1105000ekh == null || (str = c1105000ekh.LIZLLL) == null) {
            str = "";
        }
        this.videoItemParams.getAweme().putOtherParams("incentive_coin_task_id", str);
    }

    private final boolean shouldShowReverse(VideoItemParams videoItemParams) {
        Integer numLIZ = getDelegate().LIZ(videoItemParams);
        C784110Uic c784110Uic = BottomActionReverseConfig.LIZ;
        return !BottomActionReverseConfig.LIZIZ(videoItemParams.getAweme(), numLIZ, videoItemParams.getEventType(), this.btnName);
    }

    @Override // X.AbstractC1079860e69, X.C818150VwQ
    public void onBindSafe(QModel qModel) {
        super.onBindSafe(qModel);
        if (!this.mHasInitView) {
            this.mHasInitView = true;
            initView(getView());
        }
        reset();
    }

    private final void addNewShareToFriendSectionShowMobParam(EventMapBuilder eventMapBuilder) {
        C1856410yIe c1856410yIe = this.feedImShareGuideNewMobData;
        if (c1856410yIe != null) {
            String str = c1856410yIe.LIZ;
            if (str != null) {
                eventMapBuilder.appendParam("chat_type", str);
            }
            String str2 = c1856410yIe.LIZIZ;
            if (str2 != null) {
                eventMapBuilder.appendParam("to_conversation_id", str2);
            }
            String str3 = c1856410yIe.LIZJ;
            if (str3 != null) {
                eventMapBuilder.appendParam("to_user_id", str3);
            }
            Boolean bool = c1856410yIe.LIZLLL;
            if (bool != null) {
                eventMapBuilder.appendParam("is_red_packet_show", bool.booleanValue() ? 1 : 0);
                eventMapBuilder.appendParam("is_invite_user", Intrinsics.areEqual(c1856410yIe.LJ, Boolean.TRUE) ? 1 : 0);
            }
        }
    }

    private final void bindActiveStatus(IMContact iMContact) {
        ImageView imageView = (ImageView) getQuery().find(R.id.ntz).view();
        Lazy<ImUserActiveServiceImpl> lazy = ImUserActiveServiceImpl.LIZ;
        ActiveStatusViewHolderHolder activeStatusViewHolderHolderLIZIZ = C396430FZm.LIZ().LIZIZ(imageView, UserActiveFetchScene.SHARE_PULL, this.videoItemParams.feedItemFragment);
        this.mActiveStatusViewHolder = activeStatusViewHolderHolderLIZIZ;
        if (activeStatusViewHolderHolderLIZIZ != null) {
            activeStatusViewHolderHolderLIZIZ.LIZ(iMContact, new InterfaceC781030Ude() { // from class: X.1D9F
                @Override // X.InterfaceC781030Ude
                public final void LIZ(Pair<Boolean, String> pair) {
                    this.LIZ.isImContactActive = pair.getFirst();
                }
            });
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, kotlin.Unit] */
    @Override // X.AbstractC1079860e69
    public void bind(VideoItemParams videoItemParams) {
        String aid;
        Aweme aweme;
        super.bind(videoItemParams);
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        this.currentAid = aid;
        this.conversationId = null;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    public final void bindCoinIcon(boolean z) {
        int i;
        ImageView imageView = (ImageView) getQuery().find(R.id.vs2).viewNullable();
        if (imageView != null) {
            imageView.setVisibility(0);
            if (z) {
                i = R.drawable.im_ic_incentive_red_packet_default;
            } else {
                i = R.drawable.im_ic_red_packet_v2;
            }
            imageView.setImageResource(i);
        }
    }

    @Override // X.AbstractC1079860e69, X.InterfaceC816740Vu9
    public boolean handleModuleVisibility(int i) {
        String aid;
        if (i == 0) {
            IMLog iMLog = IMLog.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FeedImShareGuidePresenterV2 show it, aweme id is ");
            Aweme aweme = this.videoItemParams.getAweme();
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            sb.append(aid);
            C21643019gH.LIZ(iMLog, StringBuilderCache.release(sb));
            showWithAnimation();
            return true;
        }
        return false;
    }

    public final boolean isValid(IMUser iMUser) {
        if (iMUser.isBlock() || Intrinsics.areEqual(iMUser.getSecUid(), C568800MCl.LIZJ()) || iMUser.getFollowStatus() != 2) {
            return false;
        }
        return true;
    }

    public void mobValidateClear(String str) {
        if (C1754050vdY.LJ().LJIILIIL() == 0) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (str != null) {
                eventMapBuilderNewBuilder.appendParam("action_name", str);
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("im_share_btn_valid_display", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter", "com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter", "mobValidateClear", "(Ljava/lang/String;)V", "0");
        }
    }

    public final void onLargeFont(Function1<? super Float, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (!C08XK.LIZIZ() || IMFeedGuideBigFontV2Exp.LIZ()) {
            return;
        }
        float fLIZ = C08XK.LIZ();
        if (fLIZ > 1.0f) {
            block.invoke(Float.valueOf(fLIZ));
        }
    }

    private final void preRunTask(Aweme aweme) {
        String aid;
        PTYTaskData pTYTaskData = getPTYTaskData();
        IPitayaCore core = PitayaCoreFactory.getCore(String.valueOf(C840820Wrt.LIZIZ()));
        IMLog iMLog = IMLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pre run task, aweme id is ");
        Aweme aweme2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        C21643019gH.LIZIZ(iMLog, StringBuilderCache.release(sb));
        if (!isPitayaReady()) {
            this.currentAwemeId = "";
            this.pitayaTraceId = "";
            this.isPitayaPullForce = true;
            IMLog.LIZJ("preRunTask error, core is not ready");
            return;
        }
        this.isPitayaPullForce = false;
        PTYTaskConfig pTYTaskConfig = new PTYTaskConfig(false, null, -1.0f);
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null) {
            aweme2 = videoItemParams.getAweme();
        }
        core.runTask("feed_share_to_im", pTYTaskData, pTYTaskConfig, new Callback(this, aweme2));
    }

    private final void setFeedImShareGuideNewMobData(List<FastShareTarget> list) {
        FastShareTarget fastShareTarget;
        C1856410yIe c1856410yIe;
        if (IMFeedShareGuideBarExperiment.LIZJ() && (fastShareTarget = (FastShareTarget) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
            IMContact iMContact = fastShareTarget.LIZ;
            if (isGroupChat(iMContact)) {
                c1856410yIe = new C1856410yIe("group", iMContact.getSingleId(), null, fastShareTarget.LIZIZ(), fastShareTarget.LIZJ());
            } else {
                c1856410yIe = new C1856410yIe("private", null, iMContact.getSingleId(), fastShareTarget.LIZIZ(), fastShareTarget.LIZJ());
            }
            this.feedImShareGuideNewMobData = c1856410yIe;
        }
    }

    private final void trySetViewVisible(int i) {
        View view;
        View viewInflate = null;
        if (i == R.id.lpx) {
            if (this.mIncentiveShareLayout == null) {
                ViewStub viewStub = (ViewStub) getQuery().find(i).viewNullable();
                if (viewStub != null) {
                    viewInflate = viewStub.inflate();
                }
                this.mIncentiveShareLayout = viewInflate;
            }
            view = this.mIncentiveShareLayout;
        } else if (i == R.id.x55) {
            if (this.mShareSingleLayout == null) {
                ViewStub viewStub2 = (ViewStub) getQuery().find(i).viewNullable();
                if (C08XK.LIZIZ()) {
                    if (viewStub2 != null) {
                        viewStub2.setLayoutResource(R.layout.__res_0x7f0d17ed);
                        viewInflate = viewStub2.inflate();
                    }
                    this.mShareSingleLayout = viewInflate;
                } else {
                    if (viewStub2 != null) {
                        viewInflate = viewStub2.inflate();
                    }
                    this.mShareSingleLayout = viewInflate;
                }
            }
            view = this.mShareSingleLayout;
        } else {
            if (i != R.id.x4k) {
                return;
            }
            if (this.mShareMultiLayout == null) {
                ViewStub viewStub3 = (ViewStub) getQuery().find(i).viewNullable();
                if (viewStub3 != null) {
                    viewInflate = viewStub3.inflate();
                }
                this.mShareMultiLayout = viewInflate;
            }
            view = this.mShareMultiLayout;
        }
        if (view != null) {
            view.setVisibility(0);
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [T, kotlin.Unit] */
    @Override // X.C818150VwQ
    public void observeVM(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment);
        this.mFeedItemViewModel = feedItemFragmentVM;
        feedItemFragmentVM.b.observe(fragment, new AObserverS274S0100000_48(this, 11));
        feedItemFragmentVM.m5.observe(fragment, new AObserverS274S0100000_48(this, 12));
        feedItemFragmentVM.o6.observe(fragment, new AObserverS274S0100000_48(this, 13));
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean pitayaEnable(com.ss.android.ugc.aweme.feed.model.Aweme r7) {
        /*
            r6 = this;
            java.lang.StringBuilder r5 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "pitayaEnable="
            r5.append(r0)
            java.lang.String r0 = r6.currentAwemeId
            java.lang.String r4 = ""
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            r3 = 0
            r2 = 0
            if (r0 != 0) goto L62
            java.lang.String r1 = r6.currentAwemeId
            if (r7 == 0) goto L60
            java.lang.String r0 = r7.getAid()
        L1d:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L62
            r0 = 0
        L24:
            r5.append(r0)
            java.lang.String r0 = ": currentAwemeId="
            r5.append(r0)
            java.lang.String r0 = r6.currentAwemeId
            r5.append(r0)
            java.lang.String r0 = ", aid="
            r5.append(r0)
            if (r7 == 0) goto L5e
            java.lang.String r0 = r7.getAid()
        L3c:
            r5.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r5)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZ(r0)
            java.lang.String r0 = r6.currentAwemeId
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 != 0) goto L5c
            java.lang.String r0 = r6.currentAwemeId
            if (r7 == 0) goto L56
            java.lang.String r2 = r7.getAid()
        L56:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 == 0) goto L5d
        L5c:
            r3 = 1
        L5d:
            return r3
        L5e:
            r0 = r2
            goto L3c
        L60:
            r0 = r2
            goto L1d
        L62:
            r0 = 1
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter.pitayaEnable(com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }

    public final void tryMobFeedButtonShow(boolean z) {
        QLiveData<Boolean> qLiveData;
        View view;
        FeedItemFragmentVM feedItemFragmentVM = this.mFeedItemViewModel;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b) != null && Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE) && hasBind()) {
            if (!z || ((view = this.mLayout) != null && view.getVisibility() == 0)) {
                Lazy lazy = BottomActionTracker.LIZ;
                String str = this.mobBtnName;
                Aweme aweme = this.videoItemParams.getAweme();
                String eventType = this.videoItemParams.getEventType();
                String str2 = this.conversationId;
                if (str2 == null) {
                    str2 = "";
                }
                BottomActionTracker.LIZLLL(str, aweme, eventType, "social", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("conversation_id", str2)), false, null);
            }
        }
    }

    private final void bindIncentiveBtnForMulti(C1105000ekh c1105000ekh) {
        trySetViewVisible(R.id.lpx);
        View view = this.mIncentiveShareLayout;
        if (view != null) {
            view.setBackground(ContextCompat.getDrawable(view.getContext(), R.drawable.im_bg_feed_share_guide_bottom_bar_single));
        }
        modifyIncentiveLayoutParams(this.singleShareViewHeightPx);
        bindCoinIcon(!Intrinsics.areEqual(c1105000ekh.LIZ(), "multi_v2"));
        TextView textView = (TextView) getQuery().find(R.id._2___res_0x7f0abdeb).viewNullable();
        int i = 0;
        if (textView != null) {
            textView.setVisibility(0);
            String strLIZIZ = c1105000ekh.LIZIZ();
            if (strLIZIZ == null) {
                strLIZIZ = C0FEA.LIZ(R.string.__res_0x7f113f9b);
            }
            textView.setText(strLIZIZ);
        }
        ImageView imageView = (ImageView) getQuery().find(R.id.lo3).viewNullable();
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        View viewViewNullable = getQuery().find(R.id.apg).viewNullable();
        if (viewViewNullable != null) {
            if (!Intrinsics.areEqual(c1105000ekh.LIZ(), "multi_v2") && !Intrinsics.areEqual(c1105000ekh.LIZ(), "multi_v3")) {
                i = 8;
            }
            viewViewNullable.setVisibility(i);
        }
        if (Intrinsics.areEqual(c1105000ekh.LIZ(), "multi_v3")) {
            gradientAnimationForCoin(viewViewNullable);
        }
        clickIncentiveBtnToInvokeSharePanel(c1105000ekh);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [T, android.view.View] */
    private final void bindIncentiveBtnForMultiV4(C1105000ekh c1105000ekh) {
        View viewViewNullable = getQuery().find(R.id._2___res_0x7f0abdeb).viewNullable();
        if (viewViewNullable != null) {
            viewViewNullable.setVisibility(8);
        }
        ImageView imageView = (ImageView) getQuery().find(R.id.vs2).viewNullable();
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        View viewViewNullable2 = getQuery().find(R.id.apg).viewNullable();
        if (viewViewNullable2 != null) {
            viewViewNullable2.setVisibility(8);
        }
        modifyLayoutMarginStart((int) FunctoolsKt.LIZJ(8));
        modifyIncentiveLayoutParams((int) FunctoolsKt.LIZJ(38));
        trySetViewVisible(R.id.lpx);
        View view = this.mIncentiveShareLayout;
        if (view != null) {
            view.setBackground(null);
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? ViewNullable = getQuery().find(R.id.lo3).viewNullable();
        objectRef.element = ViewNullable;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) ViewNullable;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(0);
            lottieAnimationView.setAnimation("incentive_btn_v4.json");
            LottieAnimationView lottieAnimationView2 = (LottieAnimationView) objectRef.element;
            if (lottieAnimationView2 != null) {
                lottieAnimationView2.setImageAssetsFolder("images");
            }
        }
        ValueAnimator valueAnimatorOfFloat = ObjectAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(260L);
        valueAnimatorOfFloat.setInterpolator(new InterpolatorC827910WTa(0.4f, 0.0f, 0.2f, 1.0f));
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS192S0100000_4(this, 105));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.03ik
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                LottieAnimationView lottieAnimationView3 = objectRef.element;
                if (lottieAnimationView3 != null) {
                    lottieAnimationView3.playAnimation();
                }
            }
        });
        valueAnimatorOfFloat.start();
        clickIncentiveBtnToInvokeSharePanel(c1105000ekh);
    }

    public void hideWithAnimation(boolean z) {
        final int i;
        IMLog.LIZIZ("BaseFeedImShareGuidePresenter", "hideWithAnimation() called");
        C2248961CtX.LIZJ(getShareBtnShowKey(this.videoItemParams.getAweme().getAid()), FeedImQuickShareBtnShowState.DISMISS, -1, null);
        this.uiState = 3;
        this.isIncentiveBtnShowing = false;
        final View view = this.mLayout;
        if (view == null || view.getVisibility() == 8) {
            return;
        }
        View view2 = this.mShareMultiLayout;
        if (view2 != null && view2.getVisibility() == 0) {
            i = this.multiShareViewHeightPx;
        } else {
            i = this.singleShareViewHeightPx;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS20S0101000_1(i, view, 15));
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(200L);
        animatorSet.play(valueAnimatorOfFloat).with(objectAnimatorOfFloat);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.03YY
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                view.setVisibility(8);
                view.setAlpha(1.0f);
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.height = i;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                IMLog.LIZIZ("BaseFeedImShareGuidePresenter", " hideWithAnimation onAnimationCancel");
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                view.setVisibility(8);
                view.setAlpha(1.0f);
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.height = i;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                IMLog.LIZIZ("BaseFeedImShareGuidePresenter", " hideWithAnimation onAnimationEnd");
            }
        });
        animatorSet.start();
    }

    public void initView(View rootView) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        MaxWidthLinearLayout maxWidthLinearLayout;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.mLayout = getQuery().find(R.id.l_3_res_0x7f0a5306).viewNullable();
        ViewGroup.LayoutParams layoutParams3 = null;
        if (C08XK.LIZIZ()) {
            View view = this.mLayout;
            if (view != null) {
                layoutParams2 = view.getLayoutParams();
            } else {
                layoutParams2 = null;
            }
            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                marginLayoutParams3.setMarginEnd(UExKt.LIZIZ(72));
                View view2 = this.mLayout;
                if (view2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, marginLayoutParams3);
                }
            }
        }
        if (IMFeedGuideBigFontV2Exp.LIZ()) {
            View view3 = this.mLayout;
            if ((view3 instanceof MaxWidthLinearLayout) && (maxWidthLinearLayout = (MaxWidthLinearLayout) view3) != null) {
                maxWidthLinearLayout.setMaxWidth(ECDensityUtil.INSTANCE.getDp(260));
            }
            View view4 = this.mLayout;
            if (view4 != null) {
                layoutParams = view4.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams2.height = UExKt.LIZIZ(36);
                View view5 = this.mLayout;
                if (view5 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view5, marginLayoutParams2);
                }
            }
        }
        if (C21620319cc.LIZIZ.LIZJ().LJIILIIL() != null) {
            View view6 = this.mLayout;
            if (view6 != null) {
                layoutParams3 = view6.getLayoutParams();
            }
            if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                marginLayoutParams.topMargin = UExKt.LIZIZ(10);
                View view7 = this.mLayout;
                if (view7 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view7, marginLayoutParams);
                }
            }
        }
    }

    public final boolean updateShowUI(List<FastShareTarget> data) {
        boolean zAreEqual;
        String strLIZ;
        String strLIZ2;
        String strLIZ3;
        String strLIZ4;
        String strLIZ5;
        Intrinsics.checkNotNullParameter(data, "data");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUpdateUI() called, uiState=");
        sb.append(this.uiState);
        IMLog.LIZIZ("BaseFeedImShareGuidePresenter", StringBuilderCache.release(sb));
        resetBtnInfo();
        this.uiState = 2;
        setTvPrefix();
        FastShareTarget fastShareTarget = (FastShareTarget) CollectionsKt___CollectionsKt.firstOrNull((List) data);
        if (fastShareTarget != null) {
            zAreEqual = Intrinsics.areEqual(fastShareTarget.LIZIZ(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual) {
            bindFeedShareBottomBar(data);
            return true;
        }
        Set<String> set = C1118880f75.LIZ;
        C1105000ekh c1105000ekh = (C1105000ekh) TaskServiceImpl.LJJII().LJI(C1105000ekh.class, false);
        String strLIZ6 = null;
        if (c1105000ekh != null) {
            int i = c1105000ekh.LJ;
            if (i > 0 && i <= C1754050vdY.LJ().LIZ.getInt("key_incentive_btn_unclicked_times", 0)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("总的未点击的次数超过了总次数： showTotalTimes: ");
                sb2.append(c1105000ekh.LJ);
                sb2.append(", sp: ");
                sb2.append(C1754050vdY.LJ().LIZ.getInt("key_incentive_btn_unclicked_times", 0));
                IMLog.i("FeedRedPacketIncentiveManager", StringBuilderCache.release(sb2));
            } else {
                int i2 = c1105000ekh.LJFF;
                if (i2 > 0 && i2 <= C1754050vdY.LJ().LIZ.getInt("key_incentive_btn_unclicked_times_one_day", 0)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("一天内未点击的次数超过了总次数： showTotalTimes: ");
                    sb3.append(c1105000ekh.LJFF);
                    sb3.append(", sp: ");
                    sb3.append(C1754050vdY.LJ().LIZ.getInt("key_incentive_btn_unclicked_times_one_day", 0));
                    IMLog.i("FeedRedPacketIncentiveManager", StringBuilderCache.release(sb3));
                } else {
                    int i3 = c1105000ekh.LJI;
                    if (i3 > 0 && i3 <= C1754050vdY.LJ().LIZ.getInt("key_incentive_btn_unclicked_times_one_hour", 0)) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("一个小时内未点击的次数超过了总次数： showHourTimes: ");
                        sb4.append(c1105000ekh.LJI);
                        sb4.append(", sp: ");
                        sb4.append(C1754050vdY.LJ().LIZ.getInt("key_incentive_btn_unclicked_times_one_hour", 0));
                        IMLog.i("FeedRedPacketIncentiveManager", StringBuilderCache.release(sb4));
                    } else if (c1105000ekh.LJIIIIZZ) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("isInFreeTime: ");
                        sb5.append(c1105000ekh.LJIIIIZZ);
                        IMLog.i("FeedRedPacketIncentiveManager", StringBuilderCache.release(sb5));
                    } else {
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("source: ");
                        sb6.append("onUpdateUI()");
                        sb6.append(", style: ");
                        sb6.append(c1105000ekh.LIZ());
                        sb6.append("， title: ");
                        sb6.append(c1105000ekh.LIZIZ());
                        sb6.append(", taskId: ");
                        sb6.append(c1105000ekh.LIZLLL);
                        IMLog.i("FeedRedPacketIncentiveManager", StringBuilderCache.release(sb6));
                    }
                }
            }
            c1105000ekh = null;
        } else {
            c1105000ekh = null;
        }
        this.shareVideoInfo = c1105000ekh;
        if (c1105000ekh != null) {
            strLIZ = c1105000ekh.LIZ();
        } else {
            strLIZ = null;
        }
        if (!Intrinsics.areEqual(strLIZ, "single_v1")) {
            if (c1105000ekh != null) {
                strLIZ2 = c1105000ekh.LIZ();
            } else {
                strLIZ2 = null;
            }
            if (!Intrinsics.areEqual(strLIZ2, "single_v2")) {
                if (c1105000ekh != null) {
                    strLIZ3 = c1105000ekh.LIZ();
                } else {
                    strLIZ3 = null;
                }
                if (!Intrinsics.areEqual(strLIZ3, "multi_v1")) {
                    if (c1105000ekh != null) {
                        strLIZ4 = c1105000ekh.LIZ();
                    } else {
                        strLIZ4 = null;
                    }
                    if (!Intrinsics.areEqual(strLIZ4, "multi_v2")) {
                        if (c1105000ekh != null) {
                            strLIZ5 = c1105000ekh.LIZ();
                        } else {
                            strLIZ5 = null;
                        }
                        if (!Intrinsics.areEqual(strLIZ5, "multi_v3")) {
                            if (c1105000ekh != null) {
                                strLIZ6 = c1105000ekh.LIZ();
                            }
                            if (Intrinsics.areEqual(strLIZ6, "multi_v4")) {
                                bindIncentiveBtnForMultiV4(c1105000ekh);
                                return true;
                            }
                            bindFeedShareBottomBar(data);
                            return true;
                        }
                    }
                }
                bindIncentiveBtnForMulti(c1105000ekh);
                return true;
            }
        }
        bindIncentiveBtnForSingle(data, c1105000ekh);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void bindFeedShareBottomBar(java.util.List<com.ss.android.ugc.aweme.im.feedguide.FastShareTarget> r13) {
        /*
            Method dump skipped, instructions count: 772
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter.bindFeedShareBottomBar(java.util.List):void");
    }

    private final void bindAvatarView(IMContact iMContact, AvatarImageView avatarImageView) {
        ScalingUtils.ScaleType scaleType;
        boolean zLJIIIIZZ = C1838770xqC.LJIIIIZZ(iMContact);
        GenericDraweeHierarchy hierarchy = avatarImageView.getHierarchy();
        RoundingParams roundingParams = new RoundingParams();
        roundingParams.setRoundAsCircle(!zLJIIIIZZ);
        hierarchy.setRoundingParams(roundingParams);
        GenericDraweeHierarchy hierarchy2 = avatarImageView.getHierarchy();
        if (zLJIIIIZZ) {
            scaleType = ScalingUtils.ScaleType.CENTER_INSIDE;
        } else {
            scaleType = ScalingUtils.ScaleType.CENTER_CROP;
        }
        hierarchy2.setActualImageScaleType(scaleType);
        C1744080vNT.LIZJ(avatarImageView, C1748520vUd.LIZLLL(iMContact));
        ImFrescoHelper.LIZ(avatarImageView, iMContact.getDisplayAvatar(), "BaseFeedImShareGuidePresenter");
    }

    public void queryRelationDataAsync(Function1<? super List<FastShareTarget>, Unit> successCallback, Function1<? super Throwable, Unit> errorCallback) {
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        Intrinsics.checkNotNullParameter(errorCallback, "errorCallback");
        int iLJIIIZ = IMFeedShareGuideBarExperiment.LIZIZ().LJIIIZ();
        if (iLJIIIZ != 1) {
            if (iLJIIIZ != 2) {
                if (iLJIIIZ != 3) {
                    querySharePanel(IMFeedShareGuideBarExperiment.LIZIZ().LJIIIIZZ(), successCallback, errorCallback);
                    return;
                } else {
                    queryLastShareTarget(successCallback, errorCallback);
                    return;
                }
            }
            querySharePanel(1, successCallback, errorCallback);
            return;
        }
        querySharePanel(IMFeedShareGuideBarExperiment.LIZIZ().LJIIIIZZ(), successCallback, errorCallback);
    }

    @Override // X.AbstractC1079860e69, X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public void mustBind(QModel qModel, QUIManager qUIManager) {
        String aid;
        Aweme aweme;
        Aweme aweme2;
        IFeedDataContext iFeedDataContextFeedDataContext;
        int currentPosition;
        super.mustBind(qModel, qUIManager);
        bindPriorityInterceptor();
        String aid2 = null;
        if (qModel instanceof VideoItemParams) {
            InterfaceC1659530tB6 interfaceC1659530tB6 = ((VideoItemParams) qModel).mFeedContext;
            if (interfaceC1659530tB6 != null) {
                iFeedDataContextFeedDataContext = interfaceC1659530tB6.feedDataContext();
            } else {
                iFeedDataContextFeedDataContext = null;
            }
            if (iFeedDataContextFeedDataContext != null) {
                currentPosition = iFeedDataContextFeedDataContext.getCurrentPosition();
            } else {
                currentPosition = -1;
            }
            C2248961CtX.LIZIZ(currentPosition);
        }
        if (enableRunTask() && shouldRunPitaya()) {
            VideoItemParams videoItemParams = this.videoItemParams;
            if (videoItemParams != null && (aweme2 = videoItemParams.getAweme()) != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            if (setAndNotRunPitayaAid(aid)) {
                IMLog iMLog = IMLog.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("last aid is ");
                VideoItemParams videoItemParams2 = this.videoItemParams;
                if (videoItemParams2 != null && (aweme = videoItemParams2.getAweme()) != null) {
                    aid2 = aweme.getAid();
                }
                sb.append(aid2);
                sb.append(", do not run pitaya task");
                C21643019gH.LIZIZ(iMLog, StringBuilderCache.release(sb));
                return;
            }
            this.currentAwemeId = "";
            this.pitayaTraceId = "";
            preRunTask(this.videoItemParams.getAweme());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b1 A[PHI: r4
      0x00b1: PHI (r4v2 java.lang.String) = (r4v1 java.lang.String), (r4v6 java.lang.String) binds: [B:39:0x00ae, B:21:0x0050] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b5 A[PHI: r3 r4
      0x00b5: PHI (r3v4 java.lang.String) = (r3v3 java.lang.String), (r3v7 java.lang.String) binds: [B:42:0x00b2, B:24:0x0056] A[DONT_GENERATE, DONT_INLINE]
      0x00b5: PHI (r4v3 java.lang.String) = (r4v2 java.lang.String), (r4v5 java.lang.String) binds: [B:42:0x00b2, B:24:0x0056] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.ss.android.ugc.aweme.share.LinkDefaultSharePackage generateLunaSharePackage(com.ss.android.ugc.aweme.feed.model.Aweme r20, android.content.Context r21) {
        /*
            r19 = this;
            X.0eRE r7 = new X.0eRE
            r1 = r20
            java.lang.String r4 = r1.getDesc()
            com.ss.ugc.aweme.MusicCardInfo r0 = r1.musicCardInfo
            r10 = 0
            if (r0 == 0) goto Lb9
            java.lang.String r3 = r0.artistNames
            com.ss.ugc.aweme.MusicCardShareInfo r0 = r0.shareInfo
            if (r0 == 0) goto Lba
            com.ss.ugc.aweme.MusicCardUrlModel r0 = r0.shareCover
            if (r0 == 0) goto Lba
            java.util.List<java.lang.String> r2 = r0.urls
            if (r2 == 0) goto Lba
            r0 = 0
            java.lang.Object r2 = kotlin.collections.CollectionsKt.getOrNull(r2, r0)
            java.lang.String r2 = (java.lang.String) r2
        L22:
            r0 = 8700(0x21fc, float:1.2191E-41)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r7.<init>(r4, r3, r2, r0)
            X.0eRC r6 = new X.0eRC
            java.lang.String r2 = X.C1073000dv5.LIZ(r1)
            com.ss.android.ugc.aweme.miniluna.share.ShareItemType r0 = com.ss.android.ugc.aweme.miniluna.share.ShareItemType.Track
            r6.<init>(r2, r0, r10)
            com.ss.android.ugc.aweme.music.model.Music r0 = r1.getMusic()
            if (r0 == 0) goto Lb7
            java.lang.String r2 = r0.getMid()
            if (r2 == 0) goto Lb7
        L42:
            X.0eRH r8 = new X.0eRH
            com.ss.ugc.aweme.MusicCardInfo r5 = r1.musicCardInfo
            if (r5 == 0) goto Lad
            com.ss.ugc.aweme.MusicCardShareInfo r0 = r5.shareInfo
            if (r0 == 0) goto Lad
            java.lang.String r4 = r0.shortShareLink
        L4e:
            com.ss.ugc.aweme.MusicCardShareInfo r0 = r5.shareInfo
            if (r0 == 0) goto Lb1
            java.lang.String r3 = r0.shareLink
        L54:
            com.ss.ugc.aweme.MusicCardShareInfo r0 = r5.shareInfo
            if (r0 == 0) goto Lb5
            java.lang.String r0 = r0.commonDesc
        L5a:
            r8.<init>(r4, r3, r0)
            X.0eRM r12 = new X.0eRM
            com.ss.android.ugc.aweme.dsp.common.api.bean.dataextra.FeedbackEntrance r13 = com.ss.android.ugc.aweme.dsp.common.api.bean.dataextra.FeedbackEntrance.TRACK
            if (r5 == 0) goto Lab
            java.lang.String r14 = r5.lyricId
        L65:
            com.ss.android.ugc.aweme.miniluna.share.FeedbackPageFrom r18 = com.ss.android.ugc.aweme.miniluna.share.FeedbackPageFrom.MUSIC_CARD
            r15 = r10
            r16 = r10
            r17 = r10
            r12.<init>(r13, r14, r15, r16, r17, r18)
            X.0eRL r11 = new X.0eRL
            com.ss.android.ugc.aweme.dsp.common.api.bean.dataextra.DislikeActionType r0 = com.ss.android.ugc.aweme.dsp.common.api.bean.dataextra.DislikeActionType.DISLIKE
            int r3 = r0.getValue()
            com.ss.android.ugc.aweme.miniluna.share.DisLikeIconType r0 = com.ss.android.ugc.aweme.miniluna.share.DisLikeIconType.MUSIC_CARD
            r11.<init>(r10, r10, r3, r0)
            com.ss.android.ugc.aweme.miniluna.share.ShareDouyinInfo r9 = new com.ss.android.ugc.aweme.miniluna.share.ShareDouyinInfo
            com.ss.ugc.aweme.MusicCardInfo r0 = r1.musicCardInfo
            if (r0 == 0) goto La9
            com.ss.ugc.aweme.MusicCardShareInfo r0 = r0.shareInfo
            if (r0 == 0) goto La9
            java.lang.String r0 = r0.openAnchorShareId
        L88:
            r9.<init>(r2, r10, r0)
            X.0eRF r5 = new X.0eRF
            r5.<init>(r6, r7, r8, r9, r10, r11, r12)
            com.ss.android.ugc.aweme.share.ShareService r6 = com.ss.android.ugc.aweme.share.ShareProxyService.shareService()
            java.lang.String r8 = "music_card"
            java.lang.String r10 = "homepage_hot"
            boolean r0 = X.C1084480eDb.LIZ
            com.ss.android.ugc.aweme.share.MusicCardSharePanelListenerHelper$getMusicShareCallBack$1 r0 = new com.ss.android.ugc.aweme.share.MusicCardSharePanelListenerHelper$getMusicShareCallBack$1
            r0.<init>(r1)
            r7 = r21
            r9 = r1
            r11 = r5
            r12 = r0
            com.ss.android.ugc.aweme.share.LinkDefaultSharePackage r0 = r6.shareMiniLunaPackage(r7, r8, r9, r10, r11, r12)
            return r0
        La9:
            r0 = r10
            goto L88
        Lab:
            r14 = r10
            goto L65
        Lad:
            r4 = r10
            if (r5 == 0) goto Lb1
            goto L4e
        Lb1:
            r3 = r10
            if (r5 == 0) goto Lb5
            goto L54
        Lb5:
            r0 = r10
            goto L5a
        Lb7:
            r2 = r10
            goto L42
        Lb9:
            r3 = r10
        Lba:
            r2 = r10
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter.generateLunaSharePackage(com.ss.android.ugc.aweme.feed.model.Aweme, android.content.Context):com.ss.android.ugc.aweme.share.LinkDefaultSharePackage");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void doCommonTaskAfterShareComplete(java.lang.String r8, java.util.List<? extends com.ss.android.ugc.aweme.im.service.model.IMContact> r9) {
        /*
            r7 = this;
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onShareCompleteEvent() called, event.aid: "
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = ", this aweme.aid: "
            r1.append(r0)
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r7.videoItemParams
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            java.lang.String r0 = r0.getAid()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r4 = "BaseFeedImShareGuidePresenter"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r4, r0)
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r7.videoItemParams
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            r3 = 0
            if (r0 == 0) goto Lb4
            java.lang.String r0 = r0.getAid()
        L34:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r8)
            if (r0 == 0) goto Laf
            java.util.Set<java.lang.String> r0 = X.C1118880f75.LIZ
            r5 = 0
            if (r8 == 0) goto Lb2
            android.util.LruCache<java.lang.String, java.lang.Boolean> r0 = X.C1118880f75.LIZJ
            java.lang.Object r0 = r0.get(r8)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 == 0) goto Lb2
            boolean r6 = r0.booleanValue()
        L4d:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "hasShareSuccess "
            r1.append(r0)
            boolean r0 = r7.hasValidShareSuccess
            r1.append(r0)
            java.lang.String r0 = ", isBtnShow "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r4, r0)
            boolean r0 = r7.hasValidShareSuccess
            r2 = 1
            if (r0 != 0) goto La9
            if (r6 == 0) goto La9
            if (r9 == 0) goto L93
            int r0 = r9.size()
            if (r0 != r2) goto L93
            java.lang.Object r1 = r9.get(r5)
            com.ss.android.ugc.aweme.im.service.model.IMContact r1 = (com.ss.android.ugc.aweme.im.service.model.IMContact) r1
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.service.model.IMUser
            if (r0 == 0) goto Lb0
            com.ss.android.ugc.aweme.im.service.model.IMUser r1 = (com.ss.android.ugc.aweme.im.service.model.IMUser) r1
            if (r1 == 0) goto Lb0
            java.lang.String r1 = r1.getUid()
        L8b:
            java.lang.String r0 = r7.selfUid
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto La9
        L93:
            r7.hasValidShareSuccess = r2
            X.C1118880f75.LIZ(r8, r5)
            r7.resetIncentiveFrequencyControl()
            java.lang.String r0 = "share coin info success"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r4, r0)
            com.ss.android.ugc.aweme.task.core.api.ITaskService r1 = com.ss.android.ugc.aweme.task.core.impl.TaskServiceImpl.LJJII()
            java.lang.String r0 = "mole_share_video"
            r1.LJIIJ(r0, r3)
        La9:
            r7.hideWithAnimation(r2)
            r7.doSpecialTaskAfterShareComplete()
        Laf:
            return
        Lb0:
            r1 = r3
            goto L8b
        Lb2:
            r6 = 0
            goto L4d
        Lb4:
            r0 = r3
            goto L34
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter.doCommonTaskAfterShareComplete(java.lang.String, java.util.List):void");
    }

    public final void queryLastShareTarget(Function1<? super List<FastShareTarget>, Unit> successCallback, Function1<? super Throwable, Unit> errorCallback) {
        C1082790eAs c1082790eAs;
        String strLIZLLL;
        String strLIZIZ;
        String string;
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        Intrinsics.checkNotNullParameter(errorCallback, "errorCallback");
        try {
            string = C1754050vdY.LJ().LIZ.getString("key_last_share_target_info", null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.com8.leg3", "glasshtari", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJ(e);
        }
        if (string != null) {
            c1082790eAs = (C1082790eAs) GsonUtil.LJ(C1082790eAs.class, string);
        } else {
            c1082790eAs = null;
        }
        if (c1082790eAs == null || (((strLIZLLL = c1082790eAs.LIZLLL()) == null || strLIZLLL.length() == 0) && ((strLIZIZ = c1082790eAs.LIZIZ()) == null || strLIZIZ.length() == 0))) {
            querySharePanel(1, successCallback, errorCallback);
            return;
        }
        if (c1082790eAs.LIZJ() == 2) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(c1082790eAs.LIZIZ());
            if (conversationLJII != null && isValid(conversationLJII)) {
                successCallback.invoke(CollectionsKt__CollectionsKt.mutableListOf(C1846160y27.LIZ(ConversationExtKt.LLLF(conversationLJII))));
                return;
            } else {
                querySharePanel(1, successCallback, errorCallback);
                return;
            }
        }
        if (c1082790eAs.LIZJ() == 1) {
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZIZ = c1082790eAs.LIZLLL();
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LJ = "FeedImShareGuidePresenter-queryLastShareTarget";
            IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS259S0300000_36(this, (BaseFeedImShareGuidePresenter) successCallback, (Function1<? super List<FastShareTarget>, Unit>) errorCallback, (Function1<? super Throwable, Unit>) 6));
            return;
        }
        errorCallback.invoke(null);
    }

    private final void bindIncentiveBtnForSingle(List<FastShareTarget> list, C1105000ekh c1105000ekh) {
        trySetViewVisible(R.id.lpx);
        onLargeFont(new ALambdaS888S0100000_4(this, 277));
        View view = this.mIncentiveShareLayout;
        if (view != null) {
            view.setBackground(ContextCompat.getDrawable(view.getContext(), R.drawable.im_bg_feed_share_guide_bottom_bar_single));
        }
        modifyIncentiveLayoutParams(this.singleShareViewHeightPx);
        int i = 0;
        bindCoinIcon$default(this, false, 1, null);
        IMContact iMContact = list.get(0).LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('@');
        sb.append(C1729700v0H.LJIIL(iMContact));
        String strRelease = StringBuilderCache.release(sb);
        TextView textView = (TextView) getQuery().find(R.id._2___res_0x7f0abdeb).viewNullable();
        if (textView != null) {
            String strLIZIZ = c1105000ekh.LIZIZ();
            if (strLIZIZ == null) {
                strLIZIZ = C0FEA.LIZ(R.string.__res_0x7f113f9c);
            }
            int length = (strLIZIZ.length() - StringsKt__StringsKt.lastIndexOf$default((CharSequence) strLIZIZ, "}", 0, false, 6, (Object) null)) - 1;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(StringsKt__StringsJVMKt.replace$default(strLIZIZ, "{1}", strRelease, false, 4, (Object) null));
            TextPaint paint = textView.getPaint();
            Intrinsics.checkNotNullExpressionValue(paint, "getPaint(...)");
            AhaUtil.Companion.getClass();
            textView.setText(C21594819Wl.LIZ(spannableStringBuilder, paint, C1865690yXc.LIZ(207.0f), length).toString());
            textView.setVisibility(0);
        }
        ImageView imageView = (ImageView) getQuery().find(R.id.lo3).viewNullable();
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        View viewViewNullable = getQuery().find(R.id.apg).viewNullable();
        if (viewViewNullable != null) {
            if (!Intrinsics.areEqual(c1105000ekh.LIZ(), "single_v2")) {
                i = 8;
            }
            viewViewNullable.setVisibility(i);
        }
        View view2 = this.mLayout;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS6S0300000_4(this, c1105000ekh, iMContact, 41));
        }
        if (Intrinsics.areEqual(c1105000ekh.LIZ(), "single_v2")) {
            gradientAnimationForCoin(viewViewNullable);
        }
        onLargeFont(new ALambdaS932S0100000_48(this, 173));
    }

    public boolean shouldShow(VideoItemParams videoItemParams, String str) {
        String aid;
        String aid2;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        String aid3 = null;
        if (!shouldShowReverse(videoItemParams)) {
            C1D94 c1d94 = FeedImShareGuidePresenter.Companion;
            Aweme aweme = videoItemParams.getAweme();
            if (aweme != null) {
                aid2 = aweme.getAid();
            } else {
                aid2 = null;
            }
            c1d94.getClass();
            FeedImShareGuidePresenterV2.Companion.getClass();
            C1D94.LIZ(aid2, false, FeedImShareGuidePresenter.canModuleShowMap, FeedImShareGuidePresenterV2.canModuleShowMapV2);
            Object obj = FeedImShareGuideStatistics.LIZ;
            Aweme aweme2 = videoItemParams.getAweme();
            if (aweme2 != null) {
                aid3 = aweme2.getAid();
            }
            FeedImShareGuideStatistics.LIZ("hit_reverse", aid3, str, null, null, getClass().getSimpleName(), 24);
            return false;
        }
        if (!shouldShowAfterPriority(videoItemParams)) {
            Object obj2 = FeedImShareGuideStatistics.LIZ;
            Aweme aweme3 = videoItemParams.getAweme();
            if (aweme3 != null) {
                aid3 = aweme3.getAid();
            }
            FeedImShareGuideStatistics.LIZ("not_show_after_priority", aid3, str, null, null, getClass().getSimpleName(), 24);
            return false;
        }
        InterfaceC788720Uq3 priorityInterceptor = getPriorityInterceptor();
        if (priorityInterceptor != null && feedImShareGuidePriorityManager.LIZ(videoItemParams, priorityInterceptor)) {
            Object obj3 = FeedImShareGuideStatistics.LIZ;
            Aweme aweme4 = videoItemParams.getAweme();
            if (aweme4 != null) {
                aid3 = aweme4.getAid();
            }
            FeedImShareGuideStatistics.LIZ("priority_intercepted", aid3, str, null, null, getClass().getSimpleName(), 24);
            return false;
        }
        Companion.getClass();
        IMKevaConfig.Companion.getClass();
        if (C1750190vXK.LIZ().getFeedRecommendShareSwitch() == 0) {
            if (!C2253641D2p.LIZIZ.LJJJZ(videoItemParams.getAweme(), str) || !CollectionsKt___CollectionsKt.contains(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"like", "digg", "force_show"}), str)) {
                return true;
            }
            RelationLog.i("BaseFeedImShareGuidePresenter", "recommend tag show, so not show");
            Object obj4 = FeedImShareGuideStatistics.LIZ;
            Aweme aweme5 = videoItemParams.getAweme();
            if (aweme5 != null) {
                aid3 = aweme5.getAid();
            }
            FeedImShareGuideStatistics.LIZ("lower_priority", aid3, str, null, null, getClass().getSimpleName(), 24);
            return false;
        }
        C1D94 c1d942 = FeedImShareGuidePresenter.Companion;
        Aweme aweme6 = videoItemParams.getAweme();
        if (aweme6 != null) {
            aid = aweme6.getAid();
        } else {
            aid = null;
        }
        c1d942.getClass();
        FeedImShareGuidePresenterV2.Companion.getClass();
        C1D94.LIZ(aid, false, FeedImShareGuidePresenter.canModuleShowMap, FeedImShareGuidePresenterV2.canModuleShowMapV2);
        Object obj5 = FeedImShareGuideStatistics.LIZ;
        Aweme aweme7 = videoItemParams.getAweme();
        if (aweme7 != null) {
            aid3 = aweme7.getAid();
        }
        FeedImShareGuideStatistics.LIZ("share_closed", aid3, str, null, null, getClass().getSimpleName(), 24);
        return false;
    }

    public final void logCoinShareBtn(String str, String str2, String str3) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("event_type", str);
        if (str2 == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("style_type", str2);
        if (str3 == null) {
            str3 = "";
        }
        eventMapBuilderNewBuilder.appendParam("task_id", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("coin_share_video_bottom_btn", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter", "com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter", "logCoinShareBtn", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public final void enterChooseContactPanel(Context context, Aweme aweme, C1105000ekh c1105000ekh) {
        SharePackage aweme2;
        if (aweme == null) {
            return;
        }
        Set<String> set = C1118880f75.LIZ;
        C1118880f75.LIZ(aweme.getAid(), this.isIncentiveBtnShowing);
        String eventType = this.videoItemParams.getEventType();
        String str = c1105000ekh.LIZLLL;
        Context context2 = context;
        if (MusicCardExtKt.LIZIZ(aweme) && !MusicABTest.createIMusicABTestbyMonsterPlugin(false).isMusicCardShareAweme()) {
            aweme2 = generateLunaSharePackage(aweme, context2);
        } else {
            context2 = context2;
            aweme2 = ShareServiceImpl.LIZIZ().parseAweme(context2, aweme, 1, eventType, "coin_share_video_bottom_btn");
            FragmentBundleDataDelegateKt.put(aweme2.getExtras(), "incentive_coin_task_id", str);
        }
        ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getContactSelectPanelService().enterChooseContactForFeedMore(context2, aweme2, null, null, null, null, null, null, new ChooseMode.Button("分享"), false, false, null, null, null, false, false, null, false, null, false, false);
    }

    public final void querySharePanel(int i, Function1<? super List<FastShareTarget>, Unit> function1, Function1<? super Throwable, Unit> function12) {
        List<ChatRelation> listLIZLLL;
        ALambdaS125S0201000_36 aLambdaS125S0201000_36 = new ALambdaS125S0201000_36(i, (int) function1, (Function1<? super List<FastShareTarget>, Unit>) function12, (Function1<? super Throwable, Unit>) 2);
        if (Intrinsics.areEqual(IncentiveChatEntranceSetting.LIZ().LJI(), Boolean.TRUE) && IncentiveChatEntranceSetting.LIZIZ() && (listLIZLLL = C1855070yGU.LIZIZ.share().LIZLLL()) != null && listLIZLLL.size() >= i) {
            C1855070yGU.LIZIZ.share().LIZ(i, listLIZLLL).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS128S0100000_41((Function1) new ALambdaS485S0200000_12((Function0) aLambdaS125S0201000_36, (Function0<Unit>) function1, (Function1<? super List<FastShareTarget>, Unit>) 123), 22), new AConsumerS128S0100000_41((Function1) new ALambdaS907S0100000_23(aLambdaS125S0201000_36, (Function0<Unit>) 415), 22));
        } else {
            aLambdaS125S0201000_36.invoke();
        }
    }

    /* JADX WARN: Type inference failed for: r0v28, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r6v4, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r7v5, types: [T, kotlin.Unit] */
    public final void doShare(Context context, Aweme aweme, FastShareTarget fastShareTarget) {
        SharePackage aweme2;
        String aid;
        String str;
        Aweme aweme3;
        Aweme aweme4;
        String eventType = this.videoItemParams.getEventType();
        IMContact iMContact = fastShareTarget.LIZ;
        Aweme aweme5 = this.videoItemParams.getAweme();
        C1082860eAz c1082860eAz = new C1082860eAz();
        c1082860eAz.LIZ = aweme5;
        c1082860eAz.LIZIZ = iMContact;
        c1082860eAz.LIZJ = eventType;
        c1082860eAz.LIZLLL = "click_share_to_friend";
        String uid = "";
        c1082860eAz.LJFF = "";
        Map<String, String> mapLIZIZ = C21621719cq.LIZIZ(c1082860eAz);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(new C03CW(aweme, eventType));
        TrackerAttributionWrapper.LJFF("share_video", mapLIZIZ, listListOf, "com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter", "com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter", "doShare", "(Landroid/content/Context;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/im/feedguide/FastShareTarget;)V");
        if (MusicCardExtKt.LIZIZ(aweme) && !MusicABTest.createIMusicABTestbyMonsterPlugin(false).isMusicCardShareAweme()) {
            aweme2 = generateLunaSharePackage(aweme, context);
            if (aweme2 == null) {
                return;
            }
        } else {
            aweme2 = ShareServiceImpl.LIZIZ().parseAweme(context, aweme, 1, eventType, "click_share_to_friend");
        }
        C1744080vNT.LJI(aweme, aweme2, LinkScene.OUT_SHARE);
        CallScope callScope2 = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope2.getHasMatched()) {
            callScope2.getCallResult().value = Unit.INSTANCE;
        }
        callScope2.getCallResult();
        Intrinsics.checkNotNull(eventType);
        doRealShare(context, aweme, iMContact, eventType, "click_share_to_friend", aweme2);
        tryMobFeedButtonClick();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
        eventMapBuilderNewBuilder.appendParam("author_id", this.videoItemParams.getAweme().getAuthorUid());
        Aweme aweme6 = this.videoItemParams.getAweme();
        Intrinsics.checkNotNullExpressionValue(aweme6, "getAweme(...)");
        eventMapBuilderNewBuilder.appendParam("group_id", aidSafe(aweme6));
        eventMapBuilderNewBuilder.appendParam("click_type", "friend");
        String aid2 = null;
        if (this.isPitayaPullForce) {
            str = "2";
        } else {
            String str2 = this.currentAwemeId;
            VideoItemParams videoItemParams = this.videoItemParams;
            if (videoItemParams != null && (aweme3 = videoItemParams.getAweme()) != null) {
                aid = aweme3.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(str2, aid)) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
        }
        eventMapBuilderNewBuilder.appendParam("is_pitaya_pull", str);
        String str3 = this.currentAwemeId;
        VideoItemParams videoItemParams2 = this.videoItemParams;
        if (videoItemParams2 != null && (aweme4 = videoItemParams2.getAweme()) != null) {
            aid2 = aweme4.getAid();
        }
        if (Intrinsics.areEqual(str3, aid2) && IMExtensionsKt.isNonNullOrEmpty(this.pitayaTraceId)) {
            eventMapBuilderNewBuilder.appendParam("pitaya_trace_id", this.pitayaTraceId);
        }
        if (isGroupChat(iMContact)) {
            eventMapBuilderNewBuilder.appendParam("chat_type", "group");
            eventMapBuilderNewBuilder.appendParam("to_conversation_id", iMContact.getSingleId());
        } else {
            eventMapBuilderNewBuilder.appendParam("chat_type", "private");
            if (iMContact instanceof IMUser) {
                uid = ((IMUser) iMContact).getUid();
            }
            eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
            if (C098S.LIZIZ(this.isImContactActive)) {
                eventMapBuilderNewBuilder.appendParam("is_online", ProfileManager.VERSION);
            }
        }
        Boolean boolLIZIZ = fastShareTarget.LIZIZ();
        if (boolLIZIZ != null) {
            eventMapBuilderNewBuilder.appendParam("is_red_packet_show", boolLIZIZ.booleanValue() ? 1 : 0);
            eventMapBuilderNewBuilder.appendParam("is_invite_user", Intrinsics.areEqual(fastShareTarget.LIZJ(), Boolean.TRUE) ? 1 : 0);
        }
        CallScope callScope3 = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope3.getHasMatched()) {
            callScope3.getCallResult().value = Unit.INSTANCE;
        }
        callScope3.getCallResult();
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        addMobParam(eventMapBuilderNewBuilder);
        TrackerAttributionWrapper.LJFF("share_to_friend_section_click", eventMapBuilderNewBuilder.builder(), listListOf, "com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter", "com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter", "doShare", "(Landroid/content/Context;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/im/feedguide/FastShareTarget;)V");
    }

    public static /* synthetic */ void bindCoinIcon$default(BaseFeedImShareGuidePresenter baseFeedImShareGuidePresenter, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                z = true;
            }
            baseFeedImShareGuidePresenter.bindCoinIcon(z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: bindCoinIcon");
    }

    public final void doShareIncentiveBtn(Context context, Aweme aweme, IMContact iMContact, String str) {
        SharePackage aweme2;
        String str2 = str;
        if (aweme == null) {
            return;
        }
        Set<String> set = C1118880f75.LIZ;
        C1118880f75.LIZ(this.videoItemParams.getAweme().getAid(), this.isIncentiveBtnShowing);
        C1118880f75.LIZIZ = this.isIncentiveBtnShowing;
        String eventType = this.videoItemParams.getEventType();
        if (MusicCardExtKt.LIZIZ(aweme) && !MusicABTest.createIMusicABTestbyMonsterPlugin(false).isMusicCardShareAweme()) {
            aweme2 = generateLunaSharePackage(aweme, context);
            if (aweme2 == null) {
                return;
            }
        } else {
            aweme2 = ShareServiceImpl.LIZIZ().parseAweme(context, aweme, 1, eventType, "coin_share_video_bottom_btn");
            Bundle extras = aweme2.getExtras();
            if (str2 == null) {
                str2 = "";
            }
            extras.putString("incentive_coin_task_id", str2);
        }
        Intrinsics.checkNotNull(eventType);
        doRealShare(context, aweme, iMContact, eventType, "coin_share_video_bottom_btn", aweme2);
    }

    private final void doRealShare(Context context, Aweme aweme, IMContact iMContact, String str, String str2, SharePackage sharePackage) {
        if (aweme == null) {
            return;
        }
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        LegacyLoggerKt.LJII(sharePackage, "", CollectionsKt__CollectionsKt.mutableListOf(iMContact));
        C580120MiN.LIZIZ(sharePackage, string, CollectionsKt__CollectionsKt.mutableListOf(iMContact));
        C1845760y1T.LJFF(CollectionsKt__CollectionsJVMKt.listOf(iMContact), null, sharePackage, null, new SimpleImShareCallback() { // from class: com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter.doRealShare.1
            @Override // com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback, com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
            public void onShareComplete(SharePackage sharePackage2, List<? extends IMContact> contractList) {
                Intrinsics.checkNotNullParameter(contractList, "contractList");
                IMLog.LIZIZ("BaseFeedImShareGuidePresenter", "doShare success");
                BaseFeedImShareGuidePresenter.this.hideWithAnimation(true);
            }
        }, C1845850y1c.LIZ(context, aweme.getAid(), aweme, sharePackage));
    }
}
