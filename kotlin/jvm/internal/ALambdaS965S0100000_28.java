package kotlin.jvm.internal;

import X.AbstractC1304410jwK;
import X.C098S;
import X.C0GY1;
import X.C0MRZ;
import X.C1298230jmM;
import X.C1305870jyg;
import X.C1310130k5Y;
import X.C1311260k7N;
import X.C1311270k7O;
import X.C1319950kLO;
import X.C1319970kLQ;
import X.C1328340kYv;
import X.C1328930kZs;
import X.C1332640kfr;
import X.C1332770kg4;
import X.C1332980kgP;
import X.C1333020kgT;
import X.C1335890kl6;
import X.C1339010kq8;
import X.C1340530ksa;
import X.C1342130kvA;
import X.C1342720kw7;
import X.C1342830kwI;
import X.C1343040kwd;
import X.C1343050kwe;
import X.C1347480l3n;
import X.C1631570sS0;
import X.C16EO;
import X.C1972707hK;
import X.C1EAQ;
import X.C2125108Ec;
import X.C2218641Blj;
import X.C2375209Ch;
import X.C259960A0p;
import X.C432540Gqv;
import X.C433060Grl;
import X.C433080Grn;
import X.C693630R2o;
import X.C874390YBu;
import X.InterfaceC1332680kfv;
import Y.AActionS589S0100000_28;
import Y.AConsumerS115S0100000_28;
import Y.AContinuationS298S0200000_9;
import Y.ADListenerS712S0100000_28;
import android.app.Activity;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatDialog;
import androidx.core.app.ActivityOptionsCompat;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.jedi.arch.BaseJediView;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.JediBooleanEvent;
import com.bytedance.jedi.arch.JediPairEvent;
import com.bytedance.jedi.arch.JediUnitEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ott.sourceui.api.CastSourceUIManager;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity;
import com.ss.android.ugc.aweme.challenge.model.ChallengeSelectParams;
import com.ss.android.ugc.aweme.challenge.model.LiveChallenge;
import com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment;
import com.ss.android.ugc.aweme.challenge.ui.select.recommend.ChallengeRecommendController;
import com.ss.android.ugc.aweme.challenge.ui.select.recommend.ChallengeRecommendGetter;
import com.ss.android.ugc.aweme.challenge.ui.select.recommend.ChallengeRecommendPresenter;
import com.ss.android.ugc.aweme.challenge.ui.select.utils.ChallengeSelectAppLogger;
import com.ss.android.ugc.aweme.collect.experiment.CollectSnackBarExperiment;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.discover.model.HotSearchEntity;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import com.ss.android.ugc.aweme.discover.model.HotSearchListResponse;
import com.ss.android.ugc.aweme.discover.model.LiveCircleItem;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedMusicCoverPresenterNew;
import com.ss.android.ugc.aweme.fund.base.RedPacketFullEmojiActivity;
import com.ss.android.ugc.aweme.hotspot.list.BaseHotSpotListDialog;
import com.ss.android.ugc.aweme.hotspot.list.LiveHotSpotListDialog;
import com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotUtils;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.MangoBackFlowActivity;
import com.ss.android.ugc.aweme.im.service.share.IBottomToast;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.listen.v2.viewmodel.ListenAwemeFragmentVM;
import com.ss.android.ugc.aweme.live.soloktv.fragment.SoloKtvDetailFragment;
import com.ss.android.ugc.aweme.live.soloktv.model.CardType;
import com.ss.android.ugc.aweme.live.soloktv.share.PersonalKaraokeStationSharePackage;
import com.ss.android.ugc.aweme.metrics.EnterMusicDetailEvent;
import com.ss.android.ugc.aweme.movie.half.HalfMovieDetailFragment;
import com.ss.android.ugc.aweme.movie.widget.DefaultMovieHeaderWidget;
import com.ss.android.ugc.aweme.movie.widget.half.HalfMovieHeaderInfoWidget;
import com.ss.android.ugc.aweme.music.ui.CheckableImageView;
import com.ss.android.ugc.aweme.panel.DetailPanelNetworkManager;
import com.ss.android.ugc.aweme.panel.music.MusicDetailFeedPanel;
import com.ss.android.ugc.aweme.panel.trends.TrendsDetailFeedPanel;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.widget.BubblePopupWindow;
import com.ss.android.ugc.aweme.sec.SecApiImpl;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.share.ShareService;
import com.ss.android.ugc.aweme.snackbar_control.NoticeBizProxy;
import com.ss.android.ugc.aweme.sticker.model.CustomBtnConfig;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.sticker.prop.fragment.StickerPropDetailFragment;
import com.ss.android.ugc.aweme.sticker.prop.fragment.half.HalfStickerPropDetailFragment;
import com.ss.android.ugc.aweme.teen.albumfeed.ui.view.AlbumPortraitPanel;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams;
import com.ss.android.ugc.aweme.teen.commonfeed.flashmob.FlashMobDetailBottomSheet;
import com.ss.android.ugc.aweme.teen.profile.awemelist.TeenAwemeListFragment;
import com.ss.android.ugc.aweme.teen.recommendfeed.fetchfeed.model.TeenRecommendAuthorAndWorks;
import com.ss.android.ugc.aweme.teen.recommendfeed.ui.TeenSubscribeRecommendPanel;
import com.ss.android.ugc.aweme.teen.search.general.recyclerview.GeneralFeedRecyclerViewHelper;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.TemplateResponseItem;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.flow.api.IFlowPluginService;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public class ALambdaS965S0100000_28 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS965S0100000_28(C1328930kZs c1328930kZs, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1328930kZs;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS965S0100000_28(C1342720kw7 c1342720kw7, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1342720kw7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS965S0100000_28(C1342830kwI c1342830kwI, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1342830kwI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS965S0100000_28(C1343040kwd c1343040kwd, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1343040kwd;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS965S0100000_28(C1343050kwe c1343050kwe, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1343050kwe;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS965S0100000_28(SearchSynthesisBulletActivity searchSynthesisBulletActivity, int i) {
        super(2);
        this.$t = i;
        this.l0 = searchSynthesisBulletActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS965S0100000_28(FeedMusicCoverPresenterNew feedMusicCoverPresenterNew, int i) {
        super(2);
        this.$t = i;
        this.l0 = feedMusicCoverPresenterNew;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS965S0100000_28(RedPacketFullEmojiActivity redPacketFullEmojiActivity, int i) {
        super(2);
        this.$t = i;
        this.l0 = redPacketFullEmojiActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS965S0100000_28(MangoBackFlowActivity mangoBackFlowActivity, int i) {
        super(2);
        this.$t = i;
        this.l0 = mangoBackFlowActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS965S0100000_28(ListenAwemeFragmentVM listenAwemeFragmentVM, int i) {
        super(2);
        this.$t = i;
        this.l0 = listenAwemeFragmentVM;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS965S0100000_28(EnterMusicDetailEvent enterMusicDetailEvent, int i) {
        super(2);
        this.$t = i;
        this.l0 = enterMusicDetailEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS965S0100000_28(HalfMovieDetailFragment halfMovieDetailFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = halfMovieDetailFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS965S0100000_28(DefaultMovieHeaderWidget defaultMovieHeaderWidget, int i) {
        super(2);
        this.$t = i;
        this.l0 = defaultMovieHeaderWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS965S0100000_28(HalfMovieHeaderInfoWidget halfMovieHeaderInfoWidget, int i) {
        super(2);
        this.$t = i;
        this.l0 = halfMovieHeaderInfoWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS965S0100000_28(TrendsDetailFeedPanel trendsDetailFeedPanel, int i) {
        super(2);
        this.$t = i;
        this.l0 = trendsDetailFeedPanel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS965S0100000_28(PoiBundle poiBundle, int i) {
        super(2);
        this.$t = i;
        this.l0 = poiBundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS965S0100000_28(RecordConfig.Builder builder, int i) {
        super(2);
        this.$t = i;
        this.l0 = builder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS965S0100000_28(HalfStickerPropDetailFragment halfStickerPropDetailFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = halfStickerPropDetailFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS965S0100000_28(AlbumPortraitPanel albumPortraitPanel, int i) {
        super(2);
        this.$t = i;
        this.l0 = albumPortraitPanel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS965S0100000_28(FlashMobDetailBottomSheet flashMobDetailBottomSheet, int i) {
        super(2);
        this.$t = i;
        this.l0 = flashMobDetailBottomSheet;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS965S0100000_28(TeenAwemeListFragment teenAwemeListFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = teenAwemeListFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS965S0100000_28(TeenSubscribeRecommendPanel teenSubscribeRecommendPanel, int i) {
        super(2);
        this.$t = i;
        this.l0 = teenSubscribeRecommendPanel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS965S0100000_28(Function0 function0, Function0<Unit> function02) {
        super(2);
        this.$t = function02;
        this.l0 = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            case 14:
                return invoke$14(this, obj, obj2);
            case 15:
                return invoke$15(this, obj, obj2);
            case 16:
                return invoke$16(this, obj, obj2);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2);
            case 18:
                return invoke$18(this, obj, obj2);
            case 19:
                return invoke$19(this, obj, obj2);
            case 20:
                return invoke$20(this, obj, obj2);
            case 21:
                return invoke$21(this, obj, obj2);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj, obj2);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj, obj2);
            case 24:
                return invoke$24(this, obj, obj2);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj, obj2);
            case 26:
                return invoke$26(this, obj, obj2);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj, obj2);
            case 28:
                return invoke$28(this, obj, obj2);
            case 29:
                return invoke$29(this, obj, obj2);
            case 30:
                return invoke$30(this, obj, obj2);
            case 31:
                return invoke$31(this, obj, obj2);
            case 32:
                return invoke$32(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj, obj2);
            case 40:
                return invoke$40(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj, obj2);
            case 48:
                return invoke$48(this, obj, obj2);
            case 49:
                return invoke$49(this, obj, obj2);
            case 50:
                return invoke$50(this, obj, obj2);
            case 51:
                return invoke$51(this, obj, obj2);
            case 52:
                return invoke$52(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS965S0100000_28(StickerPropDetailFragment stickerPropDetailFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = stickerPropDetailFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS965S0100000_28(ChallengeDetailFragment challengeDetailFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = challengeDetailFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS965S0100000_28(ChallengeRecommendController challengeRecommendController, int i) {
        super(2);
        this.$t = i;
        this.l0 = challengeRecommendController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS965S0100000_28(LiveHotSpotListDialog liveHotSpotListDialog, int i) {
        super(2);
        this.$t = i;
        this.l0 = liveHotSpotListDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS965S0100000_28(CheckableImageView checkableImageView, int i) {
        super(2);
        this.$t = i;
        this.l0 = checkableImageView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS965S0100000_28(MusicDetailFeedPanel musicDetailFeedPanel, int i) {
        super(2);
        this.$t = i;
        this.l0 = musicDetailFeedPanel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS965S0100000_28(GeneralFeedRecyclerViewHelper generalFeedRecyclerViewHelper, int i) {
        super(2);
        this.$t = i;
        this.l0 = generalFeedRecyclerViewHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS965S0100000_28(SoloKtvDetailFragment soloKtvDetailFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = soloKtvDetailFragment;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS965S0100000_28 aLambdaS965S0100000_28, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        C2218641Blj.LJIIIIZZ(((SearchSynthesisBulletActivity) aLambdaS965S0100000_28.l0).d.LJIIIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS965S0100000_28 aLambdaS965S0100000_28, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        C2218641Blj.LJIIIIZZ(((SearchSynthesisBulletActivity) aLambdaS965S0100000_28.l0).d.LJIIIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS965S0100000_28 aLambdaS965S0100000_28, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((ChallengeDetailFragment) aLambdaS965S0100000_28.l0).xV(((Number) obj2).intValue(), zBooleanValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS965S0100000_28 aLambdaS965S0100000_28, Object obj, Object obj2) {
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        C693630R2o it = (C693630R2o) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        ((DefaultMovieHeaderWidget) aLambdaS965S0100000_28.l0).LJIILL((C1342130kvA) it.peekContent());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS965S0100000_28 aLambdaS965S0100000_28, Object obj, Object obj2) {
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        C693630R2o it = (C693630R2o) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        ((C1342720kw7) aLambdaS965S0100000_28.l0).LJ((C1342130kvA) it.peekContent());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS965S0100000_28 aLambdaS965S0100000_28, Object obj, Object obj2) {
        C433060Grl c433060Grl;
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        C693630R2o c693630R2o = (C693630R2o) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (c693630R2o != null && (c433060Grl = (C433060Grl) c693630R2o.peekContent()) != null) {
            ((C1342720kw7) aLambdaS965S0100000_28.l0).LIZLLL(c433060Grl);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS965S0100000_28 aLambdaS965S0100000_28, Object obj, Object obj2) {
        C2125108Ec res = (C2125108Ec) obj;
        C1335890kl6 req = (C1335890kl6) obj2;
        Intrinsics.checkNotNullParameter(res, "res");
        Intrinsics.checkNotNullParameter(req, "req");
        ((MusicDetailFeedPanel) aLambdaS965S0100000_28.l0).s4.getClass();
        DetailPanelNetworkManager.LIZJ("music_inflow", req, res);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS965S0100000_28 aLambdaS965S0100000_28, Object obj, Object obj2) {
        C2125108Ec res = (C2125108Ec) obj;
        C1335890kl6 req = (C1335890kl6) obj2;
        Intrinsics.checkNotNullParameter(res, "res");
        Intrinsics.checkNotNullParameter(req, "req");
        ((TrendsDetailFeedPanel) aLambdaS965S0100000_28.l0).s4.getClass();
        DetailPanelNetworkManager.LIZJ("trends_inflow", req, res);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS965S0100000_28 aLambdaS965S0100000_28, Object obj, Object obj2) {
        String key = (String) obj;
        String str = (String) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Map<String, String> nearbyMobParams = ((PoiBundle) aLambdaS965S0100000_28.l0).nearbyMobParams;
        Intrinsics.checkNotNullExpressionValue(nearbyMobParams, "nearbyMobParams");
        if (str == null) {
            str = "";
        }
        nearbyMobParams.put(key, str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS965S0100000_28 aLambdaS965S0100000_28, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((ChallengeDetailFragment) aLambdaS965S0100000_28.l0).xV(((Number) obj2).intValue(), zBooleanValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS965S0100000_28 aLambdaS965S0100000_28, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((ChallengeDetailFragment) aLambdaS965S0100000_28.l0).xV(((Number) obj2).intValue(), zBooleanValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS965S0100000_28 aLambdaS965S0100000_28, Object obj, Object obj2) {
        C433060Grl c433060Grl;
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        C693630R2o c693630R2o = (C693630R2o) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (c693630R2o != null && (c433060Grl = (C433060Grl) c693630R2o.peekContent()) != null) {
            ((C1342830kwI) aLambdaS965S0100000_28.l0).LJI(c433060Grl);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS965S0100000_28 aLambdaS965S0100000_28, Object obj, Object obj2) {
        View view = (View) obj;
        Aweme aweme = (Aweme) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        ((FlashMobDetailBottomSheet) aLambdaS965S0100000_28.l0).onTeenAwemeItemClick(view, aweme);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS965S0100000_28 aLambdaS965S0100000_28, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        String activityExtraJson = (String) obj2;
        Intrinsics.checkNotNullParameter(activityExtraJson, "activityExtraJson");
        RecordConfig.Builder builder = (RecordConfig.Builder) aLambdaS965S0100000_28.l0;
        builder.activityVideoType(iIntValue);
        builder.activityExtraJsonContent(activityExtraJson);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS965S0100000_28 aLambdaS965S0100000_28, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((IFlowPluginService) obj, "<unused var>");
        ((Function0) aLambdaS965S0100000_28.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS965S0100000_28 aLambdaS965S0100000_28, Object obj, Object obj2) {
        ((C1328930kZs) aLambdaS965S0100000_28.l0).getPopMask().setAlpha(((Number) obj).floatValue() / ((Number) obj2).floatValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS965S0100000_28 aLambdaS965S0100000_28, Object obj, Object obj2) {
        String key = (String) obj;
        Intrinsics.checkNotNullParameter(key, "key");
        ((EnterMusicDetailEvent) aLambdaS965S0100000_28.l0).LIZLLL(key, (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS965S0100000_28 aLambdaS965S0100000_28, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        String strValueOf = String.valueOf(((FeedMusicCoverPresenterNew) aLambdaS965S0100000_28.l0).h.getAid());
        String mEventType = ((FeedMusicCoverPresenterNew) aLambdaS965S0100000_28.l0).i;
        Intrinsics.checkNotNullExpressionValue(mEventType, "mEventType");
        C1347480l3n.LJIIIIZZ("close", strValueOf, mEventType);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS965S0100000_28 aLambdaS965S0100000_28, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        ((FeedMusicCoverPresenterNew) aLambdaS965S0100000_28.l0).LJJL();
        String strValueOf = String.valueOf(((FeedMusicCoverPresenterNew) aLambdaS965S0100000_28.l0).h.getAid());
        String mEventType = ((FeedMusicCoverPresenterNew) aLambdaS965S0100000_28.l0).i;
        Intrinsics.checkNotNullExpressionValue(mEventType, "mEventType");
        C1347480l3n.LJIIIIZZ("replace", strValueOf, mEventType);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS965S0100000_28 aLambdaS965S0100000_28, Object obj, Object obj2) {
        String str;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String str2 = (String) obj2;
        C1298230jmM c1298230jmM = RedPacketFullEmojiActivity.e;
        if (c1298230jmM != null) {
            str = c1298230jmM.LIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str2, str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append((RedPacketFullEmojiActivity) aLambdaS965S0100000_28.l0);
            sb.append(" retry download succeed: ");
            sb.append(zBooleanValue);
            C0MRZ.LIZJ("RedPacketFullEmojiActivity", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS965S0100000_28 aLambdaS965S0100000_28, Object obj, Object obj2) {
        AppCompatDialog appCompatDialog = (AppCompatDialog) obj2;
        if (((Boolean) obj).booleanValue() && appCompatDialog != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(appCompatDialog);
            final MangoBackFlowActivity mangoBackFlowActivity = (MangoBackFlowActivity) aLambdaS965S0100000_28.l0;
            GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(appCompatDialog, new DialogInterface.OnCancelListener() { // from class: X.0jkZ
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    mangoBackFlowActivity.finish();
                }
            });
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(appCompatDialog, new ADListenerS712S0100000_28((MangoBackFlowActivity) aLambdaS965S0100000_28.l0, 14));
        } else {
            ((MangoBackFlowActivity) aLambdaS965S0100000_28.l0).finish();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS965S0100000_28 aLambdaS965S0100000_28, Object obj, Object obj2) {
        MutableLiveData<Boolean> mutableLiveData;
        QModel qModel = (QModel) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(qModel, "qModel");
        ListenAwemeFragmentVM listenAwemeFragmentVM = (ListenAwemeFragmentVM) aLambdaS965S0100000_28.l0;
        if (listenAwemeFragmentVM != null && (mutableLiveData = listenAwemeFragmentVM.q) != null) {
            mutableLiveData.postValue(Boolean.valueOf(zBooleanValue));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS965S0100000_28 aLambdaS965S0100000_28, Object obj, Object obj2) {
        int i;
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        C693630R2o it = (C693630R2o) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        if (((CheckableImageView) aLambdaS965S0100000_28.l0).isEnabled()) {
            CheckableImageView checkableImageView = (CheckableImageView) aLambdaS965S0100000_28.l0;
            if (C432540Gqv.LIZIZ((C1342130kvA) it.peekContent())) {
                i = R.drawable.__res_0x7f083093;
            } else {
                i = R.drawable.__res_0x7f0831bd;
            }
            checkableImageView.setImageResource(i);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS965S0100000_28 aLambdaS965S0100000_28, Object obj, Object obj2) throws JSONException {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        ((Function0) aLambdaS965S0100000_28.l0).invoke();
        CastSourceUIManager castSourceUIManager = CastSourceUIManager.INSTANCE;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("is_select_4k", 0);
        castSourceUIManager.sendCastSDKLog("castsdk_mobile_4k_dialog_choose", jSONObject);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS965S0100000_28 aLambdaS965S0100000_28, Object obj, Object obj2) throws JSONException {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        ((Function0) aLambdaS965S0100000_28.l0).invoke();
        CastSourceUIManager castSourceUIManager = CastSourceUIManager.INSTANCE;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("is_select_4k_to_xsg", 0);
        castSourceUIManager.sendCastSDKLog("castsdk_mobile_4k_dialog_choose", jSONObject);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS965S0100000_28 aLambdaS965S0100000_28, Object obj, Object obj2) {
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        C693630R2o it = (C693630R2o) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        NewFaceStickerBean newFaceStickerBean = (NewFaceStickerBean) it.peekContent();
        if (newFaceStickerBean != null) {
            StickerPropDetailFragment stickerPropDetailFragment = (StickerPropDetailFragment) aLambdaS965S0100000_28.l0;
            if (newFaceStickerBean.isFavorite) {
                stickerPropDetailFragment.f12801Y = true;
                stickerPropDetailFragment.showCollectSnackBar(stickerPropDetailFragment.getActivity());
            } else {
                IBottomToast.Companion companion = IBottomToast.LIZ;
                stickerPropDetailFragment.getActivity();
                companion.getClass();
                IBottomToast.Companion.LIZIZ();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS965S0100000_28 aLambdaS965S0100000_28, Object obj, Object obj2) {
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        C693630R2o it = (C693630R2o) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        NewFaceStickerBean newFaceStickerBean = (NewFaceStickerBean) it.peekContent();
        if (newFaceStickerBean != null) {
            HalfStickerPropDetailFragment halfStickerPropDetailFragment = (HalfStickerPropDetailFragment) aLambdaS965S0100000_28.l0;
            if (newFaceStickerBean.isFavorite) {
                halfStickerPropDetailFragment.collectTextChanged = true;
                halfStickerPropDetailFragment.showCollectSnackBar(halfStickerPropDetailFragment.getActivity());
            } else {
                IBottomToast.Companion companion = IBottomToast.LIZ;
                halfStickerPropDetailFragment.getActivity();
                companion.getClass();
                IBottomToast.Companion.LIZIZ();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS965S0100000_28 aLambdaS965S0100000_28, Object obj, Object obj2) {
        C433060Grl c433060Grl;
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        C693630R2o c693630R2o = (C693630R2o) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (c693630R2o != null && (c433060Grl = (C433060Grl) c693630R2o.peekContent()) != null) {
            ((C1343050kwe) aLambdaS965S0100000_28.l0).LJI(c433060Grl);
        } else {
            ViewGroup viewGroup = ((C1343050kwe) aLambdaS965S0100000_28.l0).P;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS965S0100000_28 aLambdaS965S0100000_28, Object obj, Object obj2) {
        int i;
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        C693630R2o it = (C693630R2o) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        NewFaceStickerBean newFaceStickerBean = (NewFaceStickerBean) it.peekContent();
        if (newFaceStickerBean != null) {
            CheckableImageView checkableImageView = ((C1343040kwd) aLambdaS965S0100000_28.l0).l;
            if (checkableImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivCollect");
                checkableImageView = null;
            }
            if (newFaceStickerBean.isFavorite) {
                i = R.drawable.__res_0x7f0826ec;
            } else {
                i = R.drawable.__res_0x7f0826ea;
            }
            checkableImageView.setImageResource(i);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS965S0100000_28 aLambdaS965S0100000_28, Object obj, Object obj2) {
        ViewGroup viewGroup;
        C433060Grl c433060Grl;
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        C693630R2o c693630R2o = (C693630R2o) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (c693630R2o != null && (c433060Grl = (C433060Grl) c693630R2o.peekContent()) != null) {
            ((C1343040kwd) aLambdaS965S0100000_28.l0).LJI(c433060Grl);
        } else {
            C1343040kwd c1343040kwd = (C1343040kwd) aLambdaS965S0100000_28.l0;
            ViewGroup viewGroup2 = c1343040kwd.u;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(8);
            }
            if (c1343040kwd.LJIIIZ(c1343040kwd.I) && (viewGroup = c1343040kwd.s) != null) {
                viewGroup.setVisibility(0);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS965S0100000_28 aLambdaS965S0100000_28, Object obj, Object obj2) {
        int itemCount;
        int basicItemCount;
        View v = (View) obj;
        RecyclerView rv = (RecyclerView) obj2;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(rv, "rv");
        int childAdapterPosition = rv.getChildAdapterPosition(v);
        RecyclerView.Adapter adapter = rv.getAdapter();
        boolean z = false;
        if (adapter != null) {
            itemCount = adapter.getItemCount();
        } else {
            itemCount = 0;
        }
        C1310130k5Y c1310130k5Y = ((GeneralFeedRecyclerViewHelper) aLambdaS965S0100000_28.l0).LIZ;
        if (c1310130k5Y != null) {
            basicItemCount = c1310130k5Y.getBasicItemCount();
        } else {
            basicItemCount = 0;
        }
        if (childAdapterPosition != itemCount - 1 && childAdapterPosition != basicItemCount - 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS965S0100000_28 aLambdaS965S0100000_28, Object obj, Object obj2) {
        LiveCircleItem liveCircleItem = (LiveCircleItem) obj;
        C1332980kgP holder = (C1332980kgP) obj2;
        Intrinsics.checkNotNullParameter(liveCircleItem, "liveCircleItem");
        Intrinsics.checkNotNullParameter(holder, "holder");
        ChallengeRecommendController challengeRecommendController = (ChallengeRecommendController) aLambdaS965S0100000_28.l0;
        C1332770kg4 c1332770kg4 = challengeRecommendController.LJIJI;
        ALambdaS553S0200000_28 aLambdaS553S0200000_28 = new ALambdaS553S0200000_28(challengeRecommendController, liveCircleItem, 18);
        c1332770kg4.getClass();
        if (!c1332770kg4.a) {
            c1332770kg4.a = true;
            aLambdaS553S0200000_28.invoke();
            c1332770kg4.a = false;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS965S0100000_28 aLambdaS965S0100000_28, Object obj, Object obj2) {
        long jLongValue;
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        JediUnitEvent it = (JediUnitEvent) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        SoloKtvDetailFragment soloKtvDetailFragment = (SoloKtvDetailFragment) aLambdaS965S0100000_28.l0;
        soloKtvDetailFragment.getClass();
        FragmentActivity fragmentActivityRequireActivity = soloKtvDetailFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        Bundle bundle = new Bundle();
        bundle.putInt("card_type", CardType.SONG_DETAIL.getValue());
        Long l = soloKtvDetailFragment.e;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        bundle.putLong("song_id", jLongValue);
        PersonalKaraokeStationSharePackage.Companion.LIZIZ(fragmentActivityRequireActivity, bundle);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS965S0100000_28 aLambdaS965S0100000_28, Object obj, Object obj2) {
        DuxPopupNotice duxPopupNotice;
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        C693630R2o it = (C693630R2o) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        if (((Boolean) it.peekContent()).booleanValue()) {
            ((HalfMovieDetailFragment) aLambdaS965S0100000_28.l0).postCollectEvent();
            ((HalfMovieDetailFragment) aLambdaS965S0100000_28.l0).showCollectSnackBar();
        } else {
            ((HalfMovieDetailFragment) aLambdaS965S0100000_28.l0).postCollectEvent();
            C1328340kYv c1328340kYv = ((HalfMovieDetailFragment) aLambdaS965S0100000_28.l0).mCollectSuccessSnackBar;
            if (c1328340kYv != null && (duxPopupNotice = c1328340kYv.LIZLLL) != null) {
                duxPopupNotice.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS965S0100000_28 aLambdaS965S0100000_28, Object obj, Object obj2) {
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        C693630R2o it = (C693630R2o) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        if (StringExtKt.isNotNullOrEmpty((String) it.peekContent())) {
            IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).infoService().notifyRouteOutIdToXS();
            SmartRouter.buildRoute(((HalfMovieDetailFragment) aLambdaS965S0100000_28.l0).getContext(), (String) it.peekContent()).open();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS965S0100000_28 aLambdaS965S0100000_28, Object obj, Object obj2) {
        TemplateResponseItem templateResponseItemLIZLLL;
        int iIntValue;
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        JediUnitEvent it = (JediUnitEvent) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        SecApiImpl.LIZ().reportData("share");
        ShareService shareService = ShareProxyService.shareService();
        FragmentActivity fragmentActivityRequireActivity = ((HalfMovieDetailFragment) aLambdaS965S0100000_28.l0).requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        C1342130kvA c1342130kvA = ((HalfMovieDetailFragment) aLambdaS965S0100000_28.l0).mvDetailModel;
        if (c1342130kvA != null) {
            templateResponseItemLIZLLL = c1342130kvA.LIZLLL();
        } else {
            templateResponseItemLIZLLL = null;
        }
        String mvLokiId = ((HalfMovieDetailFragment) aLambdaS965S0100000_28.l0).getMvLokiId();
        if (mvLokiId == null) {
            mvLokiId = ((HalfMovieDetailFragment) aLambdaS965S0100000_28.l0).getMvId();
        }
        Integer mvType = ((HalfMovieDetailFragment) aLambdaS965S0100000_28.l0).getMvType();
        boolean z = false;
        if (mvType != null) {
            iIntValue = mvType.intValue();
        } else {
            iIntValue = 0;
        }
        HalfMovieDetailFragment halfMovieDetailFragment = (HalfMovieDetailFragment) aLambdaS965S0100000_28.l0;
        String str = halfMovieDetailFragment.awemeId;
        if (halfMovieDetailFragment.isImageTemplate || halfMovieDetailFragment.isNote) {
            z = true;
        }
        shareService.shareTemplate(fragmentActivityRequireActivity, templateResponseItemLIZLLL, mvLokiId, iIntValue, str, Boolean.valueOf(z), "mv_page");
        ((HalfMovieDetailFragment) aLambdaS965S0100000_28.l0).mobClickMoreButton();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS965S0100000_28 aLambdaS965S0100000_28, Object obj, Object obj2) {
        boolean z;
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        JediBooleanEvent it = (JediBooleanEvent) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        ImageView imageView = ((HalfMovieHeaderInfoWidget) aLambdaS965S0100000_28.l0).k;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shareBtn");
            imageView = null;
        }
        int i = 0;
        if (it.peekContent().booleanValue() && ((HalfMovieHeaderInfoWidget) aLambdaS965S0100000_28.l0).u.LIZ) {
            z = true;
        } else {
            z = false;
        }
        imageView.setEnabled(z);
        if (!z) {
            i = 8;
        }
        imageView.setVisibility(i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS965S0100000_28 aLambdaS965S0100000_28, Object obj, Object obj2) {
        String str;
        String str2;
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        JediPairEvent it = (JediPairEvent) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        Pair pairPeekContent = it.peekContent();
        String str3 = "prop_page";
        String str4 = "";
        if (((Boolean) pairPeekContent.getFirst()).booleanValue()) {
            StickerPropDetailFragment stickerPropDetailFragment = (StickerPropDetailFragment) aLambdaS965S0100000_28.l0;
            NewFaceStickerBean newFaceStickerBean = stickerPropDetailFragment.w;
            if (newFaceStickerBean != null && (str2 = newFaceStickerBean.id) != null) {
                str4 = str2;
            }
            String str5 = stickerPropDetailFragment.P0;
            if (str5 != null) {
                str3 = str5;
            }
            C1339010kq8.LIZIZ(str4, str3, stickerPropDetailFragment.E, (String) pairPeekContent.getSecond());
        } else {
            StickerPropDetailFragment stickerPropDetailFragment2 = (StickerPropDetailFragment) aLambdaS965S0100000_28.l0;
            NewFaceStickerBean newFaceStickerBean2 = stickerPropDetailFragment2.w;
            if (newFaceStickerBean2 != null && (str = newFaceStickerBean2.id) != null) {
                str4 = str;
            }
            String str6 = stickerPropDetailFragment2.P0;
            if (str6 != null) {
                str3 = str6;
            }
            C1339010kq8.LIZLLL(str4, str3);
        }
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).infoService().notifyRouteOutIdToXS();
        SmartRouter.buildRoute(((StickerPropDetailFragment) aLambdaS965S0100000_28.l0).getContext(), (String) pairPeekContent.getSecond()).open();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS965S0100000_28 aLambdaS965S0100000_28, Object obj, Object obj2) {
        String str;
        String strLIZIZ;
        String str2;
        String strLIZIZ2;
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        JediUnitEvent it = (JediUnitEvent) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        StickerPropDetailFragment stickerPropDetailFragment = (StickerPropDetailFragment) aLambdaS965S0100000_28.l0;
        String str3 = stickerPropDetailFragment.P0;
        if (str3 == null) {
            str3 = "prop_page";
        }
        NewFaceStickerBean newFaceStickerBean = stickerPropDetailFragment.w;
        if (newFaceStickerBean == null || (str = newFaceStickerBean.id) == null) {
            str = "";
        }
        String strLIZIZ3 = C1972707hK.LIZ.LIZIZ(C16EO.LJJIIZI(0, stickerPropDetailFragment.E));
        StickerPropDetailFragment stickerPropDetailFragment2 = (StickerPropDetailFragment) aLambdaS965S0100000_28.l0;
        String str4 = stickerPropDetailFragment2.E;
        if (str4 == null) {
            str4 = "";
        }
        String str5 = stickerPropDetailFragment2.G;
        NewFaceStickerBean newFaceStickerBean2 = stickerPropDetailFragment2.w;
        String strLJ = null;
        if (newFaceStickerBean2 != null) {
            strLIZIZ = C0GY1.LIZIZ(newFaceStickerBean2);
        } else {
            strLIZIZ = null;
        }
        if (!TextUtils.isEmpty(strLIZIZ)) {
            str2 = "ai_prop";
        } else {
            str2 = "prop";
        }
        NewFaceStickerBean newFaceStickerBean3 = ((StickerPropDetailFragment) aLambdaS965S0100000_28.l0).w;
        if (newFaceStickerBean3 != null && (strLIZIZ2 = C0GY1.LIZIZ(newFaceStickerBean3)) != null) {
            strLJ = C1340530ksa.LJ(strLIZIZ2);
        }
        C1339010kq8.LIZJ(str3, str, strLIZIZ3, str4, str5, false, str2, strLJ);
        ((StickerPropDetailFragment) aLambdaS965S0100000_28.l0).startShare();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS965S0100000_28 aLambdaS965S0100000_28, Object obj, Object obj2) {
        String customBtnText;
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        JediPairEvent it = (JediPairEvent) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        Pair pairPeekContent = it.peekContent();
        NewFaceStickerBean newFaceStickerBean = (NewFaceStickerBean) pairPeekContent.getSecond();
        SmartRouter.buildRoute(((HalfStickerPropDetailFragment) aLambdaS965S0100000_28.l0).getContext(), (String) pairPeekContent.getFirst()).open();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("prop_id", newFaceStickerBean.effectId);
        eventMapBuilderNewBuilder.appendParam("aigc_type", C0GY1.LIZIZ(newFaceStickerBean));
        CustomBtnConfig customBtnConfig = newFaceStickerBean.customBtnConfig;
        if (customBtnConfig != null) {
            customBtnText = customBtnConfig.getCustomBtnText();
        } else {
            customBtnText = null;
        }
        eventMapBuilderNewBuilder.appendParam("btn_name", customBtnText);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("prop_detail_lefttop_btn_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sticker.prop.fragment.half.HalfStickerPropDetailFragment", "com.ss.android.ugc.aweme.sticker.prop.fragment.half.HalfStickerPropDetailFragment$observerState$12", "invoke", "(Lcom/bytedance/jedi/arch/BaseJediView;Lcom/bytedance/jedi/arch/JediPairEvent;)V", "0");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS965S0100000_28 aLambdaS965S0100000_28, Object obj, Object obj2) {
        int i;
        int i2;
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        C693630R2o it = (C693630R2o) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        NewFaceStickerBean newFaceStickerBean = (NewFaceStickerBean) it.peekContent();
        if (newFaceStickerBean != null) {
            C1343050kwe c1343050kwe = (C1343050kwe) aLambdaS965S0100000_28.l0;
            CheckableImageView checkableImageView = c1343050kwe.C;
            DmtTextView dmtTextView = null;
            if (checkableImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivCollect");
                checkableImageView = null;
            }
            if (newFaceStickerBean.isFavorite) {
                i = R.drawable.__res_0x7f084238;
            } else {
                i = R.drawable.__res_0x7f083175;
            }
            checkableImageView.setImageResource(i);
            DmtTextView dmtTextView2 = c1343050kwe.D;
            if (dmtTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvCollect");
            } else {
                dmtTextView = dmtTextView2;
            }
            if (newFaceStickerBean.isFavorite) {
                i2 = R.string.__res_0x7f115fb8;
            } else {
                i2 = R.string.__res_0x7f1185ee;
            }
            dmtTextView.setText(i2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS965S0100000_28 aLambdaS965S0100000_28, Object obj, Object obj2) {
        int i;
        int i2;
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        C693630R2o it = (C693630R2o) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        NewFaceStickerBean newFaceStickerBean = (NewFaceStickerBean) it.peekContent();
        if (newFaceStickerBean != null) {
            C1342830kwI c1342830kwI = (C1342830kwI) aLambdaS965S0100000_28.l0;
            CheckableImageView checkableImageView = c1342830kwI.s;
            if (checkableImageView != null) {
                if (newFaceStickerBean.isFavorite) {
                    i2 = R.drawable.__res_0x7f0826ed;
                } else {
                    i2 = R.drawable.__res_0x7f0826e9;
                }
                checkableImageView.setImageResource(i2);
            }
            DuxTextView duxTextView = c1342830kwI.f3234t;
            if (duxTextView != null) {
                if (newFaceStickerBean.isFavorite) {
                    i = R.string.__res_0x7f115fb8;
                } else {
                    i = R.string.__res_0x7f1185ee;
                }
                duxTextView.setText(i);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS965S0100000_28 aLambdaS965S0100000_28, Object obj, Object obj2) {
        int iLJJIIJZLJL;
        boolean z;
        long j;
        KtvMusic ktvMusicLIZ;
        KtvMusic ktvMusicLIZ2;
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        final C693630R2o it = (C693630R2o) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        if (((SoloKtvDetailFragment) aLambdaS965S0100000_28.l0).g.getValue() != null) {
            ((SoloKtvDetailFragment) aLambdaS965S0100000_28.l0).getClass();
            ((SoloKtvDetailFragment) aLambdaS965S0100000_28.l0).getClass();
            C433080Grn c433080Grn = null;
            if (!AccountProxyService.userService().isLogin()) {
                FragmentActivity activity = ((SoloKtvDetailFragment) aLambdaS965S0100000_28.l0).getActivity();
                final SoloKtvDetailFragment soloKtvDetailFragment = (SoloKtvDetailFragment) aLambdaS965S0100000_28.l0;
                AccountProxyService.showLogin(activity, "solo_ktv_song_page", "click_favorite_prop", null, new AccountProxyService.OnLoginCallback() { // from class: X.0kvd
                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                        AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                    }

                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultOK() {
                        View viewPeekContent = it.peekContent();
                        soloKtvDetailFragment.wV().Yk1(viewPeekContent);
                        if (viewPeekContent instanceof CheckableImageView) {
                            ((CheckableImageView) viewPeekContent).LJI();
                        }
                    }
                });
            } else {
                C259960A0p value = ((SoloKtvDetailFragment) aLambdaS965S0100000_28.l0).g.getValue();
                if (value != null && (ktvMusicLIZ2 = value.LIZ()) != null) {
                    iLJJIIJZLJL = ktvMusicLIZ2.LJJIIJZLJL();
                } else {
                    iLJJIIJZLJL = 0;
                }
                C259960A0p value2 = ((SoloKtvDetailFragment) aLambdaS965S0100000_28.l0).g.getValue();
                if (value2 != null && (ktvMusicLIZ = value2.LIZ()) != null && ktvMusicLIZ.LJJIIZI()) {
                    z = true;
                } else {
                    z = false;
                }
                long jLongValue = 0;
                if (z) {
                    j = 1;
                } else {
                    j = 0;
                }
                C433080Grn c433080Grn2 = ((SoloKtvDetailFragment) aLambdaS965S0100000_28.l0).k;
                if (c433080Grn2 != null) {
                    c433080Grn = c433080Grn2;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("favoritePresenter");
                }
                Object[] objArr = new Object[3];
                Long l = ((SoloKtvDetailFragment) aLambdaS965S0100000_28.l0).e;
                if (l != null) {
                    jLongValue = l.longValue();
                }
                objArr[0] = Long.valueOf(jLongValue);
                objArr[1] = Integer.valueOf(iLJJIIJZLJL);
                objArr[2] = Long.valueOf(j);
                c433080Grn.sendRequest(objArr);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS965S0100000_28 aLambdaS965S0100000_28, Object obj, Object obj2) {
        DuxPopupNotice duxPopupNotice;
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        C693630R2o it = (C693630R2o) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        String str = null;
        if (((Boolean) it.peekContent()).booleanValue()) {
            ((DefaultMovieHeaderWidget) aLambdaS965S0100000_28.l0).LJIIJJI();
            if (CollectSnackBarExperiment.LIZ()) {
                DefaultMovieHeaderWidget defaultMovieHeaderWidget = (DefaultMovieHeaderWidget) aLambdaS965S0100000_28.l0;
                C1342130kvA c1342130kvA = defaultMovieHeaderWidget.A;
                if (c1342130kvA != null && C432540Gqv.LIZIZ(c1342130kvA)) {
                    if (defaultMovieHeaderWidget.C == null) {
                        AFLambdaS386S0000000_28 aFLambdaS386S0000000_28 = AFLambdaS386S0000000_28.get$arr$(90);
                        ALambdaS912S0100000_28 aLambdaS912S0100000_28 = new ALambdaS912S0100000_28(defaultMovieHeaderWidget, 256);
                        String strBubbleTipAfterCollecting = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().bubbleTipAfterCollecting();
                        if (strBubbleTipAfterCollecting.length() != 0) {
                            str = strBubbleTipAfterCollecting;
                        }
                        defaultMovieHeaderWidget.C = new C1328340kYv(aFLambdaS386S0000000_28, aLambdaS912S0100000_28, str);
                    }
                    C1328340kYv c1328340kYv = defaultMovieHeaderWidget.C;
                    if (c1328340kYv != null) {
                        c1328340kYv.LIZ(defaultMovieHeaderWidget.a, NoticeBizProxy.INSTANCE.LJIIIZ());
                    }
                } else {
                    DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f110fa3).show();
                }
            } else {
                DefaultMovieHeaderWidget defaultMovieHeaderWidget2 = (DefaultMovieHeaderWidget) aLambdaS965S0100000_28.l0;
                C1342130kvA c1342130kvA2 = defaultMovieHeaderWidget2.A;
                if (c1342130kvA2 != null && C432540Gqv.LIZIZ(c1342130kvA2)) {
                    C2375209Ch c2375209Ch = C2375209Ch.LIZ;
                    ViewGroup viewGroupLJI = defaultMovieHeaderWidget2.LJI();
                    FragmentActivity fragmentActivity = defaultMovieHeaderWidget2.a;
                    ALambdaS859S0100000_28 aLambdaS859S0100000_28 = new ALambdaS859S0100000_28(defaultMovieHeaderWidget2, 428);
                    ALambdaS859S0100000_28 aLambdaS859S0100000_282 = new ALambdaS859S0100000_28(defaultMovieHeaderWidget2, 429);
                    c2375209Ch.getClass();
                    defaultMovieHeaderWidget2.B = C2375209Ch.LIZIZ(viewGroupLJI, fragmentActivity, aLambdaS859S0100000_28, aLambdaS859S0100000_282);
                } else {
                    DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f110fa3).show();
                }
            }
        } else {
            ((DefaultMovieHeaderWidget) aLambdaS965S0100000_28.l0).LJIIJJI();
            if (CollectSnackBarExperiment.LIZ()) {
                C1328340kYv c1328340kYv2 = ((DefaultMovieHeaderWidget) aLambdaS965S0100000_28.l0).C;
                if (c1328340kYv2 != null && (duxPopupNotice = c1328340kYv2.LIZLLL) != null) {
                    duxPopupNotice.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
                }
            } else {
                BubblePopupWindow bubblePopupWindow = ((DefaultMovieHeaderWidget) aLambdaS965S0100000_28.l0).B;
                if (bubblePopupWindow != null && bubblePopupWindow.isShowing()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(bubblePopupWindow);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS965S0100000_28 aLambdaS965S0100000_28, Object obj, Object obj2) {
        String str;
        String str2;
        String strLIZIZ;
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        final C693630R2o it = (C693630R2o) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        StickerPropDetailFragment stickerPropDetailFragment = (StickerPropDetailFragment) aLambdaS965S0100000_28.l0;
        if (stickerPropDetailFragment.w != null) {
            stickerPropDetailFragment.f12800X = false;
            stickerPropDetailFragment.f12801Y = false;
            String str3 = "prop_page";
            C1333020kgT c1333020kgT = null;
            if (!AccountProxyService.userService().isLogin()) {
                FragmentActivity activity = ((StickerPropDetailFragment) aLambdaS965S0100000_28.l0).getActivity();
                final StickerPropDetailFragment stickerPropDetailFragment2 = (StickerPropDetailFragment) aLambdaS965S0100000_28.l0;
                AccountProxyService.showLogin(activity, "prop_page", "click_favorite_prop", null, new AccountProxyService.OnLoginCallback() { // from class: X.0kut
                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                        AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                    }

                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultOK() {
                        View viewPeekContent = it.peekContent();
                        stickerPropDetailFragment2.getViewModel().al1(viewPeekContent);
                        if (viewPeekContent instanceof CheckableImageView) {
                            ((CheckableImageView) viewPeekContent).LJI();
                        }
                    }
                });
            } else {
                StickerPropDetailFragment stickerPropDetailFragment3 = (StickerPropDetailFragment) aLambdaS965S0100000_28.l0;
                NewFaceStickerBean newFaceStickerBean = stickerPropDetailFragment3.w;
                if (newFaceStickerBean != null && newFaceStickerBean.isFavorite) {
                    str = "cancel_favourite_prop";
                } else {
                    str = "favourite_prop";
                }
                String str4 = stickerPropDetailFragment3.P0;
                if (str4 != null) {
                    str3 = str4;
                }
                if (newFaceStickerBean == null || (str2 = newFaceStickerBean.id) == null) {
                    str2 = "";
                }
                String str5 = stickerPropDetailFragment3.E;
                String str6 = stickerPropDetailFragment3.F;
                String str7 = stickerPropDetailFragment3.n;
                String str8 = stickerPropDetailFragment3.g1;
                Boolean bool = Boolean.FALSE;
                if (newFaceStickerBean != null) {
                    strLIZIZ = C0GY1.LIZIZ(newFaceStickerBean);
                } else {
                    strLIZIZ = null;
                }
                C1339010kq8.LJI(str, str3, str2, str5, str6, str7, str8, bool, strLIZIZ, ((StickerPropDetailFragment) aLambdaS965S0100000_28.l0).L);
                C1333020kgT c1333020kgT2 = ((StickerPropDetailFragment) aLambdaS965S0100000_28.l0).s;
                if (c1333020kgT2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
                } else {
                    c1333020kgT = c1333020kgT2;
                }
                NewFaceStickerBean newFaceStickerBean2 = ((StickerPropDetailFragment) aLambdaS965S0100000_28.l0).w;
                c1333020kgT.getClass();
                newFaceStickerBean2.isFavorite = !newFaceStickerBean2.isFavorite;
                c1333020kgT.e.load(new AContinuationS298S0200000_9(newFaceStickerBean2, c1333020kgT, 4));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS965S0100000_28 aLambdaS965S0100000_28, Object obj, Object obj2) {
        String str;
        String str2;
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        JediPairEvent it = (JediPairEvent) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        Pair pairPeekContent = it.peekContent();
        String str3 = "prop_page";
        String str4 = "";
        if (((Boolean) pairPeekContent.getFirst()).booleanValue()) {
            HalfStickerPropDetailFragment halfStickerPropDetailFragment = (HalfStickerPropDetailFragment) aLambdaS965S0100000_28.l0;
            NewFaceStickerBean newFaceStickerBean = halfStickerPropDetailFragment.mCurStickerBean;
            if (newFaceStickerBean != null && (str2 = newFaceStickerBean.id) != null) {
                str4 = str2;
            }
            String enterFrom = halfStickerPropDetailFragment.getEnterFrom();
            if (enterFrom != null) {
                str3 = enterFrom;
            }
            C1339010kq8.LIZIZ(str4, str3, ((HalfStickerPropDetailFragment) aLambdaS965S0100000_28.l0).getAwemeId(), (String) pairPeekContent.getSecond());
        } else {
            HalfStickerPropDetailFragment halfStickerPropDetailFragment2 = (HalfStickerPropDetailFragment) aLambdaS965S0100000_28.l0;
            NewFaceStickerBean newFaceStickerBean2 = halfStickerPropDetailFragment2.mCurStickerBean;
            if (newFaceStickerBean2 != null && (str = newFaceStickerBean2.id) != null) {
                str4 = str;
            }
            String enterFrom2 = halfStickerPropDetailFragment2.getEnterFrom();
            if (enterFrom2 != null) {
                str3 = enterFrom2;
            }
            C1339010kq8.LIZLLL(str4, str3);
        }
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).infoService().notifyRouteOutIdToXS();
        SmartRouter.buildRoute(((HalfStickerPropDetailFragment) aLambdaS965S0100000_28.l0).getContext(), (String) pairPeekContent.getSecond()).open();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS965S0100000_28 aLambdaS965S0100000_28, Object obj, Object obj2) {
        String str;
        boolean zBooleanValue;
        String strLIZIZ;
        String str2;
        String strLIZIZ2;
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        JediUnitEvent it = (JediUnitEvent) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        HalfStickerPropDetailFragment halfStickerPropDetailFragment = (HalfStickerPropDetailFragment) aLambdaS965S0100000_28.l0;
        NewFaceStickerBean newFaceStickerBean = halfStickerPropDetailFragment.mCurStickerBean;
        String str3 = "";
        if (newFaceStickerBean == null || (str = newFaceStickerBean.id) == null) {
            str = "";
        }
        String strLIZIZ3 = C1972707hK.LIZ.LIZIZ(C16EO.LJJIIZI(0, halfStickerPropDetailFragment.getAwemeId()));
        String awemeId = ((HalfStickerPropDetailFragment) aLambdaS965S0100000_28.l0).getAwemeId();
        if (awemeId != null) {
            str3 = awemeId;
        }
        String fromGroupId = ((HalfStickerPropDetailFragment) aLambdaS965S0100000_28.l0).getFromGroupId();
        Boolean value = ((HalfStickerPropDetailFragment) aLambdaS965S0100000_28.l0).isHalfScreen().getValue();
        if (value != null) {
            zBooleanValue = value.booleanValue();
        } else {
            zBooleanValue = true;
        }
        NewFaceStickerBean newFaceStickerBean2 = ((HalfStickerPropDetailFragment) aLambdaS965S0100000_28.l0).mCurStickerBean;
        String strLJ = null;
        if (newFaceStickerBean2 != null) {
            strLIZIZ = C0GY1.LIZIZ(newFaceStickerBean2);
        } else {
            strLIZIZ = null;
        }
        if (!TextUtils.isEmpty(strLIZIZ)) {
            str2 = "ai_prop";
        } else {
            str2 = "prop";
        }
        NewFaceStickerBean newFaceStickerBean3 = ((HalfStickerPropDetailFragment) aLambdaS965S0100000_28.l0).mCurStickerBean;
        if (newFaceStickerBean3 != null && (strLIZIZ2 = C0GY1.LIZIZ(newFaceStickerBean3)) != null) {
            strLJ = C1340530ksa.LJ(strLIZIZ2);
        }
        C1339010kq8.LIZJ("prop_page", str, strLIZIZ3, str3, fromGroupId, zBooleanValue, str2, strLJ);
        ((HalfStickerPropDetailFragment) aLambdaS965S0100000_28.l0).startShare();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS965S0100000_28 aLambdaS965S0100000_28, Object obj, Object obj2) {
        String str;
        String str2;
        String strLIZIZ;
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        final C693630R2o it = (C693630R2o) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        HalfStickerPropDetailFragment halfStickerPropDetailFragment = (HalfStickerPropDetailFragment) aLambdaS965S0100000_28.l0;
        if (halfStickerPropDetailFragment.mCurStickerBean != null) {
            halfStickerPropDetailFragment.collectSuccessed = false;
            halfStickerPropDetailFragment.collectTextChanged = false;
            String str3 = "prop_page";
            C1333020kgT c1333020kgT = null;
            if (!AccountProxyService.userService().isLogin()) {
                FragmentActivity activity = ((HalfStickerPropDetailFragment) aLambdaS965S0100000_28.l0).getActivity();
                final HalfStickerPropDetailFragment halfStickerPropDetailFragment2 = (HalfStickerPropDetailFragment) aLambdaS965S0100000_28.l0;
                AccountProxyService.showLogin(activity, "prop_page", "click_favorite_prop", null, new AccountProxyService.OnLoginCallback() { // from class: X.0kuu
                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                        AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                    }

                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultOK() {
                        View viewPeekContent = it.peekContent();
                        halfStickerPropDetailFragment2.getViewModel().al1(viewPeekContent);
                        if (viewPeekContent instanceof CheckableImageView) {
                            ((CheckableImageView) viewPeekContent).LJI();
                        }
                    }
                });
            } else {
                HalfStickerPropDetailFragment halfStickerPropDetailFragment3 = (HalfStickerPropDetailFragment) aLambdaS965S0100000_28.l0;
                NewFaceStickerBean newFaceStickerBean = halfStickerPropDetailFragment3.mCurStickerBean;
                if (newFaceStickerBean != null && newFaceStickerBean.isFavorite) {
                    str = "cancel_favourite_prop";
                } else {
                    str = "favourite_prop";
                }
                String enterFrom = halfStickerPropDetailFragment3.getEnterFrom();
                if (enterFrom != null) {
                    str3 = enterFrom;
                }
                HalfStickerPropDetailFragment halfStickerPropDetailFragment4 = (HalfStickerPropDetailFragment) aLambdaS965S0100000_28.l0;
                NewFaceStickerBean newFaceStickerBean2 = halfStickerPropDetailFragment4.mCurStickerBean;
                if (newFaceStickerBean2 == null || (str2 = newFaceStickerBean2.id) == null) {
                    str2 = "";
                }
                String awemeId = halfStickerPropDetailFragment4.getAwemeId();
                String authorId = ((HalfStickerPropDetailFragment) aLambdaS965S0100000_28.l0).getAuthorId();
                HalfStickerPropDetailFragment halfStickerPropDetailFragment5 = (HalfStickerPropDetailFragment) aLambdaS965S0100000_28.l0;
                String str4 = halfStickerPropDetailFragment5.previousPage;
                String str5 = halfStickerPropDetailFragment5.previousPropId;
                Boolean boolValueOf = Boolean.valueOf(C098S.LIZIZ(halfStickerPropDetailFragment5.isHalfScreen().getValue()));
                NewFaceStickerBean newFaceStickerBean3 = ((HalfStickerPropDetailFragment) aLambdaS965S0100000_28.l0).mCurStickerBean;
                if (newFaceStickerBean3 != null) {
                    strLIZIZ = C0GY1.LIZIZ(newFaceStickerBean3);
                } else {
                    strLIZIZ = null;
                }
                C1339010kq8.LJI(str, str3, str2, awemeId, authorId, str4, str5, boolValueOf, strLIZIZ, ((HalfStickerPropDetailFragment) aLambdaS965S0100000_28.l0).followShotDetailParam);
                C1333020kgT c1333020kgT2 = ((HalfStickerPropDetailFragment) aLambdaS965S0100000_28.l0).mPresenter;
                if (c1333020kgT2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
                } else {
                    c1333020kgT = c1333020kgT2;
                }
                NewFaceStickerBean newFaceStickerBean4 = ((HalfStickerPropDetailFragment) aLambdaS965S0100000_28.l0).mCurStickerBean;
                c1333020kgT.getClass();
                newFaceStickerBean4.isFavorite = !newFaceStickerBean4.isFavorite;
                c1333020kgT.e.load(new AContinuationS298S0200000_9(newFaceStickerBean4, c1333020kgT, 4));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$47(kotlin.jvm.internal.ALambdaS965S0100000_28 r11, java.lang.Object r12, java.lang.Object r13) {
        /*
            java.lang.Number r12 = (java.lang.Number) r12
            int r9 = r12.intValue()
            java.lang.Number r13 = (java.lang.Number) r13
            int r10 = r13.intValue()
            java.lang.Object r0 = r11.l0
            com.ss.android.ugc.aweme.teen.albumfeed.ui.view.AlbumPortraitPanel r0 = (com.ss.android.ugc.aweme.teen.albumfeed.ui.view.AlbumPortraitPanel) r0
            X.0jzF r0 = r0.getAlbumFeedViewModel()
            if (r0 == 0) goto L21
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r1 = r0.f3141m
            if (r1 == 0) goto L21
            java.lang.Integer r0 = java.lang.Integer.valueOf(r9)
            r1.setValue(r0)
        L21:
            java.lang.Object r0 = r11.l0
            com.ss.android.ugc.aweme.teen.albumfeed.ui.view.AlbumPortraitPanel r0 = (com.ss.android.ugc.aweme.teen.albumfeed.ui.view.AlbumPortraitPanel) r0
            com.ss.android.ugc.aweme.teen.albumfeed.ui.playcontrol.TeenAlbumPlayControlContext r1 = r0.playControlContext
            if (r1 == 0) goto L2e
            r0 = 102(0x66, float:1.43E-43)
            r1.LIZIZ(r0)
        L2e:
            if (r10 == r9) goto L88
            java.lang.Object r0 = r11.l0
            com.ss.android.ugc.aweme.teen.albumfeed.ui.view.AlbumPortraitPanel r0 = (com.ss.android.ugc.aweme.teen.albumfeed.ui.view.AlbumPortraitPanel) r0
            X.0k0A r1 = r0.albumListAdapter
            r3 = 0
            if (r1 != 0) goto L3f
            java.lang.String r0 = "albumListAdapter"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r1 = r3
        L3f:
            if (r9 < 0) goto L92
            int r0 = r1.getBasicItemCount()
            if (r9 >= r0) goto L95
            java.util.List<T> r0 = r1.a
            java.lang.Object r0 = r0.get(r9)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
        L4f:
            java.lang.Object r1 = r11.l0
            com.ss.android.ugc.aweme.teen.albumfeed.ui.view.AlbumPortraitPanel r1 = (com.ss.android.ugc.aweme.teen.albumfeed.ui.view.AlbumPortraitPanel) r1
            com.ss.android.ugc.aweme.teen.albumfeed.ui.fragment.TeenAlbumFeedFragment r1 = r1.getFragment()
            com.ss.android.ugc.aweme.teen.albumfeed.ui.panel.TeenAlbumFeedPanel r1 = r1.Q
            X.0jvr r2 = r1.LLIIJI()
            boolean r1 = r2 instanceof com.ss.android.ugc.aweme.teen.albumfeed.mob.TeenAlbumVideoMobPresenter
            if (r1 == 0) goto L7b
            com.ss.android.ugc.aweme.teen.albumfeed.mob.TeenAlbumVideoMobPresenter r2 = (com.ss.android.ugc.aweme.teen.albumfeed.mob.TeenAlbumVideoMobPresenter) r2
            if (r2 == 0) goto L7b
            long r5 = r2.LJIIIZ
            long r7 = r2.LJFF
            r3 = 0
            int r1 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r1 == 0) goto L76
            long r3 = android.os.SystemClock.elapsedRealtime()
            long r1 = r2.LJFF
            long r3 = r3 - r1
        L76:
            long r5 = r5 + r3
            java.lang.Long r3 = java.lang.Long.valueOf(r5)
        L7b:
            r1 = 0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            int r9 = r9 - r10
            java.lang.Integer r1 = java.lang.Integer.valueOf(r9)
            X.C1306420jzZ.LIZIZ(r0, r3, r2, r1)
        L88:
            java.lang.Object r0 = r11.l0
            com.ss.android.ugc.aweme.teen.albumfeed.ui.view.AlbumPortraitPanel r0 = (com.ss.android.ugc.aweme.teen.albumfeed.ui.view.AlbumPortraitPanel) r0
            r0.dismiss()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L92:
            r1.getClass()
        L95:
            r0 = r3
            goto L4f
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS965S0100000_28.invoke$47(kotlin.jvm.internal.ALambdaS965S0100000_28, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS965S0100000_28 aLambdaS965S0100000_28, Object obj, Object obj2) {
        TeenRecommendAuthorAndWorks authorAndWorks = (TeenRecommendAuthorAndWorks) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(authorAndWorks, "authorAndWorks");
        TeenSubscribeRecommendPanel teenSubscribeRecommendPanel = (TeenSubscribeRecommendPanel) aLambdaS965S0100000_28.l0;
        teenSubscribeRecommendPanel.getClass();
        ArrayList<Aweme> awemeList = authorAndWorks.getAwemeList();
        if (awemeList != null && !awemeList.isEmpty() && iIntValue < awemeList.size()) {
            teenSubscribeRecommendPanel.LIZ().a.setValue(awemeList);
            teenSubscribeRecommendPanel.LIZ().d.setValue(0);
            teenSubscribeRecommendPanel.LIZ().e.setValue(-1);
            C1305870jyg.LIZ = teenSubscribeRecommendPanel.LIZ();
            Bundle bundle = new Bundle();
            bundle.putString("aid", awemeList.get(iIntValue).getAid());
            bundle.putBoolean("use_out_model", true);
            bundle.putInt("panel_type", 51);
            bundle.putString("load_more_text", UiExtKt.LJIILJJIL(R.string.__res_0x7f118866));
            bundle.putString("enter_from", "homepage_follow");
            bundle.putSerializable("extra_mob", new MobParams("homepage_follow", MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_position", "recom_author")), new HashMap()));
            C1311270k7O c1311270k7OLJFF = C1311260k7N.LJFF();
            c1311270k7OLJFF.LIZIZ = "Feed";
            c1311270k7OLJFF.LIZJ = "Author";
            c1311270k7OLJFF.LJIIJJI = 0;
            bundle.putSerializable("enter_quality_session_id", c1311270k7OLJFF.LIZ);
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(teenSubscribeRecommendPanel.b.getContext(), "//teen_mode_only/detail");
            smartRouteBuildRoute.withParam(bundle);
            smartRouteBuildRoute.open();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS965S0100000_28 aLambdaS965S0100000_28, Object obj, Object obj2) {
        final String str;
        LiveChallenge liveChallenge = (LiveChallenge) obj;
        final C1332640kfr holder = (C1332640kfr) obj2;
        Intrinsics.checkNotNullParameter(liveChallenge, "liveChallenge");
        Intrinsics.checkNotNullParameter(holder, "holder");
        final Challenge challengeLIZ = liveChallenge.LIZ();
        int iLIZIZ = liveChallenge.LIZIZ();
        if (iLIZIZ != 1) {
            if (iLIZIZ != 2) {
                if (iLIZIZ != 3) {
                    if (iLIZIZ != 4) {
                        str = "";
                    } else {
                        str = MiPushMessage.KEY_CONTENT;
                    }
                } else {
                    str = "db";
                }
            } else {
                str = "recommend";
            }
        } else {
            str = "operation";
        }
        if (challengeLIZ != null) {
            String strLJ = ((ChallengeRecommendController) aLambdaS965S0100000_28.l0).LIZ.LJ();
            String strLJIIIIZZ = ((ChallengeRecommendController) aLambdaS965S0100000_28.l0).LIZ.LJIIIIZZ();
            ((ChallengeRecommendController) aLambdaS965S0100000_28.l0).LJIILLIIL.getClass();
            ChallengeSelectAppLogger.LIZLLL(challengeLIZ, strLJ, str, strLJIIIIZZ, ChallengeRecommendGetter.LIZ, ((ChallengeRecommendController) aLambdaS965S0100000_28.l0).LIZ);
            final Challenge value = ((ChallengeRecommendController) aLambdaS965S0100000_28.l0).LIZJ.getValue();
            final ChallengeRecommendController challengeRecommendController = (ChallengeRecommendController) aLambdaS965S0100000_28.l0;
            final ChallengeRecommendPresenter challengeRecommendPresenter = challengeRecommendController.LJIIZILJ;
            final ChallengeSelectParams selectParams = challengeRecommendController.LIZ;
            InterfaceC1332680kfv interfaceC1332680kfv = new InterfaceC1332680kfv() { // from class: X.0kg3
                @Override // X.InterfaceC1332680kfv
                public final void LIZIZ() {
                    DmtToast.makeNeutralToast(challengeRecommendController.LJFF, R.string.__res_0x7f1110c9, 0).show();
                }

                @Override // X.InterfaceC1332680kfv
                public final void LIZJ() {
                    DmtToast.makeNeutralToast(challengeRecommendController.LJFF, R.string.__res_0x7f1110cc, 0).show();
                    challengeRecommendController.LIZIZ.LIZJ();
                }

                @Override // X.InterfaceC1332680kfv
                public final void LIZ() {
                    challengeRecommendController.LIZJ.onNext(challengeLIZ);
                    challengeRecommendController.LIZLLL.onNext(new LiveCircleItem());
                    challengeRecommendController.LIZIZ.LJFF(challengeLIZ, str, false);
                }
            };
            challengeRecommendPresenter.getClass();
            Intrinsics.checkNotNullParameter(selectParams, "selectParams");
            if (!challengeRecommendPresenter.c) {
                challengeRecommendPresenter.c = false;
                Disposable disposable = challengeRecommendPresenter.b;
                if (disposable != null) {
                    disposable.dispose();
                }
                challengeRecommendPresenter.b = Observable.create(new ObservableOnSubscribe() { // from class: X.0kf9
                    @Override // io.reactivex.ObservableOnSubscribe
                    public final void subscribe(final ObservableEmitter<Integer> emitter) {
                        long jLongValue;
                        long jLongValue2;
                        Long longOrNull;
                        String cid;
                        Long longOrNull2;
                        Long longOrNull3;
                        Intrinsics.checkNotNullParameter(emitter, "emitter");
                        String strLJIIIIZZ2 = selectParams.LJIIIIZZ();
                        long jLongValue3 = 0;
                        if (strLJIIIIZZ2 != null && (longOrNull3 = StringsKt__StringNumberConversionsKt.toLongOrNull(strLJIIIIZZ2)) != null) {
                            jLongValue = longOrNull3.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        if (selectParams.LJIIIZ() && jLongValue != 0) {
                            final C1332640kfr c1332640kfr = holder;
                            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0kfB
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C1332640kfr c1332640kfr2 = c1332640kfr;
                                    UIUtils.setViewVisibility(c1332640kfr2.l, 0);
                                    c1332640kfr2.k.setText("");
                                }
                            });
                            Challenge challenge = value;
                            if (challenge != null && (cid = challenge.getCid()) != null && (longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(cid)) != null) {
                                jLongValue2 = longOrNull2.longValue();
                            } else {
                                jLongValue2 = 0;
                            }
                            String cid2 = challengeLIZ.getCid();
                            if (cid2 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(cid2)) != null) {
                                jLongValue3 = longOrNull.longValue();
                            }
                            C926650a72 c926650a72 = new C926650a72(jLongValue, jLongValue2, jLongValue3, challengeLIZ.getChallengeName());
                            ChallengeRecommendPresenter challengeRecommendPresenter2 = challengeRecommendPresenter;
                            challengeRecommendPresenter2.c = true;
                            Object value2 = challengeRecommendPresenter2.a.getValue();
                            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                            final ChallengeRecommendPresenter challengeRecommendPresenter3 = challengeRecommendPresenter;
                            ((InterfaceC926670a74) value2).updateBroadcastRoomHashTag(c926650a72, new InterfaceC1332680kfv() { // from class: X.0kfA
                                @Override // X.InterfaceC1332680kfv
                                public final void LIZ() {
                                    challengeRecommendPresenter3.c = false;
                                    emitter.onNext(10000);
                                    emitter.onComplete();
                                }

                                @Override // X.InterfaceC1332680kfv
                                public final void LIZIZ() {
                                    challengeRecommendPresenter3.c = false;
                                    emitter.onNext(Integer.valueOf(BuildConfig.VERSION_CODE));
                                    emitter.onComplete();
                                }

                                @Override // X.InterfaceC1332680kfv
                                public final void LIZJ() {
                                    challengeRecommendPresenter3.c = false;
                                    emitter.onNext(10001);
                                    emitter.onComplete();
                                }
                            });
                            return;
                        }
                        emitter.onNext(10000);
                        emitter.onComplete();
                    }
                }).compose(new C1631570sS0()).doOnTerminate(new AActionS589S0100000_28(holder, 0)).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(interfaceC1332680kfv, 27), 18), new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(interfaceC1332680kfv, 28), 18));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS965S0100000_28 aLambdaS965S0100000_28, Object obj, Object obj2) {
        HotSearchEntity data;
        List<HotSearchItem> list;
        HotSearchListResponse hotSearchListResponse = (HotSearchListResponse) obj;
        if (((Throwable) obj2) != null) {
            ((LiveHotSpotListDialog) aLambdaS965S0100000_28.l0).getStatusView().showError(false);
        } else if (((LiveHotSpotListDialog) aLambdaS965S0100000_28.l0).isShowing() && hotSearchListResponse != null && (data = hotSearchListResponse.getData()) != null && (list = data.getList()) != null) {
            LiveHotSpotListDialog liveHotSpotListDialog = (LiveHotSpotListDialog) aLambdaS965S0100000_28.l0;
            liveHotSpotListDialog.getStatusView().reset();
            C1319950kLO hotSpotListAdapter = liveHotSpotListDialog.getHotSpotListAdapter();
            hotSpotListAdapter.getClass();
            ArrayList arrayList = new ArrayList();
            for (Object obj3 : list) {
                HotSearchItem hotSearchItem = (HotSearchItem) obj3;
                if (!hotSearchItem.isOtherSpot() && hotSearchItem.getHotValue() >= 0) {
                    arrayList.add(obj3);
                }
            }
            arrayList.size();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(arrayList);
            if (arrayList.size() < list.size()) {
                HotSearchItem hotSearchItem2 = new HotSearchItem();
                hotSearchItem2.setWord(HotSpotUtils.LIZ);
                hotSearchItem2.setHotValue(-1L);
                hotSearchItem2.setTrending(true);
                arrayList2.add(hotSearchItem2);
                ArrayList arrayList3 = new ArrayList();
                for (Object obj4 : list) {
                    HotSearchItem hotSearchItem3 = (HotSearchItem) obj4;
                    if (hotSearchItem3.isOtherSpot() || hotSearchItem3.getHotValue() < 0) {
                        arrayList3.add(obj4);
                    }
                }
                arrayList2.addAll(arrayList3);
            }
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                HotSearchItem hotSearchItem4 = (HotSearchItem) it.next();
                if (!CollectionUtils.isEmpty(hotSearchItem4.getRelatedWords())) {
                    CopyOnWriteArrayList<HotSearchItem> relatedWords = hotSearchItem4.getRelatedWords();
                    Intrinsics.checkNotNull(relatedWords);
                    Iterator<HotSearchItem> it2 = relatedWords.iterator();
                    Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                    while (it2.hasNext()) {
                        it2.next().setParentWord(hotSearchItem4);
                    }
                }
            }
            hotSpotListAdapter.b = arrayList2;
            hotSpotListAdapter.notifyDataSetChanged();
            if (liveHotSpotListDialog.needLocation()) {
                BaseHotSpotListDialog.scrollTo$default(liveHotSpotListDialog, liveHotSpotListDialog.getTitle(), null, false, 6, null);
            }
            Activity activity = liveHotSpotListDialog.getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            FragmentActivity context = (FragmentActivity) activity;
            String title = liveHotSpotListDialog.getTitle();
            Intrinsics.checkNotNullParameter(context, "context");
            if (title != null) {
                C1319970kLQ.LIZIZ(context).a.setValue(title);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS965S0100000_28 aLambdaS965S0100000_28, Object obj, Object obj2) {
        List<Aweme> arrayList;
        String aid;
        String aid2;
        String str;
        String str2;
        MutableLiveData<String> mutableLiveData;
        String value;
        MutableLiveData<String> mutableLiveData2;
        MutableLiveData<Integer> mutableLiveData3;
        MutableLiveData<List<Aweme>> mutableLiveData4;
        Collection collection;
        View view = (View) obj;
        Aweme aweme = (Aweme) obj2;
        TeenAwemeListFragment teenAwemeListFragment = (TeenAwemeListFragment) aLambdaS965S0100000_28.l0;
        FragmentActivity activity = teenAwemeListFragment.getActivity();
        if (activity != null) {
            if (aweme != null && !NetworkUtils.isNetworkAvailable(teenAwemeListFragment.getContext())) {
                DmtToast.makeNeutralToast(teenAwemeListFragment.getContext(), teenAwemeListFragment.getString(R.string.__res_0x7f11891f)).show();
            } else {
                C874390YBu c874390YBu = teenAwemeListFragment.l;
                if (c874390YBu == null || (collection = c874390YBu.mItems) == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList(collection)) == null) {
                    arrayList = new ArrayList<>();
                }
                AbstractC1304410jwK abstractC1304410jwK = teenAwemeListFragment.o;
                if (abstractC1304410jwK != null && (mutableLiveData4 = abstractC1304410jwK.a) != null) {
                    mutableLiveData4.setValue(arrayList);
                }
                AbstractC1304410jwK abstractC1304410jwK2 = teenAwemeListFragment.o;
                if (abstractC1304410jwK2 != null && (mutableLiveData3 = abstractC1304410jwK2.d) != null) {
                    mutableLiveData3.setValue(0);
                }
                C1305870jyg.LIZ = teenAwemeListFragment.o;
                Bundle bundle = new Bundle();
                String value2 = null;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                bundle.putString("aid", aid);
                bundle.putInt("panel_type", teenAwemeListFragment.AV());
                bundle.putBoolean("use_out_model", true);
                if (aweme != null) {
                    aid2 = aweme.getAid();
                } else {
                    aid2 = null;
                }
                AbstractC1304410jwK abstractC1304410jwK3 = teenAwemeListFragment.o;
                if (abstractC1304410jwK3 != null && (mutableLiveData2 = abstractC1304410jwK3.v) != null) {
                    value2 = mutableLiveData2.getValue();
                }
                if (TextUtils.equals(aid2, value2)) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                HashMap map = new HashMap();
                map.put("just_watched_video_show", str);
                AbstractC1304410jwK abstractC1304410jwK4 = teenAwemeListFragment.o;
                if (abstractC1304410jwK4 != null && (mutableLiveData = abstractC1304410jwK4.v) != null && (value = mutableLiveData.getValue()) != null && value.length() != 0) {
                    map.put("from_group_id", value);
                }
                int i = teenAwemeListFragment.g;
                if (i == 2) {
                    map.put("personal_homepage_tab", "like");
                } else if (i == 3) {
                    map.put("personal_homepage_tab", "collect");
                }
                HashMap map2 = new HashMap();
                String str3 = teenAwemeListFragment.k;
                String str4 = "";
                if (Intrinsics.areEqual(str3, "favourite_video_detail")) {
                    str2 = "collect_page";
                } else if (!Intrinsics.areEqual(str3, "personal_homepage_like")) {
                    str2 = "";
                } else {
                    str2 = "like_page";
                }
                if (str2.length() > 0) {
                    map2.put("video_sub_tag", str2);
                }
                bundle.putSerializable("extra_mob", new MobParams(teenAwemeListFragment.k, map, map2));
                C1311270k7O c1311270k7OLJFF = C1311260k7N.LJFF();
                c1311270k7OLJFF.LIZIZ = "Feed";
                String str5 = teenAwemeListFragment.k;
                int iHashCode = str5.hashCode();
                if (iHashCode != -1457625719) {
                    if (iHashCode != -733744021) {
                        if (iHashCode == 809483594 && str5.equals("others_homepage")) {
                            str4 = "Author";
                        }
                    } else if (str5.equals("favourite_video_detail")) {
                        str4 = "Collect";
                    }
                } else if (str5.equals("personal_homepage_like")) {
                    str4 = "Like";
                }
                c1311270k7OLJFF.LIZJ = str4;
                c1311270k7OLJFF.LJIIJJI = 0;
                bundle.putString("enter_quality_session_id", c1311270k7OLJFF.LIZ);
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(activity, "//teen_mode_only/detail");
                smartRouteBuildRoute.withParam("enter_quality_session_id", c1311270k7OLJFF.LIZ);
                smartRouteBuildRoute.withParam("enter_from", teenAwemeListFragment.k);
                smartRouteBuildRoute.withParam(bundle);
                if (view != null) {
                    C1EAQ c1eaqLIZ = ActivityOptionsCompat.LIZ(view, view.getWidth(), view.getHeight());
                    Intrinsics.checkNotNullExpressionValue(c1eaqLIZ, "makeClipRevealAnimation(...)");
                    smartRouteBuildRoute.withBundleAnimation(c1eaqLIZ.toBundle());
                }
                smartRouteBuildRoute.open();
            }
        }
        return Unit.INSTANCE;
    }
}
