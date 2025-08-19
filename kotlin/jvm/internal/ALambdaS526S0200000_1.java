package kotlin.jvm.internal;

import X.AnonymousClass0418;
import X.AnonymousClass0438;
import X.C03B7;
import X.C03WT;
import X.C04CA;
import X.C04CE;
import X.C04CP;
import X.C04CS;
import X.C083V;
import X.C1008003q7;
import X.C1030803tn;
import X.C1031903ty;
import X.C1033403uD;
import X.C1037303uq;
import X.C1040703vO;
import X.C1044620dBJ;
import X.C1050003wt;
import X.C14HE;
import X.C2322608wf;
import X.C8148030d;
import X.C918503bg;
import X.C951803h3;
import X.C975103ko;
import X.C999603ol;
import X.InterfaceC1028803tT;
import X.InterfaceC1107320eoR;
import X.InterfaceC1107450eoe;
import X.InterfaceC1107500eoj;
import X.InterfaceC1659530tB6;
import X.InterfaceC904803Yt;
import X.InterfaceC904903Yu;
import X.InterpolatorC300840Bjz;
import Y.AObserverS235S0100000_1;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Vibrator;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.ViewModelStoreOwner;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.soloktv.view.SoloKtvMusicTimeInfoBar;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.contactsKit.internal.AutoGrantUidPermissionHelper;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.network.header.sampling.v2.HeaderSamplingRequestSystem;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.AniType;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarImageView;
import com.ss.android.ugc.aweme.commercialize.service.RifleAdPreloadServiceImpl;
import com.ss.android.ugc.aweme.dislike.component.FeedDislikeRevocableComponent;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.face2face.v2.BaseF2FUserViewHolder;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.EntStyle;
import com.ss.android.ugc.aweme.feed.danmaku.presenter.DanEntStyle3Presenter;
import com.ss.android.ugc.aweme.feed.danmaku.presenter.DanPrivilegePresenterNew;
import com.ss.android.ugc.aweme.feed.danmaku.uimodule.DanEntStyle3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameFromResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameParam;
import com.ss.android.ugc.aweme.feed.model.FeedPausePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBaseParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBufferingParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayFailedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayPrepareParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayReadyParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayStopParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayingParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekEndParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekStartParam;
import com.ss.android.ugc.aweme.feed.model.FeedSpeedChangedParam;
import com.ss.android.ugc.aweme.feed.model.FeedSubtitleInfoParam;
import com.ss.android.ugc.aweme.feed.model.FeedTryPreRenderParam;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.ontimevideo.AntiAddictionOnTimeVideoComponent;
import com.ss.android.ugc.aweme.feed.plato.business.search.longbar.component.SearchLongBarComponent;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feedliveshare.player.FeedShareContinuePlayComponent;
import com.ss.android.ugc.aweme.feedliveshare.ui.FeedShareFragment;
import com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent;
import com.ss.android.ugc.aweme.homepage.tab.ui.bottom.MainBottomTabViewNew;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.legoImp.task.CJHandoverTask;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.pad_impl.feed.PadHomeTab;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.card.SearchAiOriginalCommentListCard;
import com.ss.android.ugc.aweme.search.card.ClickToLoadMoreCard;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.campaign.api.coin.bean.CoinCountDownTask;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.coin.alienation.activate.ActivateBusinessOwner;
import com.ss.android.ugc.campaign.coin.alienation.core.business.BusinessStateManager;
import com.ss.android.ugc.campaign.coin.alienation.new_pendant_style.NewPendantStyleUIHandler;
import com.ss.android.ugc.campaign.coin.alienation.new_pendant_style.NewPendantUIBusinessOwner;
import com.ss.android.ugc.campaign.coin.newpendant.MutliScenceManager;
import com.ss.android.ugc.campaign.coin.pendant.CoinAnimatorHelper;
import com.ss.android.ugc.campaign.coin.pendant.CoinPendantManager;
import com.ss.android.ugc.campaign.coin.pendant.CoinPendantView;
import com.ss.android.ugc.campaign.coin.pendant.CoinTempStateManager;
import com.ss.android.ugc.campaign.coin.ui.StrokeTextView;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.aweme.MusicCardInfo;
import com.tt.miniapphost.ad.ctrl.draw.AdInfoData;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS526S0200000_1;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes12.dex */
public class ALambdaS526S0200000_1 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS526S0200000_1(C03B7 c03b7, Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.l1 = c03b7;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS526S0200000_1(InterfaceC904803Yt interfaceC904803Yt, VideoItemParams videoItemParams, int i) {
        super(0);
        this.$t = i;
        this.l1 = interfaceC904803Yt;
        this.l0 = videoItemParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS526S0200000_1(InterfaceC1659530tB6 interfaceC1659530tB6, FeedDislikeRevocableComponent feedDislikeRevocableComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC1659530tB6;
        this.l1 = feedDislikeRevocableComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS526S0200000_1(InterfaceC1659530tB6 interfaceC1659530tB6, FeedShareContinuePlayComponent feedShareContinuePlayComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC1659530tB6;
        this.l1 = feedShareContinuePlayComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS526S0200000_1(ValueAnimator valueAnimator, C1050003wt c1050003wt, int i) {
        super(0);
        this.$t = i;
        this.l0 = valueAnimator;
        this.l1 = c1050003wt;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS526S0200000_1(Context context, SoloKtvMusicTimeInfoBar soloKtvMusicTimeInfoBar, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = soloKtvMusicTimeInfoBar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS526S0200000_1(Context context, Context context2, Function1<? super View, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l0 = context;
        this.l1 = context2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS526S0200000_1(LayoutInflater layoutInflater, ViewGroup viewGroup, int i) {
        super(0);
        this.$t = i;
        this.l1 = layoutInflater;
        this.l0 = viewGroup;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS526S0200000_1(View view, AnonymousClass0418 anonymousClass0418, int i) {
        super(0);
        this.$t = i;
        this.l1 = view;
        this.l0 = anonymousClass0418;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS526S0200000_1(View view, ValueAnimator valueAnimator, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = valueAnimator;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS526S0200000_1(View view, View view2, int i) {
        super(0);
        this.$t = i;
        this.l1 = view;
        this.l0 = view2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS526S0200000_1(View view, BaseF2FUserViewHolder baseF2FUserViewHolder, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = baseF2FUserViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS526S0200000_1(ViewGroup viewGroup, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = viewGroup;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS526S0200000_1(ViewGroup viewGroup, AdInfoData adInfoData, int i) {
        super(0);
        this.$t = i;
        this.l1 = viewGroup;
        this.l0 = adInfoData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS526S0200000_1(FragmentActivity fragmentActivity, MutliScenceManager mutliScenceManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = fragmentActivity;
        this.l1 = mutliScenceManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS526S0200000_1(LifecycleOwner lifecycleOwner, Function1 function1, int i) {
        super(0);
        this.$t = i;
        this.l1 = lifecycleOwner;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS526S0200000_1(LottieAnimationView lottieAnimationView, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = lottieAnimationView;
        this.l0 = view;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS526S0200000_1(com.airbnb.lottie.LottieAnimationView r3, com.airbnb.lottie.LottieAnimationView r4, kotlin.jvm.functions.Function0<kotlin.Unit> r5) {
        /*
            r2 = this;
            r2.$t = r5
            int r5 = 55 - r5
            if (r5 == 0) goto L10
            r1 = r2
            r1.l1 = r3
            r1.l0 = r4
            r0 = 0
        Lc:
            r1.<init>(r0)
            return
        L10:
            r1 = r2
            r1.l0 = r3
            r1.l1 = r4
            r0 = 0
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS526S0200000_1.<init>(com.airbnb.lottie.LottieAnimationView, kotlin.jvm.functions.Function0, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS526S0200000_1(DuxTextView duxTextView, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = duxTextView;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS526S0200000_1(HeaderSamplingRequestSystem headerSamplingRequestSystem, Ref.ObjectRef objectRef, int i) {
        super(0);
        this.$t = i;
        this.l1 = headerSamplingRequestSystem;
        this.l0 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS526S0200000_1(RifleAdPreloadServiceImpl rifleAdPreloadServiceImpl, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = rifleAdPreloadServiceImpl;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS526S0200000_1(Aweme aweme, SearchLongBarComponent searchLongBarComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = aweme;
        this.l1 = searchLongBarComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS526S0200000_1(AntiAddictionOnTimeVideoComponent antiAddictionOnTimeVideoComponent, Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.l1 = antiAddictionOnTimeVideoComponent;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS526S0200000_1(MainBottomTabViewNew mainBottomTabViewNew, C951803h3 c951803h3, int i) {
        super(0);
        this.$t = i;
        this.l1 = mainBottomTabViewNew;
        this.l0 = c951803h3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS526S0200000_1(CJHandoverTask cJHandoverTask, FragmentActivity fragmentActivity, int i) {
        super(0);
        this.$t = i;
        this.l1 = cJHandoverTask;
        this.l0 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS526S0200000_1(ActivateBusinessOwner activateBusinessOwner, C1033403uD c1033403uD, int i) {
        super(0);
        this.$t = i;
        this.l1 = activateBusinessOwner;
        this.l0 = c1033403uD;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS526S0200000_1(BusinessStateManager businessStateManager, BusinessStateManager businessStateManager2, HashSet<CoinPendantView> hashSet) {
        super(0);
        this.$t = hashSet;
        this.l1 = businessStateManager;
        this.l0 = businessStateManager2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS526S0200000_1(NewPendantUIBusinessOwner newPendantUIBusinessOwner, C1033403uD c1033403uD, int i) {
        super(0);
        this.$t = i;
        this.l1 = newPendantUIBusinessOwner;
        this.l0 = c1033403uD;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS526S0200000_1(MutliScenceManager mutliScenceManager, CoinPendantView coinPendantView, int i) {
        super(0);
        this.$t = i;
        this.l1 = mutliScenceManager;
        this.l0 = coinPendantView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS526S0200000_1(CachalotContext cachalotContext, SearchAiOriginalCommentListCard searchAiOriginalCommentListCard, int i) {
        super(0);
        this.$t = i;
        this.l0 = cachalotContext;
        this.l1 = searchAiOriginalCommentListCard;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS526S0200000_1(CachalotContext cachalotContext, ClickToLoadMoreCard clickToLoadMoreCard, int i) {
        super(0);
        this.$t = i;
        this.l0 = cachalotContext;
        this.l1 = clickToLoadMoreCard;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS526S0200000_1(Integer num, Integer num2, int i) {
        super(0);
        this.$t = i;
        this.l1 = num;
        this.l0 = num2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS526S0200000_1(Long l, Long l2, int i) {
        super(0);
        this.$t = i;
        this.l1 = l;
        this.l0 = l2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS526S0200000_1(HashMap map, HashMap<String, Object> map2, C03B7 c03b7) {
        super(0);
        this.$t = c03b7;
        this.l0 = map;
        this.l1 = map2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS526S0200000_1(List list, JSONArray jSONArray, int i) {
        super(0);
        this.$t = i;
        this.l0 = list;
        this.l1 = jSONArray;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS526S0200000_1(Map.Entry entry, Map.Entry<String, Integer> entry2, PadHomeTab padHomeTab) {
        super(0);
        this.$t = padHomeTab;
        this.l0 = entry;
        this.l1 = entry2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS526S0200000_1(Map map, Map<String, String> map2, C03B7 c03b7) {
        super(0);
        this.$t = c03b7;
        this.l0 = map;
        this.l1 = map2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS526S0200000_1(Map map, Map<Object, Object> map2, Object obj) {
        super(0);
        this.$t = obj;
        this.l1 = map;
        this.l0 = map2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS526S0200000_1(Map map, Map map2, int i) {
        super(0);
        this.$t = i;
        this.l0 = map;
        this.l1 = map2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS526S0200000_1(Function0 function0, Function0<Unit> function02, CoinAnimatorHelper coinAnimatorHelper) {
        super(0);
        this.$t = coinAnimatorHelper;
        this.l0 = function0;
        this.l1 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS526S0200000_1(Function0 function0, Object obj, Class<Object> cls) {
        super(0);
        this.$t = cls;
        this.l0 = function0;
        this.l1 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS526S0200000_1(Function0 function0, Function0<Boolean> function02, Function1<? super Function1<? super Integer, Integer>, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l1 = function0;
        this.l0 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS526S0200000_1(Function1 function1, Function1<? super Map<String, ? extends Object>, Unit> function12, Map<String, ? extends Object> map) {
        super(0);
        this.$t = map;
        this.l0 = function1;
        this.l1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS526S0200000_1(Function1 function1, Function1<? super Function1<? super String, String>, Unit> function12, Ref.ObjectRef<String> objectRef) {
        super(0);
        this.$t = objectRef;
        this.l0 = function1;
        this.l1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS526S0200000_1(Ref.IntRef intRef, Ref.IntRef intRef2, int i) {
        super(0);
        this.$t = i;
        this.l1 = intRef;
        this.l0 = intRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS526S0200000_1(Ref.ObjectRef objectRef, Ref.ObjectRef<Disposable> objectRef2, Ref.ObjectRef<Disposable> objectRef3) {
        super(0);
        this.$t = objectRef3;
        this.l0 = objectRef;
        this.l1 = objectRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS526S0200000_1(JSONObject jSONObject, JSONArray jSONArray, int i) {
        super(0);
        this.$t = i;
        this.l0 = jSONObject;
        this.l1 = jSONArray;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS526S0200000_1(JSONObject jSONObject, JSONObject jSONObject2, int i) {
        super(0);
        this.$t = i;
        this.l0 = jSONObject;
        this.l1 = jSONObject2;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            case 20:
                return invoke$20(this);
            case 21:
                return invoke$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this);
            case 24:
                return invoke$24(this);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this);
            case 26:
                return invoke$26(this);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this);
            case 28:
                return invoke$28(this);
            case 29:
                return invoke$29(this);
            case 30:
                return invoke$30(this);
            case 31:
                return invoke$31(this);
            case 32:
                return invoke$32(this);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this);
            case 40:
                return invoke$40(this);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this);
            case 48:
                return invoke$48(this);
            case 49:
                return invoke$49(this);
            case 50:
                return invoke$50(this);
            case 51:
                return invoke$51(this);
            case 52:
                return invoke$52(this);
            case 53:
                return invoke$53(this);
            case 54:
                return invoke$54(this);
            case 55:
                return invoke$55(this);
            case 56:
                return invoke$56(this);
            case 57:
                return invoke$57(this);
            case 58:
                return invoke$58(this);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this);
            case 60:
                return invoke$60(this);
            case 61:
                return invoke$61(this);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this);
            case 64:
                return invoke$64(this);
            case 65:
                return invoke$65(this);
            case 66:
                return invoke$66(this);
            case 67:
                return invoke$67(this);
            case 68:
                return invoke$68(this);
            case 69:
                return invoke$69(this);
            case 70:
                return invoke$70(this);
            case 71:
                return invoke$71(this);
            default:
                return null;
        }
    }

    public static final Object invoke$11(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        return ((Map) aLambdaS526S0200000_1.l1).get(aLambdaS526S0200000_1.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        Function1 function1 = (Function1) aLambdaS526S0200000_1.l0;
        if (function1 != null) {
            function1.invoke((Map) aLambdaS526S0200000_1.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        return ((JSONObject) aLambdaS526S0200000_1.l0).put("recent_live_info", (JSONArray) aLambdaS526S0200000_1.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        final InterfaceC1659530tB6 interfaceC1659530tB6 = (InterfaceC1659530tB6) aLambdaS526S0200000_1.l0;
        final FeedShareContinuePlayComponent feedShareContinuePlayComponent = (FeedShareContinuePlayComponent) aLambdaS526S0200000_1.l1;
        return new FeedPlayContextObserver() { // from class: X.0mNe
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
            public final long getFeedPlayerContextFlags() {
                return FeedPlayContextObserver.D0;
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Ao(FeedFirstFrameFromResumeParam feedFirstFrameFromResumeParam) {
                FeedPlayContextObserver.DefaultImpls.onRenderFirstFrameFromResume(this, feedFirstFrameFromResumeParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void LI(FeedPausePlayParam feedPausePlayParam) {
                FeedPlayContextObserver.DefaultImpls.onPausePlay(this, feedPausePlayParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void LLLJ(FeedPlayReadyParam feedPlayReadyParam) {
                FeedPlayContextObserver.DefaultImpls.onRenderReady(this, feedPlayReadyParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Na(FeedResumePlayParam feedResumePlayParam) {
                FeedPlayContextObserver.DefaultImpls.onResumePlay(this, feedResumePlayParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Pz(FeedPlayProgressParam feedPlayProgressParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void cI(FeedPlayFailedParam feedPlayFailedParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayFailed(this, feedPlayFailedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void eN(FeedPlayingParam feedPlayingParam) {
                FeedPlayContextObserver.DefaultImpls.onPlaying(this, feedPlayingParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void ip(FeedPlayCompletedParam feedPlayCompletedParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayCompleted(this, feedPlayCompletedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void j9(FeedFirstFrameParam feedFirstFrameParam) {
                FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, feedFirstFrameParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void k4(FeedPlayBaseParam feedPlayBaseParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayRelease(this, feedPlayBaseParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void nj(FeedPlayBufferingParam feedPlayBufferingParam) {
                FeedPlayContextObserver.DefaultImpls.onBuffering(this, feedPlayBufferingParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void nm(FeedPlayCompletedParam feedPlayCompletedParam) {
                FeedPlayContextObserver.DefaultImpls.beforeNotifyCompletedPlay(this, feedPlayCompletedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onSpeedChanged(FeedSpeedChangedParam feedSpeedChangedParam) {
                FeedPlayContextObserver.DefaultImpls.onSpeedChanged(this, feedSpeedChangedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void pz(FeedPlayCompletedParam feedPlayCompletedParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayCompletedFirst(this, feedPlayCompletedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void qe(FeedPlayPrepareParam feedPlayPrepareParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayPrepare(this, feedPlayPrepareParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void wm(FeedResumeParam feedResumeParam) {
                FeedPlayContextObserver.DefaultImpls.onResumeByUser(this, feedResumeParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void yF(boolean z) {
                FeedPlayContextObserver.DefaultImpls.onHandlePlay(this, z);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void I1(FeedTryPreRenderParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void In(FeedPlayReadyParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Ks(FeedSeekStartParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void OG(FeedPlayReadyParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void PJ(FeedSeekEndParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void SL(FeedSubtitleInfoParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void a4(FeedPlayStopParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void yD(FeedResumePlayParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void VC(FeedPlayProgressParam param, String str) {
                Integer numValueOf;
                String aid;
                String aid2;
                Intrinsics.checkNotNullParameter(param, "param");
                if (interfaceC1659530tB6.getFragmentP() instanceof FeedShareFragment) {
                    Aweme currentAweme = feedShareContinuePlayComponent.getCurrentAweme();
                    Integer numValueOf2 = null;
                    if (currentAweme != null) {
                        numValueOf = Integer.valueOf(currentAweme.getAwemeType());
                    } else {
                        numValueOf = null;
                    }
                    if (C10LK.LJII(numValueOf)) {
                        Aweme currentAweme2 = feedShareContinuePlayComponent.getCurrentAweme();
                        if (currentAweme2 != null) {
                            aid = currentAweme2.getAid();
                        } else {
                            aid = null;
                        }
                        if (TextUtils.equals(str, aid)) {
                            AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
                            Aweme currentAweme3 = feedShareContinuePlayComponent.getCurrentAweme();
                            if (currentAweme3 != null) {
                                aid2 = currentAweme3.getAid();
                            } else {
                                aid2 = null;
                            }
                            Aweme currentAweme4 = feedShareContinuePlayComponent.getCurrentAweme();
                            if (currentAweme4 != null) {
                                numValueOf2 = Integer.valueOf(currentAweme4.getAwemeType());
                            }
                            AnonymousClass1477.LJIILJJIL((int) param.LJ(), numValueOf2, aid2);
                        }
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
                Intrinsics.checkNotNullParameter(param, "param");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        ((BusinessStateManager) aLambdaS526S0200000_1.l1).LJI.add((InterfaceC1107320eoR) aLambdaS526S0200000_1.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        ((BusinessStateManager) aLambdaS526S0200000_1.l1).LJI.remove((InterfaceC1107320eoR) aLambdaS526S0200000_1.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        Function1 function1 = (Function1) aLambdaS526S0200000_1.l0;
        Map map = (Map) aLambdaS526S0200000_1.l1;
        Intrinsics.checkNotNull(map, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>{ com.bytedance.salamander.anniex.CompactApiLogReportAppLogKt.IReportAppLogMethodResponse }");
        function1.invoke(map);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        ((Function1) aLambdaS526S0200000_1.l0).invoke(new ALambdaS885S0100000_1((Ref.ObjectRef) aLambdaS526S0200000_1.l1, (Ref.ObjectRef<Effect>) 42));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$25(kotlin.jvm.internal.ALambdaS526S0200000_1 r2) {
        /*
            java.lang.Object r0 = r2.l1
            androidx.fragment.app.Fragment r0 = (androidx.fragment.app.Fragment) r0
            X.10ry r1 = X.C840903Ae.LIZ(r0)
            if (r1 == 0) goto L1a
            java.lang.Object r0 = r2.l0
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            boolean r1 = r1.Yk1(r0)
            r0 = 1
            if (r1 != r0) goto L1a
        L15:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L1a:
            r0 = 0
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS526S0200000_1.invoke$25(kotlin.jvm.internal.ALambdaS526S0200000_1):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        InterfaceC904903Yu interfaceC904903YuLJ = ((InterfaceC904803Yt) aLambdaS526S0200000_1.l1).LJ();
        if (interfaceC904903YuLJ != null) {
            interfaceC904903YuLJ.LIZ((VideoItemParams) aLambdaS526S0200000_1.l0);
            return null;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        InterfaceC904903Yu interfaceC904903Yu = ((C918503bg) aLambdaS526S0200000_1.l1).LJ;
        if (interfaceC904903Yu != null) {
            interfaceC904903Yu.LIZ((VideoItemParams) aLambdaS526S0200000_1.l0);
            return null;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS526S0200000_1 aLambdaS526S0200000_1) throws JSONException {
        ((JSONObject) aLambdaS526S0200000_1.l0).put("feed_single_feature", (JSONObject) aLambdaS526S0200000_1.l1);
        C8148030d.LIZ("feed_single_feature");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS526S0200000_1 aLambdaS526S0200000_1) throws JSONException {
        ((JSONObject) aLambdaS526S0200000_1.l0).put("feed_item_feature_sequence", (JSONArray) aLambdaS526S0200000_1.l1);
        C8148030d.LIZ("feed_item_feature_sequence");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        C999603ol c999603ol = ((MPFBottomTabComponent) aLambdaS526S0200000_1.l1).q;
        if (c999603ol != null) {
            c999603ol.KY((C951803h3) aLambdaS526S0200000_1.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        Disposable disposable = (Disposable) ((Ref.ObjectRef) aLambdaS526S0200000_1.l0).element;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = (Disposable) ((Ref.ObjectRef) aLambdaS526S0200000_1.l1).element;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS526S0200000_1 aLambdaS526S0200000_1) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate((LayoutInflater) aLambdaS526S0200000_1.l1, R.layout.__res_0x7f0d0549, (ViewGroup) aLambdaS526S0200000_1.l0, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(((CachalotContext) aLambdaS526S0200000_1.l0).LIZJ), R.layout.__res_0x7f0d2ee1, ((SearchAiOriginalCommentListCard) aLambdaS526S0200000_1.l1).e, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(((CachalotContext) aLambdaS526S0200000_1.l0).LIZJ), R.layout.__res_0x7f0d161a, ((ClickToLoadMoreCard) aLambdaS526S0200000_1.l1).e, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        ViewModelStoreOwner viewModelStoreOwner = (ViewModelStoreOwner) ((Function0) aLambdaS526S0200000_1.l0).invoke();
        if (viewModelStoreOwner != null) {
            return new ViewModelProvider(viewModelStoreOwner).get((Class) aLambdaS526S0200000_1.l1);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        UIUtils.setViewVisibility((LottieAnimationView) aLambdaS526S0200000_1.l0, 8);
        ((Function0) aLambdaS526S0200000_1.l1).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        UIUtils.setViewVisibility((LottieAnimationView) aLambdaS526S0200000_1.l1, 0);
        UIUtils.setViewVisibility((View) aLambdaS526S0200000_1.l0, 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        Function0 function0 = (Function0) aLambdaS526S0200000_1.l0;
        if (function0 != null) {
            function0.invoke();
        }
        CampaignLogger.INSTANCE.i("CoinAnimatorHelper", "onHideBubbleWithAnimation playBubbleAnimator onAnimStart");
        CoinPendantView coinPendantView = ((CoinAnimatorHelper) aLambdaS526S0200000_1.l1).r;
        if (coinPendantView != null) {
            coinPendantView.LJIJJ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        CampaignLogger.INSTANCE.i("CoinAnimatorHelper", "onShowBubbleWithAnimation playBubbleAnimator onAnimEnd");
        CoinPendantView coinPendantView = ((CoinAnimatorHelper) aLambdaS526S0200000_1.l1).r;
        if (coinPendantView != null) {
            coinPendantView.LJIJJ();
        }
        Function0 function0 = (Function0) aLambdaS526S0200000_1.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        ((Function1) aLambdaS526S0200000_1.l1).invoke(AnonymousClass0438.LIZ(400, "ad", 400, (Context) aLambdaS526S0200000_1.l0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        ((ArrayList) AutoGrantUidPermissionHelper.LIZ).add(new C03WT((LifecycleOwner) aLambdaS526S0200000_1.l1, (Function1) aLambdaS526S0200000_1.l0, AFLambdaS353S0000000_1.get$arr$(24)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportNextPredictStats category: ");
        sb.append((JSONObject) aLambdaS526S0200000_1.l0);
        sb.append(", metrics: ");
        sb.append((JSONObject) aLambdaS526S0200000_1.l1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("biz=");
        sb.append((List) aLambdaS526S0200000_1.l0);
        sb.append(", logBtmList=");
        sb.append((JSONArray) aLambdaS526S0200000_1.l1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCheckServerVersionSuccess:requestMap:");
        sb.append((Map) aLambdaS526S0200000_1.l0);
        sb.append(" responseMap:");
        sb.append((Map) aLambdaS526S0200000_1.l1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        Map map = (Map) aLambdaS526S0200000_1.l0;
        C03B7 c03b7 = (C03B7) aLambdaS526S0200000_1.l1;
        for (Map.Entry entry : map.entrySet()) {
            c03b7.LIZJ(entry.getValue(), (String) entry.getKey(), false, "default");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        HashMap map = (HashMap) aLambdaS526S0200000_1.l0;
        C03B7 c03b7 = (C03B7) aLambdaS526S0200000_1.l1;
        for (Map.Entry entry : map.entrySet()) {
            c03b7.LIZJ(entry.getValue(), (String) entry.getKey(), false, "default");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        if (((Boolean) ((Function0) aLambdaS526S0200000_1.l1).invoke()).booleanValue()) {
            ((Function1) aLambdaS526S0200000_1.l0).invoke(AFLambdaS353S0000000_1.get$arr$(46));
        } else {
            ((Function1) aLambdaS526S0200000_1.l0).invoke(AFLambdaS353S0000000_1.get$arr$(47));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        HeaderSamplingRequestSystem headerSamplingRequestSystem = (HeaderSamplingRequestSystem) aLambdaS526S0200000_1.l1;
        String str = (String) ((Pair) ((Ref.ObjectRef) aLambdaS526S0200000_1.l0).element).getFirst();
        int iIntValue = ((Number) ((Pair) ((Ref.ObjectRef) aLambdaS526S0200000_1.l0).element).getSecond()).intValue();
        headerSamplingRequestSystem.getClass();
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("header_sampling", HeaderSamplingRequestSystem.LJI(iIntValue, str)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        View view = (View) aLambdaS526S0200000_1.l1;
        Intrinsics.checkNotNull(view);
        C1008003q7.LIZ(view);
        AnonymousClass0418 anonymousClass0418 = (AnonymousClass0418) aLambdaS526S0200000_1.l0;
        View view2 = (View) aLambdaS526S0200000_1.l1;
        Object tag = view2.getTag();
        Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.String");
        anonymousClass0418.LIZ(view2, (String) tag);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        if (((Boolean) ((Function0) aLambdaS526S0200000_1.l1).invoke()).booleanValue()) {
            return Boolean.FALSE;
        }
        if (((Boolean) ((Function0) aLambdaS526S0200000_1.l0).invoke()).booleanValue()) {
            return Boolean.FALSE;
        }
        return Boolean.TRUE;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [T, android.graphics.Bitmap, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        ?? Com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(((View) aLambdaS526S0200000_1.l1).getWidth(), ((View) aLambdaS526S0200000_1.l1).getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(Com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        ((View) aLambdaS526S0200000_1.l1).draw(new Canvas(Com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
        ((Ref.ObjectRef) aLambdaS526S0200000_1.l0).element = Com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        try {
            ((RifleAdPreloadServiceImpl) aLambdaS526S0200000_1.l1).LJI((Context) aLambdaS526S0200000_1.l0);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.se.RifleAdPreloadServiceImpl$getContainerLoadingView$1$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        Fragment fragmentP = ((InterfaceC1659530tB6) aLambdaS526S0200000_1.l0).getFragmentP();
        if (fragmentP != null) {
            FeedDislikeRevocableComponent feedDislikeRevocableComponent = (FeedDislikeRevocableComponent) aLambdaS526S0200000_1.l1;
            C2322608wf c2322608wf = (C2322608wf) ViewModelProviders.of(fragmentP).get(C2322608wf.class);
            c2322608wf.c.observe(fragmentP, new AObserverS235S0100000_1(feedDislikeRevocableComponent, 6));
            return c2322608wf;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        SmartAvatarImageView smartAvatarImageView = (SmartAvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS526S0200000_1.l0, R.id.avatar);
        if (smartAvatarImageView != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, smartAvatarImageView, new ALambdaS913S0100000_29((BaseF2FUserViewHolder) aLambdaS526S0200000_1.l1, 309));
            return smartAvatarImageView;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        try {
            ((ViewGroup) aLambdaS526S0200000_1.l1).addView((View) aLambdaS526S0200000_1.l0);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.adaption.ContainerCornerComponent$addIfNotContains$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        qGroupPresenter.add(new DanEntStyle3Presenter((EntStyle) aLambdaS526S0200000_1.l0, ((DanmakuService) aLambdaS526S0200000_1.l1).LIZJ()));
        qGroupPresenter.add(new DanPrivilegePresenterNew());
        return CollectionsKt__CollectionsJVMKt.listOf(new DanEntStyle3(qGroupPresenter));
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onReceiveData  receivedProtocolId=");
        sb.append((Long) aLambdaS526S0200000_1.l1);
        sb.append(">pageProtocolId=");
        sb.append((Long) aLambdaS526S0200000_1.l0);
        sb.append(" 暂存数据 ");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        String aid;
        Aweme aweme = (Aweme) aLambdaS526S0200000_1.l0;
        String aid2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        Aweme currentAweme = ((SearchLongBarComponent) aLambdaS526S0200000_1.l1).getCurrentAweme();
        if (currentAweme != null) {
            aid2 = currentAweme.getAid();
        }
        return Boolean.valueOf(Intrinsics.areEqual(aid, aid2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        ((DuxTextView) aLambdaS526S0200000_1.l1).setText("详情");
        ((DuxTextView) aLambdaS526S0200000_1.l1).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((Context) aLambdaS526S0200000_1.l0, R.color.__res_0x7f060097));
        ((DuxTextView) aLambdaS526S0200000_1.l1).setHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        ((DuxTextView) aLambdaS526S0200000_1.l1).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((Context) aLambdaS526S0200000_1.l0, R.color.__res_0x7f060097));
        ((DuxTextView) aLambdaS526S0200000_1.l1).setHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        ((Ref.IntRef) aLambdaS526S0200000_1.l1).element = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 56, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        ((Ref.IntRef) aLambdaS526S0200000_1.l0).element = ((Ref.IntRef) aLambdaS526S0200000_1.l1).element;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$45(kotlin.jvm.internal.ALambdaS526S0200000_1 r2) {
        /*
            java.lang.Object r0 = r2.l0
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.Object r0 = r2.l1
            com.ss.android.ugc.aweme.pad_impl.feed.PadHomeTab r0 = (com.ss.android.ugc.aweme.pad_impl.feed.PadHomeTab) r0
            java.lang.String r0 = r0.tabId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L2c
            java.lang.Object r0 = r2.l0
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r1 = r0.intValue()
            r0 = 1
            if (r1 != r0) goto L2c
        L27:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L2c:
            r0 = 0
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS526S0200000_1.invoke$45(kotlin.jvm.internal.ALambdaS526S0200000_1):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        CoinPendantManager coinPendantManager;
        HashSet<InterfaceC1107320eoR> hashSet = ((BusinessStateManager) aLambdaS526S0200000_1.l1).LJI;
        HashSet hashSet2 = (HashSet) aLambdaS526S0200000_1.l0;
        Iterator<InterfaceC1107320eoR> it = hashSet.iterator();
        while (it.hasNext()) {
            InterfaceC1107320eoR next = it.next();
            InterfaceC1107500eoj interfaceC1107500eojInvoke = null;
            if ((next instanceof CoinPendantManager) && (coinPendantManager = (CoinPendantManager) next) != null) {
                Function0<? extends InterfaceC1107500eoj> function0 = coinPendantManager.f13764J;
                if (function0 != null) {
                    interfaceC1107500eojInvoke = function0.invoke();
                }
                if ((interfaceC1107500eojInvoke instanceof CoinPendantView) && interfaceC1107500eojInvoke != null) {
                    hashSet2.add(interfaceC1107500eojInvoke);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        C1040703vO c1040703vO;
        View view = (View) aLambdaS526S0200000_1.l0;
        if ((view instanceof C1040703vO) && (c1040703vO = (C1040703vO) view) != null) {
            Object animatedValue = ((ValueAnimator) aLambdaS526S0200000_1.l1).getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            c1040703vO.setSubContent(String.valueOf(((Integer) animatedValue).intValue()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        Object animatedValue = ((ValueAnimator) aLambdaS526S0200000_1.l0).getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        ViewGroup.LayoutParams layoutParams = ((C1050003wt) aLambdaS526S0200000_1.l1).getLayoutParams();
        layoutParams.width = iIntValue;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((C1050003wt) aLambdaS526S0200000_1.l1, layoutParams);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        ConstraintLayout expandBubbleLayout;
        CampaignLogger.INSTANCE.i("CoinAnimatorHelper", "onShowBubbleWithAnimation playBubbleAnimator onAnimStart");
        Function0 function0 = (Function0) aLambdaS526S0200000_1.l0;
        if (function0 != null) {
            function0.invoke();
        }
        CoinPendantView coinPendantView = ((CoinAnimatorHelper) aLambdaS526S0200000_1.l1).r;
        if (coinPendantView != null) {
            coinPendantView.LJIJJ();
        }
        CoinPendantView coinPendantView2 = ((CoinAnimatorHelper) aLambdaS526S0200000_1.l1).r;
        if (coinPendantView2 != null && (expandBubbleLayout = coinPendantView2.getExpandBubbleLayout()) != null) {
            expandBubbleLayout.setVisibility(0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        ConstraintLayout expandBubbleLayout;
        CampaignLogger.INSTANCE.i("CoinAnimatorHelper", "onShowBubbleWithAnimation playBubbleAnimator onAnimCancel");
        CoinPendantView coinPendantView = ((CoinAnimatorHelper) aLambdaS526S0200000_1.l1).r;
        if (coinPendantView != null) {
            coinPendantView.LJIJJ();
        }
        CoinPendantView coinPendantView2 = ((CoinAnimatorHelper) aLambdaS526S0200000_1.l1).r;
        if (coinPendantView2 != null && (expandBubbleLayout = coinPendantView2.getExpandBubbleLayout()) != null) {
            expandBubbleLayout.setVisibility(8);
        }
        Function0 function0 = (Function0) aLambdaS526S0200000_1.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("selectScrollTab  oldTabId:");
        sb.append((Integer) aLambdaS526S0200000_1.l1);
        sb.append("  newTabId:");
        sb.append((Integer) aLambdaS526S0200000_1.l0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        LottieAnimationView lottieAnimationView = (LottieAnimationView) aLambdaS526S0200000_1.l1;
        if (lottieAnimationView != null && lottieAnimationView.isAnimating()) {
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            LottieAnimationView lottieAnimationView2 = (LottieAnimationView) aLambdaS526S0200000_1.l1;
            if (lottieAnimationView2 != null) {
                final LottieAnimationView lottieAnimationView3 = (LottieAnimationView) aLambdaS526S0200000_1.l1;
                final Function0 function0 = (Function0) aLambdaS526S0200000_1.l0;
                lottieAnimationView2.addAnimatorListener(new AnimatorListenerAdapter() { // from class: X.03qI
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationCancel(animation);
                        if (!booleanRef.element) {
                            CampaignLogger.INSTANCE.d("CoinPendantView", "view try2add onAnimationCancel");
                            booleanRef.element = true;
                            lottieAnimationView3.removeAnimatorListener(this);
                            Function0<Unit> function02 = function0;
                            if (function02 != null) {
                                function02.invoke();
                            }
                        }
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        if (!booleanRef.element) {
                            CampaignLogger.INSTANCE.d("CoinPendantView", "view try2add onAnimationEnd");
                            booleanRef.element = true;
                            super.onAnimationEnd(animation);
                            lottieAnimationView3.removeAnimatorListener(this);
                            Function0<Unit> function02 = function0;
                            if (function02 != null) {
                                function02.invoke();
                            }
                        }
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        if (!booleanRef.element) {
                            CampaignLogger.INSTANCE.d("CoinPendantView", "view try2add onAnimationRepeat");
                            booleanRef.element = true;
                            super.onAnimationRepeat(animation);
                            lottieAnimationView3.removeAnimatorListener(this);
                            Function0<Unit> function02 = function0;
                            if (function02 != null) {
                                function02.invoke();
                            }
                        }
                    }
                });
            }
        } else {
            Function0 function02 = (Function0) aLambdaS526S0200000_1.l0;
            if (function02 != null) {
                function02.invoke();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        int iMax = Math.max(((View) aLambdaS526S0200000_1.l1).getMeasuredHeight(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        C1044620dBJ.LJJJLZIJ(iMax, iMax, (View) aLambdaS526S0200000_1.l0);
        ViewExtensionsKt.makeGone((View) aLambdaS526S0200000_1.l1);
        ViewExtensionsKt.LJIIIIZZ((View) aLambdaS526S0200000_1.l0);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat((View) aLambdaS526S0200000_1.l0, "rotation", 0.0f, 360.0f);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setDuration(1000L);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat.start();
        return objectAnimatorOfFloat;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        Integer numValueOf;
        C083V c083vLJIIJ = ((AntiAddictionOnTimeVideoComponent) aLambdaS526S0200000_1.l1).a.feedDataContext().LJIIJ(((Aweme) aLambdaS526S0200000_1.l0).getAid(), "none");
        AntiAddictionOnTimeVideoComponent antiAddictionOnTimeVideoComponent = (AntiAddictionOnTimeVideoComponent) aLambdaS526S0200000_1.l1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeOnTimeVideo, deleteResult: ");
        if (c083vLJIIJ != null) {
            numValueOf = Integer.valueOf(c083vLJIIJ.LIZJ);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        StringBuilderCache.release(sb);
        antiAddictionOnTimeVideoComponent.getClass();
        ((AntiAddictionOnTimeVideoComponent) aLambdaS526S0200000_1.l1).getClass();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        String string;
        C03B7 c03b7 = (C03B7) aLambdaS526S0200000_1.l1;
        MusicCardInfo musicCardInfo = ((Aweme) aLambdaS526S0200000_1.l0).musicCardInfo;
        String str = null;
        if (musicCardInfo != null) {
            str = musicCardInfo.songId;
        }
        String str2 = "";
        if (str == null) {
            str = "";
        }
        c03b7.LIZJ(str, "meta_song_id", false, "default");
        C03B7 c03b72 = (C03B7) aLambdaS526S0200000_1.l1;
        Music music = ((Aweme) aLambdaS526S0200000_1.l0).getMusic();
        if (music == null || (string = Long.valueOf(music.getId()).toString()) == null) {
            string = "";
        }
        c03b72.LIZJ(string, "music_id", true, "default");
        C03B7 c03b73 = (C03B7) aLambdaS526S0200000_1.l1;
        String strValueOf = String.valueOf(((Aweme) aLambdaS526S0200000_1.l0).getAwemeType());
        if (strValueOf != null) {
            str2 = strValueOf;
        }
        c03b73.LIZJ(str2, "aweme_type", false, "default");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        View view;
        MainBottomTabViewNew mainBottomTabViewNew = (MainBottomTabViewNew) aLambdaS526S0200000_1.l1;
        C951803h3 c951803h3 = (C951803h3) aLambdaS526S0200000_1.l0;
        AniType aniType = null;
        if (c951803h3 != null) {
            view = c951803h3.LIZJ;
            aniType = c951803h3.LIZLLL;
        } else {
            view = null;
        }
        final ALambdaS832S0100000_1 aLambdaS832S0100000_1 = new ALambdaS832S0100000_1(c951803h3, 274);
        mainBottomTabViewNew.getClass();
        if (view == null) {
            aLambdaS832S0100000_1.invoke();
        } else {
            ViewExtensionsKt.LJIIIZ(view);
            if (aniType == AniType.ALPHA) {
                mainBottomTabViewNew.addView(view, -1, -1);
                view.setVisibility(0);
                view.setAlpha(0.0f);
                ViewPropertyAnimator viewPropertyAnimatorWithEndAction = view.animate().alpha(1.0f).setDuration(200L).withEndAction(new Runnable() { // from class: X.03ow
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Function0<Unit> function0 = aLambdaS832S0100000_1;
                        if (function0 != null) {
                            function0.invoke();
                        }
                    }
                });
                Intrinsics.checkNotNullExpressionValue(viewPropertyAnimatorWithEndAction, "withEndAction(...)");
                viewPropertyAnimatorWithEndAction.start();
            } else {
                mainBottomTabViewNew.addView(view, -1, -1);
                view.setVisibility(0);
                view.setAlpha(1.0f);
                aLambdaS832S0100000_1.invoke();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        TextView textView = new TextView((Context) aLambdaS526S0200000_1.l0);
        if (((SoloKtvMusicTimeInfoBar) aLambdaS526S0200000_1.l1).c) {
            textView.setTextSize(2, 13.0f);
        } else {
            textView.setTextSize(1, 10.0f);
        }
        try {
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#EEffffff"));
            Result.m1866constructorimpl(Unit.INSTANCE);
            return textView;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.sol.v.SoloKtvMusicTimeInfoBar$mTvCountDown$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return textView;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        CoinPendantManager coinPendantManager;
        List<InterfaceC1107500eoj> listLJJI;
        HashSet<InterfaceC1107320eoR> hashSet = ((BusinessStateManager) aLambdaS526S0200000_1.l1).LJI;
        HashSet hashSet2 = (HashSet) aLambdaS526S0200000_1.l0;
        Iterator<InterfaceC1107320eoR> it = hashSet.iterator();
        while (it.hasNext()) {
            InterfaceC1107320eoR next = it.next();
            if ((next instanceof CoinPendantManager) && (coinPendantManager = (CoinPendantManager) next) != null && (listLJJI = coinPendantManager.LJJI()) != null) {
                for (InterfaceC1107500eoj interfaceC1107500eoj : listLJJI) {
                    if (interfaceC1107500eoj instanceof CoinPendantView) {
                        hashSet2.add(interfaceC1107500eoj);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        CoinPendantManager coinPendantManager;
        List<InterfaceC1107500eoj> listLJJI;
        HashSet<InterfaceC1107320eoR> hashSet = ((BusinessStateManager) aLambdaS526S0200000_1.l1).LJI;
        HashSet hashSet2 = (HashSet) aLambdaS526S0200000_1.l0;
        Iterator<InterfaceC1107320eoR> it = hashSet.iterator();
        while (it.hasNext()) {
            InterfaceC1107320eoR next = it.next();
            if ((next instanceof CoinPendantManager) && (coinPendantManager = (CoinPendantManager) next) != null && (listLJJI = coinPendantManager.LJJI()) != null) {
                for (InterfaceC1107500eoj interfaceC1107500eoj : listLJJI) {
                    if (interfaceC1107500eoj instanceof CoinPendantView) {
                        hashSet2.add(interfaceC1107500eoj);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        TextView textView = new TextView((Context) aLambdaS526S0200000_1.l0);
        if (((SoloKtvMusicTimeInfoBar) aLambdaS526S0200000_1.l1).c) {
            textView.setTextSize(2, 13.0f);
        } else {
            textView.setTextSize(1, 10.0f);
        }
        try {
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#96ffffff"));
            Result.m1866constructorimpl(Unit.INSTANCE);
            return textView;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.sol.v.SoloKtvMusicTimeInfoBar$mTvDuration$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return textView;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        ConstraintLayout expandBubbleLayout;
        ConstraintLayout expandBubbleLayout2;
        CampaignLogger.INSTANCE.i("CoinAnimatorHelper", "onHideBubbleWithAnimation playBubbleAnimator onAnimEnd");
        CoinPendantView coinPendantView = ((CoinAnimatorHelper) aLambdaS526S0200000_1.l1).r;
        if (coinPendantView != null) {
            coinPendantView.LJIJJ();
        }
        CoinPendantView coinPendantView2 = ((CoinAnimatorHelper) aLambdaS526S0200000_1.l1).r;
        if (coinPendantView2 != null && (expandBubbleLayout2 = coinPendantView2.getExpandBubbleLayout()) != null) {
            expandBubbleLayout2.setVisibility(8);
        }
        Function0 function0 = (Function0) aLambdaS526S0200000_1.l0;
        if (function0 != null) {
            function0.invoke();
        }
        CoinPendantView coinPendantView3 = ((CoinAnimatorHelper) aLambdaS526S0200000_1.l1).r;
        if (coinPendantView3 != null && (expandBubbleLayout = coinPendantView3.getExpandBubbleLayout()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(expandBubbleLayout, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        ConstraintLayout expandBubbleLayout;
        ConstraintLayout expandBubbleLayout2;
        CampaignLogger.INSTANCE.i("CoinAnimatorHelper", "onHideBubbleWithAnimation playBubbleAnimator onAnimCancel");
        CoinPendantView coinPendantView = ((CoinAnimatorHelper) aLambdaS526S0200000_1.l1).r;
        if (coinPendantView != null) {
            coinPendantView.LJIJJ();
        }
        CoinPendantView coinPendantView2 = ((CoinAnimatorHelper) aLambdaS526S0200000_1.l1).r;
        if (coinPendantView2 != null && (expandBubbleLayout2 = coinPendantView2.getExpandBubbleLayout()) != null) {
            expandBubbleLayout2.setVisibility(8);
        }
        Function0 function0 = (Function0) aLambdaS526S0200000_1.l0;
        if (function0 != null) {
            function0.invoke();
        }
        CoinPendantView coinPendantView3 = ((CoinAnimatorHelper) aLambdaS526S0200000_1.l1).r;
        if (coinPendantView3 != null && (expandBubbleLayout = coinPendantView3.getExpandBubbleLayout()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(expandBubbleLayout, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        Integer numValueOf;
        CoinPendantView coinPendantView;
        ImageView expandCloseBtn;
        ConstraintLayout expandBubbleLayout;
        ConstraintLayout expandBubbleLayout2;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAnimEnd, bubbleLayout is ");
        CoinPendantView coinPendantView2 = ((CoinAnimatorHelper) aLambdaS526S0200000_1.l1).r;
        if (coinPendantView2 != null && (expandBubbleLayout2 = coinPendantView2.getExpandBubbleLayout()) != null) {
            numValueOf = Integer.valueOf(expandBubbleLayout2.getVisibility());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        campaignLogger.d("CoinAnimatorHelper", StringBuilderCache.release(sb));
        CoinPendantView coinPendantView3 = ((CoinAnimatorHelper) aLambdaS526S0200000_1.l1).r;
        if ((coinPendantView3 == null || (expandBubbleLayout = coinPendantView3.getExpandBubbleLayout()) == null || expandBubbleLayout.getVisibility() != 0) && (coinPendantView = ((CoinAnimatorHelper) aLambdaS526S0200000_1.l1).r) != null && (expandCloseBtn = coinPendantView.getExpandCloseBtn()) != null) {
            expandCloseBtn.setVisibility(0);
        }
        Function0 function0 = (Function0) aLambdaS526S0200000_1.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        CoinPendantView coinPendantView = ((CoinAnimatorHelper) aLambdaS526S0200000_1.l1).r;
        if (coinPendantView != null) {
            ImageView imageView = coinPendantView.f13770t;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("closeButtonAnimation, isShow: ");
            sb.append(true);
            sb.append(", alpha: ");
            sb.append(1.0f);
            campaignLogger.d("CoinPendantView", StringBuilderCache.release(sb));
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(coinPendantView.f13770t, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat.setDuration(150L);
            Intrinsics.checkNotNull(objectAnimatorOfFloat);
            objectAnimatorOfFloat.start();
        }
        Function0 function0 = (Function0) aLambdaS526S0200000_1.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$39(kotlin.jvm.internal.ALambdaS526S0200000_1 r7) {
        /*
            java.lang.Object r0 = r7.l1
            com.ss.android.ugc.aweme.legoImp.task.CJHandoverTask r0 = (com.ss.android.ugc.aweme.legoImp.task.CJHandoverTask) r0
            java.lang.Object r7 = r7.l0
            androidx.fragment.app.FragmentActivity r7 = (androidx.fragment.app.FragmentActivity) r7
            r0.getClass()
            com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getBottomTabAbility()
            r5 = 0
            if (r0 == 0) goto L76
            java.lang.String r4 = r0.currentShowTab()
            if (r4 == 0) goto L76
            int r0 = r4.length()
            r6 = 1
            if (r0 <= 0) goto L76
            java.lang.String r0 = "homepage_home"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            java.lang.String r3 = "&enter_from=app_handover"
            java.lang.String r2 = "snssdk1128://land_tab?tabid="
            if (r0 == 0) goto Lb9
            com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getTopTabAbility()
            if (r0 == 0) goto L35
            java.lang.String r5 = r0.currentShowTab()
        L35:
            java.lang.String r1 = "homepage_hot_container"
            java.lang.String r0 = "homepage_hot"
            java.lang.String[] r0 = new java.lang.String[]{r1, r0}
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r0)
            boolean r0 = kotlin.collections.CollectionsKt.contains(r0, r5)
            if (r0 == 0) goto L95
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = X.C2002107m4.al1(r7)
            if (r1 == 0) goto L76
            int r0 = r1.getAwemeType()
            if (r0 != 0) goto L76
            java.lang.String r2 = r1.getAid()
            if (r2 == 0) goto L76
            int r0 = r2.length()
            if (r0 <= 0) goto L76
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "snssdk1128://aweme/push_detail?gids="
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = "&hot=feed&cold=feed&gd_label=handover"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
        L74:
            if (r0 != 0) goto L78
        L76:
            java.lang.String r0 = "snssdk1128://land_tab?tabid=homepage_hot&enter_from=app_handover"
        L78:
            android.net.Uri r2 = android.net.Uri.parse(r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "handover: CJHandoverTask, getSupplierUri-"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "CJHandoverTask"
            com.ss.android.agilelogger.ALog.i(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            return r2
        L95:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r2)
            if (r5 == 0) goto Lae
            int r0 = r5.length()
            if (r0 > 0) goto La3
            r6 = 0
        La3:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r6)
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Lae
            r4 = r5
        Lae:
            r1.append(r4)
            r1.append(r3)
            java.lang.String r0 = r1.toString()
            goto L74
        Lb9:
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r2)
            r0.append(r4)
            r0.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            goto L74
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS526S0200000_1.invoke$39(kotlin.jvm.internal.ALambdaS526S0200000_1):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        TextView textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((ViewGroup) aLambdaS526S0200000_1.l1, R.id.qg__res_0x7f0a6d7f);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((ViewGroup) aLambdaS526S0200000_1.l1, R.id._7y_res_0x7f0a05a1);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
        }
        ArrayList<String> arrayList = ((AdInfoData) aLambdaS526S0200000_1.l0).liveDowngradeInfo;
        if (arrayList != null) {
            ViewGroup viewGroup = (ViewGroup) aLambdaS526S0200000_1.l1;
            String str = "";
            if (arrayList.size() > 0) {
                String strRelease = arrayList.get(0);
                if (strRelease == null) {
                    strRelease = "";
                }
                if (!TextUtils.isEmpty(strRelease)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('@');
                    sb.append(strRelease);
                    strRelease = StringBuilderCache.release(sb);
                }
                TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.o41);
                if (textView2 != null) {
                    textView2.setText(strRelease);
                }
            }
            if (arrayList.size() > 1 && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.o42)) != null) {
                String str2 = arrayList.get(1);
                if (str2 != null) {
                    str = str2;
                }
                textView.setText(str);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        Long lLJFF;
        String strLJI;
        boolean hasNext;
        CoinPendantConf coinPendantConfLIZIZ;
        CoinCountDownTask countDownTask;
        CoinCountDownTask countDownTask2;
        CoinCountDownTask countDownTask3;
        ActivateBusinessOwner activateBusinessOwner = (ActivateBusinessOwner) aLambdaS526S0200000_1.l1;
        C1033403uD c1033403uD = (C1033403uD) aLambdaS526S0200000_1.l0;
        activateBusinessOwner.getClass();
        String guideType = null;
        if (C1037303uq.LIZ()) {
            CoinPendantConf coinPendantConfLIZIZ2 = c1033403uD.LIZ().LIZIZ();
            if (coinPendantConfLIZIZ2 != null && (countDownTask3 = coinPendantConfLIZIZ2.getCountDownTask()) != null) {
                lLJFF = countDownTask3.getNextCycleTime();
            } else {
                lLJFF = null;
            }
        } else {
            lLJFF = c1033403uD.LIZ().LJFF();
        }
        if (C1037303uq.LIZ()) {
            CoinPendantConf coinPendantConfLIZIZ3 = c1033403uD.LIZ().LIZIZ();
            if (coinPendantConfLIZIZ3 != null && (countDownTask2 = coinPendantConfLIZIZ3.getCountDownTask()) != null) {
                strLJI = countDownTask2.getNextToken();
            } else {
                strLJI = null;
            }
        } else {
            strLJI = c1033403uD.LIZ().LJI();
        }
        if (C1037303uq.LIZ() && (coinPendantConfLIZIZ = c1033403uD.LIZ().LIZIZ()) != null && (countDownTask = coinPendantConfLIZIZ.getCountDownTask()) != null) {
            hasNext = countDownTask.getHasNext();
            if (!hasNext) {
                C1037303uq.LIZIZ = true;
            }
        } else {
            hasNext = true;
        }
        if (strLJI != null && !StringsKt__StringsKt.isBlank(strLJI) && lLJFF != null && lLJFF.longValue() > 0 && hasNext) {
            ((ActivateBusinessOwner) aLambdaS526S0200000_1.l1).LIZIZ(false);
        } else {
            CoinPendantConf coinPendantConfLIZIZ4 = ((C1033403uD) aLambdaS526S0200000_1.l0).LIZ().LIZIZ();
            if (coinPendantConfLIZIZ4 != null) {
                guideType = coinPendantConfLIZIZ4.getGuideType();
            }
            if (Intrinsics.areEqual(guideType, "f_plan_stop_round_remind")) {
                ((ActivateBusinessOwner) aLambdaS526S0200000_1.l1).LIZJ = ((C1033403uD) aLambdaS526S0200000_1.l0).LIZ().LIZIZ();
                CoinTempStateManager.LIZ = true;
                String str = CoinTempStateManager.LIZIZ;
                if (str != null) {
                    CoinTempStateManager.LIZ(str);
                }
                InterfaceC1028803tT interfaceC1028803tTEventHelper = C04CE.LIZIZ.eventHelper();
                ((ActivateBusinessOwner) aLambdaS526S0200000_1.l1).getClass();
                interfaceC1028803tTEventHelper.LJIIIIZZ();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        CoinPendantManager coinPendantManager = ((MutliScenceManager) aLambdaS526S0200000_1.l1).LIZ;
        final CoinPendantView coinPendantView = (CoinPendantView) aLambdaS526S0200000_1.l0;
        coinPendantManager.getClass();
        if (coinPendantView == null) {
            CampaignLogger.INSTANCE.i("CoinManager", "toFloatView: coinView is null");
        } else {
            AnimatorSet animatorSet = new AnimatorSet();
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1((Object) coinPendantView, 324));
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(coinPendantView, "scaleX", 1.5f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(coinPendantView, "scaleY", 1.5f, 1.0f);
            animatorSet.setDuration(150L);
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.03kz
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationCancel(animation);
                    View edgeBackground = coinPendantView.getEdgeBackground();
                    if (edgeBackground != null) {
                        edgeBackground.setAlpha(1.0f);
                    }
                    View edgeBackground2 = coinPendantView.getEdgeBackground();
                    if (edgeBackground2 != null) {
                        edgeBackground2.setVisibility(0);
                    }
                    coinPendantView.setScaleX(1.0f);
                    coinPendantView.setScaleY(1.0f);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    View edgeBackground = coinPendantView.getEdgeBackground();
                    if (edgeBackground != null) {
                        edgeBackground.setAlpha(1.0f);
                    }
                    View edgeBackground2 = coinPendantView.getEdgeBackground();
                    if (edgeBackground2 != null) {
                        edgeBackground2.setVisibility(0);
                    }
                    coinPendantView.setScaleX(1.0f);
                    coinPendantView.setScaleY(1.0f);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation);
                    View edgeBackground = coinPendantView.getEdgeBackground();
                    if (edgeBackground != null) {
                        edgeBackground.setAlpha(0.0f);
                    }
                    View edgeBackground2 = coinPendantView.getEdgeBackground();
                    if (edgeBackground2 != null) {
                        edgeBackground2.setVisibility(0);
                    }
                    coinPendantView.setScaleX(1.5f);
                    coinPendantView.setScaleY(1.5f);
                }
            });
            animatorSet.playTogether(valueAnimatorOfFloat, objectAnimatorOfFloat, objectAnimatorOfFloat2);
            animatorSet.start();
        }
        MutliScenceManager mutliScenceManager = (MutliScenceManager) aLambdaS526S0200000_1.l1;
        mutliScenceManager.LIZ.LJJIIJZLJL(new ALambdaS832S0100000_1(mutliScenceManager, 531), false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        InterfaceC1107500eoj interfaceC1107500eojInvoke;
        final CoinPendantView coinPendantView;
        float fLJIILIIL;
        boolean zAreEqual;
        C04CS<InterfaceC1107500eoj> c04cs;
        WeakReference<FragmentActivity> weakReference;
        FragmentActivity fragmentActivity;
        CoinPendantManager coinPendantManager;
        Context context;
        Integer numValueOf;
        Function0<? extends InterfaceC1107500eoj> function0;
        CoinPendantManager coinPendantManager2 = ((MutliScenceManager) aLambdaS526S0200000_1.l1).LIZ;
        final CoinPendantView coinPendantView2 = (CoinPendantView) aLambdaS526S0200000_1.l0;
        coinPendantManager2.getClass();
        if (coinPendantView2 == null) {
            CampaignLogger.INSTANCE.i("CoinManager", "toDragView: coinView is null");
        } else {
            AnimatorSet animatorSet = new AnimatorSet();
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1((Object) coinPendantView2, 323));
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(coinPendantView2, "scaleX", 1.0f, 1.5f);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(coinPendantView2, "scaleY", 1.0f, 1.5f);
            animatorSet.setDuration(150L);
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.03ky
                public DelegateAnimatorListener _d_p;
                public final /* synthetic */ float b = 1.5f;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationCancel(animation);
                    View edgeBackground = coinPendantView2.getEdgeBackground();
                    if (edgeBackground != null) {
                        edgeBackground.setAlpha(0.0f);
                    }
                    View edgeBackground2 = coinPendantView2.getEdgeBackground();
                    if (edgeBackground2 != null) {
                        edgeBackground2.setVisibility(4);
                    }
                    coinPendantView2.setScaleX(this.b);
                    coinPendantView2.setScaleY(this.b);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    View edgeBackground = coinPendantView2.getEdgeBackground();
                    if (edgeBackground != null) {
                        edgeBackground.setAlpha(0.0f);
                    }
                    View edgeBackground2 = coinPendantView2.getEdgeBackground();
                    if (edgeBackground2 != null) {
                        edgeBackground2.setVisibility(4);
                    }
                    coinPendantView2.setScaleX(this.b);
                    coinPendantView2.setScaleY(this.b);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation);
                    View edgeBackground = coinPendantView2.getEdgeBackground();
                    if (edgeBackground != null) {
                        edgeBackground.setAlpha(1.0f);
                    }
                    View edgeBackground2 = coinPendantView2.getEdgeBackground();
                    if (edgeBackground2 != null) {
                        edgeBackground2.setVisibility(0);
                    }
                    coinPendantView2.setScaleX(1.0f);
                    coinPendantView2.setScaleY(1.0f);
                }
            });
            animatorSet.playTogether(valueAnimatorOfFloat, objectAnimatorOfFloat, objectAnimatorOfFloat2);
            animatorSet.start();
        }
        final MutliScenceManager mutliScenceManager = (MutliScenceManager) aLambdaS526S0200000_1.l1;
        if (!mutliScenceManager.LJIIJ) {
            CoinPendantManager coinPendantManager3 = mutliScenceManager.LIZ;
            if (coinPendantManager3 != null && (function0 = coinPendantManager3.f13764J) != null) {
                interfaceC1107500eojInvoke = function0.invoke();
            } else {
                interfaceC1107500eojInvoke = null;
            }
            if (interfaceC1107500eojInvoke instanceof CoinPendantView) {
                coinPendantView = (CoinPendantView) interfaceC1107500eojInvoke;
            } else {
                coinPendantView = null;
            }
            Context context2 = mutliScenceManager.LIZ.d;
            if (context2 != null) {
                fLJIILIIL = C14HE.LJIILIIL(context2) + C975103ko.LIZ(context2, 44.0f);
            } else {
                fLJIILIIL = 0.0f;
            }
            C04CS<InterfaceC1107500eoj> c04cs2 = mutliScenceManager.LIZJ;
            if (c04cs2 != null) {
                zAreEqual = Intrinsics.areEqual(c04cs2.LJ(), Boolean.TRUE);
            } else {
                zAreEqual = false;
            }
            if (zAreEqual) {
                ViewGroup viewGroup = mutliScenceManager.LIZ.g;
                if (viewGroup != null && (context = (coinPendantManager = mutliScenceManager.LIZ).d) != null) {
                    coinPendantManager.U = new C04CP(context, null, 0);
                    ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-1, (int) fLJIILIIL);
                    C04CP c04cp = mutliScenceManager.LIZ.U;
                    if (c04cp != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c04cp, layoutParams);
                    }
                    viewGroup.addView(mutliScenceManager.LIZ.U);
                    if (coinPendantView != null) {
                        coinPendantView.bringToFront();
                    }
                    CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("add mDeleteBgView to rootView ");
                    C04CP c04cp2 = mutliScenceManager.LIZ.U;
                    if (c04cp2 != null) {
                        numValueOf = Integer.valueOf(c04cp2.getHeight());
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    campaignLogger.i("MutliScenceManager", StringBuilderCache.release(sb));
                    mutliScenceManager.LJIIJ = true;
                }
            } else {
                C04CS<InterfaceC1107500eoj> c04cs3 = mutliScenceManager.LIZJ;
                if (c04cs3 != null && Intrinsics.areEqual(c04cs3.LJ(), Boolean.FALSE) && (c04cs = mutliScenceManager.LIZJ) != null && (weakReference = c04cs.LJI) != null && (fragmentActivity = weakReference.get()) != null) {
                    mutliScenceManager.LIZ.U = new C04CP(fragmentActivity, null, 0);
                    ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(-1, (int) fLJIILIIL);
                    C04CP c04cp3 = mutliScenceManager.LIZ.U;
                    if (c04cp3 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c04cp3, layoutParams2);
                    }
                    View viewFindViewById = fragmentActivity.findViewById(android.R.id.content);
                    Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.view.ViewGroup");
                    ((ViewGroup) viewFindViewById).addView(mutliScenceManager.LIZ.U);
                    if (coinPendantView != null) {
                        coinPendantView.bringToFront();
                    }
                    CampaignLogger.INSTANCE.i("MutliScenceManager", "add mDeleteBgView to activity");
                    mutliScenceManager.LJIIJ = true;
                }
            }
            if (mutliScenceManager.LJIIJ) {
                mutliScenceManager.LIZ.LJJIIJZLJL(null, true);
                C04CA c04ca = new C04CA() { // from class: com.ss.android.ugc.campaign.coin.newpendant.MutliScenceManager$showDeleteBg$4
                    @Override // X.C04CA
                    public final void LIZ(float f) {
                        int bottom;
                        FragmentActivity fragmentActivity2;
                        WeakReference<FragmentActivity> weakReference2;
                        MutliScenceManager mutliScenceManager2 = mutliScenceManager;
                        InterfaceC1107450eoe interfaceC1107450eoe = mutliScenceManager2.LIZ.q;
                        if (interfaceC1107450eoe != null) {
                            interfaceC1107450eoe.LIZJ(0L, new ALambdaS526S0200000_1(mutliScenceManager2, coinPendantView, 61));
                        }
                        C04CP c04cp4 = mutliScenceManager.LIZ.U;
                        if (c04cp4 != null) {
                            bottom = c04cp4.getBottom();
                        } else {
                            bottom = 0;
                        }
                        if (f < bottom) {
                            C04CS<InterfaceC1107500eoj> c04cs4 = mutliScenceManager.LIZJ;
                            if (c04cs4 != null && Intrinsics.areEqual(c04cs4.LJ(), Boolean.TRUE)) {
                                CoinPendantManager coinPendantManager4 = mutliScenceManager.LIZ;
                                coinPendantManager4.LJJIJIIJI(coinPendantManager4.d);
                                return;
                            }
                            MutliScenceManager mutliScenceManager3 = mutliScenceManager;
                            CoinPendantManager coinPendantManager5 = mutliScenceManager3.LIZ;
                            C04CS<InterfaceC1107500eoj> c04cs5 = mutliScenceManager3.LIZJ;
                            if (c04cs5 != null && (weakReference2 = c04cs5.LJI) != null) {
                                fragmentActivity2 = weakReference2.get();
                            } else {
                                fragmentActivity2 = null;
                            }
                            coinPendantManager5.LJJIJIIJI(fragmentActivity2);
                        }
                    }

                    @Override // X.C04CA
                    public final void LIZIZ(float f) {
                        int bottom;
                        Vibrator vibrator;
                        C04CP c04cp4 = mutliScenceManager.LIZ.U;
                        if (c04cp4 != null) {
                            bottom = c04cp4.getBottom();
                        } else {
                            bottom = 0;
                        }
                        if (f < bottom) {
                            MutliScenceManager mutliScenceManager2 = mutliScenceManager;
                            if (!mutliScenceManager2.LJIIJJI) {
                                mutliScenceManager2.LJIIJJI = true;
                                Context context3 = mutliScenceManager2.LIZ.d;
                                Object systemService = null;
                                if (context3 != null) {
                                    systemService = context3.getSystemService("vibrator");
                                }
                                if ((systemService instanceof Vibrator) && (vibrator = (Vibrator) systemService) != null) {
                                    vibrator.vibrate(100L);
                                }
                                MutliScenceManager mutliScenceManager3 = mutliScenceManager;
                                InterfaceC1107450eoe interfaceC1107450eoe = mutliScenceManager3.LIZ.q;
                                if (interfaceC1107450eoe != null) {
                                    interfaceC1107450eoe.LIZJ(0L, new ALambdaS832S0100000_1(mutliScenceManager3, 536));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        MutliScenceManager mutliScenceManager4 = mutliScenceManager;
                        if (!mutliScenceManager4.LJIIJJI) {
                            return;
                        }
                        mutliScenceManager4.LJIIJJI = false;
                        InterfaceC1107450eoe interfaceC1107450eoe2 = mutliScenceManager4.LIZ.q;
                        if (interfaceC1107450eoe2 == null) {
                            return;
                        }
                        interfaceC1107450eoe2.LIZJ(0L, new ALambdaS832S0100000_1(mutliScenceManager4, 537));
                    }
                };
                mutliScenceManager.getClass();
                if (coinPendantView != null) {
                    coinPendantView.setDragListener(c04ca);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS526S0200000_1 aLambdaS526S0200000_1) {
        int iIntValue;
        Integer animationType;
        ViewGroup.LayoutParams layoutParams;
        LottieAnimationView lottieAnimationView;
        final StrokeTextView strokeTextView;
        FrameLayout.LayoutParams layoutParams2;
        FrameLayout.LayoutParams layoutParams3;
        ImageView imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        final NewPendantStyleUIHandler newPendantStyleUIHandler = (NewPendantStyleUIHandler) ((NewPendantUIBusinessOwner) aLambdaS526S0200000_1.l1).LIZIZ.getValue();
        Integer numLIZJ = ((C1033403uD) aLambdaS526S0200000_1.l0).LIZ().LIZJ();
        if (numLIZJ != null) {
            iIntValue = numLIZJ.intValue();
        } else {
            iIntValue = 0;
        }
        CoinPendantConf coinPendantConf = newPendantStyleUIHandler.LIZ.LIZ;
        if (coinPendantConf != null && (animationType = coinPendantConf.getAnimationType()) != null && animationType.intValue() == 20) {
            View view = newPendantStyleUIHandler.LJIIJ;
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1vg_res_0x7f0ab523)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
            }
            View view2 = newPendantStyleUIHandler.LJIIJ;
            if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._1va_res_0x7f0ab51d)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
            View view3 = newPendantStyleUIHandler.LJIIJ;
            if (view3 != null && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.mpb)) != null) {
                imageView.setVisibility(8);
            }
            View view4 = newPendantStyleUIHandler.LJI;
            ViewGroup.LayoutParams layoutParams4 = null;
            if (view4 != null) {
                layoutParams = view4.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if ((layoutParams instanceof FrameLayout.LayoutParams) && (layoutParams3 = (FrameLayout.LayoutParams) layoutParams) != null) {
                float f = 48;
                layoutParams3.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                layoutParams3.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                layoutParams3.setMarginStart(0);
                layoutParams3.gravity = 17;
                View view5 = newPendantStyleUIHandler.LJI;
                if (view5 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view5, layoutParams3);
                }
            }
            CampaignLogger.INSTANCE.i("CommonPendantUIHandler", "updateRedPacketLottie");
            View view6 = newPendantStyleUIHandler.LJIIJ;
            if (view6 != null) {
                lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.p_9_res_0x7f0a6be8);
            } else {
                lottieAnimationView = null;
            }
            newPendantStyleUIHandler.LJIIJ(lottieAnimationView, "default_dy_pendant_animation/", "default_dy_pendant_animation.json", true, new C1030803tn(1), new C1031903ty() { // from class: X.03tu
                public DelegateAnimatorListener _d_p;

                {
                    super(0);
                }

                @Override // X.C1031903ty
                public final void LIZ(Animator animation) {
                    ImageView imageView2;
                    ImageView imageView3;
                    FrameLayout.LayoutParams layoutParams5;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    newPendantStyleUIHandler.getClass();
                    View view7 = newPendantStyleUIHandler.LJI;
                    ViewGroup.LayoutParams layoutParams6 = null;
                    if (view7 != null) {
                        layoutParams6 = view7.getLayoutParams();
                    }
                    if ((layoutParams6 instanceof FrameLayout.LayoutParams) && (layoutParams5 = (FrameLayout.LayoutParams) layoutParams6) != null) {
                        NewPendantStyleUIHandler newPendantStyleUIHandler2 = newPendantStyleUIHandler;
                        float f2 = 32;
                        layoutParams5.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        layoutParams5.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        layoutParams5.gravity = 17;
                        View view8 = newPendantStyleUIHandler2.LJI;
                        if (view8 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view8, layoutParams5);
                        }
                    }
                    NewPendantStyleUIHandler newPendantStyleUIHandler3 = newPendantStyleUIHandler;
                    newPendantStyleUIHandler3.LJIIJJI(newPendantStyleUIHandler3.LJIIJ, newPendantStyleUIHandler3.LJIIJJI);
                    View view9 = newPendantStyleUIHandler.LJIIJ;
                    if (view9 != null && (imageView3 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, R.id.p_9_res_0x7f0a6be8)) != null) {
                        imageView3.setVisibility(8);
                    }
                    View view10 = newPendantStyleUIHandler.LJIIJ;
                    if (view10 != null && (imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view10, R.id.p_8_res_0x7f0a6be7)) != null) {
                        imageView2.setVisibility(8);
                    }
                }
            });
            View view7 = newPendantStyleUIHandler.LJIIJ;
            if (view7 != null) {
                strokeTextView = (StrokeTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id._1u__res_0x7f0ab519);
            } else {
                strokeTextView = null;
            }
            if (strokeTextView != null) {
                strokeTextView.b = 0.0f;
                strokeTextView.c = 0;
                strokeTextView.init();
                strokeTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFE9B8"));
                StringBuilder sb = StringBuilderCache.get();
                sb.append('+');
                sb.append(iIntValue);
                strokeTextView.setText(StringBuilderCache.release(sb));
                layoutParams4 = strokeTextView.getLayoutParams();
            }
            if ((layoutParams4 instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams4) != null) {
                layoutParams2.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 11, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                layoutParams2.gravity = 81;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(strokeTextView, layoutParams2);
            }
            AnimatorSet animatorSet = new AnimatorSet();
            AnimatorSet animatorSet2 = new AnimatorSet();
            AnimatorSet animatorSet3 = new AnimatorSet();
            ObjectAnimator duration = ObjectAnimator.ofFloat(strokeTextView, "scaleX", 1.0f, 1.3f).setDuration(200L);
            duration.setInterpolator(new InterpolatorC300840Bjz(0.33f, 0.0f, 0.67f, 1.0f));
            ObjectAnimator duration2 = ObjectAnimator.ofFloat(strokeTextView, "scaleY", 1.0f, 1.3f).setDuration(200L);
            duration2.setInterpolator(new InterpolatorC300840Bjz(0.33f, 0.0f, 0.67f, 1.0f));
            animatorSet3.playTogether(duration, duration2);
            AnimatorSet animatorSet4 = new AnimatorSet();
            ObjectAnimator duration3 = ObjectAnimator.ofFloat(strokeTextView, "scaleX", 1.3f, 1.0f).setDuration(100L);
            duration3.setInterpolator(new InterpolatorC300840Bjz(0.33f, 0.0f, 0.67f, 1.0f));
            ObjectAnimator duration4 = ObjectAnimator.ofFloat(strokeTextView, "scaleY", 1.3f, 1.0f).setDuration(100L);
            duration4.setInterpolator(new InterpolatorC300840Bjz(0.33f, 0.0f, 0.67f, 1.0f));
            animatorSet4.playTogether(duration3, duration4);
            AnimatorSet animatorSet5 = new AnimatorSet();
            ObjectAnimator duration5 = ObjectAnimator.ofFloat(strokeTextView, "scaleX", 1.0f, 1.0f).setDuration(2000L);
            duration5.setInterpolator(new InterpolatorC300840Bjz(0.33f, 0.0f, 0.67f, 1.0f));
            ObjectAnimator duration6 = ObjectAnimator.ofFloat(strokeTextView, "scaleY", 1.0f, 1.0f).setDuration(1700L);
            duration6.setInterpolator(new InterpolatorC300840Bjz(0.33f, 0.0f, 0.67f, 1.0f));
            animatorSet5.playTogether(duration5, duration6);
            animatorSet2.playSequentially(animatorSet3, animatorSet4, animatorSet5);
            animatorSet.play(animatorSet2);
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.03tz
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    StrokeTextView strokeTextView2 = strokeTextView;
                    if (strokeTextView2 != null) {
                        strokeTextView2.setVisibility(8);
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    StrokeTextView strokeTextView2 = strokeTextView;
                    if (strokeTextView2 != null) {
                        strokeTextView2.setVisibility(8);
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    StrokeTextView strokeTextView2 = strokeTextView;
                    if (strokeTextView2 != null) {
                        strokeTextView2.setVisibility(0);
                    }
                }
            });
            animatorSet.start();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0206  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$62(kotlin.jvm.internal.ALambdaS526S0200000_1 r11) {
        /*
            Method dump skipped, instructions count: 661
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS526S0200000_1.invoke$62(kotlin.jvm.internal.ALambdaS526S0200000_1):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS526S0200000_1(Fragment fragment, Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.l1 = fragment;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS526S0200000_1(C918503bg c918503bg, VideoItemParams videoItemParams, int i) {
        super(0);
        this.$t = i;
        this.l1 = c918503bg;
        this.l0 = videoItemParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS526S0200000_1(CoinAnimatorHelper coinAnimatorHelper, CoinAnimatorHelper coinAnimatorHelper2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = coinAnimatorHelper;
        this.l0 = coinAnimatorHelper2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS526S0200000_1(Function0 function0, Function0<Boolean> function02, Function0<Boolean> function03) {
        super(0);
        this.$t = function03;
        this.l1 = function0;
        this.l0 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS526S0200000_1(DanmakuService danmakuService, EntStyle entStyle, int i) {
        super(0);
        this.$t = i;
        this.l1 = danmakuService;
        this.l0 = entStyle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS526S0200000_1(MPFBottomTabComponent mPFBottomTabComponent, C951803h3 c951803h3, int i) {
        super(0);
        this.$t = i;
        this.l1 = mPFBottomTabComponent;
        this.l0 = c951803h3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS526S0200000_1(View view, View view2, Ref.ObjectRef<Bitmap> objectRef) {
        super(0);
        this.$t = objectRef;
        this.l1 = view;
        this.l0 = view2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS526S0200000_1(BusinessStateManager businessStateManager, InterfaceC1107320eoR interfaceC1107320eoR, int i) {
        super(0);
        this.$t = i;
        this.l1 = businessStateManager;
        this.l0 = interfaceC1107320eoR;
    }
}
