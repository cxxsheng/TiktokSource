package kotlin.jvm.internal;

import X.AbstractC2204671BAg;
import X.AnonymousClass1450;
import X.C09KL;
import X.C0G0D;
import X.C0ME3;
import X.C1075280dyl;
import X.C1298800jnH;
import X.C1651910syo;
import X.C1660490tCe;
import X.C1673210tXA;
import X.C1681980tlJ;
import X.C1683800toF;
import X.C1686180ts5;
import X.C1686580tsj;
import X.C1686700tsv;
import X.C1687780tuf;
import X.C1688500tvp;
import X.C1692800u2l;
import X.C1695730u7U;
import X.C1696230u8I;
import X.C16EO;
import X.C1972707hK;
import X.C21331418Td;
import X.C2376609Cv;
import X.C962050b28;
import X.InterfaceC1660450tCa;
import X.InterfaceC1662260tFV;
import X.InterfaceC1684120tol;
import X.InterfaceC1684230tow;
import X.InterfaceC1684460tpJ;
import X.InterfaceC1685040tqF;
import X.InterfaceC20180213qv;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.util.LruCache;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.format.live.strategy.FormatV2SwitchStreamStrategy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.logic.model.api.data.ProfileNaviFeatureDataModel;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesStaggerScaleAnimStore;
import com.bytedance.ies.ugc.aweme.slides.api.SlidesClipsResponse;
import com.bytedance.ies.ugc.aweme.slides.repository.SlidesClipsRepository;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.RouteIntent;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.card.CardConfig;
import com.ss.android.ugc.aweme.commercialize.util.HSBUtils;
import com.ss.android.ugc.aweme.detail.experiment.DetailDragExitABV2;
import com.ss.android.ugc.aweme.favorites.viewmodel.MediaMixAndNewMixListViewModel;
import com.ss.android.ugc.aweme.favorites.viewmodel.MediaMixListViewModel;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.bottombar.FeedCommonBottomBarPresenter;
import com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider;
import com.ss.android.ugc.aweme.feed.chapter.ChapterUtil;
import com.ss.android.ugc.aweme.feed.chapter.FeedChapterDetailPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.BackgroundBoardInfo;
import com.ss.android.ugc.aweme.feed.model.BottomBarIcon;
import com.ss.android.ugc.aweme.feed.model.BottomBarInfo;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModePresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.ui.DoubleBallLoadingDialog;
import com.ss.android.ugc.aweme.feed.ui.PenetrateTouchRelativeLayout;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.shareflip.IMShareIconFlipPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.longervideo.LandscapeClickPaymentReturnFeedData;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeSuperResolutionExperiment;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.LandscapeMLVideoMidAdsPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity.LandscapePanelPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity.LandscapePiPBgPlayPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity.LandscapePiPPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.android.ugc.aweme.lvideo.theater.recommend.RecommendVideoPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.card.guide.CardClickGuideTask;
import com.ss.android.ugc.aweme.ml.video.channel.card.holder.AbsDoubleColumnHolder;
import com.ss.android.ugc.aweme.ml.video.channel.card.questionnaire.DoubleColumnQuestionnaire;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelPlayableCardModel;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelStaticCardModel;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.route.MLVideoLargeDetailAnim;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.gesture.ScrollToMidPresenter;
import com.ss.android.ugc.aweme.payment.IsShowLimitedFreeNotice;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.TicketEntrance;
import com.ss.android.ugc.aweme.payment.qpresenter.ads.subpresenters.FeedPaymentCard2BtnPresenter;
import com.ss.android.ugc.aweme.playlet.service.IPlayletActivityStartService;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.common.utils.CollectionUtil;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder;
import com.ss.ugc.aweme.ClipPagingStruct;
import com.ss.ugc.aweme.EntertainmentProductStruct;
import com.ss.ugc.aweme.ImageUrlStruct;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public class ALambdaS256S0300000_33 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS256S0300000_33(Context context, RouteIntent routeIntent, C1696230u8I c1696230u8I, int i) {
        super(1);
        this.$t = i;
        this.l0 = context;
        this.l2 = routeIntent;
        this.l1 = c1696230u8I;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS256S0300000_33(View view, C1681980tlJ c1681980tlJ, CleanModePresenter cleanModePresenter, int i) {
        super(1);
        this.$t = i;
        this.l1 = view;
        this.l0 = c1681980tlJ;
        this.l2 = cleanModePresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS256S0300000_33(FragmentActivity fragmentActivity, FragmentActivity fragmentActivity2, Ref.ObjectRef<DoubleBallLoadingDialog> objectRef, FeedPaymentCard2BtnPresenter feedPaymentCard2BtnPresenter) {
        super(1);
        this.$t = feedPaymentCard2BtnPresenter;
        this.l0 = fragmentActivity;
        this.l1 = fragmentActivity2;
        this.l2 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS256S0300000_33(SlidesClipsRepository slidesClipsRepository, Aweme aweme, InterfaceC1660450tCa interfaceC1660450tCa, int i) {
        super(1);
        this.$t = i;
        this.l2 = slidesClipsRepository;
        this.l0 = aweme;
        this.l1 = interfaceC1660450tCa;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS256S0300000_33(Aweme aweme, Aweme aweme2, Function1<? super C1075280dyl, Unit> function1, FeedChapterDetailPresenter feedChapterDetailPresenter) {
        super(1);
        this.$t = feedChapterDetailPresenter;
        this.l0 = aweme;
        this.l1 = aweme2;
        this.l2 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS256S0300000_33(BottomBarInfo bottomBarInfo, BottomBarInfo bottomBarInfo2, FeedCommonBottomBarPresenter feedCommonBottomBarPresenter, Function1<? super SmartImageView, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l0 = bottomBarInfo;
        this.l2 = bottomBarInfo2;
        this.l1 = feedCommonBottomBarPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS256S0300000_33(FeedItemFragmentVM feedItemFragmentVM, Fragment fragment, IMShareIconFlipPresenter iMShareIconFlipPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = feedItemFragmentVM;
        this.l1 = fragment;
        this.l2 = iMShareIconFlipPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS256S0300000_33(LandscapePanelPresenter landscapePanelPresenter, C2376609Cv c2376609Cv, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.l2 = landscapePanelPresenter;
        this.l1 = c2376609Cv;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS256S0300000_33(LandscapePiPBgPlayPresenter landscapePiPBgPlayPresenter, LandscapeFeedItem landscapeFeedItem, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.l2 = landscapePiPBgPlayPresenter;
        this.l0 = landscapeFeedItem;
        this.l1 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS256S0300000_33(LandscapePiPPresenter landscapePiPPresenter, LandscapeFeedItem landscapeFeedItem, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.l2 = landscapePiPPresenter;
        this.l0 = landscapeFeedItem;
        this.l1 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS256S0300000_33(RecommendVideoPresenter recommendVideoPresenter, Aweme aweme, C09KL c09kl, int i) {
        super(1);
        this.$t = i;
        this.l2 = recommendVideoPresenter;
        this.l0 = aweme;
        this.l1 = c09kl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS256S0300000_33(AbsDoubleColumnHolder absDoubleColumnHolder, View view, MLChannelStaticCardModel mLChannelStaticCardModel, int i) {
        super(1);
        this.$t = i;
        this.l2 = absDoubleColumnHolder;
        this.l0 = view;
        this.l1 = mLChannelStaticCardModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS256S0300000_33(MLChannelStaticCardModel mLChannelStaticCardModel, View view, AbsDoubleColumnHolder absDoubleColumnHolder, int i) {
        super(1);
        this.$t = i;
        this.l1 = mLChannelStaticCardModel;
        this.l0 = view;
        this.l2 = absDoubleColumnHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS256S0300000_33(ArrayList arrayList, ArrayList<AbstractC2204671BAg> arrayList2, C962050b28 c962050b28, C0ME3 c0me3) {
        super(1);
        this.$t = c0me3;
        this.l1 = arrayList;
        this.l0 = arrayList2;
        this.l2 = c962050b28;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS256S0300000_33(Ref.LongRef longRef, Ref.LongRef longRef2, C1651910syo c1651910syo, int i) {
        super(1);
        this.$t = i;
        this.l0 = longRef;
        this.l1 = longRef2;
        this.l2 = c1651910syo;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS256S0300000_33 aLambdaS256S0300000_33, Object obj) {
        ((FeedItemFragmentVM) aLambdaS256S0300000_33.l0).v2.observe((Fragment) aLambdaS256S0300000_33.l1, (Observer) ((IMShareIconFlipPresenter) aLambdaS256S0300000_33.l2).D.getValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS256S0300000_33 aLambdaS256S0300000_33, Object obj) {
        final Pair pair = (Pair) obj;
        final FrameLayout frameLayout = (FrameLayout) aLambdaS256S0300000_33.l1;
        final C1673210tXA c1673210tXA = (C1673210tXA) aLambdaS256S0300000_33.l2;
        final BackgroundBoardInfo backgroundBoardInfo = (BackgroundBoardInfo) aLambdaS256S0300000_33.l0;
        TimonTransmit.android_view_View_post(frameLayout, new Runnable() { // from class: X.0tX9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Integer first;
                C1673210tXA c1673210tXA2 = c1673210tXA;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("AdFeedPlayerBgComponent.updateColor(");
                sb.append(pair);
                sb.append(')');
                String strRelease = StringBuilderCache.release(sb);
                c1673210tXA2.getClass();
                AdALogHelper.LJIIIIZZ("AdFeedPlayerBgComponent", strRelease);
                C1673210tXA c1673210tXA3 = c1673210tXA;
                FrameLayout frameLayout2 = frameLayout;
                Pair<Integer, Integer> pair2 = pair;
                if (pair2 != null) {
                    first = pair2.getFirst();
                } else {
                    first = null;
                }
                c1673210tXA3.getClass();
                if (first != null) {
                    first.intValue();
                    float[] fArr = new float[3];
                    Color.colorToHSV(first.intValue(), fArr);
                    float f = fArr[2] - 0.1f;
                    if (f < 0.0f) {
                        f = 0.0f;
                    }
                    fArr[2] = f;
                    GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{first.intValue(), Color.HSVToColor(fArr)});
                    gradientDrawable.setShape(0);
                    frameLayout2.setBackground(gradientDrawable);
                    frameLayout2.setVisibility(0);
                }
                Pair<Integer, Integer> pair3 = pair;
                if (pair3 != null) {
                    C1673210tXA c1673210tXA4 = c1673210tXA;
                    c1673210tXA4.LJJLIIIJJIZ(pair3.getFirst(), pair3.getSecond(), backgroundBoardInfo);
                    c1673210tXA4.LJJLIIIJLLLLLLLZ();
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS256S0300000_33 aLambdaS256S0300000_33, Object obj) {
        Ref.LongRef longRef = (Ref.LongRef) aLambdaS256S0300000_33.l0;
        long j = longRef.element;
        Ref.LongRef longRef2 = (Ref.LongRef) aLambdaS256S0300000_33.l1;
        long j2 = j - longRef2.element;
        longRef.element = j2;
        long j3 = longRef2.element;
        if (j2 < j3) {
            ((C1651910syo) aLambdaS256S0300000_33.l2).LIZIZ(j3, true);
        } else {
            ((C1651910syo) aLambdaS256S0300000_33.l2).LIZIZ(j3, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS256S0300000_33 aLambdaS256S0300000_33, Object obj) {
        ViewGroup viewGroup;
        MLChannelStaticCardModel mLChannelStaticCardModel = ((AbsDoubleColumnHolder) aLambdaS256S0300000_33.l2).l;
        if (mLChannelStaticCardModel != null && mLChannelStaticCardModel.e) {
            CardClickGuideTask cardClickGuideTask = CardClickGuideTask.b;
            View view = (View) aLambdaS256S0300000_33.l0;
            if (view instanceof ViewGroup) {
                viewGroup = (ViewGroup) view;
            } else {
                viewGroup = null;
            }
            Aweme aweme = ((MLChannelStaticCardModel) aLambdaS256S0300000_33.l1).a;
            cardClickGuideTask.getClass();
            CardClickGuideTask.LJI(viewGroup, aweme);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS256S0300000_33 aLambdaS256S0300000_33, Object obj) {
        Dialog dialog;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        try {
            FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS256S0300000_33.l0;
            if (fragmentActivity != null && !fragmentActivity.isFinishing() && (dialog = (Dialog) ((Ref.ObjectRef) aLambdaS256S0300000_33.l1).element) != null) {
                dialog.dismiss();
            }
            if (!zBooleanValue) {
                FeedPaymentCard2BtnPresenter feedPaymentCard2BtnPresenter = (FeedPaymentCard2BtnPresenter) aLambdaS256S0300000_33.l2;
                feedPaymentCard2BtnPresenter.f11539X = true;
                feedPaymentCard2BtnPresenter.LJJLIIIJJIZ();
            }
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.qp.ads8.subpresenters.FeedPaymentCard2BtnPresenter$openAd$1", "inv1", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS256S0300000_33 aLambdaS256S0300000_33, Object obj) {
        Uri uri;
        IPlayletActivityStartService iPlayletActivityStartServiceActivity = PlayletServiceProvider.INSTANCE.activity();
        Context context = (Context) aLambdaS256S0300000_33.l0;
        RouteIntent routeIntent = (RouteIntent) aLambdaS256S0300000_33.l2;
        if (routeIntent != null) {
            uri = routeIntent.getUri();
        } else {
            uri = null;
        }
        iPlayletActivityStartServiceActivity.LIZ(context, uri, Intrinsics.areEqual((C1696230u8I) aLambdaS256S0300000_33.l1, C1298800jnH.LIZIZ));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS256S0300000_33 aLambdaS256S0300000_33, Object obj) {
        Bitmap it = (Bitmap) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Lazy lazy = HSBUtils.LIZ;
        HSBUtils.LIZIZ(new ALambdaS256S0300000_33((FrameLayout) aLambdaS256S0300000_33.l1, (C1673210tXA) aLambdaS256S0300000_33.l2, (BackgroundBoardInfo) aLambdaS256S0300000_33.l0, 3), it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS256S0300000_33 aLambdaS256S0300000_33, Object obj) {
        BottomBarIcon bottomBarIcon;
        SmartImageView it = (SmartImageView) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BottomBarInfo bottomBarInfo = (BottomBarInfo) aLambdaS256S0300000_33.l0;
        if (bottomBarInfo != null && (bottomBarIcon = bottomBarInfo.tailIcon) != null) {
            Function1 function1 = (Function1) aLambdaS256S0300000_33.l1;
            FeedCommonBottomBarPresenter feedCommonBottomBarPresenter = (FeedCommonBottomBarPresenter) aLambdaS256S0300000_33.l2;
            if (bottomBarIcon.show == 0) {
                it.setVisibility(8);
            } else {
                function1.invoke(it);
                IBottomBarProvider iBottomBarProviderLJJLIIIJILLIZJL = feedCommonBottomBarPresenter.LJJLIIIJILLIZJL();
                if (iBottomBarProviderLJJLIIIJILLIZJL != null) {
                    iBottomBarProviderLJJLIIIJILLIZJL.LJIJ(it, feedCommonBottomBarPresenter.LJJIZ());
                }
            }
        } else {
            ((Function1) aLambdaS256S0300000_33.l1).invoke(it);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS256S0300000_33 aLambdaS256S0300000_33, Object obj) {
        FeedItemFragmentVM feedVM;
        QLiveData<Boolean> qLiveData;
        C1075280dyl chapterDialogDismissBean = (C1075280dyl) obj;
        Intrinsics.checkNotNullParameter(chapterDialogDismissBean, "chapterDialogDismissBean");
        Disposable disposable = ChapterUtil.LIZ;
        if (ChapterUtil.LJFF((Aweme) aLambdaS256S0300000_33.l0)) {
            ((Function1) aLambdaS256S0300000_33.l1).invoke(chapterDialogDismissBean);
            IFeedViewHolder currentViewHolderP = ((FeedChapterDetailPresenter) aLambdaS256S0300000_33.l2).videoItemParams.mFeedContext.getCurrentViewHolderP();
            if (currentViewHolderP != null && (feedVM = currentViewHolderP.getFeedVM()) != null && (qLiveData = feedVM.t6) != null) {
                qLiveData.postValue(Boolean.TRUE);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS256S0300000_33 aLambdaS256S0300000_33, Object obj) {
        long currentPosition;
        InterfaceC20180213qv videoInfoProvider;
        Long it = (Long) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC1662260tFV interfaceC1662260tFV = (InterfaceC1662260tFV) aLambdaS256S0300000_33.l1;
        if (interfaceC1662260tFV != null && (videoInfoProvider = interfaceC1662260tFV.getVideoInfoProvider()) != null) {
            currentPosition = videoInfoProvider.getCurrentPosition();
        } else {
            currentPosition = 0;
        }
        FormatV2SwitchStreamStrategy formatV2SwitchStreamStrategy = (FormatV2SwitchStreamStrategy) aLambdaS256S0300000_33.l2;
        List list = (List) aLambdaS256S0300000_33.l0;
        formatV2SwitchStreamStrategy.getClass();
        int i = -1;
        int size = list.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = ((size - i2) / 2) + i2;
            if (((Number) list.get(i3)).longValue() < currentPosition) {
                i2 = i3 + 1;
                i = i3;
            } else {
                size = i3 - 1;
            }
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS256S0300000_33 aLambdaS256S0300000_33, Object obj) {
        InterfaceC1684120tol interfaceC1684120tolLIZJ;
        VideoSurfaceHolder surfaceHolder;
        String aid;
        InterfaceC1684460tpJ interfaceC1684460tpJ;
        Aweme aweme;
        ViewGroup it = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC1684230tow interfaceC1684230tow = ((LandscapeMLVideoMidAdsPresenter) aLambdaS256S0300000_33.l2).h;
        if (interfaceC1684230tow != null && (interfaceC1684120tolLIZJ = interfaceC1684230tow.LIZJ()) != null && (surfaceHolder = interfaceC1684120tolLIZJ.getSurfaceHolder()) != null) {
            AnonymousClass1450 anonymousClass1450 = (AnonymousClass1450) aLambdaS256S0300000_33.l1;
            Aweme aweme2 = (Aweme) aLambdaS256S0300000_33.l0;
            LandscapeMLVideoMidAdsPresenter landscapeMLVideoMidAdsPresenter = (LandscapeMLVideoMidAdsPresenter) aLambdaS256S0300000_33.l2;
            anonymousClass1450.LJIIIIZZ = surfaceHolder;
            if (AwemeRawAdExtensions.LJIIZILJ(aweme2.getAid())) {
                String aid2 = aweme2.getAid();
                LandscapeFeedItem landscapeFeedItem = landscapeMLVideoMidAdsPresenter.LLJZ().A;
                if (landscapeFeedItem != null && (aweme = landscapeFeedItem.getAweme()) != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (Intrinsics.areEqual(aid2, aid) && (interfaceC1684460tpJ = landscapeMLVideoMidAdsPresenter.y) != null) {
                    interfaceC1684460tpJ.LJ();
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS256S0300000_33 aLambdaS256S0300000_33, Object obj) {
        String aid;
        Aweme aweme;
        String str = (String) obj;
        Aweme aweme2 = ((MLChannelStaticCardModel) aLambdaS256S0300000_33.l1).a;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(aid, str) && (aweme = ((MLChannelStaticCardModel) aLambdaS256S0300000_33.l1).a) != null && aweme.questionnaire != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS256S0300000_33.l0, R.id.kwc);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS256S0300000_33.l0, R.id.koy);
                if (viewGroup != null) {
                    AbsDoubleColumnHolder absDoubleColumnHolder = (AbsDoubleColumnHolder) aLambdaS256S0300000_33.l2;
                    MLChannelStaticCardModel mLChannelStaticCardModel = (MLChannelStaticCardModel) aLambdaS256S0300000_33.l1;
                    absDoubleColumnHolder.n = new DoubleColumnQuestionnaire(viewGroup);
                    DoubleColumnQuestionnaire doubleColumnQuestionnaire = absDoubleColumnHolder.n;
                    if (doubleColumnQuestionnaire != null) {
                        doubleColumnQuestionnaire.LIZ(mLChannelStaticCardModel.a, null);
                    }
                }
            } else {
                ViewExtensionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS256S0300000_33 aLambdaS256S0300000_33, Object obj) {
        Intrinsics.checkNotNullParameter((C1687780tuf) obj, "<unused var>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("predicate deleteField, isDelete = ");
        sb.append(((MLChannelStaticCardModel) aLambdaS256S0300000_33.l1).c);
        C21331418Td.LIZIZ(StringBuilderCache.release(sb));
        MLChannelStaticCardModel mLChannelStaticCardModel = (MLChannelStaticCardModel) aLambdaS256S0300000_33.l1;
        if (mLChannelStaticCardModel.c) {
            ((AbsDoubleColumnHolder) aLambdaS256S0300000_33.l2).j2((View) aLambdaS256S0300000_33.l0, mLChannelStaticCardModel);
        } else {
            ((AbsDoubleColumnHolder) aLambdaS256S0300000_33.l2).w2((View) aLambdaS256S0300000_33.l0);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.0twA] */
    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS256S0300000_33 aLambdaS256S0300000_33, Object obj) {
        C1686180ts5 it = (C1686180ts5) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        View view = (View) ((ScrollToMidPresenter) aLambdaS256S0300000_33.l2).b.getValue();
        if (view != null) {
            ((ScrollToMidPresenter) aLambdaS256S0300000_33.l2).getClass();
            Rect rect = new Rect();
            int measuredHeight = view.getMeasuredHeight();
            view.getGlobalVisibleRect(rect);
            if ((rect.bottom - rect.top) / measuredHeight < 0.7f) {
                final ScrollToMidPresenter scrollToMidPresenter = (ScrollToMidPresenter) aLambdaS256S0300000_33.l2;
                final RecyclerView recyclerView = (RecyclerView) aLambdaS256S0300000_33.l1;
                final View view2 = (View) aLambdaS256S0300000_33.l0;
                scrollToMidPresenter.a = new Runnable() { // from class: X.0twA
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        View view3;
                        ScrollToMidPresenter scrollToMidPresenter2;
                        QUIManager qUIManager;
                        InterfaceC1684230tow interfaceC1684230towLJ;
                        String aid;
                        if (scrollToMidPresenter.getCardContext().LIZ() == 0) {
                            recyclerView.scrollToPosition(0);
                        } else {
                            View view4 = scrollToMidPresenter.getPageContext().getFragment().getView();
                            if (view4 != null) {
                                View view5 = view2;
                                RecyclerView recyclerView2 = recyclerView;
                                Rect rect2 = new Rect();
                                Rect rect3 = new Rect();
                                view5.getGlobalVisibleRect(rect2);
                                view4.getGlobalVisibleRect(rect3);
                                recyclerView2.scrollBy(0, (int) (((rect2.bottom + rect2.top) * 0.5f) - ((rect3.bottom + rect3.top) * 0.5f)));
                            }
                        }
                        C202495145a c202495145a = MLVideoLargeDetailAnim.Companion;
                        View view6 = view2;
                        c202495145a.getClass();
                        C202495145a.LIZ(view6, false);
                        if (DetailDragExitABV2.LIZ().LIZIZ() && (view3 = (View) scrollToMidPresenter.b.getValue()) != null && (qUIManager = (scrollToMidPresenter2 = scrollToMidPresenter).c) != null && (interfaceC1684230towLJ = C1684210tou.LJ(qUIManager)) != null) {
                            C0OD5 c0od5 = new C0OD5(view3, interfaceC1684230towLJ);
                            LruCache<String, C841900Wtd> lruCache = SlidesStaggerScaleAnimStore.LIZ;
                            Aweme aweme = scrollToMidPresenter2.getAweme();
                            if (aweme != null) {
                                aid = aweme.getAid();
                            } else {
                                aid = null;
                            }
                            SlidesStaggerScaleAnimStore.LJ(aid, c0od5, true, true);
                        }
                    }
                };
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS256S0300000_33 aLambdaS256S0300000_33, Object obj) {
        Intrinsics.checkNotNullParameter((C1686700tsv) obj, "<unused var>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("predicate deleteField, isDelete = ");
        sb.append(((MLChannelPlayableCardModel) aLambdaS256S0300000_33.l1).d);
        C21331418Td.LIZIZ(StringBuilderCache.release(sb));
        MLChannelPlayableCardModel mLChannelPlayableCardModel = (MLChannelPlayableCardModel) aLambdaS256S0300000_33.l1;
        if (mLChannelPlayableCardModel.d) {
            ((C1686580tsj) aLambdaS256S0300000_33.l2).x2((View) aLambdaS256S0300000_33.l0, mLChannelPlayableCardModel);
        } else {
            ((C1686580tsj) aLambdaS256S0300000_33.l2).A2((View) aLambdaS256S0300000_33.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS256S0300000_33 aLambdaS256S0300000_33, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        if (((View) aLambdaS256S0300000_33.l1) instanceof PenetrateTouchRelativeLayout) {
            Integer numLast = ((C1681980tlJ) aLambdaS256S0300000_33.l0).LIZIZ.last();
            Intrinsics.checkNotNullExpressionValue(numLast, "last(...)");
            int iIntValue2 = numLast.intValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("newMaxPriority: ");
            sb.append(iIntValue2);
            sb.append(", visibility: ");
            sb.append(iIntValue);
            ALog.i("CleanModeImpl", StringBuilderCache.release(sb));
        }
        ((CleanModePresenter) aLambdaS256S0300000_33.l2).c0((View) aLambdaS256S0300000_33.l1, iIntValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS256S0300000_33 aLambdaS256S0300000_33, Object obj) {
        Integer numValueOf;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        LandscapeActivityVM landscapeActivityVMV = ((LandscapePanelPresenter) aLambdaS256S0300000_33.l2).V();
        LandscapeClickPaymentReturnFeedData landscapeClickPaymentReturnFeedData = new LandscapeClickPaymentReturnFeedData();
        LandscapePanelPresenter landscapePanelPresenter = (LandscapePanelPresenter) aLambdaS256S0300000_33.l2;
        Aweme aweme = (Aweme) aLambdaS256S0300000_33.l0;
        landscapeClickPaymentReturnFeedData.setLandscapeClickPaymentReturnFeed(true);
        landscapeClickPaymentReturnFeedData.setPaymentSchema(it);
        landscapeClickPaymentReturnFeedData.setClickEntrance(TicketEntrance.SELECTION_PANEL.getType());
        landscapeClickPaymentReturnFeedData.setLandscapeEnterFrom(landscapePanelPresenter.V().g1);
        landscapeClickPaymentReturnFeedData.setLandscapePreviousPage(landscapePanelPresenter.V().p1);
        landscapeClickPaymentReturnFeedData.setLandscapeFromGroupId(landscapePanelPresenter.V().L);
        EntertainmentProductStruct entertainmentProductStruct = aweme.entertainmentProductInfo;
        if (entertainmentProductStruct != null && C1692800u2l.LIZIZ(entertainmentProductStruct)) {
            numValueOf = Integer.valueOf(IsShowLimitedFreeNotice.SHOW.getType());
        } else {
            numValueOf = Integer.valueOf(IsShowLimitedFreeNotice.NOT_SHOW.getType());
        }
        landscapeClickPaymentReturnFeedData.setShowLimitedFreeNotice(numValueOf);
        landscapeClickPaymentReturnFeedData.setLogPb(C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(aweme)));
        landscapeActivityVMV.K = landscapeClickPaymentReturnFeedData;
        FragmentActivity activity = ((C2376609Cv) aLambdaS256S0300000_33.l1).getActivity();
        if (activity != null) {
            activity.finish();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS256S0300000_33 aLambdaS256S0300000_33, Object obj) {
        ClipPagingStruct clipPagingStruct;
        ImageUrlStruct imageUrlStruct;
        SlidesClipsResponse slidesClipsResponse = (SlidesClipsResponse) obj;
        ((SlidesClipsRepository) aLambdaS256S0300000_33.l2).LJFF = slidesClipsResponse.getNextCursor();
        ((SlidesClipsRepository) aLambdaS256S0300000_33.l2).LJ = slidesClipsResponse.getHasMore();
        ((SlidesClipsRepository) aLambdaS256S0300000_33.l2).LIZLLL = false;
        SlidesClipsRepository slidesClipsRepository = (SlidesClipsRepository) aLambdaS256S0300000_33.l2;
        Intrinsics.checkNotNull(slidesClipsResponse);
        Aweme aweme = (Aweme) aLambdaS256S0300000_33.l0;
        slidesClipsRepository.getClass();
        if (!CollectionUtil.isListEmpty(aweme.images)) {
            try {
                List<ImageUrlStruct> listLJJLIIIJLJLI = slidesClipsResponse.LJJLIIIJLJLI();
                if (listLJJLIIIJLJLI != null) {
                    int i = 0;
                    for (Object obj2 : listLJJLIIIJLJLI) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        ImageUrlStruct imageUrlStruct2 = (ImageUrlStruct) obj2;
                        if (imageUrlStruct2 != null) {
                            int i3 = imageUrlStruct2.index;
                            List<ImageUrlStruct> list = aweme.images;
                            if (list != null && (imageUrlStruct = list.get(i3)) != null) {
                                imageUrlStruct.video = imageUrlStruct2.video;
                                imageUrlStruct.interactionStickers = imageUrlStruct2.interactionStickers;
                            }
                        }
                        i = i2;
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.sli.rep.sli17", "hcli8res1", "java/lang/Throwable", ProfileManager.VERSION);
                CrashlyticsWrapper.logExcludePoorDevice(th.getMessage());
            }
            ClipPagingStruct clipPagingStruct2 = aweme.clipPaging;
            if (clipPagingStruct2 != null) {
                clipPagingStruct2.nextCursor = slidesClipsResponse.getNextCursor();
            }
            if (!slidesClipsResponse.getHasMore() && (clipPagingStruct = aweme.clipPaging) != null) {
                clipPagingStruct.hasMore = false;
            }
            AwemeService.LJIJI().LLIIIZ(aweme);
        }
        InterfaceC1660450tCa interfaceC1660450tCa = (InterfaceC1660450tCa) aLambdaS256S0300000_33.l1;
        if (interfaceC1660450tCa != null) {
            interfaceC1660450tCa.onResult(C1660490tCe.LIZ(slidesClipsResponse.LJJLIIIJLJLI()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS256S0300000_33 aLambdaS256S0300000_33, Object obj) {
        String aid;
        boolean z;
        float fFloatValue;
        String str;
        Video video;
        InterfaceC1685040tqF build = (InterfaceC1685040tqF) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.setLoop(false);
        LandscapePiPBgPlayPresenter landscapePiPBgPlayPresenter = (LandscapePiPBgPlayPresenter) aLambdaS256S0300000_33.l2;
        LandscapeFeedItem landscapeFeedItem = (LandscapeFeedItem) aLambdaS256S0300000_33.l0;
        landscapePiPBgPlayPresenter.getClass();
        Aweme aweme = landscapeFeedItem.getAweme();
        Integer numValueOf = null;
        if (aweme != null && (video = aweme.getVideo()) != null) {
            numValueOf = Integer.valueOf(video.getDuration());
        }
        int iLJI = C0G0D.LJI(numValueOf);
        LandscapeActivityVM landscapeActivityVMV = landscapePiPBgPlayPresenter.V();
        Aweme aweme2 = landscapeFeedItem.getAweme();
        if (aweme2 == null || (aid = aweme2.getAid()) == null) {
            aid = "";
        }
        float fOl1 = landscapeActivityVMV.ol1(aid);
        float f = iLJI;
        float f2 = (fOl1 / 100) * f;
        if (Math.abs(f2 - f) < 500.0f) {
            f2 = 0.0f;
        }
        build.LJJJJL((int) f2);
        if (!C1683800toF.LIZ((Aweme) aLambdaS256S0300000_33.l1) && !C1683800toF.LIZIZ((Aweme) aLambdaS256S0300000_33.l1)) {
            z = false;
        } else {
            z = true;
        }
        build.setMute(z);
        Pair<Float, Integer> value = ((LandscapePiPBgPlayPresenter) aLambdaS256S0300000_33.l2).U().d.getValue();
        if (value != null) {
            fFloatValue = value.getFirst().floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        build.setSpeed(fFloatValue);
        String str2 = "landscape_mode";
        build.setTag("landscape_mode");
        build.setSubTag("landscape_feed");
        Aweme aweme3 = (Aweme) aLambdaS256S0300000_33.l1;
        String str3 = ((LandscapePiPBgPlayPresenter) aLambdaS256S0300000_33.l2).V().g1;
        if (str3 != null) {
            str2 = str3;
        }
        HashMap<String, Object> mapLJIILL = C1695730u7U.LJIILL(aweme3, str2);
        LandscapePiPBgPlayPresenter landscapePiPBgPlayPresenter2 = (LandscapePiPBgPlayPresenter) aLambdaS256S0300000_33.l2;
        LandscapeFeedItem landscapeFeedItem2 = (LandscapeFeedItem) aLambdaS256S0300000_33.l0;
        mapLJIILL.put("is_landscape_status", 1);
        if (landscapePiPBgPlayPresenter2.V().F4 != -1) {
            if (landscapePiPBgPlayPresenter2.V().F4 == 0) {
                str = "down";
            } else {
                str = "up";
            }
            mapLJIILL.put("action_type", str);
        }
        if (landscapeFeedItem2.getPreRelatedItem() != null) {
            mapLJIILL.put("landscape_enter_from", "related_video_page");
        }
        mapLJIILL.put("is_model_from_local_cache", Integer.valueOf(landscapeFeedItem2.getFromCache() ? 1 : 0));
        build.LJJIFFI(mapLJIILL);
        build.LJIILJJIL(true);
        build.LJJIIZ(false);
        if (LandscapeSuperResolutionExperiment.LIZ()) {
            build.LJJIJL(true);
        }
        build.LJJJJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS256S0300000_33 aLambdaS256S0300000_33, Object obj) {
        boolean z;
        String aid;
        float fFloatValue;
        String str;
        Video video;
        InterfaceC1685040tqF build = (InterfaceC1685040tqF) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        LandscapePiPPresenter landscapePiPPresenter = (LandscapePiPPresenter) aLambdaS256S0300000_33.l2;
        LandscapeFeedItem landscapeFeedItem = (LandscapeFeedItem) aLambdaS256S0300000_33.l0;
        if (!landscapePiPPresenter.V().al1(landscapeFeedItem) && !landscapePiPPresenter.V().Fl1(landscapeFeedItem)) {
            z = true;
        } else {
            z = false;
        }
        build.setLoop(z);
        LandscapePiPPresenter landscapePiPPresenter2 = (LandscapePiPPresenter) aLambdaS256S0300000_33.l2;
        LandscapeFeedItem landscapeFeedItem2 = (LandscapeFeedItem) aLambdaS256S0300000_33.l0;
        landscapePiPPresenter2.getClass();
        Aweme aweme = landscapeFeedItem2.getAweme();
        Integer numValueOf = null;
        if (aweme != null && (video = aweme.getVideo()) != null) {
            numValueOf = Integer.valueOf(video.getDuration());
        }
        int iLJI = C0G0D.LJI(numValueOf);
        LandscapeActivityVM landscapeActivityVMV = landscapePiPPresenter2.V();
        Aweme aweme2 = landscapeFeedItem2.getAweme();
        if (aweme2 == null || (aid = aweme2.getAid()) == null) {
            aid = "";
        }
        float fOl1 = landscapeActivityVMV.ol1(aid);
        float f = iLJI;
        float f2 = (fOl1 / 100) * f;
        if (Math.abs(f2 - f) < 500.0f) {
            f2 = 0.0f;
        }
        build.LJJJJL((int) f2);
        Pair<Float, Integer> value = ((LandscapePiPPresenter) aLambdaS256S0300000_33.l2).U().d.getValue();
        if (value != null) {
            fFloatValue = value.getFirst().floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        build.setSpeed(fFloatValue);
        String str2 = "landscape_mode";
        build.setTag("landscape_mode");
        build.setSubTag("landscape_feed");
        Aweme aweme3 = (Aweme) aLambdaS256S0300000_33.l1;
        String str3 = ((LandscapePiPPresenter) aLambdaS256S0300000_33.l2).V().g1;
        if (str3 != null) {
            str2 = str3;
        }
        HashMap<String, Object> mapLJIILL = C1695730u7U.LJIILL(aweme3, str2);
        LandscapePiPPresenter landscapePiPPresenter3 = (LandscapePiPPresenter) aLambdaS256S0300000_33.l2;
        LandscapeFeedItem landscapeFeedItem3 = (LandscapeFeedItem) aLambdaS256S0300000_33.l0;
        mapLJIILL.put("is_landscape_status", 1);
        if (landscapePiPPresenter3.V().F4 != -1) {
            if (landscapePiPPresenter3.V().F4 == 0) {
                str = "down";
            } else {
                str = "up";
            }
            mapLJIILL.put("action_type", str);
        }
        if (landscapeFeedItem3.getPreRelatedItem() != null) {
            mapLJIILL.put("landscape_enter_from", "related_video_page");
        }
        mapLJIILL.put("is_model_from_local_cache", Integer.valueOf(landscapeFeedItem3.getFromCache() ? 1 : 0));
        build.LJJIFFI(mapLJIILL);
        build.LJIILJJIL(true);
        build.LJJIIZ(false);
        if (LandscapeSuperResolutionExperiment.LIZ()) {
            build.LJJIJL(true);
        }
        build.LJJJJ();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$15(kotlin.jvm.internal.ALambdaS256S0300000_33 r8, java.lang.Object r9) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS256S0300000_33.invoke$15(kotlin.jvm.internal.ALambdaS256S0300000_33, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS256S0300000_33 aLambdaS256S0300000_33, Object obj) {
        CardConfig.Builder cardConfig = (CardConfig.Builder) obj;
        Intrinsics.checkNotNullParameter(cardConfig, "$this$cardConfig");
        cardConfig.LIZJ(new ALambdaS930S0100000_46((C0ME3) aLambdaS256S0300000_33.l2, 653));
        cardConfig.LIZIZ(new ALambdaS917S0100000_33((ArrayList) aLambdaS256S0300000_33.l1, (ArrayList<AbstractC2204671BAg>) 474));
        cardConfig.LJIIJJI(AFLambdaS405S0000000_46.get$arr$(237));
        cardConfig.LJ(new ALambdaS930S0100000_46((ArrayList) aLambdaS256S0300000_33.l1, (ArrayList<ProfileNaviFeatureDataModel>) 654));
        cardConfig.LJIIIZ(AFLambdaS405S0000000_46.get$arr$(238));
        cardConfig.LJIIJ(CollectionsKt__CollectionsKt.emptyList());
        Iterator it = ((ArrayList) aLambdaS256S0300000_33.l1).iterator();
        while (it.hasNext()) {
            ((AbstractC2204671BAg) it.next()).LIZJ(cardConfig);
        }
        if (((C962050b28) aLambdaS256S0300000_33.l0).LIZ) {
            cardConfig.LJI(AFLambdaS331S0000000_33.get$arr$(555));
            if (C1688500tvp.LIZJ()) {
                cardConfig.LJI(AFLambdaS331S0000000_33.get$arr$(556));
                cardConfig.LJI(AFLambdaS331S0000000_33.get$arr$(557));
                cardConfig.LJI(AFLambdaS331S0000000_33.get$arr$(539));
            } else {
                cardConfig.LJI(AFLambdaS331S0000000_33.get$arr$(540));
            }
            cardConfig.LJI(AFLambdaS331S0000000_33.get$arr$(541));
            cardConfig.LJI(AFLambdaS331S0000000_33.get$arr$(542));
            cardConfig.LJI(AFLambdaS331S0000000_33.get$arr$(543));
            cardConfig.LJI(AFLambdaS331S0000000_33.get$arr$(544));
            cardConfig.LJI(AFLambdaS331S0000000_33.get$arr$(545));
            cardConfig.LJI(AFLambdaS331S0000000_33.get$arr$(546));
            cardConfig.LJI(AFLambdaS344S0000000_46.get$arr$(470));
        } else {
            cardConfig.LJI(AFLambdaS331S0000000_33.get$arr$(547));
            cardConfig.LJI(AFLambdaS331S0000000_33.get$arr$(548));
            cardConfig.LJI(AFLambdaS331S0000000_33.get$arr$(549));
            cardConfig.LJI(AFLambdaS331S0000000_33.get$arr$(550));
            cardConfig.LJI(AFLambdaS331S0000000_33.get$arr$(551));
            cardConfig.LJI(AFLambdaS331S0000000_33.get$arr$(552));
            cardConfig.LJI(AFLambdaS331S0000000_33.get$arr$(553));
            cardConfig.LJI(AFLambdaS331S0000000_33.get$arr$(554));
            cardConfig.LJI(AFLambdaS344S0000000_46.get$arr$(471));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x012d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$5(kotlin.jvm.internal.ALambdaS256S0300000_33 r20, java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS256S0300000_33.invoke$5(kotlin.jvm.internal.ALambdaS256S0300000_33, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0115  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$6(kotlin.jvm.internal.ALambdaS256S0300000_33 r17, java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS256S0300000_33.invoke$6(kotlin.jvm.internal.ALambdaS256S0300000_33, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS256S0300000_33(InterfaceC1662260tFV interfaceC1662260tFV, InterfaceC1662260tFV interfaceC1662260tFV2, FormatV2SwitchStreamStrategy formatV2SwitchStreamStrategy, List<Long> list) {
        super(1);
        this.$t = list;
        this.l1 = interfaceC1662260tFV;
        this.l2 = interfaceC1662260tFV2;
        this.l0 = formatV2SwitchStreamStrategy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS256S0300000_33(MLChannelStaticCardModel mLChannelStaticCardModel, AbsDoubleColumnHolder absDoubleColumnHolder, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = mLChannelStaticCardModel;
        this.l2 = absDoubleColumnHolder;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS256S0300000_33(MLChannelPlayableCardModel mLChannelPlayableCardModel, C1686580tsj c1686580tsj, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = mLChannelPlayableCardModel;
        this.l2 = c1686580tsj;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS256S0300000_33(FrameLayout frameLayout, C1673210tXA c1673210tXA, BackgroundBoardInfo backgroundBoardInfo, int i) {
        super(1);
        this.$t = i;
        this.l1 = frameLayout;
        this.l2 = c1673210tXA;
        this.l0 = backgroundBoardInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS256S0300000_33(ScrollToMidPresenter scrollToMidPresenter, RecyclerView recyclerView, View view, int i) {
        super(1);
        this.$t = i;
        this.l2 = scrollToMidPresenter;
        this.l1 = recyclerView;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS256S0300000_33(MediaMixAndNewMixListViewModel mediaMixAndNewMixListViewModel, MediaMixAndNewMixListViewModel mediaMixAndNewMixListViewModel2, Object obj, Map<String, String> map) {
        super(1);
        this.$t = map;
        this.l2 = mediaMixAndNewMixListViewModel;
        this.l1 = mediaMixAndNewMixListViewModel2;
        this.l0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS256S0300000_33(MediaMixListViewModel mediaMixListViewModel, MediaMixListViewModel mediaMixListViewModel2, MixStruct mixStruct, Map<String, ? extends Object> map) {
        super(1);
        this.$t = map;
        this.l2 = mediaMixListViewModel;
        this.l1 = mediaMixListViewModel2;
        this.l0 = mixStruct;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS256S0300000_33(LandscapeMLVideoMidAdsPresenter landscapeMLVideoMidAdsPresenter, AnonymousClass1450 anonymousClass1450, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.l2 = landscapeMLVideoMidAdsPresenter;
        this.l1 = anonymousClass1450;
        this.l0 = aweme;
    }
}
