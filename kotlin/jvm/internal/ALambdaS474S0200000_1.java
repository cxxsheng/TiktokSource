package kotlin.jvm.internal;

import X.C03HP;
import X.C03W9;
import X.C03WB;
import X.C03XX;
import X.C0M4G;
import X.C1030803tn;
import X.C105Y;
import X.C14HE;
import X.C1637800sc3;
import X.C19389610mh;
import X.C901703Xo;
import X.C918103bc;
import X.C920003bv;
import X.C992003nX;
import X.InterfaceC904803Yt;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS4S0300000_2;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.revenue.common.RevBitmapTranslateUtils;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.drawable.CircleProgressDrawable;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.hangout.feed.c2.component.HangoutWidgetRepoComponent$initRefresh$3$1;
import com.bytedance.ies.ugc.aweme.hangout.utils.HangoutUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.phone.smslogin.AccountSmsInputPhoneContainerFragment;
import com.ss.android.ugc.aweme.account.business.phone.smslogin.PhoneSmsLoginInputPhoneFragmentV2;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.model.VideoViewLocation;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.familiar.feed.slides.model.SlidesPhotosMultiBitrateResponse;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.feed.FeedPauseModeModulesManager;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.feed.FeedPauseModeModulesManager$closeBtnListener$2$1;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.feed.ab.FeedPauseModeBottomTabHeight;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.feed.ab.FeedPauseModeUseBottomTabApiExp;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.util.FeedPauseModeAnimateHelper;
import com.ss.android.ugc.aweme.feed.plato.business.search.longbar.component.SearchLongBarComponent;
import com.ss.android.ugc.aweme.feed.plato.business.search.longbar.viewmodel.SearchLongBarViewModel;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MPFTabLandBackComponent;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.legou.biz.api.LegouBizServiceDefault;
import com.ss.android.ugc.aweme.mate.obd.ui.MateObdBottomTabComponent;
import com.ss.android.ugc.aweme.memories.player.PlayerExtKt;
import com.ss.android.ugc.aweme.mix.model.MixPageConfig;
import com.ss.android.ugc.aweme.mix.model.MixVideoParam;
import com.ss.android.ugc.aweme.mix.recommend.quick.vh.presenter.CompilationRecommendUIPresenter;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.share_fission.feed.quick.root.pendant.click.PendantClickPresenter;
import com.ss.android.ugc.aweme.share_fission.view_model.ShareFissionFeedVM;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.campaign.coin.alienation.common_pendant.CommonPendantUIHandler;
import com.ss.android.ugc.campaign.coin.alienation.new_pendant_style.NewPendantStyleUIHandler;
import com.ss.android.ugc.campaign.coin.alienation.new_user_landing_bubble.NewUserLandingBubbleUICreator;
import com.ss.android.ugc.campaign.coin.pendant.CoinPendantView;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.android.ugc.effectmanager.common.utils.CollectionUtil;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.SuggestWord;
import com.ss.ugc.aweme.SuggestWords;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes12.dex */
public class ALambdaS474S0200000_1 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS474S0200000_1(C1030803tn c1030803tn, LottieAnimationView lottieAnimationView, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1030803tn;
        this.l0 = lottieAnimationView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS474S0200000_1(Activity activity, Activity activity2, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l0 = activity;
        this.l1 = activity2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS474S0200000_1(View view, View view2, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l0 = view;
        this.l1 = view2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS474S0200000_1(ViewGroup viewGroup, LinearLayout linearLayout, int i) {
        super(1);
        this.$t = i;
        this.l1 = viewGroup;
        this.l0 = linearLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS474S0200000_1(ImageView imageView, C1637800sc3 c1637800sc3, int i) {
        super(1);
        this.$t = i;
        this.l0 = imageView;
        this.l1 = c1637800sc3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS474S0200000_1(PopupWindow popupWindow, FragmentActivity fragmentActivity, int i) {
        super(1);
        this.$t = i;
        this.l1 = popupWindow;
        this.l0 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS474S0200000_1(Fragment fragment, MateObdBottomTabComponent mateObdBottomTabComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = fragment;
        this.l1 = mateObdBottomTabComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS474S0200000_1(CircleProgressDrawable circleProgressDrawable, TextView textView, int i) {
        super(1);
        this.$t = i;
        this.l1 = circleProgressDrawable;
        this.l0 = textView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS474S0200000_1(AccountSmsInputPhoneContainerFragment accountSmsInputPhoneContainerFragment, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = accountSmsInputPhoneContainerFragment;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS474S0200000_1(Aweme aweme, Aweme aweme2, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l0 = aweme;
        this.l1 = aweme2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS474S0200000_1(FeedItemFragmentVM feedItemFragmentVM, CompilationRecommendUIPresenter compilationRecommendUIPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = feedItemFragmentVM;
        this.l1 = compilationRecommendUIPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS474S0200000_1(QModel qModel, PendantClickPresenter pendantClickPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = qModel;
        this.l1 = pendantClickPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS474S0200000_1(CommonPendantUIHandler commonPendantUIHandler, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = commonPendantUIHandler;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS474S0200000_1(NewPendantStyleUIHandler newPendantStyleUIHandler, NewPendantStyleUIHandler newPendantStyleUIHandler2, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = newPendantStyleUIHandler;
        this.l0 = newPendantStyleUIHandler2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS474S0200000_1(NewUserLandingBubbleUICreator newUserLandingBubbleUICreator, Context context, int i) {
        super(1);
        this.$t = i;
        this.l1 = newUserLandingBubbleUICreator;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS474S0200000_1(Disposable disposable, Disposable disposable2, Function1<? super Throwable, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l0 = disposable;
        this.l1 = disposable2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS474S0200000_1(List list, List<? extends Aweme> list2, SearchLongBarComponent searchLongBarComponent) {
        super(1);
        this.$t = searchLongBarComponent;
        this.l0 = list;
        this.l1 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS474S0200000_1(List list, List<String> list2, Effect effect) {
        super(1);
        this.$t = effect;
        this.l1 = list;
        this.l0 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS474S0200000_1(Function1 function1, Function1<? super View, Unit> function12, View view) {
        super(1);
        this.$t = view;
        this.l0 = function1;
        this.l1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS474S0200000_1(Function1 function1, Function1<? super Boolean, Unit> function12, Aweme aweme) {
        super(1);
        this.$t = aweme;
        this.l1 = function1;
        this.l0 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS474S0200000_1(Function1 function1, Function1<? super Long, ? extends IGift> function12, Function1<? super IGift, Boolean> function13) {
        super(1);
        this.$t = function13;
        this.l1 = function1;
        this.l0 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS474S0200000_1(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, List<? extends Aweme> list) {
        super(1);
        this.$t = list;
        this.l0 = booleanRef;
        this.l1 = booleanRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS474S0200000_1(Ref.IntRef intRef, Ref.IntRef intRef2, Function1<? super Function1<? super Integer, Integer>, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l0 = intRef;
        this.l1 = intRef2;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            case 26:
                return invoke$26(this, obj);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj);
            case 28:
                return invoke$28(this, obj);
            case 29:
                return invoke$29(this, obj);
            case 30:
                return invoke$30(this, obj);
            case 31:
                return invoke$31(this, obj);
            case 32:
                return invoke$32(this, obj);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj);
            case 40:
                return invoke$40(this, obj);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj);
            case 48:
                return invoke$48(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS474S0200000_1 aLambdaS474S0200000_1, Object obj) {
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((View) aLambdaS474S0200000_1.l1).setVisibility(8);
        ((Function0) aLambdaS474S0200000_1.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS474S0200000_1 aLambdaS474S0200000_1, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!((Disposable) aLambdaS474S0200000_1.l0).isDisposed()) {
            ((Function1) aLambdaS474S0200000_1.l1).invoke(it);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS474S0200000_1 aLambdaS474S0200000_1, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!((Disposable) aLambdaS474S0200000_1.l0).isDisposed()) {
            ((Function1) aLambdaS474S0200000_1.l1).invoke(it);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS474S0200000_1 aLambdaS474S0200000_1, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            ((Function1) aLambdaS474S0200000_1.l0).invoke((View) aLambdaS474S0200000_1.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS474S0200000_1 aLambdaS474S0200000_1, Object obj) {
        return (Boolean) ((Function1) aLambdaS474S0200000_1.l0).invoke(((Function1) aLambdaS474S0200000_1.l1).invoke(Long.valueOf(((Number) obj).longValue())));
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS474S0200000_1 aLambdaS474S0200000_1, Object obj) {
        return (Boolean) ((Function1) aLambdaS474S0200000_1.l0).invoke(((Function1) aLambdaS474S0200000_1.l1).invoke(Long.valueOf(((Number) obj).longValue())));
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS474S0200000_1 aLambdaS474S0200000_1, Object obj) {
        Effect it = (Effect) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((Function1) aLambdaS474S0200000_1.l1).invoke((Effect) aLambdaS474S0200000_1.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS474S0200000_1 aLambdaS474S0200000_1, Object obj) {
        Effect it = (Effect) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((Function1) aLambdaS474S0200000_1.l1).invoke((Effect) aLambdaS474S0200000_1.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS474S0200000_1 aLambdaS474S0200000_1, Object obj) {
        Effect it = (Effect) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((Function1) aLambdaS474S0200000_1.l1).invoke((Effect) aLambdaS474S0200000_1.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS474S0200000_1 aLambdaS474S0200000_1, Object obj) {
        return (Boolean) ((Function1) aLambdaS474S0200000_1.l0).invoke(((Function1) aLambdaS474S0200000_1.l1).invoke(Long.valueOf(((Number) obj).longValue())));
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS474S0200000_1 aLambdaS474S0200000_1, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((NewPendantStyleUIHandler) aLambdaS474S0200000_1.l1).LJII();
        ((Function1) aLambdaS474S0200000_1.l0).invoke(Boolean.valueOf(zBooleanValue));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS474S0200000_1 aLambdaS474S0200000_1, Object obj) {
        View throttleClick = (View) obj;
        Intrinsics.checkNotNullParameter(throttleClick, "$this$throttleClick");
        ((CoinPendantView) aLambdaS474S0200000_1.l1).LJJIFFI((View.OnClickListener) aLambdaS474S0200000_1.l0, throttleClick);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS474S0200000_1 aLambdaS474S0200000_1, Object obj) {
        View throttleClick = (View) obj;
        Intrinsics.checkNotNullParameter(throttleClick, "$this$throttleClick");
        ((CoinPendantView) aLambdaS474S0200000_1.l1).LJJIFFI((View.OnClickListener) aLambdaS474S0200000_1.l0, throttleClick);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS474S0200000_1 aLambdaS474S0200000_1, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!((Disposable) aLambdaS474S0200000_1.l0).isDisposed()) {
            ((Function1) aLambdaS474S0200000_1.l1).invoke(it);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS474S0200000_1 aLambdaS474S0200000_1, Object obj) {
        long jLongValue = ((Number) obj).longValue();
        ((Function1) aLambdaS474S0200000_1.l1).invoke(new ALambdaS10S0000100_1(jLongValue, 6));
        ((Function1) aLambdaS474S0200000_1.l0).invoke(Long.valueOf(jLongValue));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS474S0200000_1 aLambdaS474S0200000_1, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        Ref.IntRef intRef = (Ref.IntRef) aLambdaS474S0200000_1.l0;
        if (iIntValue != intRef.element) {
            intRef.element = iIntValue;
            ((Function1) aLambdaS474S0200000_1.l1).invoke(AFLambdaS353S0000000_1.get$arr$(50));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS474S0200000_1 aLambdaS474S0200000_1, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        Ref.IntRef intRef = (Ref.IntRef) aLambdaS474S0200000_1.l0;
        if (iIntValue != intRef.element) {
            intRef.element = iIntValue;
            ((Function1) aLambdaS474S0200000_1.l1).invoke(AFLambdaS353S0000000_1.get$arr$(51));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS474S0200000_1 aLambdaS474S0200000_1, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        Ref.IntRef intRef = (Ref.IntRef) aLambdaS474S0200000_1.l0;
        if (iIntValue != intRef.element) {
            intRef.element = iIntValue;
            ((Function1) aLambdaS474S0200000_1.l1).invoke(AFLambdaS353S0000000_1.get$arr$(56));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS474S0200000_1 aLambdaS474S0200000_1, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setImageResource(R.drawable.__res_0x7f082ecc);
        DrawableCompat.setTint(imageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((Activity) aLambdaS474S0200000_1.l0, R.color.TextReverse));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2((Function0) aLambdaS474S0200000_1.l1, 2100));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS474S0200000_1 aLambdaS474S0200000_1, Object obj) {
        if (((String) obj) != null) {
            MPFTabLandBackComponent mPFTabLandBackComponent = (MPFTabLandBackComponent) aLambdaS474S0200000_1.l1;
            Ref.BooleanRef booleanRef = (Ref.BooleanRef) aLambdaS474S0200000_1.l0;
            C0M4G.LIZ(mPFTabLandBackComponent.getActivity()).v.postValue(Boolean.TRUE);
            booleanRef.element = true;
        } else {
            ((Ref.BooleanRef) aLambdaS474S0200000_1.l0).element = false;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS474S0200000_1 aLambdaS474S0200000_1, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        ((CircleProgressDrawable) aLambdaS474S0200000_1.l1).setProgress(iIntValue);
        TextView textView = (TextView) aLambdaS474S0200000_1.l0;
        if (textView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(iIntValue);
            sb.append('%');
            textView.setText(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS474S0200000_1 aLambdaS474S0200000_1, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            C19389610mh.LIZ("MateObdBottomTabComponent - try resume play when begin done anim");
            if (((Fragment) aLambdaS474S0200000_1.l0).isVisible()) {
                ((MateObdBottomTabComponent) aLambdaS474S0200000_1.l1).a.feedPlayerContext().LJJIZ();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS474S0200000_1 aLambdaS474S0200000_1, Object obj) {
        View view;
        Pair pair = (Pair) obj;
        if (pair != null) {
            if (((Number) pair.getFirst()).intValue() == 1) {
                view = (View) aLambdaS474S0200000_1.l1;
            } else {
                view = (View) ((Ref.ObjectRef) aLambdaS474S0200000_1.l0).element;
            }
            PlayerExtKt.LIZ(view, ((Boolean) pair.getSecond()).booleanValue());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS474S0200000_1 aLambdaS474S0200000_1, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss((PopupWindow) aLambdaS474S0200000_1.l1);
        if (((FragmentActivity) aLambdaS474S0200000_1.l0) == ActivityStack.getTopActivity()) {
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS474S0200000_1.l0;
            Drawable drawable = ContextCompat.getDrawable(fragmentActivity, R.drawable.__res_0x7f08300d);
            if (drawable != null) {
                drawable.setTint(-1);
            } else {
                drawable = null;
            }
            DuxToastV2.makeShowSystemToast$default(duxToastV2, fragmentActivity, "生成失败", drawable, null, 0, false, null, false, 248, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS474S0200000_1 aLambdaS474S0200000_1, Object obj) {
        View doIfNotNull = (View) obj;
        Intrinsics.checkNotNullParameter(doIfNotNull, "$this$doIfNotNull");
        doIfNotNull.setBackground(ContextCompat.getDrawable(((ViewGroup) aLambdaS474S0200000_1.l1).getContext(), R.drawable.__res_0x7f085890));
        if (doIfNotNull.getParent() == null) {
            ((LinearLayout) aLambdaS474S0200000_1.l0).addView(doIfNotNull);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS474S0200000_1 aLambdaS474S0200000_1, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PhotoMultiBitrateLoader loadMore failed: ");
        sb.append(((Throwable) obj).getMessage());
        CrashlyticsWrapper.log(4, "SlidesPhotosMultiBitrateRepository", StringBuilderCache.release(sb));
        Function1 function1 = (Function1) aLambdaS474S0200000_1.l1;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
        List<String> list = C03W9.LIZIZ;
        TypeIntrinsics.asMutableCollection(list).remove(((Aweme) aLambdaS474S0200000_1.l0).getAid());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS474S0200000_1 aLambdaS474S0200000_1, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        ((CircleProgressDrawable) aLambdaS474S0200000_1.l1).setProgress(iIntValue);
        TextView textView = (TextView) aLambdaS474S0200000_1.l0;
        if (textView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(iIntValue);
            sb.append('%');
            textView.setText(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS474S0200000_1 aLambdaS474S0200000_1, Object obj) {
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewParent parent;
        ((Boolean) obj).booleanValue();
        ((CommonPendantUIHandler) aLambdaS474S0200000_1.l1).LJFF = false;
        View view2 = (View) aLambdaS474S0200000_1.l0;
        Object parent2 = null;
        if (view2 != null && (parent = view2.getParent()) != null) {
            parent2 = parent.getParent();
        }
        if ((parent2 instanceof View) && (view = (View) parent2) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d2y)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS474S0200000_1 aLambdaS474S0200000_1, Object obj) {
        if (((Boolean) obj).booleanValue() && (((C1030803tn) aLambdaS474S0200000_1.l1).LIZIZ() || ((C1030803tn) aLambdaS474S0200000_1.l1).LIZLLL())) {
            ((LottieAnimationView) aLambdaS474S0200000_1.l0).playAnimation();
            CampaignLogger.INSTANCE.i("CommonPendantUIHandler", "lottieAnimationView hadShowNodeAnimation:");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS474S0200000_1 aLambdaS474S0200000_1, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("edgeExtend ");
        sb.append((View) aLambdaS474S0200000_1.l0);
        campaignLogger.i("WatchExperienceAnimationHandler", StringBuilderCache.release(sb));
        if (zBooleanValue) {
            ((Function1) aLambdaS474S0200000_1.l1).invoke(Boolean.TRUE);
        } else {
            ((Function1) aLambdaS474S0200000_1.l1).invoke(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS474S0200000_1 aLambdaS474S0200000_1, Object obj) {
        if (((Boolean) obj).booleanValue() && (((C1030803tn) aLambdaS474S0200000_1.l1).LIZIZ() || ((C1030803tn) aLambdaS474S0200000_1.l1).LIZLLL())) {
            ((LottieAnimationView) aLambdaS474S0200000_1.l0).playAnimation();
            CampaignLogger.INSTANCE.i("CommonPendantUIHandler", "lottieAnimationView hadShowNodeAnimation:");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS474S0200000_1 aLambdaS474S0200000_1, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("edgeExtend ");
        sb.append((View) aLambdaS474S0200000_1.l0);
        campaignLogger.i("WatchExperienceAnimationHandler", StringBuilderCache.release(sb));
        if (zBooleanValue) {
            ((Function1) aLambdaS474S0200000_1.l1).invoke(Boolean.TRUE);
        } else {
            ((Function1) aLambdaS474S0200000_1.l1).invoke(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS474S0200000_1 aLambdaS474S0200000_1, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("edgeExtend ");
        sb.append((View) aLambdaS474S0200000_1.l0);
        campaignLogger.i("WatchExperienceAnimationHandler", StringBuilderCache.release(sb));
        if (zBooleanValue) {
            ((Function1) aLambdaS474S0200000_1.l1).invoke(Boolean.TRUE);
        } else {
            ((Function1) aLambdaS474S0200000_1.l1).invoke(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS474S0200000_1 aLambdaS474S0200000_1, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Map) aLambdaS474S0200000_1.l1).put("code", 1);
        ((Map) aLambdaS474S0200000_1.l1).put("data", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("success", Boolean.valueOf(zBooleanValue))));
        ((IDLXBridgeMethod.Callback) aLambdaS474S0200000_1.l0).invoke((Map) aLambdaS474S0200000_1.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS474S0200000_1 aLambdaS474S0200000_1, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PhotoMultiBitrateLoader loadMore failed: ");
        sb.append(((Throwable) obj).getMessage());
        CrashlyticsWrapper.log(4, "SlidesPhotosMultiBitrateRepository", StringBuilderCache.release(sb));
        Function1 function1 = (Function1) aLambdaS474S0200000_1.l1;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
        List<String> list = C03WB.LIZIZ;
        TypeIntrinsics.asMutableCollection(list).remove(((Aweme) aLambdaS474S0200000_1.l0).getAid());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS474S0200000_1 aLambdaS474S0200000_1, Object obj) {
        ConstraintLayout constraintLayout;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((AccountSmsInputPhoneContainerFragment) aLambdaS474S0200000_1.l1).requireView(), R.id.title);
        if (zBooleanValue) {
            if (textView != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("登录");
                LegouBizServiceDefault.LJJIJLIJ().LJJIFFI();
                sb.append("");
                textView.setText(StringBuilderCache.release(sb));
            }
            ViewGroup.LayoutParams layoutParams = null;
            if (textView != null) {
                layoutParams = textView.getLayoutParams();
            }
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.setMarginEnd(0);
                marginLayoutParams.width = -2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, marginLayoutParams);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS474S0200000_1.l0, R.id.d0e);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof ConstraintLayout) && (constraintLayout = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
                ConstraintSet constraintSet = new ConstraintSet();
                constraintSet.clone(constraintLayout);
                constraintSet.clear(R.id.title, 7);
                constraintSet.clear(R.id.title, 2);
                constraintSet.applyTo(constraintLayout);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS474S0200000_1 aLambdaS474S0200000_1, Object obj) {
        ConstraintLayout constraintLayout;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((PhoneSmsLoginInputPhoneFragmentV2) aLambdaS474S0200000_1.l1).requireView(), R.id.title);
        if (zBooleanValue) {
            if (textView != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("登录");
                LegouBizServiceDefault.LJJIJLIJ().LJJIFFI();
                sb.append("");
                textView.setText(StringBuilderCache.release(sb));
            }
            ViewGroup.LayoutParams layoutParams = null;
            if (textView != null) {
                layoutParams = textView.getLayoutParams();
            }
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.setMarginEnd(0);
                marginLayoutParams.width = -2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, marginLayoutParams);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS474S0200000_1.l0, R.id.root_view);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof ConstraintLayout) && (constraintLayout = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
                ConstraintSet constraintSet = new ConstraintSet();
                constraintSet.clone(constraintLayout);
                constraintSet.clear(R.id.title, 7);
                constraintSet.clear(R.id.title, 2);
                constraintSet.applyTo(constraintLayout);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS474S0200000_1 aLambdaS474S0200000_1, Object obj) {
        String desc;
        SlidesPhotosMultiBitrateResponse response = (SlidesPhotosMultiBitrateResponse) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PhotoMultiBitrateLoader aweme:");
        Aweme aweme = (Aweme) aLambdaS474S0200000_1.l0;
        if (aweme != null) {
            desc = aweme.getDesc();
        } else {
            desc = null;
        }
        sb.append(desc);
        sb.append(" Response:");
        sb.append(response);
        StringBuilderCache.release(sb);
        Intrinsics.checkNotNull(response);
        Aweme aweme2 = (Aweme) aLambdaS474S0200000_1.l0;
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(aweme2, "aweme");
        if (!CollectionUtil.isListEmpty(response.LJJLIIIJLJLI())) {
            aweme2.imgBitrate = response.LJJLIIIJLJLI();
            AwemeService.LJIJI().LLIIIZ(aweme2);
        }
        Function1 function1 = (Function1) aLambdaS474S0200000_1.l1;
        if (function1 != null) {
            function1.invoke(Boolean.TRUE);
        }
        List<String> list = C03W9.LIZIZ;
        TypeIntrinsics.asMutableCollection(list).remove(((Aweme) aLambdaS474S0200000_1.l0).getAid());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS474S0200000_1 aLambdaS474S0200000_1, Object obj) {
        LottieAnimationView edgeLottieView;
        final View throttleClick = (View) obj;
        Intrinsics.checkNotNullParameter(throttleClick, "$this$throttleClick");
        CoinPendantView coinPendantView = (CoinPendantView) aLambdaS474S0200000_1.l1;
        if (coinPendantView.K && (edgeLottieView = coinPendantView.getEdgeLottieView()) != null && edgeLottieView.isAnimating()) {
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            LottieAnimationView edgeLottieView2 = ((CoinPendantView) aLambdaS474S0200000_1.l1).getEdgeLottieView();
            if (edgeLottieView2 != null) {
                final CoinPendantView coinPendantView2 = (CoinPendantView) aLambdaS474S0200000_1.l1;
                final View.OnClickListener onClickListener = (View.OnClickListener) aLambdaS474S0200000_1.l0;
                edgeLottieView2.addAnimatorListener(new AnimatorListenerAdapter() { // from class: X.04C4
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        if (!booleanRef.element) {
                            CampaignLogger.INSTANCE.d("CoinPendantView", "edgeLottieView: onAnimationCancel");
                            booleanRef.element = true;
                            LottieAnimationView edgeLottieView3 = coinPendantView2.getEdgeLottieView();
                            if (edgeLottieView3 != null) {
                                edgeLottieView3.removeAnimatorListener(this);
                            }
                            onClickListener.onClick(throttleClick);
                            coinPendantView2.LJJIII(null);
                            coinPendantView2.LJJIIZI();
                        }
                        super.onAnimationCancel(animation);
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        if (!booleanRef.element) {
                            CampaignLogger.INSTANCE.d("CoinPendantView", "edgeLottieView: onAnimationEnd");
                            booleanRef.element = true;
                            LottieAnimationView edgeLottieView3 = coinPendantView2.getEdgeLottieView();
                            if (edgeLottieView3 != null) {
                                edgeLottieView3.removeAnimatorListener(this);
                            }
                            onClickListener.onClick(throttleClick);
                            coinPendantView2.LJJIII(null);
                            coinPendantView2.LJJIIZI();
                        }
                        super.onAnimationEnd(animation);
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        if (!booleanRef.element) {
                            CampaignLogger.INSTANCE.d("CoinPendantView", "edgeLottieView: onAnimationRepeat");
                            booleanRef.element = true;
                            LottieAnimationView edgeLottieView3 = coinPendantView2.getEdgeLottieView();
                            if (edgeLottieView3 != null) {
                                edgeLottieView3.removeAnimatorListener(this);
                            }
                            onClickListener.onClick(throttleClick);
                            coinPendantView2.LJJIII(null);
                            coinPendantView2.LJJIIZI();
                        }
                        super.onAnimationRepeat(animation);
                    }
                });
            }
        } else {
            ((View.OnClickListener) aLambdaS474S0200000_1.l0).onClick(throttleClick);
            ((CoinPendantView) aLambdaS474S0200000_1.l1).LJJIII(null);
            ((CoinPendantView) aLambdaS474S0200000_1.l1).LJJIIZI();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0040 A[PHI: r4
      0x0040: PHI (r4v2 java.lang.String) = (r4v0 java.lang.String), (r4v3 java.lang.String) binds: [B:7:0x000e, B:5:0x000a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$48(kotlin.jvm.internal.ALambdaS474S0200000_1 r5, java.lang.Object r6) {
        /*
            org.json.JSONObject r6 = (org.json.JSONObject) r6
            if (r6 == 0) goto Lc
            java.lang.String r0 = "tag"
            java.lang.String r4 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getString(r6, r0)
            if (r4 != 0) goto L40
        Lc:
            java.lang.String r4 = ""
            if (r6 != 0) goto L40
            r0 = 0
        L11:
            float r3 = (float) r0
            r0 = 1120403456(0x42c80000, float:100.0)
            float r3 = r3 / r0
            java.lang.Object r2 = r5.l1
            java.util.List r2 = (java.util.List) r2
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = (com.ss.android.ugc.effectmanager.effect.model.Effect) r0
            java.lang.String r0 = r0.getUnzipPath()
            r1.append(r0)
            r0 = 58
            r1.append(r0)
            r1.append(r4)
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.add(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L40:
            java.lang.String r0 = "value"
            int r0 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getInt(r6, r0)
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS474S0200000_1.invoke$48(kotlin.jvm.internal.ALambdaS474S0200000_1, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS474S0200000_1 aLambdaS474S0200000_1, Object obj) {
        List list = (List) obj;
        if (((Ref.BooleanRef) aLambdaS474S0200000_1.l0).element && list != null) {
            List list2 = (List) aLambdaS474S0200000_1.l1;
            ArrayList arrayList = new ArrayList();
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                String aid = ((Aweme) it.next()).getAid();
                if (aid != null) {
                    arrayList.add(aid);
                }
            }
            if (!HangoutUtilsKt.LJIIJ(list, arrayList, (HangoutWidgetRepoComponent$initRefresh$3$1) new Function2<Aweme, String, Boolean>() { // from class: com.bytedance.ies.ugc.aweme.hangout.feed.c2.component.HangoutWidgetRepoComponent$initRefresh$3$1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Boolean invoke(Aweme aweme, String str) {
                    Aweme aweme2 = aweme;
                    String aid2 = str;
                    Intrinsics.checkNotNullParameter(aweme2, "aweme");
                    Intrinsics.checkNotNullParameter(aid2, "aid");
                    return Boolean.valueOf(Intrinsics.areEqual(aweme2.getAid(), aid2));
                }
            })) {
                for (Aweme aweme : CollectionsKt___CollectionsKt.reversed((List) aLambdaS474S0200000_1.l1)) {
                    list.add(0, aweme);
                    C03HP c03hp = new Object() { // from class: X.03HP
                    };
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("loadWidgetData refresh add ");
                    sb.append(aweme.getAid());
                    C105Y.LIZ(c03hp, StringBuilderCache.release(sb));
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS474S0200000_1 aLambdaS474S0200000_1, Object obj) {
        String desc;
        SlidesPhotosMultiBitrateResponse response = (SlidesPhotosMultiBitrateResponse) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PhotoMultiBitrateLoader aweme:");
        Aweme aweme = (Aweme) aLambdaS474S0200000_1.l0;
        if (aweme != null) {
            desc = aweme.getDesc();
        } else {
            desc = null;
        }
        sb.append(desc);
        sb.append(" Response:");
        sb.append(response);
        StringBuilderCache.release(sb);
        Intrinsics.checkNotNull(response);
        Aweme aweme2 = (Aweme) aLambdaS474S0200000_1.l0;
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(aweme2, "aweme");
        if (!CollectionUtil.isListEmpty(response.LJJLIIIJLJLI())) {
            aweme2.imgBitrate = response.LJJLIIIJLJLI();
            AwemeService.LJIJI().LLIIIZ(aweme2);
        }
        Function1 function1 = (Function1) aLambdaS474S0200000_1.l1;
        if (function1 != null) {
            function1.invoke(Boolean.TRUE);
        }
        List<String> list = C03WB.LIZIZ;
        TypeIntrinsics.asMutableCollection(list).remove(((Aweme) aLambdaS474S0200000_1.l0).getAid());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS474S0200000_1 aLambdaS474S0200000_1, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            float fMin = Math.min(bitmap.getWidth(), bitmap.getHeight()) / 2.0f;
            float f = 1.2f * fMin;
            PointF pointF = new PointF(-f, (fMin * 2) - f);
            try {
                Bitmap bitmapLIZIZ = RevBitmapTranslateUtils.LIZIZ(bitmap);
                if (bitmapLIZIZ != null) {
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapLIZIZ.getWidth(), bitmapLIZIZ.getHeight(), Bitmap.Config.ARGB_8888);
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                    Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                    Paint paint = new Paint();
                    paint.setAntiAlias(true);
                    canvas.drawARGB(0, 0, 0, 0);
                    paint.setColor(ViewCompat.MEASURED_STATE_MASK);
                    paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OUT));
                    float f2 = pointF.x;
                    float f3 = pointF.y;
                    float f4 = 2.0f * f;
                    canvas.drawRoundRect(new RectF(f2, f3, f2 + f4, f4 + f3), f, f, paint);
                    Rect rect = new Rect(0, 0, bitmapLIZIZ.getWidth(), bitmapLIZIZ.getHeight());
                    canvas.drawBitmap(bitmapLIZIZ, rect, rect, paint);
                    bitmap = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.rev1.com.rev5", "gcre5bit", "java/lang/Exception", ProfileManager.VERSION);
            } catch (OutOfMemoryError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.l.rev1.com.rev5", "gcre5bit", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
                bitmap = null;
            }
            ImageView imageView = (ImageView) aLambdaS474S0200000_1.l0;
            if (imageView != null) {
                imageView.setImageBitmap(bitmap);
            }
            ((C1637800sc3) aLambdaS474S0200000_1.l1).invalidate();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS474S0200000_1 aLambdaS474S0200000_1, Object obj) {
        List<SuggestWord> list;
        JSONObject jSONObjectOptJSONObject;
        SearchLongBarViewModel it = (SearchLongBarViewModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List list2 = (List) aLambdaS474S0200000_1.l0;
        SearchLongBarComponent searchLongBarComponent = (SearchLongBarComponent) aLambdaS474S0200000_1.l1;
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            SuggestWords suggestWords = ((Aweme) it2.next()).getSuggestWords();
            if (suggestWords != null && (list = suggestWords.suggestWords) != null) {
                int i = 0;
                for (Object obj2 : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    SuggestWord suggestWord = (SuggestWord) obj2;
                    if (Intrinsics.areEqual(suggestWord.scene, "feed_search_box")) {
                        Intrinsics.checkNotNull(suggestWord);
                        searchLongBarComponent.getClass();
                        try {
                            String str = suggestWord.extraInfo;
                            if (str != null && (jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("crowd")) != null && jSONObjectOptJSONObject.optInt("ban", -1) == 1) {
                                searchLongBarComponent.LJL(AFLambdaS384S0000000_26.get$arr$(43));
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.sea.lon9.com3.sea321", "gsig1fsug1wo", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                    i = i2;
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS474S0200000_1 aLambdaS474S0200000_1, Object obj) {
        Pair pair = (Pair) obj;
        if (Intrinsics.areEqual(((FeedItemFragmentVM) aLambdaS474S0200000_1.l0).b.getValue(), Boolean.TRUE)) {
            if (((Boolean) pair.getFirst()).booleanValue()) {
                final CompilationRecommendUIPresenter compilationRecommendUIPresenter = (CompilationRecommendUIPresenter) aLambdaS474S0200000_1.l1;
                final String str = (String) pair.getSecond();
                if (compilationRecommendUIPresenter.getView().getAlpha() != 0.0f) {
                    ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(150L);
                    duration.addUpdateListener(new AUListenerS189S0100000_1(compilationRecommendUIPresenter, CameraPositionSearchWaitTime.DEFAULT));
                    Intrinsics.checkNotNull(duration);
                    TimonTransmit.android_animation_Animator_addListener(duration, new Animator.AnimatorListener() { // from class: X.0uCj
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animator) {
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animator) {
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animator) {
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                            String string;
                            String str2;
                            String string2;
                            String string3;
                            String string4;
                            Map<String, String> map;
                            Map<String, String> map2;
                            Map<String, String> map3;
                            Map<String, String> map4;
                            String str3;
                            Map<String, String> map5;
                            CompilationRecommendUIPresenter compilationRecommendUIPresenter2 = compilationRecommendUIPresenter;
                            String str4 = str;
                            Aweme aweme = compilationRecommendUIPresenter2.videoItemParams.getAweme();
                            if (aweme != null) {
                                VideoViewLocation videoViewLocationV = compilationRecommendUIPresenter2.V();
                                Context context = QPresenterKt.getContext(compilationRecommendUIPresenter2);
                                MixVideoParam mixVideoParam = new MixVideoParam();
                                mixVideoParam.setMixInfo(aweme.getMixInfo());
                                C0MIB c0mib = compilationRecommendUIPresenter2.U().b;
                                String string5 = null;
                                if (c0mib != null && (map5 = c0mib.LJIIZILJ) != null) {
                                    string = FormatExtensionKtKt.getString(map5, "origin_compilation_entrance");
                                } else {
                                    string = null;
                                }
                                mixVideoParam.originCompilationEntrance = string;
                                String aid = aweme.getAid();
                                String str5 = "";
                                if (aid == null) {
                                    aid = "";
                                }
                                mixVideoParam.setAid(aid);
                                MixStruct mixStructYk1 = compilationRecommendUIPresenter2.U().Yk1();
                                if (mixStructYk1 == null || (str2 = mixStructYk1.mixId) == null) {
                                    str2 = "";
                                }
                                mixVideoParam.preMixId = str2;
                                mixVideoParam.setPreviousPage("compilation_play");
                                mixVideoParam.setShowDialogMixList(false);
                                mixVideoParam.compensateVideoPlayEvent = true;
                                mixVideoParam.enterEpisode = C1694890u68.LJFF(aweme);
                                mixVideoParam.videoViewLocation = compilationRecommendUIPresenter2.V();
                                mixVideoParam.enterMethod = str4;
                                HashMap<String, String> map6 = new HashMap<>();
                                C0MIB c0mib2 = compilationRecommendUIPresenter2.U().b;
                                if (c0mib2 != null && (str3 = c0mib2.LIZ) != null) {
                                    str5 = str3;
                                }
                                map6.put("previous_second_page", str5);
                                if (Intrinsics.areEqual(str5, "homepage_mediumvideo")) {
                                    C0MIB c0mib3 = compilationRecommendUIPresenter2.U().b;
                                    if (c0mib3 != null && (map4 = c0mib3.LJIIZILJ) != null) {
                                        string2 = FormatExtensionKtKt.getString(map4, "compilation_recommend_type");
                                    } else {
                                        string2 = null;
                                    }
                                    map6.put("compilation_recommend_type", string2);
                                    C0MIB c0mib4 = compilationRecommendUIPresenter2.U().b;
                                    if (c0mib4 != null && (map3 = c0mib4.LJIIZILJ) != null) {
                                        string3 = FormatExtensionKtKt.getString(map3, "card_type");
                                    } else {
                                        string3 = null;
                                    }
                                    map6.put("card_type", string3);
                                    C0MIB c0mib5 = compilationRecommendUIPresenter2.U().b;
                                    if (c0mib5 != null && (map2 = c0mib5.LJIIZILJ) != null) {
                                        string4 = FormatExtensionKtKt.getString(map2, "data_type");
                                    } else {
                                        string4 = null;
                                    }
                                    map6.put("data_type", string4);
                                    C0MIB c0mib6 = compilationRecommendUIPresenter2.U().b;
                                    if (c0mib6 != null && (map = c0mib6.LJIIZILJ) != null) {
                                        string5 = FormatExtensionKtKt.getString(map, "is_medium_video_page");
                                    }
                                    map6.put("is_medium_video_page", string5);
                                }
                                mixVideoParam.logExtraMap = map6;
                                mixVideoParam.compilationEnterMethod = str4;
                                mixVideoParam.compilationPageType = "compilation_immersion_page";
                                C1699030uCo.LIZ(context, mixVideoParam, aweme, CollectionsKt__CollectionsJVMKt.listOf(aweme), new MixPageConfig(new ALambdaS905S0100000_21(videoViewLocationV, 141), false, 0, 6, null), MapsKt__MapsKt.mutableMapOf(TuplesKt.to("compilation_more_rank", String.valueOf(compilationRecommendUIPresenter2.videoItemParams.LJIJ())), TuplesKt.to("compilation_more_reason", compilationRecommendUIPresenter2.c)));
                            }
                        }
                    });
                    duration.start();
                }
            } else {
                CompilationRecommendUIPresenter compilationRecommendUIPresenter2 = (CompilationRecommendUIPresenter) aLambdaS474S0200000_1.l1;
                if (compilationRecommendUIPresenter2.getView().getAlpha() != 1.0f) {
                    ValueAnimator duration2 = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                    duration2.addUpdateListener(new AUListenerS189S0100000_1(compilationRecommendUIPresenter2, 201));
                    duration2.start();
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS474S0200000_1 aLambdaS474S0200000_1, Object obj) {
        C992003nX c992003nX;
        LottieAnimationView lottieAnimationView;
        String str;
        ShareFissionFeedVM shareFissionFeedVMLIZ;
        ShareFissionFeedVM shareFissionFeedVMLIZ2;
        LottieAnimationView lottieAnimationView2;
        QModel qModel = (QModel) aLambdaS474S0200000_1.l0;
        if (qModel instanceof C992003nX) {
            c992003nX = (C992003nX) qModel;
        } else {
            c992003nX = null;
        }
        PendantClickPresenter pendantClickPresenter = (PendantClickPresenter) aLambdaS474S0200000_1.l1;
        if (true != pendantClickPresenter.c) {
            pendantClickPresenter.c = true;
            ShareFissionFeedVM.s.LIZ.storeBoolean("share_fission_click_guide_key", true);
        }
        PendantClickPresenter pendantClickPresenter2 = (PendantClickPresenter) aLambdaS474S0200000_1.l1;
        LottieAnimationView lottieAnimationView3 = pendantClickPresenter2.b;
        if (lottieAnimationView3 != null && lottieAnimationView3.isAnimating() && (lottieAnimationView2 = pendantClickPresenter2.b) != null) {
            lottieAnimationView2.cancelAnimation();
        }
        LottieAnimationView lottieAnimationView4 = pendantClickPresenter2.b;
        if ((lottieAnimationView4 == null || lottieAnimationView4.getVisibility() != 8) && (lottieAnimationView = pendantClickPresenter2.b) != null) {
            lottieAnimationView.setVisibility(8);
        }
        if (c992003nX != null && (shareFissionFeedVMLIZ2 = c992003nX.LIZ()) != null) {
            shareFissionFeedVMLIZ2.Zk1();
        }
        if (c992003nX == null || (shareFissionFeedVMLIZ = c992003nX.LIZ()) == null || (str = shareFissionFeedVMLIZ.r) == null) {
            str = "";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("params_for_activity", "ug_activity");
        eventMapBuilderNewBuilder.appendParam("activity_name", "fission_video_share");
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("button_name", "pendant");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("sdk_activity_landing_page_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share_fission.applog.ShareFissionAppLog", "com.ss.android.ugc.aweme.share_fission.applog.ShareFissionAppLog", "mobPendantClick", "(Ljava/lang/String;)V", "0");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0076 A[PHI: r6
      0x0076: PHI (r6v3 java.lang.String) = (r6v2 java.lang.String), (r6v1 java.lang.String) binds: [B:21:0x0074, B:9:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$42(kotlin.jvm.internal.ALambdaS474S0200000_1 r10, java.lang.Object r11) {
        /*
            android.view.View r11 = (android.view.View) r11
            java.lang.String r0 = "$this$throttleClick"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            com.ss.android.ugc.campaign.log.CampaignLogger r3 = com.ss.android.ugc.campaign.log.CampaignLogger.INSTANCE
            java.lang.String r2 = "NewUserLandingBubbleUICreator"
            java.lang.String r0 = "pendant click"
            r3.i(r2, r0)
            java.lang.Object r0 = r10.l1
            com.ss.android.ugc.campaign.coin.alienation.new_user_landing_bubble.NewUserLandingBubbleUICreator r0 = (com.ss.android.ugc.campaign.coin.alienation.new_user_landing_bubble.NewUserLandingBubbleUICreator) r0
            com.ss.android.ugc.campaign.coin.alienation.new_user_landing_bubble.NewUserLandingBubbleBusinessOwner r0 = r0.LIZ
            com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf r0 = r0.LIZJ
            r5 = 0
            if (r0 == 0) goto Lae
            com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfBubble r0 = r0.getBubble()
            if (r0 == 0) goto Lae
            java.lang.String r6 = r0.getBubbleUrl()
        L25:
            if (r6 == 0) goto L2d
            int r0 = r6.length()
            if (r0 != 0) goto L76
        L2d:
            X.03vE r0 = X.C1039703vE.LIZ
            r0.getClass()
            java.util.concurrent.ConcurrentHashMap<kotlin.reflect.KClass<?>, java.lang.Object> r1 = X.C1039703vE.LIZIZ
            java.lang.Class<X.0UKK> r0 = X.C0UKK.class
            kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            java.lang.Object r4 = r1.get(r0)
            if (r4 != 0) goto L5f
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "inject not found: "
            r1.append(r0)
            java.lang.Class<X.0UKK> r0 = X.C0UKK.class
            kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            java.lang.String r0 = r0.getQualifiedName()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "CampaignServiceManager"
            r3.e(r0, r1)
        L5f:
            boolean r0 = r4 instanceof X.C0UKK
            if (r0 != 0) goto L64
            r4 = r5
        L64:
            X.0ei0 r4 = (X.InterfaceC1103330ei0) r4
            if (r4 == 0) goto L97
            java.lang.Object r0 = r4.getValue()
            X.0eot r0 = (X.C1107600eot) r0
            if (r0 == 0) goto L97
            java.lang.String r6 = r0.LJFF()
            if (r6 == 0) goto L97
        L76:
            int r0 = r6.length()
            if (r0 == 0) goto L97
            X.04CE r0 = X.C04CE.LIZIZ
            X.03vC r4 = r0.router()
            if (r4 != 0) goto L8c
            java.lang.String r0 = "router is null"
            r3.e(r2, r0)
        L89:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L8c:
            java.lang.Object r5 = r10.l0
            android.content.Context r5 = (android.content.Context) r5
            java.lang.String r7 = "coin_pendant_view"
            r8 = 0
            r9 = r8
            r4.LIZ(r5, r6, r7, r8, r9)
        L97:
            X.04CE r0 = X.C04CE.LIZIZ
            X.03tT r3 = r0.eventHelper()
            java.lang.Object r0 = r10.l1
            com.ss.android.ugc.campaign.coin.alienation.new_user_landing_bubble.NewUserLandingBubbleUICreator r0 = (com.ss.android.ugc.campaign.coin.alienation.new_user_landing_bubble.NewUserLandingBubbleUICreator) r0
            com.ss.android.ugc.campaign.coin.alienation.new_user_landing_bubble.NewUserLandingBubbleBusinessOwner r0 = r0.LIZ
            r0.getClass()
            r2 = 12
            r1 = 0
            r0 = 1
            r3.LJFF(r2, r0, r1)
            goto L89
        Lae:
            r6 = r5
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS474S0200000_1.invoke$42(kotlin.jvm.internal.ALambdaS474S0200000_1, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS474S0200000_1 aLambdaS474S0200000_1, Object obj) {
        View viewFindViewById;
        VideoItemParams videoItemParams;
        String aid;
        C03XX c03xxLIZ;
        Object objCreateFailure;
        ViewGroup viewGroup;
        C03XX c03xxLIZ2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        View viewFindViewById2;
        C901703Xo c901703Xo = (C901703Xo) obj;
        if (c901703Xo.LIZ) {
            IFeedViewHolder currentViewHolderP = ((FeedPauseModeModulesManager) aLambdaS474S0200000_1.l1).LIZ.getCurrentViewHolderP();
            if (currentViewHolderP != null && (videoItemParams = currentViewHolderP.getVideoItemParams()) != null) {
                FeedPauseModeModulesManager feedPauseModeModulesManager = (FeedPauseModeModulesManager) aLambdaS474S0200000_1.l1;
                FragmentActivity activity = (FragmentActivity) aLambdaS474S0200000_1.l0;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = feedPauseModeModulesManager.LJFF;
                final InterfaceC904803Yt module = c901703Xo.LIZIZ;
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(module, "module");
                View view = module.getView();
                View view2 = null;
                if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null || ((viewFindViewById2 = activity.findViewById(android.R.id.content)) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewById2, R.id.iis)) != null))) {
                    Aweme aweme = videoItemParams.getAweme();
                    if (aweme == null || (aid = aweme.getAid()) == null) {
                        aid = "";
                    }
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof ViewStub) {
                        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                            int i = C14HE.LJIIL;
                            C920003bv.LIZ.getClass();
                            marginLayoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, C14HE.LJIIIZ(AppMonitor.INSTANCE.getCurrentActivity()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        }
                        try {
                            objCreateFailure = ((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).inflate();
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pause_mode.fra1.f.ui.FeedPauseModeBottomBarModule", "s", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        if (Result.m1872isFailureimpl(objCreateFailure)) {
                            objCreateFailure = null;
                        }
                        if ((objCreateFailure instanceof ViewGroup) && (viewGroup = (ViewGroup) objCreateFailure) != null) {
                            viewGroup.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.03ba
                                @Override // android.view.View.OnAttachStateChangeListener
                                public final void onViewAttachedToWindow(View v) {
                                    Intrinsics.checkNotNullParameter(v, "v");
                                }

                                @Override // android.view.View.OnAttachStateChangeListener
                                public final void onViewDetachedFromWindow(View v) {
                                    Intrinsics.checkNotNullParameter(v, "v");
                                    C03XX c03xxLIZ3 = module.LIZ();
                                    if (c03xxLIZ3 != null) {
                                        c03xxLIZ3.onUnBind();
                                    }
                                }
                            });
                            viewGroup.addView(view);
                            viewGroup.setTag(R.id.iiq, aid);
                            viewGroup.setTag(R.id.iiw, videoItemParams.getEventType());
                            C03XX c03xxLIZ3 = module.LIZ();
                            if (c03xxLIZ3 != null) {
                                c03xxLIZ3.LIZLLL(view, videoItemParams);
                            }
                            FeedPauseModeAnimateHelper.LIZJ(viewGroup, false);
                            if (!module.LJFF() && (c03xxLIZ2 = module.LIZ()) != null) {
                                c03xxLIZ2.onShow();
                            }
                            view2 = viewGroup;
                        }
                    } else {
                        if (!Intrinsics.areEqual(videoItemParams.getEventType(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getTag(R.id.iiw))) {
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof ViewGroup) {
                                ViewGroup viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup2);
                                viewGroup2.addView(view);
                                viewGroup2.setTag(R.id.iiq, aid);
                                viewGroup2.setTag(R.id.iiw, videoItemParams.getEventType());
                                C03XX c03xxLIZ4 = module.LIZ();
                                if (c03xxLIZ4 != null) {
                                    c03xxLIZ4.onUnBind();
                                }
                                C03XX c03xxLIZ5 = module.LIZ();
                                if (c03xxLIZ5 != null) {
                                    c03xxLIZ5.LIZLLL(view, videoItemParams);
                                }
                            }
                        } else if (!Intrinsics.areEqual(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getTag(R.id.iiq), aid)) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setTag(R.id.iiq, aid);
                            C03XX c03xxLIZ6 = module.LIZ();
                            if (c03xxLIZ6 != null) {
                                c03xxLIZ6.onUnBind();
                            }
                            C03XX c03xxLIZ7 = module.LIZ();
                            if (c03xxLIZ7 != null) {
                                c03xxLIZ7.LIZLLL(view, videoItemParams);
                            }
                        }
                        FeedPauseModeAnimateHelper.LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, false);
                        if (!module.LJFF() && (c03xxLIZ = module.LIZ()) != null) {
                            c03xxLIZ.onShow();
                        }
                        view2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    }
                }
                feedPauseModeModulesManager.LJFF = view2;
            }
        } else {
            FragmentActivity activity2 = (FragmentActivity) aLambdaS474S0200000_1.l0;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = ((FeedPauseModeModulesManager) aLambdaS474S0200000_1.l1).LJFF;
            InterfaceC904803Yt module2 = c901703Xo.LIZIZ;
            String method = c901703Xo.LJ;
            Intrinsics.checkNotNullParameter(activity2, "activity");
            Intrinsics.checkNotNullParameter(module2, "module");
            Intrinsics.checkNotNullParameter(method, "method");
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null || ((viewFindViewById = activity2.findViewById(android.R.id.content)) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewById, R.id.iis)) != null)) {
                if (module2.LJFF()) {
                    FeedPauseModeAnimateHelper.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, true, false);
                } else {
                    C03XX c03xxLIZ8 = module2.LIZ();
                    if (c03xxLIZ8 != null) {
                        c03xxLIZ8.LIZIZ(method);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS474S0200000_1 aLambdaS474S0200000_1, Object obj) {
        VideoItemParams videoItemParams;
        Object objCreateFailure;
        String aid;
        View viewFindViewById;
        String aid2;
        C901703Xo c901703Xo = (C901703Xo) obj;
        if (c901703Xo.LIZ) {
            IFeedViewHolder currentViewHolderP = ((FeedPauseModeModulesManager) aLambdaS474S0200000_1.l1).LIZ.getCurrentViewHolderP();
            if (currentViewHolderP != null && (videoItemParams = currentViewHolderP.getVideoItemParams()) != null) {
                FeedPauseModeModulesManager feedPauseModeModulesManager = (FeedPauseModeModulesManager) aLambdaS474S0200000_1.l1;
                FragmentActivity activity = (FragmentActivity) aLambdaS474S0200000_1.l0;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = feedPauseModeModulesManager.LJ;
                final InterfaceC904803Yt module = c901703Xo.LIZIZ;
                boolean z = c901703Xo.LIZLLL;
                FeedPauseModeModulesManager$closeBtnListener$2$1 closeBtnClick = (FeedPauseModeModulesManager$closeBtnListener$2$1) feedPauseModeModulesManager.LJI.getValue();
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(module, "module");
                Intrinsics.checkNotNullParameter(closeBtnClick, "closeBtnClick");
                View view = null;
                String str = "";
                if (((Boolean) FeedPauseModeUseBottomTabApiExp.LIZ.getValue()).booleanValue()) {
                    View view2 = module.getView();
                    if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = LayoutInflater.from(activity).inflate(R.layout.__res_0x7f0d0975, (ViewGroup) null)) != null)) {
                        Aweme aweme = videoItemParams.getAweme();
                        if (aweme != null && (aid2 = aweme.getAid()) != null) {
                            str = aid2;
                        }
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getTag(R.id.iiw) != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getTag(R.id.iiq) != null) {
                            if (!Intrinsics.areEqual(videoItemParams.getEventType(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getTag(R.id.iiw))) {
                                ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.iiu);
                                if (viewGroup != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                                    viewGroup.addView(view2);
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setTag(R.id.iiq, str);
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setTag(R.id.iiw, videoItemParams.getEventType());
                                    C03XX c03xxLIZ = module.LIZ();
                                    if (c03xxLIZ != null) {
                                        c03xxLIZ.onUnBind();
                                    }
                                    C03XX c03xxLIZ2 = module.LIZ();
                                    if (c03xxLIZ2 != null) {
                                        c03xxLIZ2.LIZLLL(view2, videoItemParams);
                                    }
                                }
                            } else if (!Intrinsics.areEqual(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getTag(R.id.iiq), str)) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setTag(R.id.iiq, str);
                                C03XX c03xxLIZ3 = module.LIZ();
                                if (c03xxLIZ3 != null) {
                                    c03xxLIZ3.onUnBind();
                                }
                                C03XX c03xxLIZ4 = module.LIZ();
                                if (c03xxLIZ4 != null) {
                                    c03xxLIZ4.LIZLLL(view2, videoItemParams);
                                }
                            }
                            C918103bc.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, z, module);
                        } else {
                            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                            if (layoutParams != null) {
                                layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, ((Number) FeedPauseModeBottomTabHeight.LIZ.getValue()).intValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            }
                            ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.iiu);
                            if (viewGroup2 != null) {
                                viewGroup2.addView(view2);
                            }
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.iiv);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS4S0300000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, closeBtnClick, module, 87));
                            }
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setTag(R.id.iiq, str);
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setTag(R.id.iiw, videoItemParams.getEventType());
                            C03XX c03xxLIZ5 = module.LIZ();
                            if (c03xxLIZ5 != null) {
                                c03xxLIZ5.LIZLLL(view2, videoItemParams);
                            }
                            C918103bc.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, z, module);
                        }
                        view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    }
                    feedPauseModeModulesManager.LJ = view;
                } else {
                    View view3 = module.getView();
                    if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null || ((viewFindViewById = activity.findViewById(android.R.id.content)) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewById, R.id.iit)) != null))) {
                        Aweme aweme2 = videoItemParams.getAweme();
                        if (aweme2 != null && (aid = aweme2.getAid()) != null) {
                            str = aid;
                        }
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof ViewStub) {
                            ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                            if (layoutParams2 != null) {
                                layoutParams2.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, ((Number) FeedPauseModeBottomTabHeight.LIZ.getValue()).intValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            }
                            try {
                                objCreateFailure = ((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).inflate();
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pause_mode.fra1.f.ui.FeedPauseModeBottomTabModule", "s", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            if (Result.m1872isFailureimpl(objCreateFailure)) {
                                objCreateFailure = null;
                            }
                            view = (View) objCreateFailure;
                            if (view != null) {
                                view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.03bb
                                    @Override // android.view.View.OnAttachStateChangeListener
                                    public final void onViewAttachedToWindow(View v) {
                                        Intrinsics.checkNotNullParameter(v, "v");
                                    }

                                    @Override // android.view.View.OnAttachStateChangeListener
                                    public final void onViewDetachedFromWindow(View v) {
                                        Intrinsics.checkNotNullParameter(v, "v");
                                        C03XX c03xxLIZ6 = module.LIZ();
                                        if (c03xxLIZ6 != null) {
                                            c03xxLIZ6.onUnBind();
                                        }
                                    }
                                });
                                ViewGroup viewGroup3 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iiu);
                                if (viewGroup3 != null) {
                                    viewGroup3.addView(view3);
                                }
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iiv);
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS4S0300000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, closeBtnClick, module, 86));
                                }
                                view.setTag(R.id.iiq, str);
                                view.setTag(R.id.iiw, videoItemParams.getEventType());
                                C03XX c03xxLIZ6 = module.LIZ();
                                if (c03xxLIZ6 != null) {
                                    c03xxLIZ6.LIZLLL(view3, videoItemParams);
                                }
                                C918103bc.LIZIZ(view, z, module);
                            }
                        } else {
                            if (!Intrinsics.areEqual(videoItemParams.getEventType(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getTag(R.id.iiw))) {
                                ViewGroup viewGroup4 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.iiu);
                                if (viewGroup4 != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup4);
                                    viewGroup4.addView(view3);
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setTag(R.id.iiq, str);
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setTag(R.id.iiw, videoItemParams.getEventType());
                                    C03XX c03xxLIZ7 = module.LIZ();
                                    if (c03xxLIZ7 != null) {
                                        c03xxLIZ7.onUnBind();
                                    }
                                    C03XX c03xxLIZ8 = module.LIZ();
                                    if (c03xxLIZ8 != null) {
                                        c03xxLIZ8.LIZLLL(view3, videoItemParams);
                                    }
                                }
                            } else if (!Intrinsics.areEqual(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getTag(R.id.iiq), str)) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setTag(R.id.iiq, str);
                                C03XX c03xxLIZ9 = module.LIZ();
                                if (c03xxLIZ9 != null) {
                                    c03xxLIZ9.onUnBind();
                                }
                                C03XX c03xxLIZ10 = module.LIZ();
                                if (c03xxLIZ10 != null) {
                                    c03xxLIZ10.LIZLLL(view3, videoItemParams);
                                }
                            }
                            C918103bc.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, z, module);
                            view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        }
                        view = null;
                    }
                    feedPauseModeModulesManager.LJ = view;
                }
            }
        } else {
            C918103bc.LIZ((FragmentActivity) aLambdaS474S0200000_1.l0, ((FeedPauseModeModulesManager) aLambdaS474S0200000_1.l1).LJ, c901703Xo.LIZIZ, c901703Xo.LIZLLL, c901703Xo.LJ);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS474S0200000_1(CoinPendantView coinPendantView, View.OnClickListener onClickListener, int i) {
        super(1);
        this.$t = i;
        this.l1 = coinPendantView;
        this.l0 = onClickListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS474S0200000_1(Map map, Map<String, Object> map2, IDLXBridgeMethod.Callback callback) {
        super(1);
        this.$t = callback;
        this.l1 = map;
        this.l0 = map2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS474S0200000_1(View view, View view2, Ref.ObjectRef<View> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l1 = view;
        this.l0 = view2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS474S0200000_1(FeedPauseModeModulesManager feedPauseModeModulesManager, FragmentActivity fragmentActivity, int i) {
        super(1);
        this.$t = i;
        this.l1 = feedPauseModeModulesManager;
        this.l0 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS474S0200000_1(PhoneSmsLoginInputPhoneFragmentV2 phoneSmsLoginInputPhoneFragmentV2, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = phoneSmsLoginInputPhoneFragmentV2;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS474S0200000_1(MPFTabLandBackComponent mPFTabLandBackComponent, Ref.BooleanRef booleanRef, int i) {
        super(1);
        this.$t = i;
        this.l1 = mPFTabLandBackComponent;
        this.l0 = booleanRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS474S0200000_1(View view, View view2, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l1 = view;
        this.l0 = view2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS474S0200000_1(Function1 function1, Function1<? super Effect, Unit> function12, Effect effect) {
        super(1);
        this.$t = effect;
        this.l1 = function1;
        this.l0 = function12;
    }
}
